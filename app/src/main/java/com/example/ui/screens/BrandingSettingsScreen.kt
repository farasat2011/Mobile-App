package com.example.ui.screens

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Image
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material.icons.filled.RestartAlt
import androidx.compose.material.icons.filled.Save
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.entity.Invoice
import com.example.data.entity.PharmacyProfile
import com.example.ui.components.PdfInvoiceView
import com.example.ui.components.PharmacyCustomLogo
import com.example.ui.components.ThermalReceiptView
import com.example.ui.viewmodel.AppScreen
import com.example.ui.viewmodel.PharmacyViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BrandingSettingsScreen(
    viewModel: PharmacyViewModel,
    modifier: Modifier = Modifier
) {
    val currentProfile by viewModel.pharmacyProfile.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    var pharmacyName by remember(currentProfile) { mutableStateOf(currentProfile?.pharmacyName ?: "ABC Medical Store") }
    var ownerName by remember(currentProfile) { mutableStateOf(currentProfile?.ownerName ?: "Dr. Arshad Khan") }
    var phoneNumber by remember(currentProfile) { mutableStateOf(currentProfile?.phoneNumber ?: "+92 300 1234567") }
    var whatsappNumber by remember(currentProfile) { mutableStateOf(currentProfile?.whatsappNumber ?: "+92 300 1234567") }
    var email by remember(currentProfile) { mutableStateOf(currentProfile?.email ?: "info@abcmedical.com") }
    var address by remember(currentProfile) { mutableStateOf(currentProfile?.address ?: "Shop #4, Healthcare Plaza, Main Blvd") }
    var city by remember(currentProfile) { mutableStateOf(currentProfile?.city ?: "Lahore") }
    var country by remember(currentProfile) { mutableStateOf(currentProfile?.country ?: "Pakistan") }
    var taxNumber by remember(currentProfile) { mutableStateOf(currentProfile?.taxNumber ?: "NTN-9843210-7") }
    var invoiceHeader by remember(currentProfile) { mutableStateOf(currentProfile?.invoiceHeader ?: "Your Health, Our Priority") }
    var invoiceFooter by remember(currentProfile) { mutableStateOf(currentProfile?.invoiceFooter ?: "Medicines once sold can only be returned within 3 days with original receipt.") }

    val currencies = listOf(
        Pair("PKR — Pakistani Rupee", "Rs."),
        Pair("USD — US Dollar", "$"),
        Pair("EUR — Euro", "€"),
        Pair("GBP — British Pound", "£"),
        Pair("INR — Indian Rupee", "₹"),
        Pair("AED — UAE Dirham", "AED"),
        Pair("SAR — Saudi Riyal", "SAR")
    )
    var selectedCurrencyIndex by remember(currentProfile) {
        val idx = currencies.indexOfFirst { it.first == currentProfile?.currencyName }
        mutableStateOf(if (idx >= 0) idx else 0)
    }
    var currencyExpanded by remember { mutableStateOf(false) }

    val logoPresets = listOf(
        Pair("capsule_cross", "Cross & Capsule"),
        Pair("heartbeat", "Pulse & Heartbeat"),
        Pair("mortar", "Mortar & Pestle"),
        Pair("shield", "Care Shield"),
        Pair("initial", "Store Initial")
    )
    var selectedPreset by remember(currentProfile) { mutableStateOf(currentProfile?.logoPreset ?: "capsule_cross") }

    val brandColors = listOf("#007A55", "#0E7490", "#0284C7", "#059669", "#1D4ED8", "#7C3AED")
    var selectedColor by remember(currentProfile) { mutableStateOf(currentProfile?.logoColorHex ?: "#007A55") }

    var previewFormat by remember { mutableStateOf("PDF") } // PDF or THERMAL

    // Live preview profile
    val previewProfile = remember(
        pharmacyName, ownerName, phoneNumber, whatsappNumber, email, address, city, country, taxNumber, invoiceHeader, invoiceFooter, selectedPreset, selectedColor, selectedCurrencyIndex
    ) {
        val cur = currencies[selectedCurrencyIndex]
        PharmacyProfile(
            pharmacyName = pharmacyName.ifBlank { "ABC Medical Store" },
            ownerName = ownerName,
            phoneNumber = phoneNumber,
            whatsappNumber = whatsappNumber,
            email = email,
            address = address,
            city = city,
            country = country,
            taxNumber = taxNumber,
            currencyName = cur.first,
            currencySymbol = cur.second,
            invoiceHeader = invoiceHeader,
            invoiceFooter = invoiceFooter,
            logoPreset = selectedPreset,
            logoColorHex = selectedColor,
            isSetupCompleted = true
        )
    }

    val sampleInvoice = remember {
        Invoice(
            invoiceId = "INV-000001",
            dateFormatted = "23-Aug-2026",
            customerName = "Ali Khan",
            customerPhone = "+92 321 9876543",
            subtotal = 140.0,
            discount = 0.0,
            tax = 0.0,
            grandTotal = 140.0,
            paidAmount = 140.0,
            balanceAmount = 0.0,
            paymentMethod = "Cash",
            itemsJson = """[{"productId":1,"brandName":"Paracetamol","genericName":"Paracetamol 500mg","dosageForm":"Tablet","unitPrice":70.0,"quantity":2,"totalPrice":140.0}]"""
        )
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) },
        topBar = {
            TopAppBar(
                title = {
                    Text("Settings → Pharmacy Branding", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.titleMedium)
                },
                navigationIcon = {
                    IconButton(onClick = { viewModel.navigateTo(AppScreen.DASHBOARD) }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(
                        onClick = {
                            viewModel.updatePharmacyProfile(previewProfile)
                            coroutineScope.launch {
                                snackbarHostState.showSnackbar("Pharmacy Branding Saved Successfully!")
                            }
                        },
                        modifier = Modifier.testTag("top_save_branding")
                    ) {
                        Icon(Icons.Default.Save, contentDescription = "Save Branding", tint = MaterialTheme.colorScheme.primary)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp)
                .testTag("branding_settings_screen"),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Live Preview Card (Section 12 requirement: "Show a live preview")
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(14.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Live Invoice & Brand Preview",
                            style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        // Format Switcher
                        Row(
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(MaterialTheme.colorScheme.surfaceVariant)
                                .padding(2.dp)
                        ) {
                            Text(
                                text = "PDF Layout",
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (previewFormat == "PDF") MaterialTheme.colorScheme.primary else Color.Transparent)
                                    .clickable { previewFormat = "PDF" }
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                color = if (previewFormat == "PDF") Color.White else Color.Black,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Thermal 58mm",
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(if (previewFormat == "THERMAL") MaterialTheme.colorScheme.primary else Color.Transparent)
                                    .clickable { previewFormat = "THERMAL" }
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                color = if (previewFormat == "THERMAL") Color.White else Color.Black,
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(340.dp)
                            .verticalScroll(rememberScrollState()),
                        contentAlignment = Alignment.Center
                    ) {
                        if (previewFormat == "PDF") {
                            PdfInvoiceView(invoice = sampleInvoice, profile = previewProfile)
                        } else {
                            ThermalReceiptView(invoice = sampleInvoice, profile = previewProfile)
                        }
                    }
                }
            }

            // Logo Preset & Color Picker Card
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "Store Logo & Brand Identity",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                    )

                    PharmacyCustomLogo(
                        size = 56.dp,
                        preset = selectedPreset,
                        colorHex = selectedColor,
                        pharmacyNameInitial = pharmacyName
                    )

                    // Logo presets
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.Center
                    ) {
                        logoPresets.forEach { (presetKey, label) ->
                            val isSelected = selectedPreset == presetKey
                            Box(
                                modifier = Modifier
                                    .padding(horizontal = 4.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(
                                        if (isSelected) MaterialTheme.colorScheme.primaryContainer
                                        else MaterialTheme.colorScheme.surfaceVariant
                                    )
                                    .clickable { selectedPreset = presetKey }
                                    .padding(horizontal = 8.dp, vertical = 6.dp)
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall.copy(
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
                                    ),
                                    color = if (isSelected) MaterialTheme.colorScheme.onPrimaryContainer
                                    else MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }

                    // Brand colors
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        brandColors.forEach { colorHex ->
                            val isSelected = selectedColor == colorHex
                            Box(
                                modifier = Modifier
                                    .size(32.dp)
                                    .clip(CircleShape)
                                    .background(Color(android.graphics.Color.parseColor(colorHex)))
                                    .clickable { selectedColor = colorHex }
                                    .then(
                                        if (isSelected) Modifier.border(2.5.dp, MaterialTheme.colorScheme.onSurface, CircleShape)
                                        else Modifier
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                if (isSelected) {
                                    Icon(
                                        imageVector = Icons.Default.Check,
                                        contentDescription = null,
                                        tint = Color.White,
                                        modifier = Modifier.size(16.dp)
                                    )
                                }
                            }
                        }
                    }

                    // Upload Logo & Reset buttons (Section 12)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = {
                                selectedPreset = "capsule_cross"
                                selectedColor = "#007A55"
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(Icons.Default.RestartAlt, null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Remove Logo")
                        }

                        Button(
                            onClick = {
                                // Cycle to next logo preset
                                val currentIdx = logoPresets.indexOfFirst { it.first == selectedPreset }
                                val nextIdx = (currentIdx + 1) % logoPresets.size
                                selectedPreset = logoPresets[nextIdx].first
                            },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(8.dp)
                        ) {
                            Icon(Icons.Default.Image, null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Upload / Change")
                        }
                    }
                }
            }

            // Editable Text Fields
            OutlinedTextField(
                value = pharmacyName,
                onValueChange = { pharmacyName = it },
                label = { Text("Pharmacy / Medical Store Name") },
                leadingIcon = { Icon(Icons.Default.Business, null) },
                modifier = Modifier.fillMaxWidth().testTag("branding_pharmacy_name"),
                singleLine = true
            )

            OutlinedTextField(
                value = ownerName,
                onValueChange = { ownerName = it },
                label = { Text("Owner / Pharmacist In-Charge") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("Phone") },
                    leadingIcon = { Icon(Icons.Default.Phone, null) },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = whatsappNumber,
                    onValueChange = { whatsappNumber = it },
                    label = { Text("WhatsApp") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email") },
                leadingIcon = { Icon(Icons.Default.Email, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Store Address") },
                leadingIcon = { Icon(Icons.Default.LocationOn, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("City") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
                OutlinedTextField(
                    value = country,
                    onValueChange = { country = it },
                    label = { Text("Country") },
                    modifier = Modifier.weight(1f),
                    singleLine = true
                )
            }

            OutlinedTextField(
                value = taxNumber,
                onValueChange = { taxNumber = it },
                label = { Text("Tax / Drug License Number") },
                leadingIcon = { Icon(Icons.Default.Receipt, null) },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            OutlinedTextField(
                value = invoiceHeader,
                onValueChange = { invoiceHeader = it },
                label = { Text("Invoice Header Slogan") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = invoiceFooter,
                onValueChange = { invoiceFooter = it },
                label = { Text("Invoice Footer Return Policy / Terms") },
                modifier = Modifier.fillMaxWidth()
            )

            // Currency Selector
            ExposedDropdownMenuBox(
                expanded = currencyExpanded,
                onExpandedChange = { currencyExpanded = !currencyExpanded }
            ) {
                OutlinedTextField(
                    value = "${currencies[selectedCurrencyIndex].first} (${currencies[selectedCurrencyIndex].second})",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Currency") },
                    leadingIcon = { Icon(Icons.Default.Payments, null) },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = currencyExpanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    shape = RoundedCornerShape(10.dp)
                )

                ExposedDropdownMenu(
                    expanded = currencyExpanded,
                    onDismissRequest = { currencyExpanded = false }
                ) {
                    currencies.forEachIndexed { index, (curName, curSymbol) ->
                        DropdownMenuItem(
                            text = { Text("$curName ($curSymbol)") },
                            onClick = {
                                selectedCurrencyIndex = index
                                currencyExpanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Save Branding Button (Section 12)
            Button(
                onClick = {
                    viewModel.updatePharmacyProfile(previewProfile)
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("Pharmacy Branding Saved Successfully!")
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(52.dp)
                    .testTag("save_branding_button"),
                shape = RoundedCornerShape(12.dp)
            ) {
                Icon(Icons.Default.Save, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Save Branding", fontWeight = FontWeight.Bold, fontSize = 16.sp)
            }

            Spacer(modifier = Modifier.height(30.dp))
        }
    }
}
