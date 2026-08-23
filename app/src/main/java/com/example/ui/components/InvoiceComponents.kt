package com.example.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Divider
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.entity.Invoice
import com.example.data.entity.InvoiceItem
import com.example.data.entity.PharmacyProfile
import org.json.JSONArray

fun parseInvoiceItems(itemsJson: String): List<InvoiceItem> {
    val items = mutableListOf<InvoiceItem>()
    try {
        val array = JSONArray(itemsJson)
        for (i in 0 until array.length()) {
            val obj = array.getJSONObject(i)
            items.add(
                InvoiceItem(
                    productId = obj.optInt("productId", 0),
                    brandName = obj.optString("brandName", "Medicine"),
                    genericName = obj.optString("genericName", ""),
                    dosageForm = obj.optString("dosageForm", "Tablet"),
                    unitPrice = obj.optDouble("unitPrice", 0.0),
                    quantity = obj.optInt("quantity", 1),
                    totalPrice = obj.optDouble("totalPrice", 0.0)
                )
            )
        }
    } catch (e: Exception) {
        // Fallback item
        items.add(InvoiceItem(0, "Medicine Item", "", "Unit", 100.0, 1, 100.0))
    }
    return items
}

/**
 * Modern High-Resolution PDF Invoice Layout Component
 */
@Composable
fun PdfInvoiceView(
    invoice: Invoice,
    profile: PharmacyProfile,
    modifier: Modifier = Modifier
) {
    val items = parseInvoiceItems(invoice.itemsJson)

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .border(1.dp, Color(0xFFE2E8F0), RoundedCornerShape(8.dp)),
        color = Color.White,
        shadowElevation = 4.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp)
        ) {
            // Header: Pharmacy Logo & Name + Powered by Pharma Manager
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    PharmacyCustomLogo(
                        size = 48.dp,
                        preset = profile.logoPreset,
                        colorHex = profile.logoColorHex,
                        pharmacyNameInitial = profile.pharmacyName
                    )
                    Column {
                        Text(
                            text = profile.pharmacyName.uppercase(),
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 0.5.sp
                            ),
                            color = Color(0xFF0F172A)
                        )
                        Text(
                            text = "Powered by Pharma Manager",
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = FontWeight.SemiBold
                            ),
                            color = Color(0xFF007A55)
                        )
                        if (profile.invoiceHeader.isNotBlank()) {
                            Text(
                                text = profile.invoiceHeader,
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFF64748B)
                            )
                        }
                    }
                }

                // Invoice Badge
                Column(horizontalAlignment = Alignment.End) {
                    Box(
                        modifier = Modifier
                            .background(Color(0xFFE6F4EA), RoundedCornerShape(4.dp))
                            .padding(horizontal = 8.dp, vertical = 4.dp)
                    ) {
                        Text(
                            text = "TAX INVOICE",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold
                            ),
                            color = Color(0xFF007A55)
                        )
                    }
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = invoice.invoiceId,
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold
                        ),
                        color = Color(0xFF0F172A)
                    )
                    Text(
                        text = "Date: ${invoice.dateFormatted}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF475569)
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))
            HorizontalDivider(color = Color(0xFFE2E8F0), thickness = 1.dp)
            Spacer(modifier = Modifier.height(12.dp))

            // Pharmacy Details & Customer Info
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Billed By:",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF64748B)
                    )
                    Text(
                        text = profile.address,
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "${profile.city}, ${profile.country}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1E293B)
                    )
                    Text(
                        text = "Phone: ${profile.phoneNumber} | WA: ${profile.whatsappNumber}",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF1E293B)
                    )
                    if (profile.taxNumber.isNotBlank()) {
                        Text(
                            text = "NTN / Tax Reg: ${profile.taxNumber}",
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                            color = Color(0xFF0F172A)
                        )
                    }
                }

                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                    Text(
                        text = "Billed To (Customer):",
                        style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF64748B)
                    )
                    Text(
                        text = invoice.customerName,
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF0F172A)
                    )
                    if (invoice.customerPhone.isNotBlank()) {
                        Text(
                            text = "Phone: ${invoice.customerPhone}",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF1E293B)
                        )
                    }
                    Text(
                        text = "Payment: ${invoice.paymentMethod}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = Color(0xFF007A55)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Items Table Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFFF1F5F9), RoundedCornerShape(4.dp))
                    .padding(horizontal = 8.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Item & Dosage",
                    modifier = Modifier.weight(2.2f),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF334155)
                )
                Text(
                    text = "Rate",
                    modifier = Modifier.weight(1f),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF334155),
                    textAlign = TextAlign.End
                )
                Text(
                    text = "Qty",
                    modifier = Modifier.weight(0.7f),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF334155),
                    textAlign = TextAlign.Center
                )
                Text(
                    text = "Total (${profile.currencySymbol})",
                    modifier = Modifier.weight(1.2f),
                    style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF334155),
                    textAlign = TextAlign.End
                )
            }

            // Items List
            items.forEachIndexed { index, item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(2.2f)) {
                        Text(
                            text = item.brandName,
                            style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold),
                            color = Color(0xFF0F172A)
                        )
                        if (item.genericName.isNotBlank()) {
                            Text(
                                text = "${item.genericName} • ${item.dosageForm}",
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF64748B)
                            )
                        }
                    }
                    Text(
                        text = "${item.unitPrice}",
                        modifier = Modifier.weight(1f),
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF334155),
                        textAlign = TextAlign.End
                    )
                    Text(
                        text = "${item.quantity}",
                        modifier = Modifier.weight(0.7f),
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Medium),
                        color = Color(0xFF0F172A),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = "${item.totalPrice}",
                        modifier = Modifier.weight(1.2f),
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF0F172A),
                        textAlign = TextAlign.End
                    )
                }
                if (index < items.size - 1) {
                    HorizontalDivider(color = Color(0xFFF1F5F9), thickness = 0.8.dp)
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = Color(0xFFCBD5E1), thickness = 1.dp)
            Spacer(modifier = Modifier.height(10.dp))

            // Totals Summary
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 120.dp)
            ) {
                SummaryRow("Subtotal", "${profile.currencySymbol} ${invoice.subtotal}")
                if (invoice.discount > 0) {
                    SummaryRow("Discount", "- ${profile.currencySymbol} ${invoice.discount}", Color(0xFFEF4444))
                }
                if (invoice.tax > 0) {
                    SummaryRow("Tax / VAT", "${profile.currencySymbol} ${invoice.tax}")
                }
                HorizontalDivider(modifier = Modifier.padding(vertical = 4.dp), color = Color(0xFF94A3B8))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "GRAND TOTAL:",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                        color = Color(0xFF0F172A)
                    )
                    Text(
                        text = "${profile.currencySymbol} ${invoice.grandTotal}",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Black),
                        color = Color(0xFF007A55)
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "Paid Amount / Balance:",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF64748B)
                    )
                    Text(
                        text = "${profile.currencySymbol} ${invoice.paidAmount} / ${profile.currencySymbol} ${invoice.balanceAmount}",
                        style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.Bold),
                        color = Color(0xFF334155)
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Footer notes
            if (profile.invoiceFooter.isNotBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF8FAFC), RoundedCornerShape(4.dp))
                        .padding(8.dp)
                ) {
                    Text(
                        text = profile.invoiceFooter,
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF64748B),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Powered by watermark
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically
            ) {
                PharmaLogoIcon(size = 14.dp, isDark = false)
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = "Powered by Pharma Manager — Smart Pharmacy Management",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Medium
                    ),
                    color = Color(0xFF94A3B8)
                )
            }
        }
    }
}

@Composable
private fun SummaryRow(label: String, value: String, color: Color = Color(0xFF334155)) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text = label, style = MaterialTheme.typography.bodySmall, color = Color(0xFF64748B))
        Text(text = value, style = MaterialTheme.typography.bodySmall.copy(fontWeight = FontWeight.SemiBold), color = color)
    }
}

/**
 * Compact Printer-Friendly Thermal Receipt Component (Section 19)
 */
@Composable
fun ThermalReceiptView(
    invoice: Invoice,
    profile: PharmacyProfile,
    modifier: Modifier = Modifier
) {
    val items = parseInvoiceItems(invoice.itemsJson)

    Surface(
        modifier = modifier
            .width(320.dp)
            .clip(RoundedCornerShape(6.dp))
            .border(1.dp, Color(0xFFCBD5E1), RoundedCornerShape(6.dp)),
        color = Color(0xFFFAFAFA),
        shadowElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // [LOGO]
            PharmacyCustomLogo(
                size = 36.dp,
                preset = profile.logoPreset,
                colorHex = profile.logoColorHex,
                pharmacyNameInitial = profile.pharmacyName
            )

            Spacer(modifier = Modifier.height(6.dp))

            // ABC MEDICAL STORE
            Text(
                text = profile.pharmacyName.uppercase(),
                style = MaterialTheme.typography.titleMedium.copy(
                    fontWeight = FontWeight.Black,
                    fontFamily = FontFamily.Monospace,
                    letterSpacing = 0.5.sp
                ),
                color = Color.Black,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Pharmacy Management",
                style = MaterialTheme.typography.bodySmall.copy(
                    fontFamily = FontFamily.Monospace
                ),
                color = Color(0xFF475569)
            )

            if (profile.phoneNumber.isNotBlank()) {
                Text(
                    text = "Tel: ${profile.phoneNumber}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontFamily = FontFamily.Monospace
                    ),
                    color = Color(0xFF475569)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = "--------------------------------",
                fontFamily = FontFamily.Monospace,
                color = Color.Black
            )

            // Invoice details
            Column(modifier = Modifier.fillMaxWidth()) {
                ReceiptMonoRow("Invoice:", invoice.invoiceId)
                ReceiptMonoRow("Date:", invoice.dateFormatted)
                ReceiptMonoRow("Customer:", invoice.customerName)
            }

            Text(
                text = "--------------------------------",
                fontFamily = FontFamily.Monospace,
                color = Color.Black
            )

            // Header: Product Qty Total
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Product", modifier = Modifier.weight(1.5f), fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, color = Color.Black)
                Text("Qty", modifier = Modifier.weight(0.6f), fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center, color = Color.Black)
                Text("Total", modifier = Modifier.weight(1f), fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, textAlign = TextAlign.End, color = Color.Black)
            }

            Spacer(modifier = Modifier.height(4.dp))

            // Items
            items.forEach { item ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 2.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = item.brandName.take(14),
                        modifier = Modifier.weight(1.5f),
                        fontFamily = FontFamily.Monospace,
                        color = Color.Black
                    )
                    Text(
                        text = "${item.quantity}",
                        modifier = Modifier.weight(0.6f),
                        fontFamily = FontFamily.Monospace,
                        textAlign = TextAlign.Center,
                        color = Color.Black
                    )
                    Text(
                        text = "${profile.currencySymbol}${item.totalPrice.toInt()}",
                        modifier = Modifier.weight(1f),
                        fontFamily = FontFamily.Monospace,
                        textAlign = TextAlign.End,
                        color = Color.Black
                    )
                }
            }

            Text(
                text = "--------------------------------",
                fontFamily = FontFamily.Monospace,
                color = Color.Black
            )

            // Totals
            Column(modifier = Modifier.fillMaxWidth()) {
                ReceiptMonoRow("TOTAL", "${profile.currencySymbol}.${invoice.grandTotal.toInt()}", bold = true)
                ReceiptMonoRow("PAID", "${profile.currencySymbol}.${invoice.paidAmount.toInt()}")
                ReceiptMonoRow("BALANCE", "${profile.currencySymbol}.${invoice.balanceAmount.toInt()}")
            }

            Text(
                text = "--------------------------------",
                fontFamily = FontFamily.Monospace,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Thank You!",
                fontFamily = FontFamily.Monospace,
                fontWeight = FontWeight.Bold,
                color = Color.Black
            )

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = "Powered by Pharma Manager",
                fontFamily = FontFamily.Monospace,
                fontSize = 11.sp,
                color = Color(0xFF007A55),
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@Composable
private fun ReceiptMonoRow(label: String, value: String, bold: Boolean = false) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 1.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            fontFamily = FontFamily.Monospace,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            color = Color.Black
        )
        Text(
            text = value,
            fontFamily = FontFamily.Monospace,
            fontWeight = if (bold) FontWeight.Bold else FontWeight.Normal,
            color = Color.Black
        )
    }
}
