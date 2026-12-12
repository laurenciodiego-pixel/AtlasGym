package com.example.model

enum class MuscleGroup(
    val displayName: String,
    val shortLabel: String,
    val anatomicalZone: String,
    val description: String
) {
    CHEST(
        displayName = "Pecho",
        shortLabel = "Pecho",
        anatomicalZone = "Pectoral mayor y menor",
        description = "Empuje horizontal e inclinado para fuerza y volumen torácico."
    ),
    BACK(
        displayName = "Espalda",
        shortLabel = "Espalda",
        anatomicalZone = "Dorsal ancho, romboides y trapecio",
        description = "Tracción vertical y horizontal para postura, amplitud y densidad."
    ),
    SHOULDERS(
        displayName = "Hombros",
        shortLabel = "Hombros",
        anatomicalZone = "Deltoides anterior, lateral y posterior",
        description = "Estabilidad escapular y desarrollo tridimensional del hombro."
    ),
    BICEPS(
        displayName = "Bíceps",
        shortLabel = "Bíceps",
        anatomicalZone = "Bíceps braquial, braquial y braquiorradial",
        description = "Flexión de codo y supinación controlada del antebrazo."
    ),
    TRICEPS(
        displayName = "Tríceps",
        shortLabel = "Tríceps",
        anatomicalZone = "Cabeza larga, lateral y medial",
        description = "Extensión de codo y bloqueo potente en ejercicios de empuje."
    ),
    LEGS(
        displayName = "Piernas",
        shortLabel = "Piernas",
        anatomicalZone = "Cuádriceps, isquiotibiales y gemelos",
        description = "Base de fuerza del tren inferior, estabilidad y potencia."
    ),
    GLUTES(
        displayName = "Glúteos",
        shortLabel = "Glúteos",
        anatomicalZone = "Glúteo mayor, medio y cadena posterior",
        description = "Extensión de cadera y estabilización pélvica bajo carga."
    ),
    CORE(
        displayName = "Core y Abdomen",
        shortLabel = "Abdomen",
        anatomicalZone = "Recto abdominal, oblicuos y transverso",
        description = "Control anti-extensión, flexión espinal y transferencia de fuerza."
    )
}

enum class EquipmentType(val displayName: String) {
    BARBELL("Barra"),
    DUMBBELL("Mancuernas"),
    CABLE("Polea"),
    MACHINE("Máquina"),
    BODYWEIGHT("Peso corporal")
}

enum class DifficultyLevel(val displayName: String) {
    BEGINNER("Principiante"),
    INTERMEDIATE("Intermedio"),
    ADVANCED("Avanzado")
}

enum class AnimationType {
    BENCH_PRESS_BARBELL,
    INCLINE_PRESS_DUMBBELL,
    CABLE_CHEST_FLY,
    CHEST_DIPS,
    PULL_UP,
    BARBELL_ROW,
    LAT_PULLDOWN,
    SEATED_CABLE_ROW,
    OVERHEAD_PRESS,
    LATERAL_RAISE,
    FACE_PULL,
    BARBELL_CURL,
    HAMMER_CURL,
    TRICEPS_PUSHDOWN,
    SKULL_CRUSHER,
    BARBELL_SQUAT,
    LEG_PRESS,
    ROMANIAN_DEADLIFT,
    HIP_THRUST,
    CALF_RAISE,
    CABLE_CRUNCH,
    HANGING_LEG_RAISE,
    PLANK_HOLD,
    AB_WHEEL_ROLLOUT
}

data class Exercise(
    val id: String,
    val name: String,
    val muscleGroup: MuscleGroup,
    val secondaryMuscles: List<String>,
    val equipment: EquipmentType,
    val difficulty: DifficultyLevel,
    val animationType: AnimationType,
    val summary: String,
    val executionSteps: List<String>,
    val breathingCue: String,
    val tempo: String,
    val commonMistakes: List<String>,
    val recommendedSets: String,
    val recommendedReps: String,
    val recommendedRestSeconds: Int,
    val recommendedWorkSeconds: Int
)

data class WorkoutRoutine(
    val id: String,
    val title: String,
    val subtitle: String,
    val level: DifficultyLevel,
    val durationMinutes: Int,
    val goal: String,
    val exerciseIds: List<String>
)
