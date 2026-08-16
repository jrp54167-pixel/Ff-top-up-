package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.Headphones
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.FloatingActionButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SmallFloatingActionButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.model.OrderEntity
import com.example.data.model.PaymentType
import com.example.data.model.TopUpPackage
import com.example.ui.components.DiamondPackagesSection
import com.example.ui.components.FaqSection
import com.example.ui.components.HeroSection
import com.example.ui.components.LoginProfileDialog
import com.example.ui.components.OrderSuccessDialog
import com.example.ui.components.OrderTrackingSection
import com.example.ui.components.PaymentSection
import com.example.ui.components.PlayerUidCard
import com.example.ui.components.SpecialProductsSection
import com.example.ui.components.StickyHeaderNavbar
import com.example.ui.components.SupportDialog
import com.example.ui.components.TrustSection
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CyanNeon
import com.example.ui.theme.GamingCardSurface
import com.example.ui.theme.GamingDarkBg
import com.example.ui.theme.MyApplicationTheme
import com.example.ui.theme.OrangeFlame
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import com.example.ui.viewmodel.TopUpViewModel
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MyApplicationTheme {
                BdTopUpApp()
            }
        }
    }
}

@Composable
fun BdTopUpApp(
    viewModel: TopUpViewModel = viewModel()
) {
    val uidInput by viewModel.uidInput.collectAsStateWithLifecycle()
    val isVerifying by viewModel.isVerifying.collectAsStateWithLifecycle()
    val verifiedPlayerName by viewModel.verifiedPlayerName.collectAsStateWithLifecycle()
    val verifiedPlayerLevel by viewModel.verifiedPlayerLevel.collectAsStateWithLifecycle()
    val verificationError by viewModel.verificationError.collectAsStateWithLifecycle()

    val selectedPackage by viewModel.selectedPackage.collectAsStateWithLifecycle()
    val selectedPaymentType by viewModel.selectedPaymentType.collectAsStateWithLifecycle()
    val senderPhone by viewModel.senderPhone.collectAsStateWithLifecycle()
    val trxId by viewModel.trxId.collectAsStateWithLifecycle()

    val isSubmitting by viewModel.isSubmitting.collectAsStateWithLifecycle()
    val lastCreatedOrder by viewModel.lastCreatedOrder.collectAsStateWithLifecycle()
    val showOrderSuccessDialog by viewModel.showOrderSuccessDialog.collectAsStateWithLifecycle()

    val trackingInput by viewModel.trackingInput.collectAsStateWithLifecycle()
    val trackedOrder by viewModel.trackedOrder.collectAsStateWithLifecycle()
    val isTrackingLoading by viewModel.isTrackingLoading.collectAsStateWithLifecycle()
    val trackingError by viewModel.trackingError.collectAsStateWithLifecycle()
    val ordersList by viewModel.ordersList.collectAsStateWithLifecycle()

    val userAccount by viewModel.userAccount.collectAsStateWithLifecycle()
    val showLoginDialog by viewModel.showLoginDialog.collectAsStateWithLifecycle()
    val showSupportDialog by viewModel.showSupportDialog.collectAsStateWithLifecycle()
    val activeNavTab by viewModel.activeNavTab.collectAsStateWithLifecycle()

    val listState = rememberLazyListState()
    val coroutineScope = rememberCoroutineScope()

    // Smooth tab scrolling handling
    LaunchedEffect(activeNavTab) {
        when (activeNavTab) {
            "home" -> listState.animateScrollToItem(0)
            "diamonds" -> listState.animateScrollToItem(2) // Jump to UID & Packages
            "membership" -> listState.animateScrollToItem(4) // Jump to Special Products
            "orders" -> listState.animateScrollToItem(6) // Jump to Order Tracking
            "profile" -> viewModel.setShowLoginDialog(true)
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(GamingDarkBg)
            .statusBarsPadding()
            .navigationBarsPadding(),
        topBar = {
            StickyHeaderNavbar(
                activeTab = activeNavTab,
                onTabSelected = { tab ->
                    viewModel.setActiveNavTab(tab)
                },
                onOpenLogin = { viewModel.setShowLoginDialog(true) },
                onOpenSupport = { viewModel.setShowSupportDialog(true) },
                isLoggedIn = userAccount.isLoggedIn,
                rewardCoins = userAccount.rewardCoins
            )
        },
        floatingActionButton = {
            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // Floating WhatsApp 24/7 Support Button
                FloatingActionButton(
                    onClick = { viewModel.setShowSupportDialog(true) },
                    containerColor = Color(0xFF25D366),
                    contentColor = Color.White,
                    shape = CircleShape,
                    elevation = FloatingActionButtonDefaults.elevation(8.dp),
                    modifier = Modifier
                        .testTag("floating_support_fab")
                        .size(52.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Chat,
                        contentDescription = "24/7 WhatsApp Support Hotline",
                        modifier = Modifier.size(24.dp)
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(GamingDarkBg)
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 640.dp)
                    .padding(horizontal = 14.dp),
                contentPadding = PaddingValues(top = 12.dp, bottom = 80.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Item 0: Hero Section
                item {
                    HeroSection(
                        onTopUpClick = {
                            coroutineScope.launch {
                                listState.animateScrollToItem(1)
                            }
                        }
                    )
                }

                // Item 1: Player UID Input & Verification Card
                item {
                    PlayerUidCard(
                        uid = uidInput,
                        onUidChange = { viewModel.setUidInput(it) },
                        onCheckPlayer = { viewModel.checkPlayer() },
                        isVerifying = isVerifying,
                        verifiedPlayerName = verifiedPlayerName,
                        verifiedPlayerLevel = verifiedPlayerLevel,
                        verificationError = verificationError
                    )
                }

                // Item 2: Diamond Packages Section (6 packages)
                item {
                    DiamondPackagesSection(
                        selectedPackage = selectedPackage,
                        onSelectPackage = { pkg ->
                            viewModel.selectPackage(pkg)
                        }
                    )
                }

                // Item 3: Special Products (Weekly / Monthly / Level Up Pass)
                item {
                    SpecialProductsSection(
                        selectedPackage = selectedPackage,
                        onSelectPackage = { pkg ->
                            viewModel.selectPackage(pkg)
                        }
                    )
                }

                // Item 4: Payment Section (bKash & Nagad)
                item {
                    PaymentSection(
                        selectedPackage = selectedPackage,
                        selectedPaymentType = selectedPaymentType,
                        onSelectPaymentType = { viewModel.selectPaymentType(it) },
                        playerUid = uidInput,
                        verifiedPlayerName = verifiedPlayerName,
                        senderPhone = senderPhone,
                        onSenderPhoneChange = { viewModel.setSenderPhone(it) },
                        trxId = trxId,
                        onTrxIdChange = { viewModel.setTrxId(it) },
                        isSubmitting = isSubmitting,
                        onConfirmOrder = { viewModel.submitOrder() }
                    )
                }

                // Item 5: Order Tracking & Live Status
                item {
                    OrderTrackingSection(
                        trackingInput = trackingInput,
                        onTrackingInputChange = { viewModel.setTrackingInput(it) },
                        onTrackOrder = { viewModel.trackOrder() },
                        trackedOrder = trackedOrder,
                        isTrackingLoading = isTrackingLoading,
                        trackingError = trackingError,
                        ordersList = ordersList,
                        onSelectOrderFromHistory = { order ->
                            viewModel.selectTrackOrderDirectly(order)
                        }
                    )
                }

                // Item 6: Trust Section
                item {
                    TrustSection()
                }

                // Item 7: FAQ Section
                item {
                    FaqSection()
                }

                // Item 8: Footer
                item {
                    FooterSection(onOpenSupport = { viewModel.setShowSupportDialog(true) })
                }
            }
        }
    }

    // Dialogs
    if (showOrderSuccessDialog && lastCreatedOrder != null) {
        OrderSuccessDialog(
            order = lastCreatedOrder!!,
            onDismiss = { viewModel.setShowOrderSuccessDialog(false) },
            onTrackOrder = { order ->
                viewModel.selectTrackOrderDirectly(order)
            }
        )
    }

    if (showLoginDialog) {
        LoginProfileDialog(
            userAccount = userAccount,
            onLogin = { phone -> viewModel.loginUser(phone) },
            onLogout = { viewModel.logoutUser() },
            onSelectUid = { uid -> viewModel.setUidInput(uid) },
            onDismiss = { viewModel.setShowLoginDialog(false) }
        )
    }

    if (showSupportDialog) {
        SupportDialog(onDismiss = { viewModel.setShowSupportDialog(false) })
    }
}

@Composable
private fun FooterSection(onOpenSupport: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 10.dp, bottom = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .clip(RoundedCornerShape(6.dp))
                    .background(Brush.linearGradient(listOf(CyanNeon, OrangeFlame))),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Diamond,
                    contentDescription = null,
                    tint = Color.Black,
                    modifier = Modifier.size(16.dp)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "BD TOPUP BANGLADESH",
                style = MaterialTheme.typography.titleSmall.copy(
                    fontWeight = FontWeight.Black,
                    color = TextPrimary,
                    letterSpacing = 1.sp
                )
            )
        }

        Spacer(modifier = Modifier.height(6.dp))

        Text(
            text = "Official & Instant Free Fire Direct UID Top-Up Service in Bangladesh.\nAccepting bKash, Nagad, and Rocket 24/7.",
            style = MaterialTheme.typography.bodySmall.copy(
                color = TextMuted,
                fontSize = 11.sp,
                lineHeight = 15.sp,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text = "© 2026 BD TOPUP. All Rights Reserved.",
            style = MaterialTheme.typography.labelSmall.copy(
                color = TextMuted,
                fontSize = 10.sp
            )
        )
    }
}
