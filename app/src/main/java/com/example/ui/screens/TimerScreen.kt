package com.example.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Add
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.NotificationsActive
import androidx.compose.material.icons.rounded.NotificationsOff
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Remove
import androidx.compose.material.icons.rounded.SkipNext
import androidx.compose.material.icons.rounded.Vibration
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.ui.theme.AmberPrep
import com.example.ui.theme.EmeraldReady
import com.example.ui.theme.MonoMetricStyle
import com.example.ui.theme.TimerDisplayStyle
import com.example.viewmodel.TimerMode
import com.example.viewmodel.TimerPhase
import com.example.viewmodel.TimerUiState

fun formatSecondsMMSS(totalSeconds: Int): String {
    val safe = totalSeconds.coerceAtLeast(0)
    val mins = safe / 60
    val secs = safe % 60
    return "%02d:%02d".format(mins, secs)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TimerScreen(
    timerState: TimerUiState,
    soundEnabled: Boolean,
    vibrationEnabled: Boolean,
    onSelectMode: (TimerMode) -> Unit,
    onToggleStartPause: () -> Unit,
    onReset: () -> Unit,
    onSkipPhase: () -> Unit,
    onAdjustRemaining: (Int) -> Unit,
    onQuickRest: (Int) -> Unit,
    onUpdateWorkDuration: (Int) -> Unit,
    onUpdateRestDuration: (Int) -> Unit,
    onUpdateTotalSets: (Int) -> Unit,
    onToggleSound: () -> Unit,
    onToggleVibration: () -> Unit,
    onOpenLinkedExercise: (String) -> Unit,
    onClearLinkedExercise: () -> Unit,
    modifier: Modifier = Modifier
) {
    val phaseColor by animateColorAsState(
        targetValue = when (timerState.phase) {
            TimerPhase.WORK -> MaterialTheme.colorScheme.primary
            TimerPhase.REST -> MaterialTheme.colorScheme.secondary
            TimerPhase.PREPARE -> AmberPrep
            TimerPhase.COMPLETED -> EmeraldReady
            TimerPhase.IDLE -> MaterialTheme.colorScheme.primary
        },
        animationSpec = tween(300),
        label = "phase_color"
    )

    val rawFraction = if (timerState.totalPhaseSeconds > 0) {
        timerState.remainingSeconds.toFloat() / timerState.totalPhaseSeconds.toFloat()
    } else 0f
    val animatedSweep by animateFloatAsState(
        targetValue = rawFraction.coerceIn(0f, 1f),
        animationSpec = tween(400),
        label = "timer_sweep"
    )

    LazyColumn(
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Temporizador Gym",
                    style = MaterialTheme.typography.headlineMedium
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    IconButton(
                        onClick = onToggleSound,
                        modifier = Modifier.testTag("timer_sound_toggle"),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = if (soundEnabled) MaterialTheme.colorScheme.primaryContainer else MaterialTheme.colorScheme.surfaceContainer
                        )
                    ) {
                        Icon(
                            imageVector = if (soundEnabled) Icons.Rounded.NotificationsActive else Icons.Rounded.NotificationsOff,
                            contentDescription = "Sonido de alerta",
                            tint = if (soundEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    IconButton(
                        onClick = onToggleVibration,
                        modifier = Modifier.testTag("timer_vibration_toggle"),
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = if (vibrationEnabled) MaterialTheme.colorScheme.secondaryContainer else MaterialTheme.colorScheme.surfaceContainer
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Vibration,
                            contentDescription = "Vibración",
                            tint = if (vibrationEnabled) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }

        // Mode Switcher
        item {
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                TimerMode.entries.forEachIndexed { index, mode ->
                    SegmentedButton(
                        selected = timerState.mode == mode,
                        onClick = { onSelectMode(mode) },
                        shape = SegmentedButtonDefaults.itemShape(index = index, count = TimerMode.entries.size),
                        modifier = Modifier.testTag("timer_mode_${mode.name.lowercase()}")
                    ) {
                        Text(
                            text = if (mode == TimerMode.REST) "Descanso" else "Intervalos",
                            maxLines = 1
                        )
                    }
                }
            }
        }

        // Linked Exercise Card (if loaded)
        if (timerState.linkedExercise != null) {
            item {
                val ex = timerState.linkedExercise
                Surface(
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { onOpenLinkedExercise(ex.id) }
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "EJERCICIO ACTIVO",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                            Text(
                                text = ex.name,
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${ex.recommendedSets} • ${ex.recommendedReps}",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        IconButton(onClick = onClearLinkedExercise) {
                            Icon(Icons.Rounded.Close, contentDescription = "Desvincular ejercicio")
                        }
                    }
                }
            }
        }

        // Radial Gauge Card
        item {
            Surface(
                shape = RoundedCornerShape(28.dp),
                color = MaterialTheme.colorScheme.surfaceContainer,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // Phase Badge & Set Progress
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            color = phaseColor.copy(alpha = 0.18f),
                            shape = RoundedCornerShape(50)
                        ) {
                            Text(
                                text = timerState.phase.label.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = phaseColor,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                            )
                        }

                        Text(
                            text = "SERIE ${timerState.currentSet} / ${timerState.totalSets}",
                            style = MonoMetricStyle,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }

                    // Circular Radial Ring
                    Box(
                        modifier = Modifier.size(230.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        val trackColor = MaterialTheme.colorScheme.surfaceContainerHigh
                        Canvas(modifier = Modifier.fillMaxSize()) {
                            val strokeWidth = 16.dp.toPx()
                            val inset = strokeWidth / 2f + 6.dp.toPx()
                            val arcSize = Size(size.width - inset * 2f, size.height - inset * 2f)
                            val topLeft = Offset(inset, inset)

                            drawArc(
                                color = trackColor,
                                startAngle = -90f,
                                sweepAngle = 360f,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )

                            drawArc(
                                brush = Brush.sweepGradient(
                                    colors = listOf(phaseColor.copy(alpha = 0.65f), phaseColor)
                                ),
                                startAngle = -90f,
                                sweepAngle = 360f * animatedSweep,
                                useCenter = false,
                                topLeft = topLeft,
                                size = arcSize,
                                style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                            )
                        }

                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = formatSecondsMMSS(timerState.remainingSeconds),
                                style = TimerDisplayStyle,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.testTag("timer_countdown_text")
                            )
                            Text(
                                text = if (timerState.isRunning) "En marcha" else "Pausado",
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }

                    // Set Indicator Dots
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        for (i in 1..timerState.totalSets) {
                            val active = i <= timerState.currentSet
                            Box(
                                modifier = Modifier
                                    .size(if (i == timerState.currentSet) 12.dp else 9.dp)
                                    .clip(CircleShape)
                                    .background(
                                        if (active) phaseColor else MaterialTheme.colorScheme.surfaceContainerHigh
                                    )
                            )
                        }
                    }

                    // Transport Controls: -15s, Reset, Play/Pause, Skip, +15s
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = { onAdjustRemaining(-15) },
                            contentPadding = PaddingValues(horizontal = 10.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("timer_minus_15")
                        ) {
                            Text("-15s", style = MonoMetricStyle)
                        }

                        IconButton(
                            onClick = onReset,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("timer_reset_button"),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                        ) {
                            Icon(Icons.Rounded.Refresh, contentDescription = stringResource(R.string.cd_reset))
                        }

                        Button(
                            onClick = onToggleStartPause,
                            shape = CircleShape,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = phaseColor,
                                contentColor = MaterialTheme.colorScheme.onPrimary
                            ),
                            contentPadding = PaddingValues(0.dp),
                            modifier = Modifier
                                .size(64.dp)
                                .testTag("timer_play_pause_button")
                        ) {
                            Icon(
                                imageVector = if (timerState.isRunning) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                                contentDescription = stringResource(R.string.cd_play_pause),
                                modifier = Modifier.size(32.dp)
                            )
                        }

                        IconButton(
                            onClick = onSkipPhase,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("timer_skip_button"),
                            colors = IconButtonDefaults.iconButtonColors(
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                            )
                        ) {
                            Icon(Icons.Rounded.SkipNext, contentDescription = stringResource(R.string.cd_skip))
                        }

                        OutlinedButton(
                            onClick = { onAdjustRemaining(15) },
                            contentPadding = PaddingValues(horizontal = 10.dp),
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("timer_plus_15")
                        ) {
                            Text("+15s", style = MonoMetricStyle)
                        }
                    }
                }
            }
        }

        // Mode-specific Controls
        if (timerState.mode == TimerMode.REST) {
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Descansos Rápidos (Inicio Inmediato)",
                            style = MaterialTheme.typography.titleMedium
                        )
                        FlowRow(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf(30, 45, 60, 90, 120, 180).forEach { sec ->
                                val selected = timerState.restDurationSec == sec
                                FilterChip(
                                    selected = selected,
                                    onClick = { onQuickRest(sec) },
                                    label = {
                                        Text(
                                            text = if (sec >= 60) "${sec / 60}m${if (sec % 60 > 0) " ${sec % 60}s" else ""}" else "${sec}s",
                                            style = MonoMetricStyle
                                        )
                                    },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        selectedLabelColor = MaterialTheme.colorScheme.secondary
                                    ),
                                    modifier = Modifier.testTag("quick_rest_$sec")
                                )
                            }
                        }

                        DurationStepperRow(
                            label = "Número de series",
                            valueText = "${timerState.totalSets} series",
                            onDecrement = { onUpdateTotalSets(-1) },
                            onIncrement = { onUpdateTotalSets(1) },
                            tagPrefix = "sets"
                        )
                    }
                }
            }
        } else {
            item {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surfaceContainer,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Configurar Circuito",
                            style = MaterialTheme.typography.titleMedium
                        )
                        DurationStepperRow(
                            label = "Tiempo de trabajo",
                            valueText = formatSecondsMMSS(timerState.workDurationSec),
                            onDecrement = { onUpdateWorkDuration(-5) },
                            onIncrement = { onUpdateWorkDuration(5) },
                            tagPrefix = "work"
                        )
                        DurationStepperRow(
                            label = "Descanso entre series",
                            valueText = formatSecondsMMSS(timerState.restDurationSec),
                            onDecrement = { onUpdateRestDuration(-5) },
                            onIncrement = { onUpdateRestDuration(5) },
                            tagPrefix = "rest"
                        )
                        DurationStepperRow(
                            label = "Series totales",
                            valueText = "${timerState.totalSets} series",
                            onDecrement = { onUpdateTotalSets(-1) },
                            onIncrement = { onUpdateTotalSets(1) },
                            tagPrefix = "interval_sets"
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun DurationStepperRow(
    label: String,
    valueText: String,
    onDecrement: () -> Unit,
    onIncrement: () -> Unit,
    tagPrefix: String
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyLarge
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = onDecrement,
                modifier = Modifier
                    .size(44.dp)
                    .testTag("${tagPrefix}_dec"),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            ) {
                Icon(Icons.Rounded.Remove, contentDescription = "Disminuir")
            }
            Text(
                text = valueText,
                style = MonoMetricStyle,
                modifier = Modifier.padding(horizontal = 6.dp)
            )
            IconButton(
                onClick = onIncrement,
                modifier = Modifier
                    .size(44.dp)
                    .testTag("${tagPrefix}_inc"),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surfaceContainerHigh
                )
            ) {
                Icon(Icons.Rounded.Add, contentDescription = "Aumentar")
            }
        }
    }
}
