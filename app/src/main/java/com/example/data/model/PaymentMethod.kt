package com.example.data.model

enum class PaymentType(
    val displayName: String,
    val brandColorHex: Long,
    val walletNumber: String,
    val instruction: String,
    val feeText: String = "0% Fee"
) {
    BKASH(
        displayName = "bKash",
        brandColorHex = 0xFFE2136E,
        walletNumber = "01789-234567",
        instruction = "Send Money (Personal) to our official bKash wallet number. After sending, enter your TrxID below."
    ),
    NAGAD(
        displayName = "Nagad",
        brandColorHex = 0xFFF7941D,
        walletNumber = "01812-987654",
        instruction = "Send Money to our official Nagad wallet number. Then provide the Nagad Transaction ID below."
    ),
    ROCKET(
        displayName = "Rocket",
        brandColorHex = 0xFF8B2586,
        walletNumber = "01955-443322-8",
        instruction = "Send Money to our official Rocket account and enter the 10-digit Transaction ID."
    )
}
