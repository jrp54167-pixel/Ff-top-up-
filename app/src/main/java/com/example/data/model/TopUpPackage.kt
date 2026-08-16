package com.example.data.model

enum class PackageCategory {
    DIAMONDS,
    MEMBERSHIP,
    SPECIAL_PASS
}

data class TopUpPackage(
    val id: String,
    val name: String,
    val diamondAmount: Int,
    val priceBdt: Double,
    val bonusDiamonds: Int = 0,
    val category: PackageCategory = PackageCategory.DIAMONDS,
    val tag: String? = null,
    val description: String = "",
    val perks: List<String> = emptyList()
)

object PackageCatalog {
    val diamondPackages = listOf(
        TopUpPackage(
            id = "ff_dia_25",
            name = "25 Diamonds",
            diamondAmount = 25,
            priceBdt = 25.0,
            tag = "Starter"
        ),
        TopUpPackage(
            id = "ff_dia_50",
            name = "50 Diamonds",
            diamondAmount = 50,
            priceBdt = 45.0,
            tag = "Quick Buy"
        ),
        TopUpPackage(
            id = "ff_dia_115",
            name = "115 Diamonds",
            diamondAmount = 115,
            priceBdt = 95.0,
            tag = "Popular 🔥",
            bonusDiamonds = 10
        ),
        TopUpPackage(
            id = "ff_dia_240",
            name = "240 Diamonds",
            diamondAmount = 240,
            priceBdt = 190.0,
            tag = "Hot Deal ⚡",
            bonusDiamonds = 25
        ),
        TopUpPackage(
            id = "ff_dia_610",
            name = "610 Diamonds",
            diamondAmount = 610,
            priceBdt = 460.0,
            tag = "+35 Bonus 💎",
            bonusDiamonds = 35
        ),
        TopUpPackage(
            id = "ff_dia_1240",
            name = "1240 Diamonds",
            diamondAmount = 1240,
            priceBdt = 920.0,
            tag = "Best Value ⭐",
            bonusDiamonds = 100
        )
    )

    val specialProducts = listOf(
        TopUpPackage(
            id = "ff_spec_weekly",
            name = "Weekly Membership",
            diamondAmount = 450,
            priceBdt = 180.0,
            category = PackageCategory.MEMBERSHIP,
            tag = "Instant + Daily",
            description = "Get 100 instant diamonds + 50 diamonds daily for 7 days (450 Total). Special VIP emblem.",
            perks = listOf("100 Instant Diamonds", "350 Daily Check-in (50/day)", "Weekly Member Icon", "Discount Store Access")
        ),
        TopUpPackage(
            id = "ff_spec_monthly",
            name = "Monthly Membership",
            diamondAmount = 2600,
            priceBdt = 790.0,
            category = PackageCategory.MEMBERSHIP,
            tag = "5x Value 👑",
            description = "Get 500 instant diamonds + 70 diamonds daily for 30 days (2,600 Total) + Gold VIP perks.",
            perks = listOf("500 Instant Diamonds", "2100 Daily Check-in (70/day)", "Monthly Member Crown", "Universal EP Badge Boost", "30 Days Special Gift Box")
        ),
        TopUpPackage(
            id = "ff_spec_levelup",
            name = "Level Up Pass",
            diamondAmount = 1000,
            priceBdt = 190.0,
            category = PackageCategory.SPECIAL_PASS,
            tag = "802% Return 🚀",
            description = "Claim up to 1,000 Diamonds as your Free Fire account levels up from Level 1 to 30.",
            perks = listOf("Lvl 1-10: 300 Diamonds", "Lvl 11-20: 300 Diamonds", "Lvl 21-30: 400 Diamonds", "One-time purchase per account")
        )
    )
}
