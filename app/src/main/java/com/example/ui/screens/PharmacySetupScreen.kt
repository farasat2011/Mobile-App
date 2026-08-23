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
import androidx.compose.material.icons.filled.Business
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payments
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Receipt
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.entity.PharmacyProfile
import com.example.ui.components.LogoVariant
import com.example.ui.components.PharmacyCustomLogo
import com.example.ui.components.PharmaLogo
import com.example.ui.viewmodel.PharmacyViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PharmacySetupScreen(
    viewModel: PharmacyViewModel,
    modifier: Modifier = Modifier
) {
    val currentProfile by viewModel.pharmacyProfile.collectAsState()

    var pharmacyName by remember(currentProfile) { mutableStateOf(currentProfile?.pharmacyName ?: "ABC Medical Store") }
    var ownerName by remember(currentProfile) { mutableStateOf(currentProfile?.ownerName ?: "Dr. Arshad Khan") }
    var phoneNumber by remember(currentProfile) { mutableStateOf(currentProfile?.phoneNumber ?: "+92 300 1234567") }
    var whatsappNumber by remember(currentProfile) { mutableStateOf(currentProfile?.whatsappNumber ?: "+92 300 1234567") }
    var email by remember(currentProfile) { mutableStateOf(currentProfile?.email ?: "info@abcmedical.com") }
    var address by remember(currentProfile) { mutableStateOf(currentProfile?.address ?: "Shop #4, Healthcare Plaza, Main Blvd") }
    var city by remember(currentProfile) { mutableStateOf(currentProfile?.city ?: "Lahore") }
    var country by remember(currentProfile) { mutableStateOf(currentProfile?.country ?: "Pakistan") }
    var taxNumber by remember(currentProfile) { mutableStateOf(currentProfile?.taxNumber ?: "NTN-9843210-7") }

    val currencies = listOf(
        Pair("PKR — Pakistani Rupee", "Rs."),
        Pair("USD — US Dollar", "$"),
        Pair("EUR — Euro", "€"),
        Pair("GBP — British Pound", "£"),
        Pair("INR — Indian Rupee", "₹"),
        Pair("AED — UAE Dirham", "AED"),
        Pair("SAR — Saudi Riyal", "SAR")
    )
    var selectedCurrencyIndex by remember { mutableStateOf(0) }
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

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    PharmaLogo(variant = LogoVariant.CARD_COMPACT)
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
                .padding(20.dp)
                .testTag("pharmacy_setup_screen"),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            // Header Info
            Column {
                Text(
                    text = "Pharmacy Setup & Identity",
                    style = MaterialTheme.typography.headlineSmall.copy(fontWeight = FontWeight.Bold),
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Configure your store information and invoice branding",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }

            // Live Logo & Brand Identity Preview Card
            Card(
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Store Logo & Theme",
                        style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    PharmacyCustomLogo(
                        size = 64.dp,
                        preset = selectedPreset,
                        colorHex = selectedColor,
                        pharmacyNameInitial = pharmacyName
                    )

                    Spacer(modifier = Modifier.height(6.dp))

                    Text(
                        text = pharmacyName.ifBlank { "Your Pharmacy Name" },
                        style = MaterialTheme.typography.titleSmall.copy(fontWeight = FontWeight.Bold),
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Preset Selector Pills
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

                    Spacer(modifier = Modifier.height(10.dp))

                    // Brand Colors Row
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
                }
            }

            // Input Fields
            OutlinedTextField(
                value = pharmacyName,
                onValueChange = { pharmacyName = it },
                label = { Text("Pharmacy / Medical Store Name *") },
                leadingIcon = { Icon(Icons.Default.Business, null) },
                modifier = Modifier.fillMaxWidth().testTag("setup_pharmacy_name"),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
            )

            OutlinedTextField(
                value = ownerName,
                onValueChange = { ownerName = it },
                label = { Text("Owner / Pharmacist Name") },
                leadingIcon = { Icon(Icons.Default.Person, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = phoneNumber,
                    onValueChange = { phoneNumber = it },
                    label = { Text("Phone Number") },
                    leadingIcon = { Icon(Icons.Default.Phone, null) },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                OutlinedTextField(
                    value = whatsappNumber,
                    onValueChange = { whatsappNumber = it },
                    label = { Text("WhatsApp Number") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )
            }

            OutlinedTextField(
                value = email,
                onValueChange = { email = it },
                label = { Text("Email Address") },
                leadingIcon = { Icon(Icons.Default.Email, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
            )

            OutlinedTextField(
                value = address,
                onValueChange = { address = it },
                label = { Text("Street Address / Plaza / Shop #") },
                leadingIcon = { Icon(Icons.Default.LocationOn, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedTextField(
                    value = city,
                    onValueChange = { city = it },
                    label = { Text("City") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )

                OutlinedTextField(
                    value = country,
                    onValueChange = { country = it },
                    label = { Text("Country") },
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(10.dp),
                    singleLine = true
                )
            }

            OutlinedTextField(
                value = taxNumber,
                onValueChange = { taxNumber = it },
                label = { Text("Tax / Drug License / NTN Number") },
                leadingIcon = { Icon(Icons.Default.Receipt, null) },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(10.dp),
                singleLine = true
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
                    label = { Text("Base Currency (Default: PKR — Rs.)") },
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

            // Save & Continue Button
            Button(
                onClick = {
                    val cur = currencies[selectedCurrencyIndex]
                    val updated = (currentProfile ?: PharmacyProfile()).copy(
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
                        logoPreset = selectedPreset,
                        logoColorHex = selectedColor,
                        isSetupCompleted = true
                    )
                    viewModel.completePharmacySetup(updated)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .testTag("save_pharmacy_setup_button"),
                shape = RoundedCornerShape(14.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Icon(Icons.Default.CheckCircle, null)
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Save Pharmacy & Launch POS",
                    style = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Bold)
                )
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
