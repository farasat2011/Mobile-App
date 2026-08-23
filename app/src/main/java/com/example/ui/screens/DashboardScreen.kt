package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudOff
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.LocalPharmacy
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.PointOfSale
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Send
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Store
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.filled.WarningAmber
import androidx.compose.material3.Badge
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.entity.Invoice
import com.example.data.entity.PharmacyProfile
import com.example.ui.components.LogoVariant
import com.example.ui.components.PharmacyCustomLogo
import com.example.ui.components.PharmaLogo
import com.example.util.ShareHelper
import com.example.ui.theme.HighDensityBackgroundLight
import com.example.ui.theme.HighDensityOutlineLight
import com.example.ui.theme.HighDensityPrimaryContainer
import com.example.ui.theme.HighDensitySurfaceLight
import com.example.ui.theme.HighDensitySurfaceVariantLight
import com.example.ui.theme.HighDensityTealDark
import com.example.ui.theme.HighDensityTealPrimary
import com.example.ui.theme.ModuleAmberBg
import com.example.ui.theme.ModuleAmberIcon
import com.example.ui.theme.ModuleBlueBg
import com.example.ui.theme.ModuleBlueIcon
import com.example.ui.theme.ModuleEmeraldBg
import com.example.ui.theme.ModuleEmeraldIcon
import com.example.ui.theme.ModulePurpleBg
import com.example.ui.theme.ModulePurpleIcon
import com.example.ui.theme.ModuleSlateBg
import com.example.ui.theme.ModuleSlateIcon
import com.example.ui.theme.ModuleTealBg
import com.example.ui.theme.ModuleTealIcon
import com.example.ui.theme.StatusAlert
import com.example.ui.theme.StatusAlertBorder
import com.example.ui.theme.StatusAlertContainer
import com.example.ui.theme.StatusSuccess
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.PharmacyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DashboardScreen(
    viewModel: PharmacyViewModel,
    modifier: Modifier = Modifier
) {
    val profile by viewModel.pharmacyProfile.collectAsState()
    val activeUser by viewModel.activeUser.collectAsState()
    val products by viewModel.products.collectAsState()
    val lowStockProducts by viewModel.lowStockProducts.collectAsState()
    val invoices by viewModel.invoices.collectAsState()
    val isOnline by viewModel.isOnline.collectAsState()
    val isSyncing by viewModel.isSyncing.collectAsState()
    val lastSync by viewModel.lastSyncTime.collectAsState()
    val context = LocalContext.current

    val totalSalesAmount = invoices.sumOf { it.grandTotal }
    val currencySymbol = profile?.currencySymbol ?: "Rs."

    Scaffold(
        topBar = {
            Surface(
                color = HighDensitySurfaceLight,
                shadowElevation = 1.dp
            ) {
                Column {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // High Density Brand Header (Logo Icon + Titles)
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            // Teal Square Logo Badge
                            Box(
                                modifier = Modifier
                                    .size(38.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(HighDensityTealPrimary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.LocalPharmacy,
                                    contentDescription = "Pharma Manager Logo",
                                    tint = Color.White,
                                    modifier = Modifier.size(22.dp)
                                )
                            }

                            Column {
                                Text(
                                    text = "PHARMA MANAGER",
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        fontWeight = FontWeight.ExtraBold,
                                        letterSpacing = 0.5.sp
                                    ),
                                    color = HighDensityTealDark
                                )
                                Text(
                                    text = "PHARMACY MANAGEMENT & POS",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        letterSpacing = 0.5.sp,
                                        fontSize = 9.sp
                                    ),
                                    color = Color(0xFF64748B)
                                )
                            }
                        }

                        // Right Status & Settings
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            // Live Status Circle Badge
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(Color(0xFFF1F5F9))
                                    .border(BorderStroke(1.dp, HighDensityOutlineLight), RoundedCornerShape(20.dp))
                                    .clickable { viewModel.triggerSync() }
                                    .padding(horizontal = 8.dp, vertical = 5.dp)
                            ) {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(5.dp)
                                ) {
                                    if (isSyncing) {
                                        CircularProgressIndicator(
                                            modifier = Modifier.size(10.dp),
                                            strokeWidth = 2.dp,
                                            color = HighDensityTealPrimary
                                        )
                                    } else {
                                        Box(
                                            modifier = Modifier
                                                .size(7.dp)
                                                .clip(CircleShape)
                                                .background(if (isOnline) StatusSuccess else Color(0xFF94A3B8))
                                        )
                                    }
                                    Text(
                                        text = if (isSyncing) "Syncing" else if (isOnline) "Live" else "Offline",
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        ),
                                        color = if (isOnline) Color(0xFF0F172A) else Color(0xFF64748B)
                                    )
                                }
                            }

                            IconButton(
                                onClick = {
                                    ShareHelper.shareAppViaWhatsApp(context)
                                },
                                modifier = Modifier.size(36.dp).testTag("header_share_app_btn")
                            ) {
                                Icon(
                                    Icons.Default.Share,
                                    contentDescription = "Share App on WhatsApp",
                                    tint = HighDensityTealPrimary,
                                    modifier = Modifier.size(19.dp)
                                )
                            }

                            IconButton(
                                onClick = { viewModel.navigateTo(AppScreen.BRANDING_SETTINGS) },
                                modifier = Modifier.size(36.dp).testTag("nav_settings_button")
                            ) {
                                Icon(
                                    Icons.Default.Settings,
                                    contentDescription = "Settings",
                                    tint = Color(0xFF475569),
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                    }
                    HorizontalDivider(color = HighDensityOutlineLight, thickness = 1.dp)
                }
            }
        },
        bottomBar = {
            // High Density Bottom Navigation Bar
            Surface(
                color = HighDensitySurfaceLight,
                shadowElevation = 8.dp
            ) {
                Column {
                    HorizontalDivider(color = HighDensityOutlineLight, thickness = 1.dp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        horizontalArrangement = Arrangement.SpaceAround,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Home (Active)
                        HighDensityBottomNavItem(
                            icon = Icons.Default.Store,
                            label = "Home",
                            isSelected = true,
                            onClick = { /* Already on Home */ }
                        )

                        // Sales / Invoices
                        HighDensityBottomNavItem(
                            icon = Icons.Default.ReceiptLong,
                            label = "Sales",
                            isSelected = false,
                            onClick = { viewModel.navigateTo(AppScreen.INVOICES) }
                        )

                        // Items / Inventory
                        HighDensityBottomNavItem(
                            icon = Icons.Default.Inventory,
                            label = "Items",
                            isSelected = false,
                            onClick = { viewModel.navigateTo(AppScreen.INVENTORY) }
                        )

                        // Branding / Settings
                        HighDensityBottomNavItem(
                            icon = Icons.Default.Settings,
                            label = "Settings",
                            isSelected = false,
                            onClick = { viewModel.navigateTo(AppScreen.BRANDING_SETTINGS) }
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .background(HighDensityBackgroundLight)
                .padding(innerPadding)
                .padding(horizontal = 14.dp)
                .testTag("dashboard_screen"),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Spacer(modifier = Modifier.height(4.dp))
                // High-Density Store Profile Card
                HighDensityStoreCard(profile = profile, user = activeUser)
            }

            // Metrics Row (Total Sales & Medicines in 2-column grid)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    HighDensityMetricCard(
                        label = "TOTAL SALES",
                        value = "$currencySymbol ${totalSalesAmount.toInt()}",
                        trend = "+14% vs yesterday",
                        icon = Icons.Default.TrendingUp,
                        modifier = Modifier.weight(1f)
                    )
                    HighDensityMetricCard(
                        label = "INVENTORY ITEMS",
                        value = "${products.size} Products",
                        trend = if (lowStockProducts.isNotEmpty()) "${lowStockProducts.size} Low Stock" else "Fully Stocked",
                        icon = Icons.Default.Inventory,
                        isWarning = lowStockProducts.isNotEmpty(),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Hero Action Banner: New POS Sale
            item {
                HighDensityHeroSaleBanner(
                    onClick = { viewModel.navigateTo(AppScreen.POS_SALE) }
                )
            }

            // Low Stock Alert Card (if any)
            if (lowStockProducts.isNotEmpty()) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = StatusAlertContainer),
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, StatusAlertBorder),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { viewModel.navigateTo(AppScreen.INVENTORY) }
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(8.dp)
                                    .clip(CircleShape)
                                    .background(StatusAlert)
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "STOCK ALERT: ${lowStockProducts.size} ITEMS LOW",
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 11.sp
                                    ),
                                    color = Color(0xFFC2410C)
                                )
                                Text(
                                    text = lowStockProducts.joinToString(", ") { it.brandName }.take(45) + "...",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF9A3412),
                                    maxLines = 1
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = null,
                                tint = Color(0xFFC2410C),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }

            // Quick Management 3-Column Grid
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "QUICK MANAGEMENT",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp,
                            fontSize = 12.sp
                        ),
                        color = Color(0xFF334155)
                    )
                    Text(
                        text = "VIEW ALL",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp,
                            fontSize = 10.sp
                        ),
                        color = HighDensityTealPrimary,
                        modifier = Modifier.clickable { viewModel.navigateTo(AppScreen.INVENTORY) }
                    )
                }
            }

            // 3-Column Grid Row 1
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HighDensityModuleCard(
                        title = "Inventory",
                        icon = Icons.Default.Inventory,
                        bgColor = ModuleBlueBg,
                        iconColor = ModuleBlueIcon,
                        onClick = { viewModel.navigateTo(AppScreen.INVENTORY) },
                        modifier = Modifier.weight(1f).testTag("nav_inventory")
                    )
                    HighDensityModuleCard(
                        title = "Suppliers",
                        icon = Icons.Default.People,
                        bgColor = ModulePurpleBg,
                        iconColor = ModulePurpleIcon,
                        onClick = { viewModel.navigateTo(AppScreen.CUSTOMERS) },
                        modifier = Modifier.weight(1f).testTag("nav_customers")
                    )
                    HighDensityModuleCard(
                        title = "Invoices",
                        icon = Icons.Default.ReceiptLong,
                        bgColor = ModuleAmberBg,
                        iconColor = ModuleAmberIcon,
                        onClick = { viewModel.navigateTo(AppScreen.INVOICES) },
                        modifier = Modifier.weight(1f).testTag("nav_invoices")
                    )
                }
            }

            // 3-Column Grid Row 2
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    HighDensityModuleCard(
                        title = "POS Billing",
                        icon = Icons.Default.PointOfSale,
                        bgColor = ModuleTealBg,
                        iconColor = ModuleTealIcon,
                        onClick = { viewModel.navigateTo(AppScreen.POS_SALE) },
                        modifier = Modifier.weight(1f).testTag("nav_pos")
                    )
                    HighDensityModuleCard(
                        title = "Branding",
                        icon = Icons.Default.Store,
                        bgColor = ModuleEmeraldBg,
                        iconColor = ModuleEmeraldIcon,
                        onClick = { viewModel.navigateTo(AppScreen.BRANDING_SETTINGS) },
                        modifier = Modifier.weight(1f).testTag("nav_branding")
                    )
                    HighDensityModuleCard(
                        title = "About Specs",
                        icon = Icons.Default.Info,
                        bgColor = ModuleSlateBg,
                        iconColor = ModuleSlateIcon,
                        onClick = { viewModel.navigateTo(AppScreen.ABOUT) },
                        modifier = Modifier.weight(1f).testTag("nav_about")
                    )
                }
            }

            // Recent Invoices Section
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "RECENT TRANSACTIONS",
                        style = MaterialTheme.typography.labelMedium.copy(
                            fontWeight = FontWeight.ExtraBold,
                            letterSpacing = 0.5.sp,
                            fontSize = 12.sp
                        ),
                        color = Color(0xFF334155)
                    )
                    Text(
                        text = "ALL SALES",
                        style = MaterialTheme.typography.labelSmall.copy(
                            fontWeight = FontWeight.Bold,
                            letterSpacing = 0.5.sp,
                            fontSize = 10.sp
                        ),
                        color = HighDensityTealPrimary,
                        modifier = Modifier.clickable { viewModel.navigateTo(AppScreen.INVOICES) }
                    )
                }
            }

            if (invoices.isEmpty()) {
                item {
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        colors = CardDefaults.cardColors(containerColor = HighDensitySurfaceLight),
                        border = BorderStroke(1.dp, HighDensityOutlineLight),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "No sales yet. Tap 'New POS Sale' to create invoice.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF64748B)
                            )
                        }
                    }
                }
            } else {
                items(invoices.take(4)) { invoice ->
                    HighDensityInvoiceCard(
                        invoice = invoice,
                        currencySymbol = currencySymbol,
                        onClick = {
                            viewModel.selectInvoice(invoice)
                            viewModel.navigateTo(AppScreen.INVOICES)
                        },
                        onWhatsAppShare = {
                            profile?.let { prof ->
                                ShareHelper.shareInvoiceViaWhatsApp(context, invoice, prof)
                            }
                        }
                    )
                }
            }

            item {
                Spacer(modifier = Modifier.height(20.dp))
            }
        }
    }
}

@Composable
private fun HighDensityStoreCard(
    profile: com.example.data.entity.PharmacyProfile?,
    user: com.example.data.entity.UserAccount?
) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF8FAF9)),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, HighDensityOutlineLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            PharmacyCustomLogo(
                size = 44.dp,
                preset = profile?.logoPreset ?: "capsule_cross",
                colorHex = profile?.logoColorHex ?: "#008577",
                pharmacyNameInitial = profile?.pharmacyName ?: "ABC"
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = profile?.pharmacyName ?: "ABC Medical Store",
                    style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                    color = Color(0xFF0F172A)
                )
                Text(
                    text = "${profile?.address ?: "Main Blvd"} • ${profile?.city ?: "Lahore"}",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                    color = Color(0xFF64748B)
                )
                Text(
                    text = "Pharmacist: ${user?.fullName ?: "Dr. Arshad Khan"}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 11.sp
                    ),
                    color = HighDensityTealPrimary
                )
            }
        }
    }
}

@Composable
private fun HighDensityMetricCard(
    label: String,
    value: String,
    trend: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    isWarning: Boolean = false
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = HighDensitySurfaceLight),
        border = BorderStroke(1.dp, HighDensityOutlineLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = FontWeight.Bold,
                        letterSpacing = 0.5.sp,
                        fontSize = 10.sp
                    ),
                    color = Color(0xFF64748B)
                )
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (isWarning) Color(0xFFF59E0B) else HighDensityTealPrimary,
                    modifier = Modifier.size(16.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = value,
                style = MaterialTheme.typography.titleLarge.copy(
                    fontWeight = FontWeight.ExtraBold,
                    fontSize = 20.sp
                ),
                color = Color(0xFF0F172A)
            )

            Spacer(modifier = Modifier.height(2.dp))

            Text(
                text = trend,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 10.sp
                ),
                color = if (isWarning) Color(0xFFD97706) else Color(0xFF059669)
            )
        }
    }
}

@Composable
private fun HighDensityHeroSaleBanner(
    onClick: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = HighDensityTealPrimary),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .testTag("hero_new_sale")
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(CircleShape)
                        .background(Color.White.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.PointOfSale,
                        contentDescription = null,
                        tint = Color.White,
                        modifier = Modifier.size(24.dp)
                    )
                }

                Column {
                    Text(
                        text = "New POS Sale",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 17.sp
                        ),
                        color = Color.White
                    )
                    Text(
                        text = "Quick checkout & invoice billing",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 12.sp),
                        color = Color(0xFFCCFBF1)
                    )
                }
            }

            Box(
                modifier = Modifier
                    .size(34.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
                    .border(BorderStroke(1.dp, Color.White.copy(alpha = 0.3f)), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(18.dp)
                )
            }
        }
    }
}

@Composable
private fun HighDensityModuleCard(
    title: String,
    icon: ImageVector,
    bgColor: Color,
    iconColor: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = HighDensitySurfaceLight),
        border = BorderStroke(1.dp, HighDensityOutlineLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = modifier.clickable { onClick() }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 12.dp, horizontal = 8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(CircleShape)
                    .background(bgColor),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = iconColor,
                    modifier = Modifier.size(20.dp)
                )
            }

            Spacer(modifier = Modifier.height(6.dp))

            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall.copy(
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp
                ),
                color = Color(0xFF0F172A),
                maxLines = 1
            )
        }
    }
}

@Composable
private fun HighDensityInvoiceCard(
    invoice: Invoice,
    currencySymbol: String,
    onClick: () -> Unit,
    onWhatsAppShare: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = HighDensitySurfaceLight),
        border = BorderStroke(1.dp, HighDensityOutlineLight),
        elevation = CardDefaults.cardElevation(defaultElevation = 0.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.weight(1f)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(RoundedCornerShape(8.dp))
                        .background(HighDensityPrimaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.ReceiptLong,
                        contentDescription = null,
                        tint = HighDensityTealPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }

                Column {
                    Text(
                        text = invoice.invoiceId,
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp
                        ),
                        color = Color(0xFF0F172A)
                    )
                    Text(
                        text = "${invoice.customerName} • ${invoice.dateFormatted}",
                        style = MaterialTheme.typography.bodySmall.copy(fontSize = 11.sp),
                        color = Color(0xFF64748B)
                    )
                }
            }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Column(horizontalAlignment = Alignment.End) {
                    Text(
                        text = "$currencySymbol ${invoice.grandTotal}",
                        style = MaterialTheme.typography.titleSmall.copy(
                            fontWeight = FontWeight.ExtraBold,
                            fontSize = 14.sp
                        ),
                        color = HighDensityTealPrimary
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(4.dp))
                            .background(Color(0xFFF1F5F9))
                            .padding(horizontal = 5.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = invoice.paymentMethod,
                            style = MaterialTheme.typography.labelSmall.copy(fontSize = 9.sp, fontWeight = FontWeight.SemiBold),
                            color = Color(0xFF475569)
                        )
                    }
                }

                Box(
                    modifier = Modifier
                        .size(32.dp)
                        .clip(CircleShape)
                        .background(Color(0xFF25D366).copy(alpha = 0.15f))
                        .clickable { onWhatsAppShare() },
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Send,
                        contentDescription = "Share on WhatsApp",
                        tint = Color(0xFF15803D),
                        modifier = Modifier.size(15.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun HighDensityBottomNavItem(
    icon: ImageVector,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .clip(RoundedCornerShape(12.dp))
            .clickable { onClick() }
            .padding(horizontal = 12.dp, vertical = 4.dp)
    ) {
        if (isSelected) {
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(28.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(HighDensityPrimaryContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = HighDensityTealPrimary,
                    modifier = Modifier.size(18.dp)
                )
            }
        } else {
            Box(
                modifier = Modifier
                    .width(48.dp)
                    .height(28.dp),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = label,
                    tint = Color(0xFF64748B),
                    modifier = Modifier.size(18.dp)
                )
            }
        }

        Spacer(modifier = Modifier.height(2.dp))

        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                fontSize = 10.sp
            ),
            color = if (isSelected) HighDensityTealPrimary else Color(0xFF64748B)
        )
    }
}

