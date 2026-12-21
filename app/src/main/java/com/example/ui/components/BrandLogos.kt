package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.Download
import androidx.compose.material.icons.rounded.Image
import androidx.compose.material.icons.rounded.MusicNote
import androidx.compose.material.icons.rounded.SmartDisplay
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.FileCategoryId
import com.example.data.UnusedAppItem
import com.example.ui.theme.CategoryPalette

@Composable
fun GoogleDriveLogo(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Google Drive" },
    ) {
        val w = this.size.width
        val h = this.size.height

        // Left green bar
        val leftGreen = Path().apply {
            moveTo(w * 0.36f, h * 0.14f)
            lineTo(w * 0.50f, h * 0.38f)
            lineTo(w * 0.20f, h * 0.86f)
            lineTo(w * 0.06f, h * 0.63f)
            close()
        }
        drawPath(leftGreen, color = CategoryPalette.DriveGreen, style = Fill)

        // Right yellow bar
        val rightYellow = Path().apply {
            moveTo(w * 0.36f, h * 0.14f)
            lineTo(w * 0.64f, h * 0.14f)
            lineTo(w * 0.94f, h * 0.63f)
            lineTo(w * 0.66f, h * 0.63f)
            close()
        }
        drawPath(rightYellow, color = CategoryPalette.DriveYellow, style = Fill)

        // Bottom blue bar
        val bottomBlue = Path().apply {
            moveTo(w * 0.34f, h * 0.63f)
            lineTo(w * 0.94f, h * 0.63f)
            lineTo(w * 0.80f, h * 0.86f)
            lineTo(w * 0.20f, h * 0.86f)
            close()
        }
        drawPath(bottomBlue, color = CategoryPalette.DriveBlue, style = Fill)

        drawLine(
            color = CategoryPalette.DriveGreen.copy(alpha = 0.25f),
            start = Offset(w * 0.34f, h * 0.63f),
            end = Offset(w * 0.50f, h * 0.38f),
            strokeWidth = 1.dp.toPx(),
            cap = StrokeCap.Round,
        )
    }
}

@Composable
fun OneDriveLogo(
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "OneDrive" },
    ) {
        val w = this.size.width
        val h = this.size.height

        drawCircle(
            color = CategoryPalette.OneDriveDarkBlue,
            radius = w * 0.24f,
            center = Offset(w * 0.31f, h * 0.56f),
        )
        drawCircle(
            color = CategoryPalette.OneDriveMidBlue,
            radius = w * 0.27f,
            center = Offset(w * 0.52f, h * 0.44f),
        )
        drawCircle(
            color = CategoryPalette.OneDriveLightBlue,
            radius = w * 0.21f,
            center = Offset(w * 0.72f, h * 0.58f),
        )
        drawRoundRect(
            color = CategoryPalette.OneDriveMidBlue,
            topLeft = Offset(w * 0.14f, h * 0.55f),
            size = Size(w * 0.72f, h * 0.25f),
            cornerRadius = CornerRadius(h * 0.125f, h * 0.125f),
        )
        val rightSweep = Path().apply {
            moveTo(w * 0.42f, h * 0.80f)
            lineTo(w * 0.76f, h * 0.80f)
            lineTo(w * 0.87f, h * 0.62f)
            lineTo(w * 0.62f, h * 0.54f)
            close()
        }
        drawPath(rightSweep, color = CategoryPalette.OneDriveLightBlue)
    }
}

@Composable
fun ManageStoragePieIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Manage storage" },
    ) {
        val stroke = 1.8.dp.toPx()
        val r = (this.size.minDimension - stroke) / 2f
        val center = Offset(this.size.width / 2f, this.size.height / 2f)

        drawCircle(
            color = tint,
            radius = r,
            center = center,
            style = Stroke(width = stroke),
        )
        // Top-right pie wedge lines (matching Samsung My Files reference)
        drawLine(
            color = tint,
            start = center,
            end = Offset(center.x, center.y - r),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = tint,
            start = center,
            end = Offset(center.x + r * 0.86f, center.y + r * 0.48f),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
        drawLine(
            color = tint,
            start = center,
            end = Offset(center.x - r * 0.1f, center.y),
            strokeWidth = stroke,
            cap = StrokeCap.Round,
        )
    }
}

@Composable
fun StorageShareFolderIcon(
    tint: Color,
    modifier: Modifier = Modifier,
    size: Dp = 24.dp,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Storage Share" },
    ) {
        val w = this.size.width
        val h = this.size.height
        val stroke = 1.8.dp.toPx()

        val folder = Path().apply {
            moveTo(w * 0.12f, h * 0.24f)
            lineTo(w * 0.42f, h * 0.24f)
            lineTo(w * 0.50f, h * 0.34f)
            lineTo(w * 0.88f, h * 0.34f)
            lineTo(w * 0.88f, h * 0.80f)
            lineTo(w * 0.12f, h * 0.80f)
            close()
        }
        drawPath(folder, color = tint, style = Stroke(width = stroke, join = StrokeJoin.Round))

        // Wireless cast arcs inside bottom-left
        val origin = Offset(w * 0.26f, h * 0.68f)
        drawCircle(color = tint, radius = stroke * 0.65f, center = origin)
        drawArc(
            color = tint,
            startAngle = -90f,
            sweepAngle = 90f,
            useCenter = false,
            topLeft = Offset(origin.x - w * 0.13f, origin.y - w * 0.13f),
            size = Size(w * 0.26f, w * 0.26f),
            style = Stroke(width = stroke * 0.8f, cap = StrokeCap.Round),
        )
        drawArc(
            color = tint,
            startAngle = -90f,
            sweepAngle = 90f,
            useCenter = false,
            topLeft = Offset(origin.x - w * 0.24f, origin.y - w * 0.24f),
            size = Size(w * 0.48f, w * 0.48f),
            style = Stroke(width = stroke * 0.8f, cap = StrokeCap.Round),
        )
    }
}

@Composable
fun CategoryIconGlyph(
    category: FileCategoryId,
    isDark: Boolean = false,
    modifier: Modifier = Modifier,
) {
    val vibrantTint = if (isDark) {
        when (category) {
            FileCategoryId.DOWNLOADS -> Color(0xFF4CD6AC)
            FileCategoryId.DOCS -> Color(0xFFF4A950)
            FileCategoryId.IMAGES -> Color(0xFFFF5E7E)
            FileCategoryId.AUDIO -> Color(0xFFB39DFF)
            FileCategoryId.VIDEOS -> Color(0xFFA26DFF)
            FileCategoryId.INSTALL_FILES -> Color(0xFFB8E946)
        }
    } else {
        category.iconTint
    }

    if (category.isApkBadge) {
        Text(
            text = "APK",
            color = vibrantTint,
            fontSize = 12.sp,
            fontWeight = FontWeight.ExtraBold,
            letterSpacing = 0.sp,
            modifier = modifier,
        )
    } else {
        val icon = when (category) {
            FileCategoryId.DOWNLOADS -> Icons.Rounded.Download
            FileCategoryId.DOCS -> Icons.Rounded.Description
            FileCategoryId.IMAGES -> Icons.Rounded.Image
            FileCategoryId.AUDIO -> Icons.Rounded.MusicNote
            FileCategoryId.VIDEOS -> Icons.Rounded.SmartDisplay
            FileCategoryId.INSTALL_FILES -> Icons.Rounded.Description
        }
        Icon(
            imageVector = icon,
            contentDescription = category.title,
            tint = vibrantTint,
            modifier = modifier.size(22.dp),
        )
    }
}

@Composable
fun AppIconBadge(
    app: UnusedAppItem,
    size: Dp = 52.dp,
    modifier: Modifier = Modifier,
) {
    val corner = if (size >= 50.dp) 16.dp else 14.dp
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(corner)),
        contentAlignment = Alignment.Center,
    ) {
        when (app.id) {
            "app_1", "app_other" -> {
                // Red waveform equalizer app icon (matching screenshot 4)
                Canvas(modifier = Modifier.size(size)) {
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFFFF3B2F), Color(0xFFD91C1C)),
                        ),
                    )
                    val heights = listOf(0.20f, 0.36f, 0.24f, 0.50f, 0.32f, 0.42f, 0.20f)
                    val barW = this.size.width * 0.06f
                    val gap = (this.size.width * 0.72f - barW * heights.size) / (heights.size - 1)
                    var x = this.size.width * 0.14f
                    heights.forEach { hf ->
                        val bh = this.size.height * hf
                        val y = (this.size.height - bh) / 2f
                        drawRoundRect(
                            color = Color(0xFFF9FAFB),
                            topLeft = Offset(x, y),
                            size = Size(barW, bh),
                            cornerRadius = CornerRadius(barW / 2f, barW / 2f),
                        )
                        x += barW + gap
                    }
                }
            }
            "app_2" -> {
                // Purple game symbols app icon (X / O grid matching screenshot 4)
                Canvas(modifier = Modifier.size(size)) {
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0xFF7B16FF), Color(0xFF560BD0)),
                        ),
                    )
                    val s = Stroke(width = this.size.width * 0.075f, cap = StrokeCap.Round)
                    val pad = this.size.width * 0.28f
                    val r = this.size.width * 0.11f
                    // Top-left O (cyan)
                    drawCircle(color = Color(0xFF28E0FF), radius = r, center = Offset(pad, pad), style = s)
                    // Top-right X (yellow)
                    val xC = Offset(this.size.width - pad, pad)
                    drawLine(Color(0xFFFFD60A), Offset(xC.x - r, xC.y - r), Offset(xC.x + r, xC.y + r), strokeWidth = s.width, cap = StrokeCap.Round)
                    drawLine(Color(0xFFFFD60A), Offset(xC.x + r, xC.y - r), Offset(xC.x - r, xC.y + r), strokeWidth = s.width, cap = StrokeCap.Round)
                    // Bottom-left O (magenta)
                    drawCircle(color = Color(0xFFFF4DA6), radius = r, center = Offset(pad, this.size.height - pad), style = s)
                    // Bottom-right O (white)
                    drawCircle(color = Color(0xFFF4F6F8), radius = r, center = Offset(this.size.width - pad, this.size.height - pad), style = s)
                }
            }
            "app_3" -> {
                // Deep violet checkmark badge (matching screenshot 4)
                Canvas(modifier = Modifier.size(size)) {
                    drawRect(
                        brush = Brush.verticalGradient(
                            colors = listOf(Color(0xFF5E35FF), Color(0xFF4318CC)),
                        ),
                    )
                    val path = Path().apply {
                        moveTo(this@Canvas.size.width * 0.27f, this@Canvas.size.height * 0.52f)
                        lineTo(this@Canvas.size.width * 0.43f, this@Canvas.size.height * 0.67f)
                        lineTo(this@Canvas.size.width * 0.74f, this@Canvas.size.height * 0.35f)
                    }
                    drawPath(
                        path = path,
                        color = Color(0xFFF7F8FA),
                        style = Stroke(
                            width = this.size.width * 0.11f,
                            cap = StrokeCap.Round,
                            join = StrokeJoin.Round,
                        ),
                    )
                }
            }
            "app_4" -> {
                // Blue/indigo playful mascot badge (matching screenshot 4)
                Canvas(modifier = Modifier.size(size)) {
                    drawRect(
                        brush = Brush.linearGradient(
                            colors = listOf(Color(0xFF39A0FF), Color(0xFF7B4DFF)),
                        ),
                    )
                    val c = Offset(this.size.width * 0.50f, this.size.height * 0.54f)
                    val r = this.size.width * 0.28f
                    // Ears
                    drawCircle(Color(0xFFF7F9FC), radius = r * 0.30f, center = Offset(c.x - r * 0.96f, c.y))
                    drawCircle(Color(0xFFF7F9FC), radius = r * 0.30f, center = Offset(c.x + r * 0.96f, c.y))
                    // Face
                    drawCircle(Color(0xFFF7F9FC), radius = r, center = c)
                    // Hair curl
                    drawArc(
                        color = Color(0xFF4A78E8),
                        startAngle = 140f,
                        sweepAngle = 220f,
                        useCenter = false,
                        topLeft = Offset(c.x - r * 0.25f, c.y - r * 0.85f),
                        size = Size(r * 0.45f, r * 0.42f),
                        style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
                    )
                    // Eyes
                    drawCircle(Color(0xFF4A78E8), radius = r * 0.11f, center = Offset(c.x - r * 0.35f, c.y + r * 0.04f))
                    drawCircle(Color(0xFF4A78E8), radius = r * 0.11f, center = Offset(c.x + r * 0.35f, c.y + r * 0.04f))
                    // Smile
                    drawArc(
                        color = Color(0xFF4A78E8),
                        startAngle = 20f,
                        sweepAngle = 140f,
                        useCenter = false,
                        topLeft = Offset(c.x - r * 0.22f, c.y + r * 0.20f),
                        size = Size(r * 0.44f, r * 0.28f),
                        style = Stroke(width = 2.dp.toPx(), cap = StrokeCap.Round),
                    )
                }
            }
            else -> {
                Box(
                    modifier = Modifier
                        .size(size)
                        .background(app.badgeBg),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = app.glyphLetter,
                        color = app.badgeGlyphColor,
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@Composable
fun CompressedFolderBadge(
    modifier: Modifier = Modifier,
    size: Dp = 36.dp,
) {
    Canvas(
        modifier = modifier
            .size(size)
            .semantics { contentDescription = "Compressed folder" },
    ) {
        val w = this.size.width
        val h = this.size.height
        val folderPath = Path().apply {
            moveTo(w * 0.08f, h * 0.22f)
            lineTo(w * 0.40f, h * 0.22f)
            lineTo(w * 0.48f, h * 0.31f)
            lineTo(w * 0.92f, h * 0.31f)
            lineTo(w * 0.92f, h * 0.80f)
            lineTo(w * 0.08f, h * 0.80f)
            close()
        }
        drawPath(
            path = folderPath,
            color = Color(0xFFFFD400),
            style = Fill,
        )
        drawPath(
            path = folderPath,
            color = Color(0xFFE5B400),
            style = Stroke(width = 1.dp.toPx(), join = StrokeJoin.Round),
        )
        // Zip tab on left side
        for (i in 0..2) {
            val y = h * (0.37f + i * 0.09f)
            drawRoundRect(
                color = Color(0xFFFDFDFD),
                topLeft = Offset(if (i % 2 == 0) w * 0.22f else w * 0.27f, y),
                size = Size(w * 0.065f, h * 0.055f),
                cornerRadius = CornerRadius(1.dp.toPx(), 1.dp.toPx()),
            )
        }
    }
}
