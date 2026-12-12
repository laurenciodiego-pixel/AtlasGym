package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ExerciseCatalog
import com.example.model.Exercise
import com.example.model.MuscleGroup
import kotlin.math.hypot

private data class BodyHotspot(
    val muscle: MuscleGroup,
    val normalizedCenter: Offset,
    val hitRadius: Float
)

@Composable
fun BodyMapScreen(
    favoriteIds: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onOpenExercise: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    var isFrontView by remember { mutableStateOf(true) }
    var selectedMuscle by remember { mutableStateOf(MuscleGroup.CHEST) }

    val matchingExercises = remember(selectedMuscle) {
        ExerciseCatalog.exercises.filter { it.muscleGroup == selectedMuscle }
    }

    val frontHotspots = remember {
        listOf(
            BodyHotspot(MuscleGroup.SHOULDERS, Offset(0.32f, 0.27f), 0.08f),
            BodyHotspot(MuscleGroup.SHOULDERS, Offset(0.68f, 0.27f), 0.08f),
            BodyHotspot(MuscleGroup.CHEST, Offset(0.50f, 0.30f), 0.11f),
            BodyHotspot(MuscleGroup.BICEPS, Offset(0.27f, 0.39f), 0.07f),
            BodyHotspot(MuscleGroup.BICEPS, Offset(0.73f, 0.39f), 0.07f),
            BodyHotspot(MuscleGroup.CORE, Offset(0.50f, 0.44f), 0.10f),
            BodyHotspot(MuscleGroup.LEGS, Offset(0.41f, 0.66f), 0.11f),
            BodyHotspot(MuscleGroup.LEGS, Offset(0.59f, 0.66f), 0.11f)
        )
    }

    val backHotspots = remember {
        listOf(
            BodyHotspot(MuscleGroup.SHOULDERS, Offset(0.33f, 0.27f), 0.08f),
            BodyHotspot(MuscleGroup.SHOULDERS, Offset(0.67f, 0.27f), 0.08f),
            BodyHotspot(MuscleGroup.BACK, Offset(0.50f, 0.34f), 0.13f),
            BodyHotspot(MuscleGroup.TRICEPS, Offset(0.27f, 0.39f), 0.07f),
            BodyHotspot(MuscleGroup.TRICEPS, Offset(0.73f, 0.39f), 0.07f),
            BodyHotspot(MuscleGroup.GLUTES, Offset(0.50f, 0.53f), 0.11f),
            BodyHotspot(MuscleGroup.LEGS, Offset(0.41f, 0.72f), 0.11f),
            BodyHotspot(MuscleGroup.LEGS, Offset(0.59f, 0.72f), 0.11f)
        )
    }

    BoxWithConstraints(modifier = modifier.fillMaxSize()) {
        val isWide = maxWidth >= 700.dp

        if (isWide) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                BodyMapCard(
                    isFrontView = isFrontView,
                    selectedMuscle = selectedMuscle,
                    hotspots = if (isFrontView) frontHotspots else backHotspots,
                    onToggleSide = {
                        isFrontView = !isFrontView
                        selectedMuscle = if (isFrontView) MuscleGroup.CHEST else MuscleGroup.BACK
                    },
                    onSelectMuscle = { selectedMuscle = it },
                    modifier = Modifier
                        .weight(0.45f)
                        .fillMaxHeight()
                        .padding(bottom = 80.dp)
                )

                ExerciseListForMuscle(
                    muscle = selectedMuscle,
                    exercises = matchingExercises,
                    favoriteIds = favoriteIds,
                    onToggleFavorite = onToggleFavorite,
                    onOpenExercise = onOpenExercise,
                    modifier = Modifier
                        .weight(0.55f)
                        .fillMaxHeight()
                )
            }
        } else {
            LazyColumn(
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 104.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(
                            text = "Mapa Corporal Interactivo",
                            style = MaterialTheme.typography.headlineMedium
                        )
                        Text(
                            text = "Toca una zona muscular para ver su guía de ejercicios",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                item {
                    BodyMapCard(
                        isFrontView = isFrontView,
                        selectedMuscle = selectedMuscle,
                        hotspots = if (isFrontView) frontHotspots else backHotspots,
                        onToggleSide = {
                            isFrontView = !isFrontView
                            selectedMuscle = if (isFrontView) MuscleGroup.CHEST else MuscleGroup.BACK
                        },
                        onSelectMuscle = { selectedMuscle = it },
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                item {
                    SelectedMuscleSummaryBanner(muscle = selectedMuscle, count = matchingExercises.size)
                }

                items(matchingExercises, key = { it.id }) { exercise ->
                    ExerciseCard(
                        exercise = exercise,
                        isFavorite = exercise.id in favoriteIds,
                        onToggleFavorite = { onToggleFavorite(exercise.id) },
                        onClick = { onOpenExercise(exercise.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ExerciseListForMuscle(
    muscle: MuscleGroup,
    exercises: List<Exercise>,
    favoriteIds: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onOpenExercise: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        contentPadding = PaddingValues(bottom = 104.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        modifier = modifier
    ) {
        item {
            SelectedMuscleSummaryBanner(muscle = muscle, count = exercises.size)
        }
        items(exercises, key = { it.id }) { exercise ->
            ExerciseCard(
                exercise = exercise,
                isFavorite = exercise.id in favoriteIds,
                onToggleFavorite = { onToggleFavorite(exercise.id) },
                onClick = { onOpenExercise(exercise.id) }
            )
        }
    }
}

@Composable
private fun SelectedMuscleSummaryBanner(muscle: MuscleGroup, count: Int) {
    Surface(
        shape = RoundedCornerShape(18.dp),
        color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.tertiary.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = muscle.displayName,
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.tertiary
                )
                Surface(
                    color = MaterialTheme.colorScheme.tertiary,
                    shape = RoundedCornerShape(50)
                ) {
                    Text(
                        text = "$count ejercicios",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onTertiary,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
            Text(
                text = muscle.anatomicalZone,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = muscle.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun BodyMapCard(
    isFrontView: Boolean,
    selectedMuscle: MuscleGroup,
    hotspots: List<BodyHotspot>,
    onToggleSide: () -> Unit,
    onSelectMuscle: (MuscleGroup) -> Unit,
    modifier: Modifier = Modifier
) {
    val bodyColor = MaterialTheme.colorScheme.surfaceContainerHigh
    val outlineColor = MaterialTheme.colorScheme.outline
    val activeColor = MaterialTheme.colorScheme.tertiary
    val inactiveZoneColor = MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)
    val accentColor = MaterialTheme.colorScheme.primary

    Surface(
        shape = RoundedCornerShape(24.dp),
        color = MaterialTheme.colorScheme.surfaceContainer,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.45f)),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Front / Back Switcher
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                FilterChip(
                    selected = isFrontView,
                    onClick = { if (!isFrontView) onToggleSide() },
                    label = { Text("Vista Frontal") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.testTag("bodymap_front_tab")
                )
                FilterChip(
                    selected = !isFrontView,
                    onClick = { if (isFrontView) onToggleSide() },
                    label = { Text("Vista Posterior") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                    ),
                    modifier = Modifier.testTag("bodymap_back_tab")
                )
            }

            Spacer(Modifier.height(6.dp))

            // Interactive Anatomical Canvas
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(310.dp)
                    .clip(RoundedCornerShape(18.dp))
                    .background(MaterialTheme.colorScheme.background.copy(alpha = 0.7f))
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .pointerInput(isFrontView, hotspots) {
                            detectTapGestures { tapOffset ->
                                val s = minOf(size.width.toFloat(), size.height.toFloat())
                                val ox = (size.width - s) / 2f
                                val oy = (size.height - s) / 2f
                                val nx = (tapOffset.x - ox) / s
                                val ny = (tapOffset.y - oy) / s
                                val hit = hotspots.minByOrNull { spot ->
                                    hypot(nx - spot.normalizedCenter.x, ny - spot.normalizedCenter.y)
                                }
                                if (hit != null && hypot(nx - hit.normalizedCenter.x, ny - hit.normalizedCenter.y) <= hit.hitRadius * 1.4f) {
                                    onSelectMuscle(hit.muscle)
                                }
                            }
                        }
                ) {
                    val s = minOf(size.width, size.height)
                    val ox = (size.width - s) / 2f
                    val oy = (size.height - s) / 2f
                    fun p(x: Float, y: Float) = Offset(ox + x * s, oy + y * s)

                    // Silhouette base
                    drawHumanAnatomyBase(::p, s, bodyColor, outlineColor)

                    // Draw interactive muscle overlays
                    if (isFrontView) {
                        drawFrontMuscles(::p, s, selectedMuscle, activeColor, inactiveZoneColor, accentColor)
                    } else {
                        drawBackMuscles(::p, s, selectedMuscle, activeColor, inactiveZoneColor, accentColor)
                    }
                }
            }

            Spacer(Modifier.height(10.dp))

            // Direct Muscle Selector Buttons for effortless tap accessibility
            val availableMuscles = if (isFrontView) {
                listOf(MuscleGroup.CHEST, MuscleGroup.SHOULDERS, MuscleGroup.BICEPS, MuscleGroup.CORE, MuscleGroup.LEGS)
            } else {
                listOf(MuscleGroup.BACK, MuscleGroup.SHOULDERS, MuscleGroup.TRICEPS, MuscleGroup.GLUTES, MuscleGroup.LEGS)
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(6.dp, Alignment.CenterHorizontally)
            ) {
                availableMuscles.forEach { m ->
                    val isSel = selectedMuscle == m
                    Surface(
                        onClick = { onSelectMuscle(m) },
                        shape = RoundedCornerShape(10.dp),
                        color = if (isSel) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.surfaceContainerHigh,
                        modifier = Modifier.testTag("bodymap_btn_${m.name.lowercase()}")
                    ) {
                        Text(
                            text = m.shortLabel,
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = if (isSel) MaterialTheme.colorScheme.onTertiary else MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp)
                        )
                    }
                }
            }
        }
    }
}

private fun DrawScope.drawHumanAnatomyBase(
    p: (Float, Float) -> Offset,
    s: Float,
    fill: Color,
    outline: Color
) {
    // Head & neck
    drawCircle(fill, radius = 0.055f * s, center = p(0.50f, 0.13f))
    drawCircle(outline, radius = 0.055f * s, center = p(0.50f, 0.13f), style = Stroke(0.004f * s))
    drawLine(fill, p(0.50f, 0.17f), p(0.50f, 0.23f), strokeWidth = 0.045f * s, cap = StrokeCap.Round)

    // Torso
    val torso = Path().apply {
        moveTo(p(0.35f, 0.23f).x, p(0.35f, 0.23f).y)
        lineTo(p(0.65f, 0.23f).x, p(0.65f, 0.23f).y)
        lineTo(p(0.60f, 0.50f).x, p(0.60f, 0.50f).y)
        lineTo(p(0.40f, 0.50f).x, p(0.40f, 0.50f).y)
        close()
    }
    drawPath(torso, fill)
    drawPath(torso, outline, style = Stroke(0.004f * s))

    // Arms
    drawLine(fill, p(0.33f, 0.25f), p(0.24f, 0.42f), 0.052f * s, StrokeCap.Round)
    drawLine(fill, p(0.24f, 0.42f), p(0.20f, 0.56f), 0.040f * s, StrokeCap.Round)
    drawLine(fill, p(0.67f, 0.25f), p(0.76f, 0.42f), 0.052f * s, StrokeCap.Round)
    drawLine(fill, p(0.76f, 0.42f), p(0.80f, 0.56f), 0.040f * s, StrokeCap.Round)

    // Legs
    drawLine(fill, p(0.43f, 0.52f), p(0.41f, 0.72f), 0.072f * s, StrokeCap.Round)
    drawLine(fill, p(0.41f, 0.72f), p(0.40f, 0.90f), 0.050f * s, StrokeCap.Round)
    drawLine(fill, p(0.57f, 0.52f), p(0.59f, 0.72f), 0.072f * s, StrokeCap.Round)
    drawLine(fill, p(0.59f, 0.72f), p(0.60f, 0.90f), 0.050f * s, StrokeCap.Round)
}

private fun DrawScope.drawFrontMuscles(
    p: (Float, Float) -> Offset,
    s: Float,
    selected: MuscleGroup,
    active: Color,
    inactive: Color,
    accent: Color
) {
    fun zoneColor(m: MuscleGroup) = if (selected == m) active else inactive
    fun drawZoneGlow(center: Offset, radius: Float, m: MuscleGroup) {
        if (selected == m) {
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(active.copy(alpha = 0.65f), active.copy(alpha = 0f)),
                    center = center,
                    radius = radius * 1.9f
                ),
                radius = radius * 1.9f,
                center = center
            )
        }
    }

    // Chest (Pectorals)
    drawZoneGlow(p(0.50f, 0.30f), 0.09f * s, MuscleGroup.CHEST)
    drawRoundRect(
        color = zoneColor(MuscleGroup.CHEST),
        topLeft = p(0.39f, 0.25f),
        size = Size(0.10f * s, 0.085f * s),
        cornerRadius = CornerRadius(0.02f * s)
    )
    drawRoundRect(
        color = zoneColor(MuscleGroup.CHEST),
        topLeft = p(0.51f, 0.25f),
        size = Size(0.10f * s, 0.085f * s),
        cornerRadius = CornerRadius(0.02f * s)
    )

    // Shoulders (Deltoids)
    listOf(p(0.33f, 0.26f), p(0.67f, 0.26f)).forEach { pt ->
        drawZoneGlow(pt, 0.055f * s, MuscleGroup.SHOULDERS)
        drawCircle(zoneColor(MuscleGroup.SHOULDERS), radius = 0.042f * s, center = pt)
    }

    // Biceps
    listOf(p(0.28f, 0.36f), p(0.72f, 0.36f)).forEach { pt ->
        drawZoneGlow(pt, 0.05f * s, MuscleGroup.BICEPS)
        drawCircle(zoneColor(MuscleGroup.BICEPS), radius = 0.032f * s, center = pt)
    }

    // Core / Abs
    drawZoneGlow(p(0.50f, 0.43f), 0.08f * s, MuscleGroup.CORE)
    for (row in 0..2) {
        val y = 0.365f + row * 0.042f
        drawRoundRect(zoneColor(MuscleGroup.CORE), p(0.445f, y), Size(0.048f * s, 0.032f * s), CornerRadius(0.01f * s))
        drawRoundRect(zoneColor(MuscleGroup.CORE), p(0.507f, y), Size(0.048f * s, 0.032f * s), CornerRadius(0.01f * s))
    }

    // Quads (Legs)
    listOf(p(0.42f, 0.62f), p(0.58f, 0.62f)).forEach { pt ->
        drawZoneGlow(pt, 0.08f * s, MuscleGroup.LEGS)
        drawRoundRect(
            color = zoneColor(MuscleGroup.LEGS),
            topLeft = Offset(pt.x - 0.036f * s, pt.y - 0.075f * s),
            size = Size(0.072f * s, 0.14f * s),
            cornerRadius = CornerRadius(0.03f * s)
        )
    }
    if (selected == MuscleGroup.LEGS) {
        drawCircle(accent, radius = 0.01f * s, center = p(0.42f, 0.62f))
    }
}

private fun DrawScope.drawBackMuscles(
    p: (Float, Float) -> Offset,
    s: Float,
    selected: MuscleGroup,
    active: Color,
    inactive: Color,
    accent: Color
) {
    fun zoneColor(m: MuscleGroup) = if (selected == m) active else inactive
    fun drawZoneGlow(center: Offset, radius: Float, m: MuscleGroup) {
        if (selected == m) {
            drawCircle(
                brush = Brush.radialGradient(
                    listOf(active.copy(alpha = 0.65f), active.copy(alpha = 0f)),
                    center = center,
                    radius = radius * 1.9f
                ),
                radius = radius * 1.9f,
                center = center
            )
        }
    }

    // Back / Lats
    drawZoneGlow(p(0.50f, 0.34f), 0.10f * s, MuscleGroup.BACK)
    val lats = Path().apply {
        moveTo(p(0.38f, 0.25f).x, p(0.38f, 0.25f).y)
        lineTo(p(0.62f, 0.25f).x, p(0.62f, 0.25f).y)
        lineTo(p(0.57f, 0.44f).x, p(0.57f, 0.44f).y)
        lineTo(p(0.43f, 0.44f).x, p(0.43f, 0.44f).y)
        close()
    }
    drawPath(lats, zoneColor(MuscleGroup.BACK))

    // Rear Shoulders
    listOf(p(0.33f, 0.26f), p(0.67f, 0.26f)).forEach { pt ->
        drawZoneGlow(pt, 0.055f * s, MuscleGroup.SHOULDERS)
        drawCircle(zoneColor(MuscleGroup.SHOULDERS), radius = 0.042f * s, center = pt)
    }

    // Triceps
    listOf(p(0.28f, 0.36f), p(0.72f, 0.36f)).forEach { pt ->
        drawZoneGlow(pt, 0.05f * s, MuscleGroup.TRICEPS)
        drawCircle(zoneColor(MuscleGroup.TRICEPS), radius = 0.032f * s, center = pt)
    }

    // Glutes
    drawZoneGlow(p(0.50f, 0.52f), 0.09f * s, MuscleGroup.GLUTES)
    drawCircle(zoneColor(MuscleGroup.GLUTES), radius = 0.052f * s, center = p(0.44f, 0.52f))
    drawCircle(zoneColor(MuscleGroup.GLUTES), radius = 0.052f * s, center = p(0.56f, 0.52f))

    // Hamstrings & Calves (Legs)
    listOf(p(0.41f, 0.67f), p(0.59f, 0.67f)).forEach { pt ->
        drawZoneGlow(pt, 0.08f * s, MuscleGroup.LEGS)
        drawRoundRect(
            color = zoneColor(MuscleGroup.LEGS),
            topLeft = Offset(pt.x - 0.034f * s, pt.y - 0.065f * s),
            size = Size(0.068f * s, 0.12f * s),
            cornerRadius = CornerRadius(0.03f * s)
        )
    }
    listOf(p(0.40f, 0.81f), p(0.60f, 0.81f)).forEach { pt ->
        drawCircle(zoneColor(MuscleGroup.LEGS), radius = 0.034f * s, center = pt)
    }
    if (selected == MuscleGroup.GLUTES) {
        drawCircle(accent, radius = 0.008f * s, center = p(0.50f, 0.52f))
    }
}
