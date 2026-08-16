package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.AppDatabase
import com.example.data.local.OrderRepository
import com.example.data.model.OrderEntity
import com.example.data.model.OrderStatus
import com.example.data.model.PackageCatalog
import com.example.data.model.PaymentType
import com.example.data.model.TopUpPackage
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.random.Random

data class UserAccount(
    val phoneNumber: String = "01712345678",
    val isLoggedIn: Boolean = false,
    val rewardCoins: Int = 120,
    val savedUids: List<String> = listOf("1894520931", "2489012354")
)

class TopUpViewModel(application: Application) : AndroidViewModel(application) {
    private val repository: OrderRepository

    init {
        val db = AppDatabase.getDatabase(application)
        repository = OrderRepository(db.orderDao())
        seedInitialOrders()
    }

    val ordersList: StateFlow<List<OrderEntity>> = repository.allOrders
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Player UID & Verification State
    private val _uidInput = MutableStateFlow("1894520931")
    val uidInput = _uidInput.asStateFlow()

    private val _isVerifying = MutableStateFlow(false)
    val isVerifying = _isVerifying.asStateFlow()

    private val _verifiedPlayerName = MutableStateFlow<String?>("⚡ BD_SniperKing_71")
    val verifiedPlayerName = _verifiedPlayerName.asStateFlow()

    private val _verifiedPlayerLevel = MutableStateFlow<Int?>(68)
    val verifiedPlayerLevel = _verifiedPlayerLevel.asStateFlow()

    private val _verificationError = MutableStateFlow<String?>(null)
    val verificationError = _verificationError.asStateFlow()

    // Selection
    private val _selectedPackage = MutableStateFlow<TopUpPackage>(PackageCatalog.diamondPackages[2]) // 115 Diamonds
    val selectedPackage = _selectedPackage.asStateFlow()

    private val _selectedPaymentType = MutableStateFlow(PaymentType.BKASH)
    val selectedPaymentType = _selectedPaymentType.asStateFlow()

    private val _senderPhone = MutableStateFlow("01712345678")
    val senderPhone = _senderPhone.asStateFlow()

    private val _trxId = MutableStateFlow("")
    val trxId = _trxId.asStateFlow()

    // Order Placement & Dialogs
    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting = _isSubmitting.asStateFlow()

    private val _lastCreatedOrder = MutableStateFlow<OrderEntity?>(null)
    val lastCreatedOrder = _lastCreatedOrder.asStateFlow()

    private val _showOrderSuccessDialog = MutableStateFlow(false)
    val showOrderSuccessDialog = _showOrderSuccessDialog.asStateFlow()

    // Order Tracking
    private val _trackingInput = MutableStateFlow("")
    val trackingInput = _trackingInput.asStateFlow()

    private val _trackedOrder = MutableStateFlow<OrderEntity?>(null)
    val trackedOrder = _trackedOrder.asStateFlow()

    private val _isTrackingLoading = MutableStateFlow(false)
    val isTrackingLoading = _isTrackingLoading.asStateFlow()

    private val _trackingError = MutableStateFlow<String?>(null)
    val trackingError = _trackingError.asStateFlow()

    // User Profile
    private val _userAccount = MutableStateFlow(UserAccount())
    val userAccount = _userAccount.asStateFlow()

    private val _showLoginDialog = MutableStateFlow(false)
    val showLoginDialog = _showLoginDialog.asStateFlow()

    private val _showSupportDialog = MutableStateFlow(false)
    val showSupportDialog = _showSupportDialog.asStateFlow()

    private val _activeNavTab = MutableStateFlow("home") // "home", "diamonds", "membership", "orders", "login"
    val activeNavTab = _activeNavTab.asStateFlow()

    fun setActiveNavTab(tab: String) {
        _activeNavTab.value = tab
    }

    fun setUidInput(uid: String) {
        _uidInput.value = uid.filter { it.isDigit() }
        _verificationError.value = null
    }

    fun setSenderPhone(phone: String) {
        _senderPhone.value = phone
    }

    fun setTrxId(trx: String) {
        _trxId.value = trx.uppercase().trim()
    }

    fun selectPackage(pkg: TopUpPackage) {
        _selectedPackage.value = pkg
    }

    fun selectPaymentType(type: PaymentType) {
        _selectedPaymentType.value = type
    }

    fun setShowOrderSuccessDialog(show: Boolean) {
        _showOrderSuccessDialog.value = show
    }

    fun setShowLoginDialog(show: Boolean) {
        _showLoginDialog.value = show
    }

    fun setShowSupportDialog(show: Boolean) {
        _showSupportDialog.value = show
    }

    fun setTrackingInput(id: String) {
        _trackingInput.value = id.trim().uppercase()
        _trackingError.value = null
    }

    fun checkPlayer() {
        val uid = _uidInput.value.trim()
        if (uid.length < 8) {
            _verificationError.value = "Please enter a valid 8-10 digit Free Fire Player UID"
            _verifiedPlayerName.value = null
            _verifiedPlayerLevel.value = null
            return
        }

        viewModelScope.launch {
            _isVerifying.value = true
            _verificationError.value = null
            delay(900) // Realistic server verification animation

            val nicknames = listOf(
                "⚡ BD_SniperKing_71",
                "🇧🇩 FireStorm_BD",
                "亗 TANZIL_FF 亗",
                "★ APU_GAMER_YT ★",
                "乂 SHAKIB_PRO 乂",
                "☬ RAKIB_007 ☬"
            )
            val level = Random.nextInt(45, 78)
            val name = nicknames[Math.abs(uid.hashCode()) % nicknames.size]

            _verifiedPlayerName.value = name
            _verifiedPlayerLevel.value = level
            _isVerifying.value = false
        }
    }

    fun submitOrder() {
        val uid = _uidInput.value.trim()
        val pName = _verifiedPlayerName.value ?: "Player_${uid.takeLast(4)}"
        val pkg = _selectedPackage.value
        val payment = _selectedPaymentType.value
        val trx = _trxId.value.trim().ifEmpty { "TRX" + Random.nextInt(100000, 999999) + "BD" }

        viewModelScope.launch {
            _isSubmitting.value = true
            delay(1200)

            val orderCode = "BDT-" + Random.nextInt(100000, 999999)
            val newOrder = OrderEntity(
                orderId = orderCode,
                playerUid = uid,
                playerName = pName,
                packageName = pkg.name,
                diamondAmount = pkg.diamondAmount + pkg.bonusDiamonds,
                priceBdt = pkg.priceBdt,
                paymentType = payment.displayName,
                senderPhone = _senderPhone.value.ifEmpty { "017xxxxxxxx" },
                trxId = trx,
                status = OrderStatus.PENDING,
                createdAt = System.currentTimeMillis()
            )

            repository.insertOrder(newOrder)
            _lastCreatedOrder.value = newOrder
            _trackedOrder.value = newOrder
            _trackingInput.value = newOrder.orderId
            _isSubmitting.value = false
            _showOrderSuccessDialog.value = true
            _trxId.value = ""

            // Update user coins
            _userAccount.value = _userAccount.value.copy(
                rewardCoins = _userAccount.value.rewardCoins + (pkg.priceBdt * 0.1).toInt()
            )

            // Auto-advance order delivery status in background to simulate live auto-delivery
            autoDeliverOrder(newOrder)
        }
    }

    private fun autoDeliverOrder(order: OrderEntity) {
        viewModelScope.launch {
            // After 5s -> Processing
            delay(4000)
            val processingOrder = order.copy(status = OrderStatus.PROCESSING)
            repository.updateOrder(processingOrder)
            if (_trackedOrder.value?.orderId == order.orderId) {
                _trackedOrder.value = processingOrder
            }

            // After another 8s -> Completed
            delay(7000)
            val completedOrder = order.copy(status = OrderStatus.COMPLETED)
            repository.updateOrder(completedOrder)
            if (_trackedOrder.value?.orderId == order.orderId) {
                _trackedOrder.value = completedOrder
            }
        }
    }

    fun trackOrder() {
        val query = _trackingInput.value.trim()
        if (query.isEmpty()) {
            _trackingError.value = "Please enter an Order ID or Player UID"
            _trackedOrder.value = null
            return
        }

        viewModelScope.launch {
            _isTrackingLoading.value = true
            _trackingError.value = null
            delay(600)

            val order = repository.getOrderById(query)
            if (order != null) {
                _trackedOrder.value = order
                _trackingError.value = null
            } else {
                // Search list for match
                val directMatch = ordersList.value.find { 
                    it.orderId.equals(query, ignoreCase = true) || it.playerUid == query 
                }
                if (directMatch != null) {
                    _trackedOrder.value = directMatch
                } else {
                    _trackedOrder.value = null
                    _trackingError.value = "No order found with ID: $query. Please check the Order ID on your receipt."
                }
            }
            _isTrackingLoading.value = false
        }
    }

    fun selectTrackOrderDirectly(order: OrderEntity) {
        _trackedOrder.value = order
        _trackingInput.value = order.orderId
        _trackingError.value = null
        _activeNavTab.value = "orders"
    }

    fun loginUser(phone: String) {
        _userAccount.value = _userAccount.value.copy(
            phoneNumber = phone,
            isLoggedIn = true,
            rewardCoins = _userAccount.value.rewardCoins + 50
        )
        _showLoginDialog.value = false
    }

    fun logoutUser() {
        _userAccount.value = _userAccount.value.copy(isLoggedIn = false)
    }

    private fun seedInitialOrders() {
        viewModelScope.launch {
            val sample = OrderEntity(
                orderId = "BDT-784219",
                playerUid = "1894520931",
                playerName = "⚡ BD_SniperKing_71",
                packageName = "610 Diamonds",
                diamondAmount = 645,
                priceBdt = 460.0,
                paymentType = "bKash",
                senderPhone = "01712345678",
                trxId = "BKA87K29X1",
                status = OrderStatus.COMPLETED,
                createdAt = System.currentTimeMillis() - 3600000 * 4
            )
            val sample2 = OrderEntity(
                orderId = "BDT-912044",
                playerUid = "2489012354",
                playerName = "🇧🇩 FireStorm_BD",
                packageName = "Weekly Membership",
                diamondAmount = 450,
                priceBdt = 180.0,
                paymentType = "Nagad",
                senderPhone = "01899887766",
                trxId = "NGD99X41L0",
                status = OrderStatus.COMPLETED,
                createdAt = System.currentTimeMillis() - 3600000 * 28
            )
            repository.insertOrder(sample)
            repository.insertOrder(sample2)
        }
    }
}
