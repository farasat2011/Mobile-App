package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.data.dao.PharmacyDao
import com.example.data.entity.Customer
import com.example.data.entity.Invoice
import com.example.data.entity.PharmacyProfile
import com.example.data.entity.Product
import com.example.data.entity.Supplier
import com.example.data.entity.UserAccount
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(
    entities = [
        PharmacyProfile::class,
        UserAccount::class,
        Product::class,
        Invoice::class,
        Customer::class,
        Supplier::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun pharmacyDao(): PharmacyDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "pharma_manager.db"
                )
                .fallbackToDestructiveMigration()
                .addCallback(DatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }

        private class DatabaseCallback(
            private val scope: CoroutineScope
        ) : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                INSTANCE?.let { database ->
                    scope.launch(Dispatchers.IO) {
                        populateInitialData(database.pharmacyDao())
                    }
                }
            }
        }

        suspend fun populateInitialData(dao: PharmacyDao) {
            // Default Pharmacy Profile
            dao.savePharmacyProfile(
                PharmacyProfile(
                    id = 1,
                    pharmacyName = "ABC Medical Store",
                    ownerName = "Dr. Arshad Khan",
                    phoneNumber = "+92 300 1234567",
                    whatsappNumber = "+92 300 1234567",
                    email = "info@abcmedical.com",
                    address = "Shop #4, Healthcare Plaza, Main Blvd",
                    city = "Lahore",
                    country = "Pakistan",
                    taxNumber = "NTN-9843210-7",
                    currencyName = "PKR — Pakistani Rupee",
                    currencySymbol = "Rs.",
                    invoiceHeader = "Your Health, Our Priority",
                    invoiceFooter = "Medicines once sold can only be returned within 3 days with original receipt.",
                    logoPreset = "capsule_cross",
                    logoColorHex = "#007A55",
                    isSetupCompleted = true
                )
            )

            // Default User
            dao.saveUser(
                UserAccount(
                    id = 1,
                    username = "admin",
                    passwordHash = "admin123",
                    fullName = "Dr. Arshad Khan (Pharm-D)",
                    role = "Administrator",
                    isLoggedIn = true
                )
            )

            // Initial Products
            val sampleProducts = listOf(
                Product(
                    brandName = "Panadol 500mg",
                    genericName = "Paracetamol",
                    category = "Analgesic & Antipyretic",
                    dosageForm = "Tablet",
                    batchNumber = "BN-2026-P01",
                    expiryDate = "11/2027",
                    purchasePrice = 55.0,
                    retailPrice = 70.0,
                    stockQuantity = 120,
                    minStockAlert = 20,
                    barcode = "89640001001"
                ),
                Product(
                    brandName = "Paracetamol Syrup",
                    genericName = "Paracetamol 120mg/5ml",
                    category = "Pediatric Care",
                    dosageForm = "Syrup",
                    batchNumber = "BN-2026-P02",
                    expiryDate = "08/2027",
                    purchasePrice = 110.0,
                    retailPrice = 140.0,
                    stockQuantity = 45,
                    minStockAlert = 15,
                    barcode = "89640001002"
                ),
                Product(
                    brandName = "Augmentin 625mg",
                    genericName = "Amoxicillin + Clavulanic Acid",
                    category = "Antibiotic",
                    dosageForm = "Tablet",
                    batchNumber = "BN-2026-A10",
                    expiryDate = "04/2027",
                    purchasePrice = 280.0,
                    retailPrice = 340.0,
                    stockQuantity = 50,
                    minStockAlert = 10,
                    barcode = "89640001003"
                ),
                Product(
                    brandName = "Brufen 400mg",
                    genericName = "Ibuprofen",
                    category = "Anti-inflammatory",
                    dosageForm = "Tablet",
                    batchNumber = "BN-2026-B05",
                    expiryDate = "09/2028",
                    purchasePrice = 60.0,
                    retailPrice = 85.0,
                    stockQuantity = 80,
                    minStockAlert = 20,
                    barcode = "89640001004"
                ),
                Product(
                    brandName = "Risek 20mg",
                    genericName = "Omeprazole",
                    category = "Antacid / PPI",
                    dosageForm = "Capsule",
                    batchNumber = "BN-2026-R12",
                    expiryDate = "01/2028",
                    purchasePrice = 210.0,
                    retailPrice = 260.0,
                    stockQuantity = 8, // low stock trigger
                    minStockAlert = 15,
                    barcode = "89640001005"
                ),
                Product(
                    brandName = "Disprin 300mg",
                    genericName = "Soluble Aspirin",
                    category = "Analgesic",
                    dosageForm = "Tablet",
                    batchNumber = "BN-2026-D03",
                    expiryDate = "12/2027",
                    purchasePrice = 30.0,
                    retailPrice = 45.0,
                    stockQuantity = 95,
                    minStockAlert = 20,
                    barcode = "89640001006"
                ),
                Product(
                    brandName = "Cranmax Sachet",
                    genericName = "Cranberry Extract",
                    category = "Nutraceutical",
                    dosageForm = "Sachet",
                    batchNumber = "BN-2026-C08",
                    expiryDate = "06/2028",
                    purchasePrice = 450.0,
                    retailPrice = 550.0,
                    stockQuantity = 30,
                    minStockAlert = 10,
                    barcode = "89640001007"
                ),
                Product(
                    brandName = "Cac 1000 Plus",
                    genericName = "Calcium + Vitamin C + D3",
                    category = "Supplement",
                    dosageForm = "Effervescent Tablet",
                    batchNumber = "BN-2026-C15",
                    expiryDate = "10/2027",
                    purchasePrice = 290.0,
                    retailPrice = 360.0,
                    stockQuantity = 5, // low stock
                    minStockAlert = 12,
                    barcode = "89640001008"
                )
            )
            dao.insertProducts(sampleProducts)

            // Initial Customers
            val sampleCustomers = listOf(
                Customer(name = "Ali Khan", phone = "+92 321 9876543", address = "House 12, St 4, Cantt", totalPurchases = 4200.0, balanceOwed = 0.0),
                Customer(name = "Fatima Tariq", phone = "+92 333 4567890", address = "Gulberg III", totalPurchases = 1850.0, balanceOwed = 250.0),
                Customer(name = "Mohammad Usman", phone = "+92 301 7654321", address = "DHA Phase 5", totalPurchases = 7600.0, balanceOwed = 0.0),
                Customer(name = "Walk-in Customer", phone = "—", address = "Cash Counter", totalPurchases = 15000.0, balanceOwed = 0.0)
            )
            dao.insertCustomers(sampleCustomers)

            // Initial Suppliers
            val sampleSuppliers = listOf(
                Supplier(name = "GlaxoSmithKline Dist.", company = "GSK Distribution Ltd", phone = "+92 42 111 475 475", balanceOwed = 0.0),
                Supplier(name = "Getz Pharma Supply", company = "Getz Pharma Logistics", phone = "+92 42 357 8900", balanceOwed = 12500.0),
                Supplier(name = "Abbott Laboratories", company = "Abbott Health Supply", phone = "+92 42 358 1122", balanceOwed = 0.0)
            )
            dao.insertSuppliers(sampleSuppliers)

            // Sample Historical Invoices
            val sampleInvoices = listOf(
                Invoice(
                    invoiceId = "INV-000001",
                    timestamp = System.currentTimeMillis() - 86400000,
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
                    itemsJson = """[{"productId":2,"brandName":"Paracetamol Syrup","genericName":"Paracetamol 120mg/5ml","dosageForm":"Syrup","unitPrice":140.0,"quantity":1,"totalPrice":140.0}]"""
                ),
                Invoice(
                    invoiceId = "INV-000002",
                    timestamp = System.currentTimeMillis() - 43200000,
                    dateFormatted = "23-Aug-2026",
                    customerName = "Fatima Tariq",
                    customerPhone = "+92 333 4567890",
                    subtotal = 410.0,
                    discount = 10.0,
                    tax = 0.0,
                    grandTotal = 400.0,
                    paidAmount = 400.0,
                    balanceAmount = 0.0,
                    paymentMethod = "Cash",
                    itemsJson = """[{"productId":1,"brandName":"Panadol 500mg","genericName":"Paracetamol","dosageForm":"Tablet","unitPrice":70.0,"quantity":2,"totalPrice":140.0},{"productId":5,"brandName":"Risek 20mg","genericName":"Omeprazole","dosageForm":"Capsule","unitPrice":260.0,"quantity":1,"totalPrice":260.0}]"""
                )
            )
            for (inv in sampleInvoices) {
                dao.insertInvoice(inv)
            }
        }
    }
}
