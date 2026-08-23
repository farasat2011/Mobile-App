package com.example.ui.viewmodel

import android.app.Application
import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.database.AppDatabase
import com.example.data.entity.Customer
import com.example.data.entity.Invoice
import com.example.data.entity.PharmacyProfile
import com.example.data.entity.Product
import com.example.data.entity.Supplier
import com.example.data.entity.UserAccount
import com.example.data.repository.PharmacyRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

enum class AppScreen {
    SPLASH,
    WELCOME,
    PHARMACY_SETUP,
    LOGIN,
    DASHBOARD,
    POS_SALE,
    INVENTORY,
    INVOICES,
    CUSTOMERS,
    SUPPLIERS,
    REPORTS,
    BRANDING_SETTINGS,
    ABOUT
}

data class CartItem(
    val product: Product,
    val quantity: Int = 1
) {
    val totalPrice: Double get() = product.retailPrice * quantity
}

class PharmacyViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application, viewModelScope)
    private val repository = PharmacyRepository(database.pharmacyDao())

    val pharmacyProfile: StateFlow<PharmacyProfile?> = repository.pharmacyProfile
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val activeUser: StateFlow<UserAccount?> = repository.activeUser
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), null)

    val products: StateFlow<List<Product>> = repository.allProducts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val lowStockProducts: StateFlow<List<Product>> = repository.lowStockProducts
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val invoices: StateFlow<List<Invoice>> = repository.allInvoices
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val customers: StateFlow<List<Customer>> = repository.allCustomers
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val suppliers: StateFlow<List<Supplier>> = repository.allSuppliers
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Navigation & Screen State
    private val _currentScreen = MutableStateFlow(AppScreen.SPLASH)
    val currentScreen: StateFlow<AppScreen> = _currentScreen.asStateFlow()

    // Splash progress & step info
    private val _splashStep = MutableStateFlow("Initializing local database...")
    val splashStep: StateFlow<String> = _splashStep.asStateFlow()

    // Online / Sync status
    private val _isOnline = MutableStateFlow(true)
    val isOnline: StateFlow<Boolean> = _isOnline.asStateFlow()

    private val _isSyncing = MutableStateFlow(false)
    val isSyncing: StateFlow<Boolean> = _isSyncing.asStateFlow()

    private val _lastSyncTime = MutableStateFlow("Just now")
    val lastSyncTime: StateFlow<String> = _lastSyncTime.asStateFlow()

    // POS Cart State
    private val _cartItems = MutableStateFlow<List<CartItem>>(emptyList())
    val cartItems: StateFlow<List<CartItem>> = _cartItems.asStateFlow()

    private val _selectedCustomer = MutableStateFlow("Walk-in Customer")
    val selectedCustomer: StateFlow<String> = _selectedCustomer.asStateFlow()

    private val _cartDiscount = MutableStateFlow(0.0)
    val cartDiscount: StateFlow<Double> = _cartDiscount.asStateFlow()

    private val _paymentMethod = MutableStateFlow("Cash")
    val paymentMethod: StateFlow<String> = _paymentMethod.asStateFlow()

    // Selected Invoice for Modal Detail
    private val _selectedInvoice = MutableStateFlow<Invoice?>(null)
    val selectedInvoice: StateFlow<Invoice?> = _selectedInvoice.asStateFlow()

    // App Startup flow
    init {
        checkConnectivity()
        performStartupSequence()
    }

    private fun checkConnectivity() {
        try {
            val cm = getApplication<Application>().getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
            val network = cm.activeNetwork
            val capabilities = cm.getNetworkCapabilities(network)
            val connected = capabilities != null && (
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
            )
            _isOnline.value = connected
        } catch (e: Exception) {
            _isOnline.value = true // Fallback to online readiness
        }
    }

    fun performStartupSequence() {
        viewModelScope.launch(Dispatchers.IO) {
            _splashStep.value = "Initializing local database..."
            delay(400)
            
            // Check if profile exists, if not initialize default
            val profile = repository.getProfileSync()
            if (profile == null) {
                AppDatabase.populateInitialData(database.pharmacyDao())
            }

            _splashStep.value = "Checking authentication & session..."
            delay(350)

            _splashStep.value = "Checking network & cloud sync..."
            checkConnectivity()
            delay(300)

            _splashStep.value = "Ready. Loading workspace..."
            delay(200)

            val currentProfile = repository.getProfileSync()
            if (currentProfile == null || !currentProfile.isSetupCompleted) {
                _currentScreen.value = AppScreen.WELCOME
            } else {
                _currentScreen.value = AppScreen.DASHBOARD
            }
        }
    }

    fun navigateTo(screen: AppScreen) {
        _currentScreen.value = screen
    }

    fun selectInvoice(invoice: Invoice?) {
        _selectedInvoice.value = invoice
    }

    fun updatePharmacyProfile(updated: PharmacyProfile) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.saveProfile(updated)
        }
    }

    fun completePharmacySetup(profile: PharmacyProfile) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.saveProfile(profile.copy(isSetupCompleted = true))
            _currentScreen.value = AppScreen.DASHBOARD
        }
    }

    fun login(username: String, pass: String, onSuccess: () -> Unit, onError: (String) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val success = repository.login(username, pass)
            if (success) {
                _currentScreen.value = AppScreen.DASHBOARD
                onSuccess()
            } else {
                onError("Invalid username or password")
            }
        }
    }

    fun logout() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.logout()
            _currentScreen.value = AppScreen.LOGIN
        }
    }

    // POS Cart Operations
    fun addToCart(product: Product) {
        val current = _cartItems.value.toMutableList()
        val index = current.indexOfFirst { it.product.id == product.id }
        if (index >= 0) {
            val item = current[index]
            if (item.quantity < product.stockQuantity) {
                current[index] = item.copy(quantity = item.quantity + 1)
            }
        } else {
            if (product.stockQuantity > 0) {
                current.add(CartItem(product = product, quantity = 1))
            }
        }
        _cartItems.value = current
    }

    fun updateCartQuantity(productId: Int, qty: Int) {
        val current = _cartItems.value.toMutableList()
        val index = current.indexOfFirst { it.product.id == productId }
        if (index >= 0) {
            if (qty <= 0) {
                current.removeAt(index)
            } else {
                val max = current[index].product.stockQuantity
                current[index] = current[index].copy(quantity = qty.coerceAtMost(max))
            }
            _cartItems.value = current
        }
    }

    fun removeFromCart(productId: Int) {
        _cartItems.value = _cartItems.value.filter { it.product.id != productId }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
        _cartDiscount.value = 0.0
    }

    fun setCustomer(name: String) {
        _selectedCustomer.value = name
    }

    fun setDiscount(discount: Double) {
        _cartDiscount.value = discount
    }

    fun setPaymentMethod(method: String) {
        _paymentMethod.value = method
    }

    fun checkout(paidAmount: Double, onComplete: (Invoice) -> Unit) {
        viewModelScope.launch(Dispatchers.IO) {
            val items = _cartItems.value
            if (items.isEmpty()) return@launch

            val count = repository.getInvoiceCount() + 1
            val invoiceNumber = "INV-${count.toString().padStart(6, '0')}"
            val subtotal = items.sumOf { it.totalPrice }
            val discount = _cartDiscount.value
            val grandTotal = (subtotal - discount).coerceAtLeast(0.0)
            val balance = (grandTotal - paidAmount).coerceAtLeast(0.0)
            val dateFormat = SimpleDateFormat("dd-MMM-yyyy", Locale.getDefault()).format(Date())

            val jsonArray = JSONArray()
            items.forEach { item ->
                val obj = JSONObject().apply {
                    put("productId", item.product.id)
                    put("brandName", item.product.brandName)
                    put("genericName", item.product.genericName)
                    put("dosageForm", item.product.dosageForm)
                    put("unitPrice", item.product.retailPrice)
                    put("quantity", item.quantity)
                    put("totalPrice", item.totalPrice)
                }
                jsonArray.put(obj)
                // update stock
                repository.reduceProductStock(item.product.id, item.quantity)
            }

            val invoice = Invoice(
                invoiceId = invoiceNumber,
                timestamp = System.currentTimeMillis(),
                dateFormatted = dateFormat,
                customerName = _selectedCustomer.value,
                subtotal = subtotal,
                discount = discount,
                tax = 0.0,
                grandTotal = grandTotal,
                paidAmount = paidAmount,
                balanceAmount = balance,
                paymentMethod = _paymentMethod.value,
                itemsJson = jsonArray.toString()
            )

            repository.insertInvoice(invoice)
            clearCart()
            _selectedInvoice.value = invoice
            onComplete(invoice)
        }
    }

    // Product CRUD
    fun saveProduct(product: Product) {
        viewModelScope.launch(Dispatchers.IO) {
            if (product.id == 0) {
                repository.insertProduct(product)
            } else {
                repository.updateProduct(product)
            }
        }
    }

    fun deleteProduct(product: Product) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.deleteProduct(product)
        }
    }

    // Customer & Supplier CRUD
    fun addCustomer(customer: Customer) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertCustomer(customer)
        }
    }

    fun addSupplier(supplier: Supplier) {
        viewModelScope.launch(Dispatchers.IO) {
            repository.insertSupplier(supplier)
        }
    }

    fun triggerSync() {
        viewModelScope.launch {
            _isSyncing.value = true
            delay(1200)
            _isSyncing.value = false
            _lastSyncTime.value = SimpleDateFormat("HH:mm", Locale.getDefault()).format(Date())
        }
    }

    fun toggleOnlineMode() {
        _isOnline.value = !_isOnline.value
    }
}
