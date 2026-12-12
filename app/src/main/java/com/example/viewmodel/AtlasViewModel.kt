package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ExerciseCatalog
import com.example.data.UserPreferences
import com.example.data.UserPreferencesRepository
import com.example.model.EquipmentType
import com.example.model.Exercise
import com.example.model.MuscleGroup
import com.example.model.WorkoutRoutine
import com.example.util.TimerAlertHelper
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

enum class TimerMode(val label: String) {
    REST("Descanso entre series"),
    INTERVAL("Intervalos Trabajo/Descanso")
}

enum class TimerPhase(val label: String) {
    IDLE("Listo para entrenar"),
    PREPARE("Prepárate"),
    WORK("¡A trabajar!"),
    REST("Descanso"),
    COMPLETED("¡Entrenamiento completado!")
}

data class TimerUiState(
    val mode: TimerMode = TimerMode.REST,
    val phase: TimerPhase = TimerPhase.IDLE,
    val isRunning: Boolean = false,
    val remainingSeconds: Int = 60,
    val totalPhaseSeconds: Int = 60,
    val prepareDurationSec: Int = 5,
    val workDurationSec: Int = 40,
    val restDurationSec: Int = 60,
    val currentSet: Int = 1,
    val totalSets: Int = 4,
    val linkedExercise: Exercise? = null
)

data class ExploreFilterState(
    val searchQuery: String = "",
    val selectedMuscle: MuscleGroup? = null,
    val selectedEquipment: EquipmentType? = null,
    val onlyFavorites: Boolean = false
)

class AtlasViewModel(application: Application) : AndroidViewModel(application) {

    private val prefsRepo = UserPreferencesRepository(application.applicationContext)
    private val alertHelper = TimerAlertHelper(application.applicationContext)

    val preferences: StateFlow<UserPreferences> = prefsRepo.preferencesFlow.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = UserPreferences()
    )

    private val _filterState = MutableStateFlow(ExploreFilterState())
    val filterState: StateFlow<ExploreFilterState> = _filterState.asStateFlow()

    val filteredExercises: StateFlow<List<Exercise>> = combine(
        _filterState,
        preferences
    ) { filter, prefs ->
        ExerciseCatalog.exercises.filter { ex ->
            val matchesQuery = filter.searchQuery.isBlank() ||
                ex.name.contains(filter.searchQuery, ignoreCase = true) ||
                ex.muscleGroup.displayName.contains(filter.searchQuery, ignoreCase = true) ||
                ex.equipment.displayName.contains(filter.searchQuery, ignoreCase = true) ||
                ex.secondaryMuscles.any { it.contains(filter.searchQuery, ignoreCase = true) }

            val matchesMuscle = filter.selectedMuscle == null || ex.muscleGroup == filter.selectedMuscle
            val matchesEquipment = filter.selectedEquipment == null || ex.equipment == filter.selectedEquipment
            val matchesFav = !filter.onlyFavorites || ex.id in prefs.favoriteExerciseIds

            matchesQuery && matchesMuscle && matchesEquipment && matchesFav
        }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ExerciseCatalog.exercises
    )

    val routines: List<WorkoutRoutine> = ExerciseCatalog.routines

    private val _timerState = MutableStateFlow(TimerUiState())
    val timerState: StateFlow<TimerUiState> = _timerState.asStateFlow()

    private var timerJob: Job? = null

    fun setSearchQuery(query: String) {
        _filterState.update { it.copy(searchQuery = query) }
    }

    fun selectMuscleGroup(muscle: MuscleGroup?) {
        _filterState.update { it.copy(selectedMuscle = muscle) }
    }

    fun selectEquipment(equipment: EquipmentType?) {
        _filterState.update { it.copy(selectedEquipment = equipment) }
    }

    fun toggleOnlyFavorites() {
        _filterState.update { it.copy(onlyFavorites = !it.onlyFavorites) }
    }

    fun clearFilters() {
        _filterState.value = ExploreFilterState()
    }

    fun toggleFavorite(exerciseId: String) {
        viewModelScope.launch {
            prefsRepo.toggleFavorite(exerciseId)
        }
    }

    fun toggleSoundEnabled() {
        viewModelScope.launch {
            prefsRepo.setSoundEnabled(!preferences.value.timerSoundEnabled)
        }
    }

    fun toggleVibrationEnabled() {
        viewModelScope.launch {
            prefsRepo.setVibrationEnabled(!preferences.value.timerVibrationEnabled)
        }
    }

    fun toggleDarkTheme() {
        viewModelScope.launch {
            prefsRepo.setDarkThemeEnabled(!preferences.value.darkThemeEnabled)
        }
    }

    // ==================== TIMER CONTROLS ====================

    fun setTimerMode(mode: TimerMode) {
        pauseTimer()
        _timerState.update { state ->
            when (mode) {
                TimerMode.REST -> state.copy(
                    mode = TimerMode.REST,
                    phase = TimerPhase.IDLE,
                    remainingSeconds = state.restDurationSec,
                    totalPhaseSeconds = state.restDurationSec,
                    currentSet = 1
                )
                TimerMode.INTERVAL -> state.copy(
                    mode = TimerMode.INTERVAL,
                    phase = TimerPhase.IDLE,
                    remainingSeconds = state.prepareDurationSec,
                    totalPhaseSeconds = state.prepareDurationSec,
                    currentSet = 1
                )
            }
        }
    }

    fun loadExerciseIntoTimer(exercise: Exercise, startRestImmediately: Boolean = false) {
        pauseTimer()
        val sets = exercise.recommendedSets.filter { it.isDigit() }.take(1).toIntOrNull()?.coerceIn(2, 6) ?: 4
        _timerState.update {
            it.copy(
                linkedExercise = exercise,
                workDurationSec = exercise.recommendedWorkSeconds,
                restDurationSec = exercise.recommendedRestSeconds,
                totalSets = sets,
                currentSet = 1,
                mode = if (startRestImmediately) TimerMode.REST else TimerMode.INTERVAL,
                phase = if (startRestImmediately) TimerPhase.REST else TimerPhase.IDLE,
                remainingSeconds = if (startRestImmediately) exercise.recommendedRestSeconds else it.prepareDurationSec,
                totalPhaseSeconds = if (startRestImmediately) exercise.recommendedRestSeconds else it.prepareDurationSec
            )
        }
        if (startRestImmediately) {
            startTimer()
        }
    }

    fun clearLinkedExercise() {
        _timerState.update { it.copy(linkedExercise = null) }
    }

    fun startQuickRest(seconds: Int) {
        pauseTimer()
        _timerState.update {
            it.copy(
                mode = TimerMode.REST,
                phase = TimerPhase.REST,
                restDurationSec = seconds,
                remainingSeconds = seconds,
                totalPhaseSeconds = seconds
            )
        }
        startTimer()
    }

    fun updateWorkDuration(deltaSec: Int) {
        _timerState.update { state ->
            val updated = (state.workDurationSec + deltaSec).coerceIn(10, 300)
            state.copy(workDurationSec = updated)
        }
    }

    fun updateRestDuration(deltaSec: Int) {
        _timerState.update { state ->
            val updated = (state.restDurationSec + deltaSec).coerceIn(15, 300)
            if (state.mode == TimerMode.REST && state.phase == TimerPhase.IDLE) {
                state.copy(
                    restDurationSec = updated,
                    remainingSeconds = updated,
                    totalPhaseSeconds = updated
                )
            } else {
                state.copy(restDurationSec = updated)
            }
        }
    }

    fun updateTotalSets(delta: Int) {
        _timerState.update { state ->
            val updated = (state.totalSets + delta).coerceIn(1, 12)
            state.copy(
                totalSets = updated,
                currentSet = state.currentSet.coerceAtMost(updated)
            )
        }
    }

    fun adjustRemainingSeconds(deltaSec: Int) {
        _timerState.update { state ->
            val next = (state.remainingSeconds + deltaSec).coerceIn(1, 600)
            val newTotal = maxOf(state.totalPhaseSeconds, next)
            state.copy(remainingSeconds = next, totalPhaseSeconds = newTotal)
        }
    }

    fun toggleStartPause() {
        if (_timerState.value.isRunning) {
            pauseTimer()
        } else {
            val st = _timerState.value
            if (st.phase == TimerPhase.IDLE || st.phase == TimerPhase.COMPLETED) {
                if (st.mode == TimerMode.REST) {
                    _timerState.update {
                        it.copy(
                            phase = TimerPhase.REST,
                            remainingSeconds = it.restDurationSec,
                            totalPhaseSeconds = it.restDurationSec
                        )
                    }
                } else {
                    _timerState.update {
                        it.copy(
                            phase = TimerPhase.PREPARE,
                            currentSet = 1,
                            remainingSeconds = it.prepareDurationSec,
                            totalPhaseSeconds = it.prepareDurationSec
                        )
                    }
                }
            }
            startTimer()
        }
    }

    fun resetTimer() {
        pauseTimer()
        _timerState.update { state ->
            val initialSec = if (state.mode == TimerMode.REST) state.restDurationSec else state.prepareDurationSec
            state.copy(
                phase = TimerPhase.IDLE,
                isRunning = false,
                currentSet = 1,
                remainingSeconds = initialSec,
                totalPhaseSeconds = initialSec
            )
        }
    }

    fun skipPhase() {
        advancePhase(playAlert = false)
    }

    private fun startTimer() {
        if (timerJob?.isActive == true) return
        _timerState.update { it.copy(isRunning = true) }
        timerJob = viewModelScope.launch {
            while (_timerState.value.isRunning) {
                delay(1000L)
                if (!_timerState.value.isRunning) break
                val current = _timerState.value
                val nextSec = current.remainingSeconds - 1
                if (nextSec in 1..3) {
                    val prefs = preferences.value
                    alertHelper.playTickBeep(prefs.timerSoundEnabled, prefs.timerVibrationEnabled)
                }
                if (nextSec <= 0) {
                    advancePhase(playAlert = true)
                } else {
                    _timerState.update { it.copy(remainingSeconds = nextSec) }
                }
            }
        }
    }

    private fun pauseTimer() {
        timerJob?.cancel()
        timerJob = null
        _timerState.update { it.copy(isRunning = false) }
    }

    private fun advancePhase(playAlert: Boolean) {
        if (playAlert) {
            val prefs = preferences.value
            alertHelper.playPhaseComplete(prefs.timerSoundEnabled, prefs.timerVibrationEnabled)
        }

        _timerState.update { state ->
            if (state.mode == TimerMode.REST) {
                val nextSet = if (state.currentSet < state.totalSets) state.currentSet + 1 else 1
                pauseTimer()
                state.copy(
                    phase = TimerPhase.IDLE,
                    isRunning = false,
                    currentSet = nextSet,
                    remainingSeconds = state.restDurationSec,
                    totalPhaseSeconds = state.restDurationSec
                )
            } else {
                when (state.phase) {
                    TimerPhase.IDLE, TimerPhase.PREPARE -> state.copy(
                        phase = TimerPhase.WORK,
                        remainingSeconds = state.workDurationSec,
                        totalPhaseSeconds = state.workDurationSec
                    )
                    TimerPhase.WORK -> {
                        if (state.currentSet >= state.totalSets) {
                            pauseTimer()
                            state.copy(
                                phase = TimerPhase.COMPLETED,
                                isRunning = false,
                                remainingSeconds = 0,
                                totalPhaseSeconds = 1
                            )
                        } else {
                            state.copy(
                                phase = TimerPhase.REST,
                                remainingSeconds = state.restDurationSec,
                                totalPhaseSeconds = state.restDurationSec
                            )
                        }
                    }
                    TimerPhase.REST -> state.copy(
                        phase = TimerPhase.WORK,
                        currentSet = state.currentSet + 1,
                        remainingSeconds = state.workDurationSec,
                        totalPhaseSeconds = state.workDurationSec
                    )
                    TimerPhase.COMPLETED -> {
                        pauseTimer()
                        state.copy(
                            phase = TimerPhase.IDLE,
                            isRunning = false,
                            currentSet = 1,
                            remainingSeconds = state.prepareDurationSec,
                            totalPhaseSeconds = state.prepareDurationSec
                        )
                    }
                }
            }
        }
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
        alertHelper.release()
    }
}
