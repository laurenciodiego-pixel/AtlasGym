package com.example.ui.animation

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.model.AnimationType
import kotlin.math.cos
import kotlin.math.sin

internal data class AnimationColors(
    val bodyFill: Color,
    val bodyOutline: Color,
    val jointCore: Color,
    val equipmentFrame: Color,
    val equipmentHighlight: Color,
    val musclePrimary: Color,
    val muscleSecondary: Color,
    val motionAccent: Color,
    val gridColor: Color
)

/**
 * Renders the articulated biomechanical figure, gym equipment,
 * dynamic muscle highlight, and motion vector for every [AnimationType].
 *
 * [progress] in 0f..1f represents 0 = starting/eccentric bottom, 1 = peak concentric contraction.
 * [isConcentric] indicates whether the current movement phase is driving toward contraction.
 */
internal fun KinematicScope.drawExerciseFrame(
    type: AnimationType,
    progress: Float,
    isConcentric: Boolean,
    showMuscleHighlight: Boolean,
    colors: AnimationColors
) {
    drawStudioGrid(colors.gridColor)

    when (type) {
        AnimationType.BENCH_PRESS_BARBELL -> drawBenchPress(progress, isConcentric, showMuscleHighlight, colors, incline = false)
        AnimationType.INCLINE_PRESS_DUMBBELL -> drawBenchPress(progress, isConcentric, showMuscleHighlight, colors, incline = true)
        AnimationType.CABLE_CHEST_FLY -> drawCableChestFly(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.CHEST_DIPS -> drawChestDips(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.PULL_UP -> drawPullUp(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.BARBELL_ROW -> drawBarbellRow(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.LAT_PULLDOWN -> drawLatPulldown(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.SEATED_CABLE_ROW -> drawSeatedCableRow(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.OVERHEAD_PRESS -> drawOverheadPress(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.LATERAL_RAISE -> drawLateralRaise(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.FACE_PULL -> drawFacePull(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.BARBELL_CURL -> drawCurl(progress, isConcentric, showMuscleHighlight, colors, isHammer = false)
        AnimationType.HAMMER_CURL -> drawCurl(progress, isConcentric, showMuscleHighlight, colors, isHammer = true)
        AnimationType.TRICEPS_PUSHDOWN -> drawTricepsPushdown(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.SKULL_CRUSHER -> drawSkullCrusher(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.BARBELL_SQUAT -> drawBarbellSquat(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.LEG_PRESS -> drawLegPress(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.ROMANIAN_DEADLIFT -> drawRomanianDeadlift(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.HIP_THRUST -> drawHipThrust(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.CALF_RAISE -> drawCalfRaise(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.CABLE_CRUNCH -> drawCableCrunch(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.HANGING_LEG_RAISE -> drawHangingLegRaise(progress, isConcentric, showMuscleHighlight, colors)
        AnimationType.PLANK_HOLD -> drawPlankHold(progress, showMuscleHighlight, colors)
        AnimationType.AB_WHEEL_ROLLOUT -> drawAbWheelRollout(progress, isConcentric, showMuscleHighlight, colors)
    }
}

private fun KinematicScope.drawBenchPress(
    p: Float,
    isConcentric: Boolean,
    showMuscle: Boolean,
    c: AnimationColors,
    incline: Boolean
) {
    // Bench geometry
    val seatLeft = pt(0.22f, 0.68f)
    val seatRight = pt(0.58f, 0.68f)
    val backPivot = pt(0.45f, 0.68f)
    val backTop = if (incline) pt(0.24f, 0.50f) else pt(0.20f, 0.68f)

    // Bench legs
    drawScope.drawLine(c.equipmentFrame, pt(0.28f, 0.68f), pt(0.28f, 0.86f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.55f, 0.68f), pt(0.55f, 0.86f), dp(0.018f), StrokeCap.Round)
    // Bench pad
    drawScope.drawLine(c.equipmentHighlight, backTop, backPivot, dp(0.032f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentHighlight, backPivot, seatRight, dp(0.032f), StrokeCap.Round)

    // Athlete body
    val hip = if (incline) pt(0.47f, 0.63f) else pt(0.46f, 0.63f)
    val shoulder = if (incline) pt(0.31f, 0.50f) else pt(0.27f, 0.63f)
    val head = if (incline) pt(0.24f, 0.43f) else pt(0.18f, 0.61f)
    val knee = pt(0.66f, 0.65f)
    val ankle = pt(0.68f, 0.85f)

    val handStart = if (incline) pt(0.36f, 0.42f) else pt(0.32f, 0.54f)
    val handEnd = if (incline) pt(0.34f, 0.24f) else pt(0.30f, 0.34f)
    val hand = lerpOffset(handStart, handEnd, p)

    val elbowStart = if (incline) pt(0.39f, 0.56f) else pt(0.33f, 0.69f)
    val elbowEnd = if (incline) pt(0.33f, 0.37f) else pt(0.29f, 0.48f)
    val elbow = lerpOffset(elbowStart, elbowEnd, p)

    // Legs & torso
    drawTaperedLimb(hip, knee, dp(0.032f), dp(0.022f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, ankle, dp(0.021f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.038f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.040f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        val chestCenter = lerpOffset(shoulder, hip, 0.28f)
        drawMuscleGlow(chestCenter, dp(0.095f), c.musclePrimary, 0.45f + 0.55f * p)
    }

    // Arm
    drawTaperedLimb(
        shoulder, elbow, dp(0.024f), dp(0.019f),
        c.bodyFill, c.bodyOutline,
        c.muscleSecondary, if (showMuscle) 0.4f + 0.5f * p else 0f
    )
    drawTaperedLimb(elbow, hand, dp(0.018f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawJointNode(shoulder, dp(0.015f), c.motionAccent, c.jointCore)
    drawJointNode(elbow, dp(0.013f), c.motionAccent, c.jointCore)

    // Equipment in hand
    if (incline) {
        drawDumbbell(hand, angleDegrees = 0f, c.equipmentHighlight, c.equipmentFrame, c.motionAccent)
    } else {
        // Rack upright behind
        drawScope.drawLine(c.equipmentFrame.copy(alpha = 0.45f), pt(0.23f, 0.26f), pt(0.23f, 0.86f), dp(0.014f), StrokeCap.Round)
        drawBarbellEndView(hand, c.equipmentFrame, c.motionAccent)
    }

    // Motion guide arrow
    val arrowStart = if (isConcentric) handStart else handEnd
    val arrowEnd = if (isConcentric) handEnd else handStart
    drawMotionArrow(
        Offset(arrowStart.x + dp(0.11f), arrowStart.y),
        Offset(arrowEnd.x + dp(0.11f), arrowEnd.y),
        c.motionAccent
    )
}

private fun KinematicScope.drawCableChestFly(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Dual pulley towers (front view)
    drawScope.drawLine(c.equipmentFrame, pt(0.14f, 0.14f), pt(0.14f, 0.86f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.86f, 0.14f), pt(0.86f, 0.86f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.14f, 0.14f), pt(0.86f, 0.14f), dp(0.016f), StrokeCap.Round)

    val pulleyL = pt(0.14f, 0.22f)
    val pulleyR = pt(0.86f, 0.22f)
    drawJointNode(pulleyL, dp(0.016f), c.equipmentHighlight, c.equipmentFrame)
    drawJointNode(pulleyR, dp(0.016f), c.equipmentHighlight, c.equipmentFrame)

    val head = pt(0.50f, 0.24f)
    val shoulderL = pt(0.41f, 0.34f)
    val shoulderR = pt(0.59f, 0.34f)
    val hipL = pt(0.44f, 0.56f)
    val hipR = pt(0.56f, 0.56f)

    // Legs
    drawTaperedLimb(hipL, pt(0.42f, 0.72f), dp(0.028f), dp(0.021f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(pt(0.42f, 0.72f), pt(0.41f, 0.85f), dp(0.020f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hipR, pt(0.58f, 0.72f), dp(0.028f), dp(0.021f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(pt(0.58f, 0.72f), pt(0.59f, 0.85f), dp(0.020f), dp(0.014f), c.bodyFill, c.bodyOutline)

    // Torso trapezoid
    val torsoPath = Path().apply {
        moveTo(shoulderL.x, shoulderL.y)
        lineTo(shoulderR.x, shoulderR.y)
        lineTo(hipR.x, hipR.y)
        lineTo(hipL.x, hipL.y)
        close()
    }
    drawScope.drawPath(torsoPath, c.bodyFill)
    drawAthleticHead(head, dp(0.042f), c.bodyFill, c.motionAccent)

    if (showMuscle) {
        drawMuscleGlow(pt(0.45f, 0.39f), dp(0.065f), c.musclePrimary, 0.35f + 0.65f * p)
        drawMuscleGlow(pt(0.55f, 0.39f), dp(0.065f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    val elbowL = lerpOffset(pt(0.28f, 0.35f), pt(0.43f, 0.45f), p)
    val elbowR = lerpOffset(pt(0.72f, 0.35f), pt(0.57f, 0.45f), p)
    val handL = lerpOffset(pt(0.20f, 0.30f), pt(0.48f, 0.49f), p)
    val handR = lerpOffset(pt(0.80f, 0.30f), pt(0.52f, 0.49f), p)

    // Cables
    drawScope.drawLine(c.motionAccent.copy(alpha = 0.7f), pulleyL, handL, dp(0.005f))
    drawScope.drawLine(c.motionAccent.copy(alpha = 0.7f), pulleyR, handR, dp(0.005f))

    // Arms
    drawTaperedLimb(shoulderL, elbowL, dp(0.022f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowL, handL, dp(0.017f), dp(0.013f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(shoulderR, elbowR, dp(0.022f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowR, handR, dp(0.017f), dp(0.013f), c.bodyFill, c.bodyOutline)

    drawJointNode(handL, dp(0.015f), c.motionAccent, c.equipmentHighlight)
    drawJointNode(handR, dp(0.015f), c.motionAccent, c.equipmentHighlight)

    if (isConcentric) {
        drawMotionArrow(pt(0.25f, 0.44f), pt(0.43f, 0.52f), c.motionAccent)
    } else {
        drawMotionArrow(pt(0.43f, 0.52f), pt(0.25f, 0.44f), c.motionAccent)
    }
}

private fun KinematicScope.drawChestDips(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Dip station bars (side view)
    drawScope.drawLine(c.equipmentFrame, pt(0.40f, 0.48f), pt(0.40f, 0.86f), dp(0.02f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentHighlight, pt(0.32f, 0.48f), pt(0.60f, 0.48f), dp(0.022f), StrokeCap.Round)

    val dy = lerpOffset(pt(0f, 0.14f), pt(0f, 0f), p).y
    val hand = pt(0.46f, 0.48f)
    val shoulder = Offset(pt(0.51f, 0.25f).x, pt(0.25f, 0.25f).y + dy)
    val elbow = Offset(pt(0.42f, 0.36f).x, pt(0.36f, 0.36f).y + dy * 0.45f)
    val hip = Offset(pt(0.43f, 0.49f).x, pt(0.49f, 0.49f).y + dy)
    val knee = Offset(pt(0.46f, 0.65f).x, pt(0.65f, 0.65f).y + dy)
    val ankle = Offset(pt(0.38f, 0.72f).x, pt(0.72f, 0.72f).y + dy)
    val head = Offset(shoulder.x + dp(0.04f), shoulder.y - dp(0.07f))

    drawTaperedLimb(hip, knee, dp(0.030f), dp(0.021f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, ankle, dp(0.020f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.038f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(shoulder, hip, 0.3f), dp(0.085f), c.musclePrimary, 0.4f + 0.6f * p)
    }

    drawTaperedLimb(
        shoulder, elbow, dp(0.023f), dp(0.019f),
        c.bodyFill, c.bodyOutline,
        c.muscleSecondary, if (showMuscle) 0.4f + 0.5f * p else 0f
    )
    drawTaperedLimb(elbow, hand, dp(0.018f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawJointNode(hand, dp(0.016f), c.motionAccent, c.jointCore)

    drawMotionArrow(
        pt(0.66f, if (isConcentric) 0.44f else 0.24f),
        pt(0.66f, if (isConcentric) 0.24f else 0.44f),
        c.motionAccent
    )
}

private fun KinematicScope.drawPullUp(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Pull-up rig
    drawScope.drawLine(c.equipmentFrame, pt(0.22f, 0.14f), pt(0.22f, 0.86f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.78f, 0.14f), pt(0.78f, 0.86f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentHighlight, pt(0.20f, 0.14f), pt(0.80f, 0.14f), dp(0.020f), StrokeCap.Round)

    val handL = pt(0.33f, 0.14f)
    val handR = pt(0.67f, 0.14f)
    val lift = -0.17f * p

    val head = pt(0.50f, 0.35f + lift)
    val shoulderL = pt(0.41f, 0.44f + lift)
    val shoulderR = pt(0.59f, 0.44f + lift)
    val hipL = pt(0.45f, 0.64f + lift)
    val hipR = pt(0.55f, 0.64f + lift)
    val elbowL = lerpOffset(pt(0.36f, 0.29f), pt(0.31f, 0.38f), p)
    val elbowR = lerpOffset(pt(0.64f, 0.29f), pt(0.69f, 0.38f), p)

    // Arms
    drawTaperedLimb(handL, elbowL, dp(0.014f), dp(0.019f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowL, shoulderL, dp(0.020f), dp(0.023f), c.bodyFill, c.bodyOutline, c.muscleSecondary, if (showMuscle) 0.3f + 0.6f * p else 0f)
    drawTaperedLimb(handR, elbowR, dp(0.014f), dp(0.019f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowR, shoulderR, dp(0.020f), dp(0.023f), c.bodyFill, c.bodyOutline, c.muscleSecondary, if (showMuscle) 0.3f + 0.6f * p else 0f)

    // Legs
    drawTaperedLimb(hipL, pt(0.45f, 0.80f + lift), dp(0.027f), dp(0.019f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hipR, pt(0.55f, 0.80f + lift), dp(0.027f), dp(0.019f), c.bodyFill, c.bodyOutline)

    // Torso (V-taper)
    val torso = Path().apply {
        moveTo(shoulderL.x, shoulderL.y)
        lineTo(shoulderR.x, shoulderR.y)
        lineTo(hipR.x, hipR.y)
        lineTo(hipL.x, hipL.y)
        close()
    }
    drawScope.drawPath(torso, c.bodyFill)
    drawAthleticHead(head, dp(0.040f), c.bodyFill, c.motionAccent)

    if (showMuscle) {
        drawMuscleGlow(pt(0.41f, 0.49f + lift), dp(0.075f), c.musclePrimary, 0.35f + 0.65f * p)
        drawMuscleGlow(pt(0.59f, 0.49f + lift), dp(0.075f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawMotionArrow(
        pt(0.84f, if (isConcentric) 0.56f else 0.36f),
        pt(0.84f, if (isConcentric) 0.36f else 0.56f),
        c.motionAccent
    )
}

private fun KinematicScope.drawBarbellRow(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    val ankle = pt(0.36f, 0.85f)
    val knee = pt(0.41f, 0.67f)
    val hip = pt(0.33f, 0.49f)
    val shoulder = pt(0.55f, 0.39f)
    val head = pt(0.64f, 0.35f)

    val hand = lerpOffset(pt(0.55f, 0.65f), pt(0.49f, 0.47f), p)
    val elbow = lerpOffset(pt(0.55f, 0.52f), pt(0.44f, 0.35f), p)

    drawTaperedLimb(hip, knee, dp(0.033f), dp(0.023f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, ankle, dp(0.022f), dp(0.015f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.036f), dp(0.038f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(shoulder, hip, 0.38f), dp(0.095f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawTaperedLimb(shoulder, elbow, dp(0.024f), dp(0.019f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbow, hand, dp(0.018f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawBarbellEndView(hand, c.equipmentFrame, c.motionAccent)

    drawMotionArrow(
        Offset(hand.x + dp(0.11f), if (isConcentric) 0.65f * scale + originY else 0.47f * scale + originY),
        Offset(hand.x + dp(0.11f), if (isConcentric) 0.47f * scale + originY else 0.65f * scale + originY),
        c.motionAccent
    )
}

private fun KinematicScope.drawLatPulldown(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Machine tower + seat
    drawScope.drawLine(c.equipmentFrame, pt(0.50f, 0.12f), pt(0.50f, 0.22f), dp(0.018f))
    drawScope.drawLine(c.equipmentHighlight, pt(0.36f, 0.68f), pt(0.64f, 0.68f), dp(0.025f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.50f, 0.68f), pt(0.50f, 0.86f), dp(0.020f))

    val head = pt(0.50f, 0.39f)
    val shoulderL = pt(0.41f, 0.47f)
    val shoulderR = pt(0.59f, 0.47f)
    val hipL = pt(0.45f, 0.66f)
    val hipR = pt(0.55f, 0.66f)

    // Cable & Lat bar
    val barY = 0.22f + 0.20f * p
    val handL = pt(0.27f, barY)
    val handR = pt(0.73f, barY)
    drawScope.drawLine(c.motionAccent.copy(alpha = 0.7f), pt(0.50f, 0.12f), pt(0.50f, barY), dp(0.005f))
    drawScope.drawLine(c.equipmentHighlight, handL, handR, dp(0.012f), StrokeCap.Round)

    val elbowL = lerpOffset(pt(0.32f, 0.35f), pt(0.32f, 0.51f), p)
    val elbowR = lerpOffset(pt(0.68f, 0.35f), pt(0.68f, 0.51f), p)

    val torso = Path().apply {
        moveTo(shoulderL.x, shoulderL.y)
        lineTo(shoulderR.x, shoulderR.y)
        lineTo(hipR.x, hipR.y)
        lineTo(hipL.x, hipL.y)
        close()
    }
    drawScope.drawPath(torso, c.bodyFill)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent)

    if (showMuscle) {
        drawMuscleGlow(pt(0.41f, 0.53f), dp(0.075f), c.musclePrimary, 0.35f + 0.65f * p)
        drawMuscleGlow(pt(0.59f, 0.53f), dp(0.075f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawTaperedLimb(shoulderL, elbowL, dp(0.022f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowL, handL, dp(0.017f), dp(0.013f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(shoulderR, elbowR, dp(0.022f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowR, handR, dp(0.017f), dp(0.013f), c.bodyFill, c.bodyOutline)

    drawMotionArrow(
        pt(0.84f, if (isConcentric) 0.22f else 0.42f),
        pt(0.84f, if (isConcentric) 0.42f else 0.22f),
        c.motionAccent
    )
}

private fun KinematicScope.drawSeatedCableRow(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Bench & pulley
    drawScope.drawLine(c.equipmentFrame, pt(0.84f, 0.25f), pt(0.84f, 0.86f), dp(0.022f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentHighlight, pt(0.22f, 0.67f), pt(0.56f, 0.67f), dp(0.028f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.70f, 0.64f), pt(0.76f, 0.78f), dp(0.018f), StrokeCap.Round)

    val hip = pt(0.35f, 0.62f)
    val knee = pt(0.54f, 0.64f)
    val foot = pt(0.72f, 0.70f)
    val shoulder = lerpOffset(pt(0.41f, 0.38f), pt(0.34f, 0.36f), p)
    val head = Offset(shoulder.x + dp(0.01f), shoulder.y - dp(0.075f))

    val hand = lerpOffset(pt(0.64f, 0.50f), pt(0.42f, 0.52f), p)
    val elbow = lerpOffset(pt(0.53f, 0.45f), pt(0.25f, 0.47f), p)

    // Cable
    drawScope.drawLine(c.motionAccent.copy(alpha = 0.75f), pt(0.84f, 0.52f), hand, dp(0.006f))

    drawTaperedLimb(hip, knee, dp(0.032f), dp(0.022f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, foot, dp(0.021f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.037f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(shoulder, hip, 0.42f), dp(0.09f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawTaperedLimb(shoulder, elbow, dp(0.023f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbow, hand, dp(0.018f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawJointNode(hand, dp(0.016f), c.motionAccent, c.equipmentHighlight)

    drawMotionArrow(
        pt(if (isConcentric) 0.64f else 0.42f, 0.30f),
        pt(if (isConcentric) 0.42f else 0.64f, 0.30f),
        c.motionAccent
    )
}

private fun KinematicScope.drawOverheadPress(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    val head = pt(0.50f, 0.28f)
    val shoulderL = pt(0.41f, 0.38f)
    val shoulderR = pt(0.59f, 0.38f)
    val hipL = pt(0.44f, 0.59f)
    val hipR = pt(0.56f, 0.59f)

    // Legs
    drawTaperedLimb(hipL, pt(0.43f, 0.85f), dp(0.028f), dp(0.017f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hipR, pt(0.57f, 0.85f), dp(0.028f), dp(0.017f), c.bodyFill, c.bodyOutline)

    val torso = Path().apply {
        moveTo(shoulderL.x, shoulderL.y)
        lineTo(shoulderR.x, shoulderR.y)
        lineTo(hipR.x, hipR.y)
        lineTo(hipL.x, hipL.y)
        close()
    }
    drawScope.drawPath(torso, c.bodyFill)
    drawAthleticHead(head, dp(0.039f), c.bodyFill, c.motionAccent)

    val handY = 0.36f - 0.21f * p
    val handL = pt(0.36f, handY)
    val handR = pt(0.64f, handY)
    val elbowL = lerpOffset(pt(0.35f, 0.47f), pt(0.38f, 0.27f), p)
    val elbowR = lerpOffset(pt(0.65f, 0.47f), pt(0.62f, 0.27f), p)

    if (showMuscle) {
        drawMuscleGlow(shoulderL, dp(0.065f), c.musclePrimary, 0.4f + 0.6f * p)
        drawMuscleGlow(shoulderR, dp(0.065f), c.musclePrimary, 0.4f + 0.6f * p)
    }

    drawTaperedLimb(shoulderL, elbowL, dp(0.023f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowL, handL, dp(0.017f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(shoulderR, elbowR, dp(0.023f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowR, handR, dp(0.017f), dp(0.014f), c.bodyFill, c.bodyOutline)

    drawBarbell(pt(0.22f, handY), pt(0.78f, handY), c.equipmentHighlight, c.equipmentFrame, c.motionAccent, dp(0.036f))

    drawMotionArrow(
        pt(0.86f, if (isConcentric) 0.36f else 0.15f),
        pt(0.86f, if (isConcentric) 0.15f else 0.36f),
        c.motionAccent
    )
}

private fun KinematicScope.drawLateralRaise(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    val head = pt(0.50f, 0.25f)
    val shoulderL = pt(0.41f, 0.35f)
    val shoulderR = pt(0.59f, 0.35f)
    val hipL = pt(0.44f, 0.57f)
    val hipR = pt(0.56f, 0.57f)

    drawTaperedLimb(hipL, pt(0.43f, 0.85f), dp(0.028f), dp(0.017f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hipR, pt(0.57f, 0.85f), dp(0.028f), dp(0.017f), c.bodyFill, c.bodyOutline)

    val torso = Path().apply {
        moveTo(shoulderL.x, shoulderL.y)
        lineTo(shoulderR.x, shoulderR.y)
        lineTo(hipR.x, hipR.y)
        lineTo(hipL.x, hipL.y)
        close()
    }
    drawScope.drawPath(torso, c.bodyFill)
    drawAthleticHead(head, dp(0.040f), c.bodyFill, c.motionAccent)

    if (showMuscle) {
        drawMuscleGlow(shoulderL, dp(0.068f), c.musclePrimary, 0.3f + 0.7f * p)
        drawMuscleGlow(shoulderR, dp(0.068f), c.musclePrimary, 0.3f + 0.7f * p)
    }

    val angle = p * 1.48f // 0 to ~85 deg
    val upperLen = 0.12f
    val lowerLen = 0.11f
    val elbowL = pt(0.41f - sin(angle) * upperLen, 0.35f + cos(angle) * upperLen)
    val elbowR = pt(0.59f + sin(angle) * upperLen, 0.35f + cos(angle) * upperLen)
    val handL = pt(elbowL.x / scale - originX / scale - sin(angle + 0.15f) * lowerLen, elbowL.y / scale - originY / scale + cos(angle + 0.15f) * lowerLen)
    val handR = pt(elbowR.x / scale - originX / scale + sin(angle + 0.15f) * lowerLen, elbowR.y / scale - originY / scale + cos(angle + 0.15f) * lowerLen)

    drawTaperedLimb(shoulderL, elbowL, dp(0.021f), dp(0.017f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowL, handL, dp(0.016f), dp(0.013f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(shoulderR, elbowR, dp(0.021f), dp(0.017f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbowR, handR, dp(0.016f), dp(0.013f), c.bodyFill, c.bodyOutline)

    drawDumbbell(handL, angle * 50f, c.equipmentHighlight, c.equipmentFrame, c.motionAccent)
    drawDumbbell(handR, -angle * 50f, c.equipmentHighlight, c.equipmentFrame, c.motionAccent)

    drawMotionArrow(
        pt(0.18f, if (isConcentric) 0.56f else 0.36f),
        pt(0.18f, if (isConcentric) 0.36f else 0.56f),
        c.motionAccent
    )
}

private fun KinematicScope.drawFacePull(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    drawScope.drawLine(c.equipmentFrame, pt(0.84f, 0.16f), pt(0.84f, 0.86f), dp(0.022f), StrokeCap.Round)
    val pulley = pt(0.84f, 0.31f)
    drawJointNode(pulley, dp(0.016f), c.equipmentHighlight, c.equipmentFrame)

    val hip = pt(0.34f, 0.55f)
    val shoulder = pt(0.36f, 0.34f)
    val head = pt(0.38f, 0.25f)

    drawTaperedLimb(hip, pt(0.28f, 0.85f), dp(0.029f), dp(0.017f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, pt(0.45f, 0.85f), dp(0.029f), dp(0.017f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.036f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    val hand = lerpOffset(pt(0.64f, 0.32f), pt(0.40f, 0.25f), p)
    val elbow = lerpOffset(pt(0.50f, 0.33f), pt(0.29f, 0.30f), p)

    drawScope.drawLine(c.motionAccent.copy(alpha = 0.75f), pulley, hand, dp(0.006f))

    if (showMuscle) {
        drawMuscleGlow(shoulder, dp(0.075f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawTaperedLimb(shoulder, elbow, dp(0.022f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbow, hand, dp(0.017f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawJointNode(hand, dp(0.015f), c.motionAccent, c.equipmentHighlight)

    drawMotionArrow(
        pt(if (isConcentric) 0.64f else 0.44f, 0.20f),
        pt(if (isConcentric) 0.44f else 0.64f, 0.20f),
        c.motionAccent
    )
}

private fun KinematicScope.drawCurl(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors, isHammer: Boolean) {
    val ankle = pt(0.46f, 0.85f)
    val knee = pt(0.46f, 0.68f)
    val hip = pt(0.46f, 0.51f)
    val shoulder = pt(0.46f, 0.31f)
    val head = pt(0.48f, 0.22f)
    val elbow = pt(0.46f, 0.45f)

    val angle = p * 2.2f // 0 to ~126 deg flex
    val foreLen = 0.14f
    val hand = pt(0.46f + sin(angle) * foreLen, 0.45f + cos(angle) * foreLen)

    drawTaperedLimb(hip, knee, dp(0.031f), dp(0.022f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, ankle, dp(0.021f), dp(0.015f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.036f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    drawTaperedLimb(
        shoulder, elbow, dp(0.024f), dp(0.020f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.35f + 0.65f * p else 0f
    )
    if (showMuscle) {
        drawMuscleGlow(lerpOffset(shoulder, elbow, 0.5f), dp(0.068f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawTaperedLimb(elbow, hand, dp(0.019f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawJointNode(elbow, dp(0.013f), c.motionAccent, c.jointCore)

    if (isHammer) {
        drawDumbbell(hand, angleDegrees = -angle * 45f, c.equipmentHighlight, c.equipmentFrame, c.motionAccent)
    } else {
        drawBarbellEndView(hand, c.equipmentFrame, c.motionAccent, radius = dp(0.042f))
    }

    drawMotionArrow(
        pt(0.68f, if (isConcentric) 0.55f else 0.33f),
        pt(0.68f, if (isConcentric) 0.33f else 0.55f),
        c.motionAccent
    )
}

private fun KinematicScope.drawTricepsPushdown(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    drawScope.drawLine(c.equipmentFrame, pt(0.76f, 0.14f), pt(0.76f, 0.86f), dp(0.022f), StrokeCap.Round)
    val pulley = pt(0.76f, 0.18f)

    val hip = pt(0.40f, 0.53f)
    val shoulder = pt(0.43f, 0.33f)
    val head = pt(0.45f, 0.24f)
    val elbow = pt(0.47f, 0.45f)

    val hand = lerpOffset(pt(0.56f, 0.36f), pt(0.51f, 0.60f), p)

    drawScope.drawLine(c.motionAccent.copy(alpha = 0.75f), pulley, hand, dp(0.006f))

    drawTaperedLimb(hip, pt(0.39f, 0.85f), dp(0.030f), dp(0.017f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.036f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    drawTaperedLimb(
        shoulder, elbow, dp(0.024f), dp(0.019f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.35f + 0.65f * p else 0f
    )
    if (showMuscle) {
        drawMuscleGlow(Offset(shoulder.x - dp(0.01f), (shoulder.y + elbow.y) / 2f), dp(0.068f), c.musclePrimary, 0.35f + 0.65f * p)
    }
    drawTaperedLimb(elbow, hand, dp(0.018f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawJointNode(hand, dp(0.015f), c.motionAccent, c.equipmentHighlight)

    drawMotionArrow(
        pt(0.65f, if (isConcentric) 0.38f else 0.58f),
        pt(0.65f, if (isConcentric) 0.58f else 0.38f),
        c.motionAccent
    )
}

private fun KinematicScope.drawSkullCrusher(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Flat bench
    drawScope.drawLine(c.equipmentFrame, pt(0.28f, 0.68f), pt(0.28f, 0.86f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.56f, 0.68f), pt(0.56f, 0.86f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentHighlight, pt(0.20f, 0.68f), pt(0.60f, 0.68f), dp(0.030f), StrokeCap.Round)

    val hip = pt(0.47f, 0.63f)
    val shoulder = pt(0.28f, 0.63f)
    val head = pt(0.19f, 0.61f)
    val knee = pt(0.67f, 0.65f)
    val ankle = pt(0.68f, 0.85f)

    val elbow = pt(0.27f, 0.48f)
    val hand = lerpOffset(pt(0.16f, 0.53f), pt(0.27f, 0.33f), p)

    drawTaperedLimb(hip, knee, dp(0.032f), dp(0.022f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, ankle, dp(0.021f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.037f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    drawTaperedLimb(
        shoulder, elbow, dp(0.023f), dp(0.019f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.35f + 0.65f * p else 0f
    )
    if (showMuscle) {
        drawMuscleGlow(lerpOffset(shoulder, elbow, 0.5f), dp(0.068f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawTaperedLimb(elbow, hand, dp(0.018f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawBarbellEndView(hand, c.equipmentFrame, c.motionAccent, radius = dp(0.038f))

    drawMotionArrow(
        pt(0.14f, if (isConcentric) 0.48f else 0.32f),
        pt(0.24f, if (isConcentric) 0.32f else 0.48f),
        c.motionAccent
    )
}

private fun KinematicScope.drawBarbellSquat(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // p = 0: bottom of squat; p = 1: standing lockout
    val ankle = pt(0.48f, 0.85f)
    val knee = lerpOffset(pt(0.61f, 0.69f), pt(0.50f, 0.67f), p)
    val hip = lerpOffset(pt(0.36f, 0.69f), pt(0.48f, 0.50f), p)
    val shoulder = lerpOffset(pt(0.50f, 0.49f), pt(0.49f, 0.29f), p)
    val head = Offset(shoulder.x + dp(0.025f), shoulder.y - dp(0.07f))
    val elbow = Offset(shoulder.x - dp(0.03f), shoulder.y + dp(0.09f))
    val hand = Offset(shoulder.x + dp(0.01f), shoulder.y - dp(0.01f))

    drawTaperedLimb(
        hip, knee, dp(0.038f), dp(0.025f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.4f + 0.6f * p else 0f
    )
    drawTaperedLimb(knee, ankle, dp(0.024f), dp(0.015f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.035f), dp(0.037f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.038f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(hip, knee, 0.55f), dp(0.088f), c.musclePrimary, 0.4f + 0.6f * p)
        drawMuscleGlow(hip, dp(0.075f), c.muscleSecondary, 0.4f + 0.5f * p)
    }

    drawTaperedLimb(shoulder, elbow, dp(0.020f), dp(0.016f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbow, hand, dp(0.015f), dp(0.012f), c.bodyFill, c.bodyOutline)
    drawBarbellEndView(hand, c.equipmentFrame, c.motionAccent, radius = dp(0.055f))

    drawMotionArrow(
        pt(0.76f, if (isConcentric) 0.52f else 0.30f),
        pt(0.76f, if (isConcentric) 0.30f else 0.52f),
        c.motionAccent
    )
}

private fun KinematicScope.drawLegPress(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Angled 45-deg machine frame
    drawScope.drawLine(c.equipmentFrame, pt(0.20f, 0.72f), pt(0.84f, 0.28f), dp(0.016f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentHighlight, pt(0.18f, 0.54f), pt(0.32f, 0.74f), dp(0.028f), StrokeCap.Round)

    val hip = pt(0.34f, 0.71f)
    val shoulder = pt(0.22f, 0.58f)
    val head = pt(0.17f, 0.51f)

    // Sled position moves along 45 deg
    val foot = lerpOffset(pt(0.56f, 0.49f), pt(0.74f, 0.35f), p)
    val knee = lerpOffset(pt(0.40f, 0.48f), pt(0.54f, 0.54f), p)

    // Footplate sled
    drawScope.drawLine(
        c.equipmentHighlight,
        Offset(foot.x - dp(0.025f), foot.y - dp(0.06f)),
        Offset(foot.x + dp(0.035f), foot.y + dp(0.05f)),
        dp(0.024f),
        StrokeCap.Round
    )
    drawBarbellEndView(Offset(foot.x + dp(0.06f), foot.y - dp(0.04f)), c.equipmentFrame, c.motionAccent, dp(0.042f))

    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.036f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.036f), c.bodyFill, c.motionAccent, facingRight = true)

    drawTaperedLimb(
        hip, knee, dp(0.038f), dp(0.025f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.4f + 0.6f * p else 0f
    )
    drawTaperedLimb(knee, foot, dp(0.024f), dp(0.016f), c.bodyFill, c.bodyOutline)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(hip, knee, 0.5f), dp(0.088f), c.musclePrimary, 0.4f + 0.6f * p)
    }

    drawMotionArrow(
        pt(if (isConcentric) 0.58f else 0.72f, if (isConcentric) 0.36f else 0.24f),
        pt(if (isConcentric) 0.72f else 0.58f, if (isConcentric) 0.24f else 0.36f),
        c.motionAccent
    )
}

private fun KinematicScope.drawRomanianDeadlift(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // p = 0: hinged bottom; p = 1: standing lockout
    val ankle = pt(0.45f, 0.85f)
    val knee = lerpOffset(pt(0.45f, 0.68f), pt(0.46f, 0.67f), p)
    val hip = lerpOffset(pt(0.35f, 0.52f), pt(0.46f, 0.50f), p)
    val shoulder = lerpOffset(pt(0.58f, 0.48f), pt(0.47f, 0.29f), p)
    val head = lerpOffset(pt(0.66f, 0.47f), pt(0.48f, 0.21f), p)
    val hand = lerpOffset(pt(0.54f, 0.69f), pt(0.49f, 0.53f), p)

    drawTaperedLimb(
        hip, knee, dp(0.036f), dp(0.024f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.4f + 0.6f * p else 0f
    )
    drawTaperedLimb(knee, ankle, dp(0.022f), dp(0.015f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.035f), dp(0.037f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.037f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(Offset(lerpOffset(hip, knee, 0.45f).x - dp(0.015f), lerpOffset(hip, knee, 0.45f).y), dp(0.085f), c.musclePrimary, 0.4f + 0.6f * p)
        drawMuscleGlow(hip, dp(0.080f), c.muscleSecondary, 0.4f + 0.6f * p)
    }

    drawTaperedLimb(shoulder, hand, dp(0.021f), dp(0.014f), c.bodyFill, c.bodyOutline)
    drawBarbellEndView(hand, c.equipmentFrame, c.motionAccent, dp(0.050f))

    drawMotionArrow(
        pt(0.76f, if (isConcentric) 0.64f else 0.40f),
        pt(0.76f, if (isConcentric) 0.40f else 0.64f),
        c.motionAccent
    )
}

private fun KinematicScope.drawHipThrust(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Bench behind shoulders
    drawScope.drawRoundRect(
        color = c.equipmentHighlight,
        topLeft = pt(0.16f, 0.60f),
        size = Size(dp(0.18f), dp(0.26f)),
        cornerRadius = CornerRadius(dp(0.015f))
    )

    val shoulder = pt(0.32f, 0.60f)
    val head = pt(0.24f, 0.54f)
    val ankle = pt(0.72f, 0.85f)
    val knee = pt(0.68f, 0.63f)
    val hip = lerpOffset(pt(0.45f, 0.78f), pt(0.50f, 0.60f), p)

    drawTaperedLimb(shoulder, hip, dp(0.035f), dp(0.034f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, knee, dp(0.036f), dp(0.024f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, ankle, dp(0.022f), dp(0.015f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.036f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(hip, dp(0.095f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawBarbellEndView(Offset(hip.x + dp(0.01f), hip.y - dp(0.03f)), c.equipmentFrame, c.motionAccent, dp(0.050f))

    drawMotionArrow(
        pt(0.50f, if (isConcentric) 0.50f else 0.34f),
        pt(0.50f, if (isConcentric) 0.34f else 0.50f),
        c.motionAccent
    )
}

private fun KinematicScope.drawCalfRaise(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // Step block
    drawScope.drawRoundRect(
        color = c.equipmentHighlight,
        topLeft = pt(0.42f, 0.80f),
        size = Size(dp(0.14f), dp(0.06f)),
        cornerRadius = CornerRadius(dp(0.01f))
    )

    val lift = -0.07f * p
    val toe = pt(0.50f, 0.80f)
    val heel = pt(0.40f, 0.83f + lift)
    val ankle = lerpOffset(pt(0.44f, 0.80f), pt(0.47f, 0.74f), p)
    val knee = pt(0.47f, 0.61f + lift)
    val hip = pt(0.46f, 0.44f + lift)
    val shoulder = pt(0.47f, 0.25f + lift)
    val head = pt(0.48f, 0.17f + lift)

    drawScope.drawLine(c.bodyFill, heel, toe, dp(0.022f), StrokeCap.Round)
    drawTaperedLimb(
        knee, ankle, dp(0.024f), dp(0.015f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.4f + 0.6f * p else 0f
    )
    if (showMuscle) {
        drawMuscleGlow(lerpOffset(knee, ankle, 0.35f), dp(0.068f), c.musclePrimary, 0.4f + 0.6f * p)
    }

    drawTaperedLimb(hip, knee, dp(0.033f), dp(0.024f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(hip, shoulder, dp(0.034f), dp(0.036f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.037f), c.bodyFill, c.motionAccent, facingRight = true)

    drawMotionArrow(
        pt(0.68f, if (isConcentric) 0.68f else 0.52f),
        pt(0.68f, if (isConcentric) 0.52f else 0.68f),
        c.motionAccent
    )
}

private fun KinematicScope.drawCableCrunch(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    drawScope.drawLine(c.equipmentFrame, pt(0.76f, 0.14f), pt(0.76f, 0.86f), dp(0.022f), StrokeCap.Round)
    val pulley = pt(0.76f, 0.18f)

    // Kneeling legs fixed
    val foot = pt(0.28f, 0.84f)
    val knee = pt(0.44f, 0.84f)
    val hip = pt(0.39f, 0.64f)

    val shoulder = lerpOffset(pt(0.43f, 0.42f), pt(0.55f, 0.56f), p)
    val head = lerpOffset(pt(0.44f, 0.34f), pt(0.57f, 0.63f), p)
    val hand = lerpOffset(pt(0.52f, 0.36f), pt(0.58f, 0.60f), p)

    drawScope.drawLine(c.motionAccent.copy(alpha = 0.75f), pulley, hand, dp(0.006f))

    drawTaperedLimb(foot, knee, dp(0.017f), dp(0.024f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, hip, dp(0.025f), dp(0.033f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(
        hip, shoulder, dp(0.034f), dp(0.036f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.35f + 0.65f * p else 0f
    )
    if (showMuscle) {
        drawMuscleGlow(lerpOffset(hip, shoulder, 0.5f), dp(0.085f), c.musclePrimary, 0.35f + 0.65f * p)
    }
    drawAthleticHead(head, dp(0.037f), c.bodyFill, c.motionAccent, facingRight = true)
    drawTaperedLimb(shoulder, hand, dp(0.020f), dp(0.014f), c.bodyFill, c.bodyOutline)

    drawMotionArrow(
        pt(0.67f, if (isConcentric) 0.42f else 0.62f),
        pt(0.67f, if (isConcentric) 0.62f else 0.42f),
        c.motionAccent
    )
}

private fun KinematicScope.drawHangingLegRaise(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    drawScope.drawLine(c.equipmentFrame, pt(0.24f, 0.14f), pt(0.68f, 0.14f), dp(0.018f), StrokeCap.Round)
    drawScope.drawLine(c.equipmentFrame, pt(0.24f, 0.14f), pt(0.24f, 0.86f), dp(0.018f), StrokeCap.Round)

    val hand = pt(0.44f, 0.14f)
    val shoulder = pt(0.44f, 0.32f)
    val head = pt(0.46f, 0.25f)
    val hip = pt(0.43f, 0.51f)

    val knee = lerpOffset(pt(0.44f, 0.68f), pt(0.61f, 0.46f), p)
    val ankle = lerpOffset(pt(0.44f, 0.83f), pt(0.75f, 0.43f), p)

    drawTaperedLimb(hand, shoulder, dp(0.015f), dp(0.021f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(shoulder, hip, dp(0.036f), dp(0.033f), c.bodyFill, c.bodyOutline)
    drawAthleticHead(head, dp(0.036f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(shoulder, hip, 0.65f), dp(0.085f), c.musclePrimary, 0.35f + 0.65f * p)
    }

    drawTaperedLimb(hip, knee, dp(0.031f), dp(0.022f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, ankle, dp(0.021f), dp(0.014f), c.bodyFill, c.bodyOutline)

    drawMotionArrow(
        pt(0.72f, if (isConcentric) 0.72f else 0.52f),
        pt(0.78f, if (isConcentric) 0.52f else 0.72f),
        c.motionAccent
    )
}

private fun KinematicScope.drawPlankHold(p: Float, showMuscle: Boolean, c: AnimationColors) {
    // Isometric alignment + subtle core bracing pulse
    val pulse = 0.5f + 0.5f * sin(p * Math.PI.toFloat())
    val toe = pt(0.20f, 0.84f)
    val ankle = pt(0.22f, 0.81f)
    val knee = pt(0.36f, 0.75f)
    val hip = pt(0.50f, 0.67f)
    val shoulder = pt(0.69f, 0.63f)
    val elbow = pt(0.71f, 0.82f)
    val hand = pt(0.80f, 0.83f)
    val head = pt(0.78f, 0.58f)

    // Ideal alignment line
    drawScope.drawLine(
        color = c.motionAccent.copy(alpha = 0.35f),
        start = pt(0.18f, 0.74f),
        end = pt(0.78f, 0.56f),
        strokeWidth = dp(0.005f),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 8f), 0f)
    )

    drawTaperedLimb(toe, ankle, dp(0.014f), dp(0.015f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(ankle, knee, dp(0.016f), dp(0.023f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, hip, dp(0.024f), dp(0.033f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(
        hip, shoulder, dp(0.034f), dp(0.036f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.45f + 0.55f * pulse else 0f
    )
    drawAthleticHead(head, dp(0.037f), c.bodyFill, c.motionAccent, facingRight = true)

    drawTaperedLimb(shoulder, elbow, dp(0.022f), dp(0.018f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(elbow, hand, dp(0.017f), dp(0.014f), c.bodyFill, c.bodyOutline)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(hip, shoulder, 0.45f), dp(0.11f), c.musclePrimary, 0.5f + 0.5f * pulse)
    }
}

private fun KinematicScope.drawAbWheelRollout(p: Float, isConcentric: Boolean, showMuscle: Boolean, c: AnimationColors) {
    // p = 0: extended out; p = 1: rolled back in
    val foot = pt(0.18f, 0.84f)
    val knee = pt(0.32f, 0.84f)
    val hip = lerpOffset(pt(0.49f, 0.73f), pt(0.33f, 0.62f), p)
    val shoulder = lerpOffset(pt(0.68f, 0.67f), pt(0.45f, 0.46f), p)
    val head = Offset(shoulder.x + dp(0.06f), shoulder.y - dp(0.04f))
    val hand = lerpOffset(pt(0.79f, 0.80f), pt(0.48f, 0.80f), p)

    drawTaperedLimb(foot, knee, dp(0.016f), dp(0.023f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(knee, hip, dp(0.024f), dp(0.033f), c.bodyFill, c.bodyOutline)
    drawTaperedLimb(
        hip, shoulder, dp(0.033f), dp(0.036f),
        c.bodyFill, c.bodyOutline,
        c.musclePrimary, if (showMuscle) 0.45f + 0.55f * (1f - p * 0.4f) else 0f
    )
    drawAthleticHead(head, dp(0.036f), c.bodyFill, c.motionAccent, facingRight = true)

    if (showMuscle) {
        drawMuscleGlow(lerpOffset(hip, shoulder, 0.45f), dp(0.095f), c.musclePrimary, 0.55f + 0.45f * (1f - p * 0.5f))
    }

    drawTaperedLimb(shoulder, hand, dp(0.020f), dp(0.014f), c.bodyFill, c.bodyOutline)

    // Ab wheel
    drawScope.drawCircle(c.equipmentFrame, radius = dp(0.052f), center = hand)
    drawScope.drawCircle(c.motionAccent, radius = dp(0.052f), center = hand, style = Stroke(width = dp(0.007f)))
    drawJointNode(hand, dp(0.014f), c.equipmentHighlight, c.jointCore)

    drawMotionArrow(
        pt(if (isConcentric) 0.76f else 0.52f, 0.52f),
        pt(if (isConcentric) 0.52f else 0.76f, 0.52f),
        c.motionAccent
    )
}
