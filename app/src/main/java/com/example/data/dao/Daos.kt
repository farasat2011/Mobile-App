package com.example.data.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.data.entity.Customer
import com.example.data.entity.Invoice
import com.example.data.entity.PharmacyProfile
import com.example.data.entity.Product
import com.example.data.entity.Supplier
import com.example.data.entity.UserAccount
import kotlinx.coroutines.flow.Flow

@Dao
interface PharmacyDao {
    @Query("SELECT * FROM pharmacy_profile WHERE id = 1 LIMIT 1")
    fun getPharmacyProfile(): Flow<PharmacyProfile?>

    @Query("SELECT * FROM pharmacy_profile WHERE id = 1 LIMIT 1")
    suspend fun getPharmacyProfileSync(): PharmacyProfile?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun savePharmacyProfile(profile: PharmacyProfile)

    @Query("SELECT * FROM user_account WHERE isLoggedIn = 1 LIMIT 1")
    fun getActiveUser(): Flow<UserAccount?>

    @Query("SELECT * FROM user_account WHERE username = :username LIMIT 1")
    suspend fun getUserByUsername(username: String): UserAccount?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveUser(user: UserAccount)

    @Query("UPDATE user_account SET isLoggedIn = 0")
    suspend fun logoutAll()

    @Query("UPDATE user_account SET isLoggedIn = 1 WHERE username = :username")
    suspend fun setLoggedIn(username: String)

    // Products
    @Query("SELECT * FROM products ORDER BY brandName ASC")
    fun getAllProducts(): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE stockQuantity <= minStockAlert")
    fun getLowStockProducts(): Flow<List<Product>>

    @Query("SELECT * FROM products WHERE id = :id LIMIT 1")
    suspend fun getProductById(id: Int): Product?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProducts(products: List<Product>)

    @Update
    suspend fun updateProduct(product: Product)

    @Delete
    suspend fun deleteProduct(product: Product)

    // Invoices
    @Query("SELECT * FROM invoices ORDER BY timestamp DESC")
    fun getAllInvoices(): Flow<List<Invoice>>

    @Query("SELECT * FROM invoices WHERE invoiceId = :invoiceId LIMIT 1")
    suspend fun getInvoiceById(invoiceId: String): Invoice?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertInvoice(invoice: Invoice)

    @Query("SELECT COUNT(*) FROM invoices")
    suspend fun getInvoiceCount(): Int

    // Customers
    @Query("SELECT * FROM customers ORDER BY name ASC")
    fun getAllCustomers(): Flow<List<Customer>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomer(customer: Customer)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCustomers(customers: List<Customer>)

    // Suppliers
    @Query("SELECT * FROM suppliers ORDER BY name ASC")
    fun getAllSuppliers(): Flow<List<Supplier>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSupplier(supplier: Supplier)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSuppliers(suppliers: List<Supplier>)
}
