package com.example.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pharmacy_profile")
data class PharmacyProfile(
    @PrimaryKey val id: Int = 1,
    val pharmacyName: String = "ABC Medical Store",
    val ownerName: String = "Dr. Arshad Khan",
    val phoneNumber: String = "+92 300 1234567",
    val whatsappNumber: String = "+92 300 1234567",
    val email: String = "info@abcmedical.com",
    val address: String = "Shop #4, Healthcare Plaza, Main Blvd",
    val city: String = "Lahore",
    val country: String = "Pakistan",
    val taxNumber: String = "NTN-9843210-7",
    val currencyName: String = "PKR — Pakistani Rupee",
    val currencySymbol: String = "Rs.",
    val invoiceHeader: String = "Your Health, Our Priority",
    val invoiceFooter: String = "Medicines once sold can only be returned within 3 days with original receipt.",
    val logoPreset: String = "capsule_cross",
    val logoColorHex: String = "#007A55",
    val isSetupCompleted: Boolean = true
)

@Entity(tableName = "user_account")
data class UserAccount(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val username: String = "admin",
    val passwordHash: String = "admin123",
    val fullName: String = "Admin Pharmacist",
    val role: String = "Administrator",
    val isLoggedIn: Boolean = true
)

@Entity(tableName = "products")
data class Product(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val brandName: String,
    val genericName: String,
    val category: String,
    val dosageForm: String, // Tablet, Capsule, Syrup, Injection, Ointment, Drops
    val batchNumber: String,
    val expiryDate: String,
    val purchasePrice: Double,
    val retailPrice: Double,
    val stockQuantity: Int,
    val minStockAlert: Int = 10,
    val barcode: String = ""
)

@Entity(tableName = "invoices")
data class Invoice(
    @PrimaryKey val invoiceId: String,
    val timestamp: Long = System.currentTimeMillis(),
    val dateFormatted: String,
    val customerName: String,
    val customerPhone: String = "",
    val subtotal: Double,
    val discount: Double = 0.0,
    val tax: Double = 0.0,
    val grandTotal: Double,
    val paidAmount: Double,
    val balanceAmount: Double = 0.0,
    val paymentMethod: String = "Cash", // Cash, Card, Credit / Ledger
    val itemsJson: String // serialized JSON list of InvoiceItem
)

data class InvoiceItem(
    val productId: Int,
    val brandName: String,
    val genericName: String,
    val dosageForm: String,
    val unitPrice: Double,
    val quantity: Int,
    val totalPrice: Double
)

@Entity(tableName = "customers")
data class Customer(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val phone: String,
    val address: String = "",
    val totalPurchases: Double = 0.0,
    val balanceOwed: Double = 0.0
)

@Entity(tableName = "suppliers")
data class Supplier(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val company: String,
    val phone: String,
    val balanceOwed: Double = 0.0
)
