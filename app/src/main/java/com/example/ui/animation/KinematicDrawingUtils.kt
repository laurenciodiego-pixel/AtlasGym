package com.example.ui.animation

import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import kotlin.math.PI
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

internal data class KinematicScope(
    val drawScope: DrawScope,
    val originX: Float,
    val originY: Float,
    val scale: Float
) {
    fun pt(nx: Float, ny: Float): Offset = Offset(originX + nx * scale, originY + ny * scale)
    fun dp(v: Float): Float = v * scale
}

internal fun DrawScope.withKinematicSpace(block: KinematicScope.() -> Unit) {
    val s = minOf(size.width, size.height)
    val ox = (size.width - s) / 2f
    val oy = (size.height - s) / 2f
    KinematicScope(this, ox, oy, s).block()
}

internal fun KinematicScope.drawStudioGrid(gridColor: Color, floorY: Float = 0.86f) {
    val step = 0.1f
    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 8f), 0f)
    for (i in 1..9) {
        val pos = i * step
        drawScope.drawLine(
            color = gridColor.copy(alpha = 0.16f),
            start = pt(pos, 0.06f),
            end = pt(pos, floorY),
            strokeWidth = 1f,
            pathEffect = dash
        )
        if (pos < floorY) {
            drawScope.drawLine(
                color = gridColor.copy(alpha = 0.16f),
                start = pt(0.06f, pos),
                end = pt(0.94f, pos),
                strokeWidth = 1f,
                pathEffect = dash
            )
        }
    }
    // Ground floor line
    drawScope.drawLine(
        color = gridColor.copy(alpha = 0.6f),
        start = pt(0.05f, floorY),
        end = pt(0.95f, floorY),
        strokeWidth = dp(0.008f),
        cap = StrokeCap.Round
    )
}

internal fun KinematicScope.drawTaperedLimb(
    start: Offset,
    end: Offset,
    startRadius: Float,
    endRadius: Float,
    fillColor: Color,
    outlineColor: Color,
    highlightColor: Color? = null,
    highlightAlpha: Float = 0f
) {
    val dx = end.x - start.x
    val dy = end.y - start.y
    val len = hypot(dx, dy).coerceAtLeast(1f)
    val nx = -dy / len
    val ny = dx / len

    val p1 = Offset(start.x + nx * startRadius, start.y + ny * startRadius)
    val p2 = Offset(end.x + nx * endRadius, end.y + ny * endRadius)
    val p3 = Offset(end.x - nx * endRadius, end.y - ny * endRadius)
    val p4 = Offset(start.x - nx * startRadius, start.y - ny * startRadius)

    val path = Path().apply {
        moveTo(p1.x, p1.y)
        lineTo(p2.x, p2.y)
        lineTo(p3.x, p3.y)
        lineTo(p4.x, p4.y)
        close()
    }

    drawScope.drawPath(path, color = fillColor)
    drawScope.drawCircle(fillColor, radius = startRadius, center = start)
    drawScope.drawCircle(fillColor, radius = endRadius, center = end)

    if (highlightColor != null && highlightAlpha > 0.02f) {
        val mid = Offset((start.x + end.x) / 2f, (start.y + end.y) / 2f)
        drawScope.drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(
                    highlightColor.copy(alpha = 0.65f * highlightAlpha),
                    highlightColor.copy(alpha = 0f)
                ),
                center = mid,
                radius = maxOf(startRadius, endRadius) * 2.5f
            ),
            radius = maxOf(startRadius, endRadius) * 2.5f,
            center = mid
        )
        drawScope.drawPath(
            path,
            color = highlightColor.copy(alpha = 0.45f * highlightAlpha)
        )
    }

    drawScope.drawLine(
        color = outlineColor.copy(alpha = 0.55f),
        start = p1,
        end = p2,
        strokeWidth = dp(0.004f),
        cap = StrokeCap.Round
    )
    drawScope.drawLine(
        color = outlineColor.copy(alpha = 0.55f),
        start = p4,
        end = p3,
        strokeWidth = dp(0.004f),
        cap = StrokeCap.Round
    )
}

internal fun KinematicScope.drawJointNode(
    center: Offset,
    radius: Float,
    ringColor: Color,
    coreColor: Color
) {
    drawScope.drawCircle(
        color = coreColor,
        radius = radius,
        center = center
    )
    drawScope.drawCircle(
        color = ringColor,
        radius = radius * 0.55f,
        center = center
    )
}

internal fun KinematicScope.drawAthleticHead(
    center: Offset,
    radius: Float,
    bodyColor: Color,
    accentColor: Color,
    facingRight: Boolean = true
) {
    drawScope.drawCircle(
        color = bodyColor,
        radius = radius,
        center = center
    )
    drawScope.drawCircle(
        color = accentColor.copy(alpha = 0.6f),
        radius = radius,
        center = center,
        style = Stroke(width = dp(0.005f))
    )
    // Subtle visor/direction indicator
    val dir = if (facingRight) 1f else -1f
    drawScope.drawLine(
        color = accentColor.copy(alpha = 0.85f),
        start = Offset(center.x + dir * radius * 0.25f, center.y - radius * 0.1f),
        end = Offset(center.x + dir * radius * 0.82f, center.y - radius * 0.1f),
        strokeWidth = dp(0.006f),
        cap = StrokeCap.Round
    )
}

internal fun KinematicScope.drawMuscleGlow(
    center: Offset,
    radius: Float,
    color: Color,
    intensity: Float
) {
    val alpha = intensity.coerceIn(0.15f, 1f)
    drawScope.drawCircle(
        brush = Brush.radialGradient(
            colors = listOf(
                color.copy(alpha = 0.72f * alpha),
                color.copy(alpha = 0.28f * alpha),
                color.copy(alpha = 0f)
            ),
            center = center,
            radius = radius
        ),
        radius = radius,
        center = center
    )
}

internal fun KinematicScope.drawBarbell(
    leftEnd: Offset,
    rightEnd: Offset,
    barColor: Color,
    plateColor: Color,
    plateAccent: Color,
    plateRadius: Float = dp(0.042f)
) {
    drawScope.drawLine(
        color = barColor,
        start = leftEnd,
        end = rightEnd,
        strokeWidth = dp(0.012f),
        cap = StrokeCap.Round
    )
    val dx = rightEnd.x - leftEnd.x
    val dy = rightEnd.y - leftEnd.y
    val angle = (atan2(dy, dx) * 180f / PI).toFloat()

    listOf(leftEnd, rightEnd).forEach { end ->
        drawScope.rotate(degrees = angle, pivot = end) {
            drawRoundRect(
                color = plateColor,
                topLeft = Offset(end.x - dp(0.011f), end.y - plateRadius),
                size = Size(dp(0.022f), plateRadius * 2f),
                cornerRadius = CornerRadius(dp(0.005f), dp(0.005f))
            )
            drawRoundRect(
                color = plateAccent,
                topLeft = Offset(end.x - dp(0.011f), end.y - plateRadius),
                size = Size(dp(0.022f), plateRadius * 2f),
                cornerRadius = CornerRadius(dp(0.005f), dp(0.005f)),
                style = Stroke(width = dp(0.004f))
            )
        }
    }
}

internal fun KinematicScope.drawBarbellEndView(
    center: Offset,
    plateColor: Color,
    plateAccent: Color,
    radius: Float = dp(0.052f)
) {
    drawScope.drawCircle(
        color = plateColor,
        radius = radius,
        center = center
    )
    drawScope.drawCircle(
        color = plateAccent,
        radius = radius,
        center = center,
        style = Stroke(width = dp(0.006f))
    )
    drawScope.drawCircle(
        color = plateAccent,
        radius = radius * 0.24f,
        center = center
    )
}

internal fun KinematicScope.drawDumbbell(
    handCenter: Offset,
    angleDegrees: Float = 0f,
    barColor: Color,
    plateColor: Color,
    plateAccent: Color
) {
    val w = dp(0.055f)
    val pW = dp(0.014f)
    val pH = dp(0.036f)
    drawScope.rotate(degrees = angleDegrees, pivot = handCenter) {
        drawLine(
            color = barColor,
            start = Offset(handCenter.x - w / 2f, handCenter.y),
            end = Offset(handCenter.x + w / 2f, handCenter.y),
            strokeWidth = dp(0.009f),
            cap = StrokeCap.Round
        )
        listOf(-w / 2f, w / 2f).forEach { ox ->
            drawRoundRect(
                color = plateColor,
                topLeft = Offset(handCenter.x + ox - pW / 2f, handCenter.y - pH / 2f),
                size = Size(pW, pH),
                cornerRadius = CornerRadius(dp(0.004f))
            )
            drawRoundRect(
                color = plateAccent,
                topLeft = Offset(handCenter.x + ox - pW / 2f, handCenter.y - pH / 2f),
                size = Size(pW, pH),
                cornerRadius = CornerRadius(dp(0.004f)),
                style = Stroke(width = dp(0.003f))
            )
        }
    }
}

internal fun KinematicScope.drawMotionArrow(
    start: Offset,
    end: Offset,
    color: Color,
    alpha: Float = 0.85f
) {
    val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
    drawScope.drawLine(
        color = color.copy(alpha = alpha * 0.7f),
        start = start,
        end = end,
        strokeWidth = dp(0.005f),
        pathEffect = dash,
        cap = StrokeCap.Round
    )
    val angle = atan2(end.y - start.y, end.x - start.x)
    val headLen = dp(0.022f)
    val p1 = Offset(
        end.x - headLen * cos(angle - 0.5f),
        end.y - headLen * sin(angle - 0.5f)
    )
    val p2 = Offset(
        end.x - headLen * cos(angle + 0.5f),
        end.y - headLen * sin(angle + 0.5f)
    )
    val path = Path().apply {
        moveTo(p1.x, p1.y)
        lineTo(end.x, end.y)
        lineTo(p2.x, p2.y)
    }
    drawScope.drawPath(
        path = path,
        color = color.copy(alpha = alpha),
        style = Stroke(width = dp(0.006f), cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

internal fun lerpOffset(a: Offset, b: Offset, t: Float): Offset =
    Offset(a.x + (b.x - a.x) * t, a.y + (b.y - a.y) * t)
