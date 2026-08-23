package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.MedicalGreenPrimary
import com.example.ui.theme.MedicalGreenPrimaryDark
import com.example.ui.theme.MedicalTealSecondary

enum class LogoVariant {
    ICON_ONLY,
    PRIMARY,
    SPLASH,
    INVOICE_HEADER,
    APP_HEADER,
    CARD_COMPACT
}

/**
 * Modern vector-rendered Pharma Manager Logo combining:
 * - Medical Cross
 * - Medicine Capsule
 * - Digital Management & Pulse Line
 */
@Composable
fun PharmaLogoIcon(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    isDark: Boolean = isSystemInDarkTheme(),
    accentColor: Color? = null
) {
    val baseGreen = accentColor ?: if (isDark) MedicalGreenPrimaryDark else MedicalGreenPrimary
    val darkTeal = if (isDark) Color(0xFF00382E) else Color(0xFF004D40)
    val capsuleMint = if (isDark) Color(0xFF34D399) else Color(0xFF10B981)

    Box(
        modifier = modifier
            .size(size)
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(size * 0.26f), spotColor = baseGreen)
            .clip(RoundedCornerShape(size * 0.26f))
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        baseGreen,
                        darkTeal
                    ),
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(size * 0.72f)) {
            val w = this.size.width
            val h = this.size.height

            // 1. White Cross Background
            val barThickness = w * 0.26f
            val corner = CornerRadius(barThickness * 0.2f, barThickness * 0.2f)

            // Vertical cross bar
            drawRoundRect(
                color = Color.White,
                topLeft = Offset((w - barThickness) / 2f, h * 0.05f),
                size = Size(barThickness, h * 0.90f),
                cornerRadius = corner
            )
            // Horizontal cross bar
            drawRoundRect(
                color = Color.White,
                topLeft = Offset(w * 0.05f, (h - barThickness) / 2f),
                size = Size(w * 0.90f, barThickness),
                cornerRadius = corner
            )

            // 2. Angled Capsule overlay
            val capsuleWidth = w * 0.30f
            val capsuleHeight = h * 0.65f
            
            // Left/Top Half of Capsule (Deep Emerald)
            drawRoundRect(
                color = baseGreen,
                topLeft = Offset(w * 0.37f, h * 0.20f),
                size = Size(capsuleWidth * 0.9f, capsuleHeight * 0.45f),
                cornerRadius = CornerRadius(capsuleWidth * 0.4f, capsuleWidth * 0.4f)
            )
            
            // Right/Bottom Half of Capsule (Bright Mint)
            drawRoundRect(
                color = capsuleMint,
                topLeft = Offset(w * 0.37f, h * 0.45f),
                size = Size(capsuleWidth * 0.9f, capsuleHeight * 0.45f),
                cornerRadius = CornerRadius(capsuleWidth * 0.4f, capsuleWidth * 0.4f)
            )

            // 3. Digital Pulse / EKG Management Wave (drawn over cross center)
            val pulsePath = Path().apply {
                moveTo(w * 0.12f, h * 0.50f)
                lineTo(w * 0.32f, h * 0.50f)
                lineTo(w * 0.42f, h * 0.30f)
                lineTo(w * 0.54f, h * 0.70f)
                lineTo(w * 0.64f, h * 0.45f)
                lineTo(w * 0.72f, h * 0.50f)
                lineTo(w * 0.88f, h * 0.50f)
            }

            drawPath(
                path = pulsePath,
                color = Color.White,
                style = Stroke(
                    width = w * 0.07f,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round
                )
            )

            // Digital node dots
            drawCircle(
                color = capsuleMint,
                radius = w * 0.045f,
                center = Offset(w * 0.14f, h * 0.50f)
            )
            drawCircle(
                color = capsuleMint,
                radius = w * 0.045f,
                center = Offset(w * 0.86f, h * 0.50f)
            )
        }
    }
}

/**
 * Composite Pharma Manager Logo with customizable variant
 */
@Composable
fun PharmaLogo(
    modifier: Modifier = Modifier,
    variant: LogoVariant = LogoVariant.PRIMARY,
    iconSize: Dp = 44.dp,
    showTagline: Boolean = true,
    pharmacyName: String? = null
) {
    val isDark = isSystemInDarkTheme()

    when (variant) {
        LogoVariant.ICON_ONLY -> {
            PharmaLogoIcon(modifier = modifier, size = iconSize, isDark = isDark)
        }

        LogoVariant.PRIMARY -> {
            Row(
                modifier = modifier,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                PharmaLogoIcon(size = iconSize, isDark = isDark)
                Column {
                    Text(
                        text = "PHARMA MANAGER",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp
                        ),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    if (showTagline) {
                        Text(
                            text = "Pharmacy Management & POS",
                            style = MaterialTheme.typography.bodySmall.copy(
                                fontWeight = FontWeight.Medium
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        LogoVariant.SPLASH -> {
            Column(
                modifier = modifier,
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                PharmaLogoIcon(size = 96.dp, isDark = isDark)
                Spacer(modifier = Modifier.height(20.dp))
                Text(
                    text = "PHARMA MANAGER",
                    style = MaterialTheme.typography.headlineMedium.copy(
                        fontWeight = FontWeight.Black,
                        letterSpacing = 2.sp
                    ),
                    color = MaterialTheme.colorScheme.onSurface,
                    textAlign = TextAlign.Center
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = "Smart Pharmacy Management\nOffline & Online",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        lineHeight = 20.sp
                    ),
                    color = MaterialTheme.colorScheme.primary,
                    textAlign = TextAlign.Center
                )
            }
        }

        LogoVariant.APP_HEADER -> {
            Row(
                modifier = modifier,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PharmaLogoIcon(size = 38.dp, isDark = isDark)
                Column {
                    if (!pharmacyName.isNullOrBlank()) {
                        Text(
                            text = pharmacyName,
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = MaterialTheme.colorScheme.onSurface,
                            maxLines = 1
                        )
                        Text(
                            text = "Pharma Manager POS",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = MaterialTheme.colorScheme.primary
                        )
                    } else {
                        Text(
                            text = "PHARMA MANAGER",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.8.sp
                            ),
                            color = MaterialTheme.colorScheme.onSurface
                        )
                        Text(
                            text = "Pharmacy Management & POS",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }

        LogoVariant.INVOICE_HEADER -> {
            Row(
                modifier = modifier,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                PharmaLogoIcon(size = 32.dp, isDark = false)
                Column {
                    Text(
                        text = (pharmacyName ?: "ABC MEDICAL STORE").uppercase(),
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Black,
                            letterSpacing = 1.sp
                        ),
                        color = Color(0xFF0F172A)
                    )
                    Text(
                        text = "Powered by Pharma Manager",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Medium
                        ),
                        color = Color(0xFF007A55)
                    )
                }
            }
        }

        LogoVariant.CARD_COMPACT -> {
            Row(
                modifier = modifier,
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                PharmaLogoIcon(size = 28.dp, isDark = isDark)
                Text(
                    text = "Pharma Manager",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold
                    ),
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}

/**
 * Custom Pharmacy Logo Renderer supporting various icon presets
 * (Capsule Cross, Caduceus, Mortar & Pestle, Heartbeat, Care Shield)
 */
@Composable
fun PharmacyCustomLogo(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    preset: String = "capsule_cross",
    colorHex: String = "#007A55",
    pharmacyNameInitial: String = "A"
) {
    val brandColor = try {
        Color(android.graphics.Color.parseColor(colorHex))
    } catch (e: Exception) {
        MedicalGreenPrimary
    }

    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(size * 0.25f))
            .background(
                Brush.linearGradient(
                    listOf(brandColor, brandColor.copy(alpha = 0.85f))
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        when (preset) {
            "capsule_cross" -> {
                Canvas(modifier = Modifier.size(size * 0.65f)) {
                    val w = this.size.width
                    val h = this.size.height
                    // Cross
                    drawRoundRect(
                        color = Color.White,
                        topLeft = Offset(w * 0.35f, 0f),
                        size = Size(w * 0.3f, h),
                        cornerRadius = CornerRadius(4.dp.toPx())
                    )
                    drawRoundRect(
                        color = Color.White,
                        topLeft = Offset(0f, h * 0.35f),
                        size = Size(w, h * 0.3f),
                        cornerRadius = CornerRadius(4.dp.toPx())
                    )
                }
            }
            "heartbeat" -> {
                Canvas(modifier = Modifier.size(size * 0.7f)) {
                    val w = this.size.width
                    val h = this.size.height
                    val p = Path().apply {
                        moveTo(0f, h * 0.5f)
                        lineTo(w * 0.3f, h * 0.5f)
                        lineTo(w * 0.45f, h * 0.15f)
                        lineTo(w * 0.6f, h * 0.85f)
                        lineTo(w * 0.75f, h * 0.45f)
                        lineTo(w * 0.85f, h * 0.5f)
                        lineTo(w, h * 0.5f)
                    }
                    drawPath(p, Color.White, style = Stroke(width = w * 0.1f, cap = StrokeCap.Round, join = StrokeJoin.Round))
                }
            }
            "mortar" -> {
                Canvas(modifier = Modifier.size(size * 0.65f)) {
                    val w = this.size.width
                    val h = this.size.height
                    // Bowl
                    drawArc(
                        color = Color.White,
                        startAngle = 0f,
                        sweepAngle = 180f,
                        useCenter = true,
                        topLeft = Offset(w * 0.1f, h * 0.3f),
                        size = Size(w * 0.8f, h * 0.6f)
                    )
                    // Pestle angled
                    drawLine(
                        color = Color.White,
                        start = Offset(w * 0.8f, h * 0.1f),
                        end = Offset(w * 0.45f, h * 0.55f),
                        strokeWidth = w * 0.15f,
                        cap = StrokeCap.Round
                    )
                }
            }
            "shield" -> {
                Canvas(modifier = Modifier.size(size * 0.65f)) {
                    val w = this.size.width
                    val h = this.size.height
                    val shieldPath = Path().apply {
                        moveTo(w * 0.5f, 0f)
                        lineTo(w, h * 0.25f)
                        lineTo(w * 0.85f, h * 0.75f)
                        lineTo(w * 0.5f, h)
                        lineTo(w * 0.15f, h * 0.75f)
                        lineTo(0f, h * 0.25f)
                        close()
                    }
                    drawPath(shieldPath, Color.White)
                    // Inner mini cross
                    drawRoundRect(
                        color = brandColor,
                        topLeft = Offset(w * 0.42f, h * 0.25f),
                        size = Size(w * 0.16f, h * 0.45f)
                    )
                    drawRoundRect(
                        color = brandColor,
                        topLeft = Offset(w * 0.27f, h * 0.38f),
                        size = Size(w * 0.46f, h * 0.16f)
                    )
                }
            }
            else -> {
                // Initial Letter
                Text(
                    text = pharmacyNameInitial.take(1).uppercase(),
                    color = Color.White,
                    fontWeight = FontWeight.Black,
                    fontSize = (size.value * 0.5f).sp
                )
            }
        }
    }
}
