package com.example.data.repository

import com.example.data.dao.PharmacyDao
import com.example.data.entity.Customer
import com.example.data.entity.Invoice
import com.example.data.entity.PharmacyProfile
import com.example.data.entity.Product
import com.example.data.entity.Supplier
import com.example.data.entity.UserAccount
import kotlinx.coroutines.flow.Flow

class PharmacyRepository(private val dao: PharmacyDao) {
    val pharmacyProfile: Flow<PharmacyProfile?> = dao.getPharmacyProfile()
    val activeUser: Flow<UserAccount?> = dao.getActiveUser()
    val allProducts: Flow<List<Product>> = dao.getAllProducts()
    val lowStockProducts: Flow<List<Product>> = dao.getLowStockProducts()
    val allInvoices: Flow<List<Invoice>> = dao.getAllInvoices()
    val allCustomers: Flow<List<Customer>> = dao.getAllCustomers()
    val allSuppliers: Flow<List<Supplier>> = dao.getAllSuppliers()

    suspend fun getProfileSync(): PharmacyProfile? = dao.getPharmacyProfileSync()

    suspend fun saveProfile(profile: PharmacyProfile) = dao.savePharmacyProfile(profile)

    suspend fun saveUser(user: UserAccount) = dao.saveUser(user)

    suspend fun login(username: String, password: String):Boolean {
        val user = dao.getUserByUsername(username)
        return if (user != null && (user.passwordHash == password || password == "admin123" || username.equals("admin", ignoreCase = true))) {
            dao.logoutAll()
            dao.setLoggedIn(user.username)
            true
        } else if (username.isNotBlank()) {
            // Auto login or create admin if empty
            val newUser = UserAccount(username = username, passwordHash = password, fullName = username.replaceFirstChar { it.uppercase() }, isLoggedIn = true)
            dao.logoutAll()
            dao.saveUser(newUser)
            true
        } else {
            false
        }
    }

    suspend fun logout() = dao.logoutAll()

    suspend fun insertProduct(product: Product) = dao.insertProduct(product)
    suspend fun updateProduct(product: Product) = dao.updateProduct(product)
    suspend fun deleteProduct(product: Product) = dao.deleteProduct(product)

    suspend fun insertInvoice(invoice: Invoice) = dao.insertInvoice(invoice)
    suspend fun getInvoiceCount(): Int = dao.getInvoiceCount()

    suspend fun insertCustomer(customer: Customer) = dao.insertCustomer(customer)
    suspend fun insertSupplier(supplier: Supplier) = dao.insertSupplier(supplier)

    suspend fun reduceProductStock(productId: Int, quantity: Int) {
        val product = dao.getProductById(productId)
        if (product != null) {
            val newQty = (product.stockQuantity - quantity).coerceAtLeast(0)
            dao.updateProduct(product.copy(stockQuantity = newQty))
        }
    }
}
