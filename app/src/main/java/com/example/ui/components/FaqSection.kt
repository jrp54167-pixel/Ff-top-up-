package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.HelpOutline
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CyanNeon
import com.example.ui.theme.GamingCardSurface
import com.example.ui.theme.GamingSurfaceVariant
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary

data class FaqItem(
    val id: String,
    val question: String,
    val answer: String
)

@Composable
fun FaqSection(modifier: Modifier = Modifier) {
    val expandedMap = remember {
        mutableStateMapOf<String, Boolean>("faq_1" to true)
    }

    val faqs = listOf(
        FaqItem(
            id = "faq_1",
            question = "How do I find my Free Fire Player ID (UID)?",
            answer = "1. Open Free Fire on your mobile.\n2. Tap your profile/avatar banner in the top-left corner.\n3. Your Player UID (an 8 to 10 digit number) will be displayed right below your nickname with a small copy icon."
        ),
        FaqItem(
            id = "faq_2",
            question = "How long does top-up delivery take in Bangladesh?",
            answer = "Diamonds are delivered automatically within 1 to 3 minutes of entering your correct Transaction ID (TrxID). During high-traffic peak hours, it may take up to 5 minutes."
        ),
        FaqItem(
            id = "faq_3",
            question = "What if I entered the wrong UID or TrxID?",
            answer = "If your order status shows 'Pending' or 'Cancelled', please tap our 24/7 WhatsApp Support button immediately with your bKash/Nagad SMS screenshot, and our support agents will resolve it within 5 minutes."
        ),
        FaqItem(
            id = "faq_4",
            question = "How do I pay using bKash / Nagad / Rocket?",
            answer = "Copy our official wallet number shown in the payment section, open your bKash or Nagad app, choose 'Send Money', send the exact amount, and paste the Transaction ID into BD TOPUP."
        ),
        FaqItem(
            id = "faq_5",
            question = "Can I purchase Weekly & Monthly memberships together?",
            answer = "Yes! Weekly and Monthly memberships stack together. When purchased simultaneously, you will receive the combined instant diamonds plus all daily check-in rewards every day."
        )
    )

    Surface(
        color = GamingCardSurface,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 4.dp,
        modifier = modifier
            .testTag("faq_section")
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = Color(0x2600E5FF),
                shape = RoundedCornerShape(16.dp)
            )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(26.dp)
                        .clip(CircleShape)
                        .background(CyanNeon),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.HelpOutline,
                        contentDescription = null,
                        tint = Color.Black,
                        modifier = Modifier.size(16.dp)
                    )
                }
                Spacer(modifier = Modifier.width(10.dp))
                Column {
                    Text(
                        text = "Frequently Asked Questions",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Black,
                            color = TextPrimary
                        )
                    )
                    Text(
                        text = "Got questions? We've got answers",
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextSecondary,
                            fontSize = 11.sp
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                faqs.forEach { faq ->
                    val isExpanded = expandedMap[faq.id] ?: false
                    FaqAccordionItem(
                        faq = faq,
                        isExpanded = isExpanded,
                        onToggle = { expandedMap[faq.id] = !isExpanded }
                    )
                }
            }
        }
    }
}

@Composable
private fun FaqAccordionItem(
    faq: FaqItem,
    isExpanded: Boolean,
    onToggle: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(GamingSurfaceVariant.copy(alpha = 0.5f))
            .border(
                width = 1.dp,
                color = if (isExpanded) CyanNeon.copy(alpha = 0.4f) else Color(0x1AFFFFFF),
                shape = RoundedCornerShape(10.dp)
            )
            .clickable { onToggle() }
            .padding(12.dp)
    ) {
        Column {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = faq.question,
                    style = MaterialTheme.typography.bodyMedium.copy(
                        fontWeight = FontWeight.Bold,
                        color = if (isExpanded) CyanNeon else TextPrimary,
                        fontSize = 13.sp
                    ),
                    modifier = Modifier.weight(1f)
                )

                Icon(
                    imageVector = if (isExpanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                    contentDescription = if (isExpanded) "Collapse" else "Expand",
                    tint = if (isExpanded) CyanNeon else TextSecondary,
                    modifier = Modifier.size(20.dp)
                )
            }

            AnimatedVisibility(
                visible = isExpanded,
                enter = fadeIn() + expandVertically(),
                exit = fadeOut() + shrinkVertically()
            ) {
                Column {
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = faq.answer,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = TextSecondary,
                            fontSize = 12.sp,
                            lineHeight = 17.sp
                        )
                    )
                }
            }
        }
    }
}
