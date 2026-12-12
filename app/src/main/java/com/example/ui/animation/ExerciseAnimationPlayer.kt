package com.example.ui.animation

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Pause
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.model.AnimationType
import com.example.ui.theme.JetBrainsMonoFontFamily
import kotlin.math.PI
import kotlin.math.cos

private fun smoothCycle(rawT: Float): Pair<Float, Boolean> {
    // rawT in [0, 1)
    return when {
        rawT < 0.40f -> {
            val u = rawT / 0.40f
            val eased = 0.5f - 0.5f * cos(u * PI).toFloat()
            eased to true
        }
        rawT < 0.52f -> 1f to true
        rawT < 0.92f -> {
            val u = (rawT - 0.52f) / 0.40f
            val eased = 0.5f + 0.5f * cos(u * PI).toFloat()
            eased to false
        }
        else -> 0f to false
    }
}

private fun phaseLabel(type: AnimationType, rawT: Float): String {
    if (type == AnimationType.PLANK_HOLD) return "ISOMÉTRICO • CORE ACTIVO"
    return when {
        rawT < 0.40f -> "CONCÉNTRICA • EMPUJE / TRACCIÓN"
        rawT < 0.52f -> "PAUSA • MÁXIMA CONTRACCIÓN"
        rawT < 0.92f -> "EXCÉNTRICA • DESCENSO CONTROLADO"
        else -> "INICIO • POSICIÓN NEUTRA"
    }
}

@Composable
fun ExerciseAnimationThumbnail(
    animationType: AnimationType,
    modifier: Modifier = Modifier
) {
    val transition = rememberInfiniteTransition(label = "thumb_${animationType.name}")
    val rawT by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2800, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "thumb_progress"
    )
    val (progress, isConcentric) = smoothCycle(rawT)

    val colors = AnimationColors(
        bodyFill = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.85f),
        bodyOutline = MaterialTheme.colorScheme.outline,
        jointCore = MaterialTheme.colorScheme.surface,
        equipmentFrame = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
        equipmentHighlight = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f),
        musclePrimary = MaterialTheme.colorScheme.tertiary,
        muscleSecondary = MaterialTheme.colorScheme.secondary,
        motionAccent = MaterialTheme.colorScheme.primary,
        gridColor = MaterialTheme.colorScheme.outline
    )

    Canvas(modifier = modifier) {
        withKinematicSpace {
            drawExerciseFrame(
                type = animationType,
                progress = progress,
                isConcentric = isConcentric,
                showMuscleHighlight = true,
                colors = colors
            )
        }
    }
}

@Composable
fun ExerciseAnimationPlayer(
    animationType: AnimationType,
    primaryMuscleLabel: String,
    secondaryMuscles: List<String>,
    modifier: Modifier = Modifier
) {
    var isPlaying by remember { mutableStateOf(true) }
    var speedMultiplier by remember { mutableFloatStateOf(1f) }
    var showMuscleHighlight by remember { mutableStateOf(true) }
    var rawTime by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(isPlaying, speedMultiplier) {
        if (!isPlaying) return@LaunchedEffect
        var lastNanos = 0L
        while (true) {
            withFrameNanos { frameNanos ->
                if (lastNanos != 0L) {
                    val deltaSec = (frameNanos - lastNanos) / 1_000_000_000f
                    val cycleDuration = 3.0f / speedMultiplier
                    rawTime = (rawTime + deltaSec / cycleDuration) % 1f
                }
                lastNanos = frameNanos
            }
        }
    }

    val (progress, isConcentric) = smoothCycle(rawTime)
    val currentPhase = phaseLabel(animationType, rawTime)

    val colors = AnimationColors(
        bodyFill = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.90f),
        bodyOutline = MaterialTheme.colorScheme.outline,
        jointCore = MaterialTheme.colorScheme.surface,
        equipmentFrame = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.55f),
        equipmentHighlight = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.90f),
        musclePrimary = MaterialTheme.colorScheme.tertiary,
        muscleSecondary = MaterialTheme.colorScheme.secondary,
        motionAccent = MaterialTheme.colorScheme.primary,
        gridColor = MaterialTheme.colorScheme.outline
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(
                Brush.verticalGradient(
                    listOf(
                        MaterialTheme.colorScheme.surfaceContainer,
                        MaterialTheme.colorScheme.surface
                    )
                )
            )
            .border(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f), RoundedCornerShape(24.dp))
            .padding(14.dp)
    ) {
        // Top HUD: Phase pill + Muscle toggle
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Surface(
                color = if (isConcentric) {
                    MaterialTheme.colorScheme.primaryContainer
                } else {
                    MaterialTheme.colorScheme.secondaryContainer
                },
                shape = RoundedCornerShape(50)
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(
                                if (isConcentric) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.secondary
                            )
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(
                        text = currentPhase,
                        style = MaterialTheme.typography.labelSmall,
                        color = if (isConcentric) {
                            MaterialTheme.colorScheme.onPrimaryContainer
                        } else {
                            MaterialTheme.colorScheme.onSecondaryContainer
                        }
                    )
                }
            }

            IconButton(
                onClick = { showMuscleHighlight = !showMuscleHighlight },
                modifier = Modifier.testTag("toggle_muscle_highlight"),
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = if (showMuscleHighlight) {
                        MaterialTheme.colorScheme.tertiaryContainer
                    } else {
                        MaterialTheme.colorScheme.surfaceContainerHigh
                    }
                )
            ) {
                Icon(
                    imageVector = if (showMuscleHighlight) Icons.Rounded.Visibility else Icons.Rounded.VisibilityOff,
                    contentDescription = "Resaltado muscular",
                    tint = if (showMuscleHighlight) MaterialTheme.colorScheme.tertiary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }

        // Main Animation Stage
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(260.dp)
                .padding(vertical = 8.dp)
                .clip(RoundedCornerShape(18.dp))
                .background(MaterialTheme.colorScheme.background.copy(alpha = 0.65f))
        ) {
            Canvas(modifier = Modifier.fillMaxSize()) {
                withKinematicSpace {
                    drawExerciseFrame(
                        type = animationType,
                        progress = progress,
                        isConcentric = isConcentric,
                        showMuscleHighlight = showMuscleHighlight,
                        colors = colors
                    )
                }
            }

            // Legend overlay bottom-left
            if (showMuscleHighlight) {
                Row(
                    modifier = Modifier
                        .align(Alignment.BottomStart)
                        .padding(10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    MuscleBadgeChip(color = MaterialTheme.colorScheme.tertiary, label = primaryMuscleLabel)
                    if (secondaryMuscles.isNotEmpty()) {
                        MuscleBadgeChip(color = MaterialTheme.colorScheme.secondary, label = secondaryMuscles.first())
                    }
                }
            }
        }

        // Scrubbing Slider
        Slider(
            value = rawTime,
            onValueChange = {
                isPlaying = false
                rawTime = it
            },
            valueRange = 0f..0.99f,
            modifier = Modifier
                .fillMaxWidth()
                .testTag("animation_scrubber"),
            colors = SliderDefaults.colors(
                thumbColor = MaterialTheme.colorScheme.primary,
                activeTrackColor = MaterialTheme.colorScheme.primary,
                inactiveTrackColor = MaterialTheme.colorScheme.surfaceContainerHigh
            )
        )

        // Controls Row: Play/Pause + Speed Pills
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                IconButton(
                    onClick = { isPlaying = !isPlaying },
                    modifier = Modifier
                        .size(48.dp)
                        .testTag("animation_play_pause"),
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary
                    )
                ) {
                    Icon(
                        imageVector = if (isPlaying) Icons.Rounded.Pause else Icons.Rounded.PlayArrow,
                        contentDescription = "Reproducir o pausar animación"
                    )
                }
                Column {
                    Text(
                        text = if (isPlaying) "Reproduciendo" else "En pausa",
                        style = MaterialTheme.typography.labelLarge
                    )
                    Text(
                        text = "Desliza la barra para revisar ángulos",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                listOf(0.5f to "0.5x", 1.0f to "1x", 1.5f to "1.5x").forEach { (spd, label) ->
                    val selected = speedMultiplier == spd
                    FilterChip(
                        selected = selected,
                        onClick = { speedMultiplier = spd },
                        label = {
                            Text(
                                text = label,
                                fontFamily = JetBrainsMonoFontFamily,
                                fontWeight = FontWeight.Bold
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                            selectedLabelColor = MaterialTheme.colorScheme.primary
                        ),
                        modifier = Modifier.testTag("speed_$label")
                    )
                }
            }
        }
    }
}

@Composable
private fun MuscleBadgeChip(color: Color, label: String) {
    Surface(
        color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
        shape = RoundedCornerShape(50),
        border = androidx.compose.foundation.BorderStroke(1.dp, color.copy(alpha = 0.5f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(color)
            )
            Spacer(Modifier.width(5.dp))
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurface
            )
        }
    }
}
