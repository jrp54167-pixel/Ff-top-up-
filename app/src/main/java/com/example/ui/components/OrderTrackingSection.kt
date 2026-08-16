package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Diamond
import androidx.compose.material.icons.filled.HourglassEmpty
import androidx.compose.material.icons.filled.ReceiptLong
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Speed
import androidx.compose.material.icons.filled.Sync
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.model.OrderEntity
import com.example.data.model.OrderStatus
import com.example.ui.theme.AmberGold
import com.example.ui.theme.CyanNeon
import com.example.ui.theme.GamingCardSurface
import com.example.ui.theme.GamingSurfaceVariant
import com.example.ui.theme.OrangeFlame
import com.example.ui.theme.StatusCancelled
import com.example.ui.theme.StatusPending
import com.example.ui.theme.StatusProcessing
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextPrimary
import com.example.ui.theme.TextSecondary
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun OrderTrackingSection(
    trackingInput: String,
    onTrackingInputChange: (String) -> Unit,
    onTrackOrder: () -> Unit,
    trackedOrder: OrderEntity?,
    isTrackingLoading: Boolean,
    trackingError: String?,
    ordersList: List<OrderEntity>,
    onSelectOrderFromHistory: (OrderEntity) -> Unit,
    modifier: Modifier = Modifier
) {
    val keyboardController = LocalSoftwareKeyboardController.current
    var selectedFilter by remember { mutableStateOf("ALL") }

    Surface(
        color = GamingCardSurface,
        shape = RoundedCornerShape(16.dp),
        tonalElevation = 4.dp,
        modifier = modifier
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
            // Header
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(26.dp)
                            .clip(CircleShape)
                            .background(AmberGold),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.ReceiptLong,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(10.dp))
                    Column {
                        Text(
                            text = "Order Tracking",
                            style = MaterialTheme.typography.titleMedium.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextPrimary
                            )
                        )
                        Text(
                            text = "Track real-time delivery status",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = TextSecondary,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Order ID input + Track Button
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedTextField(
                    value = trackingInput,
                    onValueChange = onTrackingInputChange,
                    modifier = Modifier
                        .testTag("tracking_order_input")
                        .weight(1f),
                    placeholder = {
                        Text(
                            text = "Enter Order ID (e.g. BDT-784219)",
                            color = TextMuted,
                            fontSize = 13.sp
                        )
                    },
                    leadingIcon = {
                        Icon(
                            imageVector = Icons.Default.ReceiptLong,
                            contentDescription = null,
                            tint = CyanNeon.copy(alpha = 0.8f)
                        )
                    },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                    keyboardActions = KeyboardActions(onSearch = {
                        keyboardController?.hide()
                        onTrackOrder()
                    }),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = GamingSurfaceVariant.copy(alpha = 0.8f),
                        unfocusedContainerColor = GamingSurfaceVariant.copy(alpha = 0.4f),
                        focusedBorderColor = CyanNeon,
                        unfocusedBorderColor = Color(0x33FFFFFF),
                        focusedTextColor = TextPrimary,
                        unfocusedTextColor = TextPrimary
                    ),
                    shape = RoundedCornerShape(10.dp)
                )

                Spacer(modifier = Modifier.width(8.dp))

                // "Track Order" Button
                Button(
                    onClick = {
                        keyboardController?.hide()
                        onTrackOrder()
                    },
                    modifier = Modifier
                        .testTag("track_order_button")
                        .height(52.dp),
                    shape = RoundedCornerShape(10.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = CyanNeon),
                    enabled = !isTrackingLoading && trackingInput.isNotBlank()
                ) {
                    if (isTrackingLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(18.dp),
                            color = Color.Black,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Search,
                                contentDescription = null,
                                tint = Color.Black,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = "Track",
                                fontWeight = FontWeight.Bold,
                                color = Color.Black
                            )
                        }
                    }
                }
            }

            // Tracking Error
            if (trackingError != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = trackingError,
                    style = MaterialTheme.typography.bodySmall.copy(
                        color = Color(0xFFEF4444),
                        fontWeight = FontWeight.Medium
                    )
                )
            }

            // Tracked Order Result Card with 4-Step Visual Progress Bar
            AnimatedVisibility(visible = trackedOrder != null) {
                trackedOrder?.let { order ->
                    Spacer(modifier = Modifier.height(14.dp))
                    TrackedOrderCard(order = order)
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Order History Header & Filters
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Recent Orders (${ordersList.size})",
                    style = MaterialTheme.typography.titleSmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                )

                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    HistoryFilterChip(
                        label = "All",
                        isSelected = selectedFilter == "ALL",
                        onClick = { selectedFilter = "ALL" }
                    )
                    HistoryFilterChip(
                        label = "Completed",
                        isSelected = selectedFilter == "COMPLETED",
                        onClick = { selectedFilter = "COMPLETED" }
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Filtered Orders List
            val filteredOrders = when (selectedFilter) {
                "COMPLETED" -> ordersList.filter { it.status == OrderStatus.COMPLETED }
                else -> ordersList
            }

            if (filteredOrders.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(10.dp))
                        .background(GamingSurfaceVariant.copy(alpha = 0.3f))
                        .padding(16.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No orders found.",
                        style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                    )
                }
            } else {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    filteredOrders.take(5).forEach { order ->
                        OrderHistoryRow(
                            order = order,
                            onClick = { onSelectOrderFromHistory(order) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TrackedOrderCard(order: OrderEntity) {
    val dateFormat = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())
    val dateString = dateFormat.format(Date(order.createdAt))

    Box(
        modifier = Modifier
            .testTag("tracked_order_details")
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFF0F172A))
            .border(1.dp, CyanNeon.copy(alpha = 0.5f), RoundedCornerShape(14.dp))
            .padding(14.dp)
    ) {
        Column {
            // Header Row: Order ID & Status Badge
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        text = "ORDER #${order.orderId}",
                        style = MaterialTheme.typography.titleMedium.copy(
                            fontWeight = FontWeight.Black,
                            color = CyanNeon,
                            letterSpacing = 1.sp
                        )
                    )
                    Text(
                        text = dateString,
                        style = MaterialTheme.typography.labelSmall.copy(
                            color = TextMuted,
                            fontSize = 11.sp
                        )
                    )
                }

                StatusBadge(status = order.status)
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Step Progress Timeline
            OrderStatusTimeline(status = order.status)

            Spacer(modifier = Modifier.height(14.dp))

            // Order Details Grid
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(8.dp))
                    .background(GamingSurfaceVariant.copy(alpha = 0.6f))
                    .padding(10.dp)
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    DetailRow(label = "Player UID", value = order.playerUid)
                    DetailRow(label = "Player Nickname", value = order.playerName)
                    DetailRow(label = "Package / Item", value = "${order.packageName} (${order.diamondAmount} 💎)")
                    DetailRow(label = "Paid via", value = "${order.paymentType} (TrxID: ${order.trxId})")
                    DetailRow(label = "Total Amount", value = "৳ ${order.priceBdt.toInt()} BDT")
                }
            }
        }
    }
}

@Composable
private fun OrderStatusTimeline(status: OrderStatus) {
    val steps = listOf(
        OrderStatus.PENDING to "Pending",
        OrderStatus.PROCESSING to "Processing",
        OrderStatus.COMPLETED to "Completed"
    )

    if (status == OrderStatus.CANCELLED) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(StatusCancelled.copy(alpha = 0.15f))
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = Icons.Default.Cancel,
                contentDescription = null,
                tint = StatusCancelled,
                modifier = Modifier.size(18.dp)
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Order Cancelled. Please check transaction ID or contact 24/7 support.",
                style = MaterialTheme.typography.bodySmall.copy(
                    color = StatusCancelled,
                    fontSize = 11.sp
                )
            )
        }
        return
    }

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        steps.forEachIndexed { index, (stepStatus, stepLabel) ->
            val isDone = status.stepIndex >= stepStatus.stepIndex
            val isCurrent = status == stepStatus

            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .size(24.dp)
                        .clip(CircleShape)
                        .background(
                            when {
                                isDone -> StatusSuccess
                                else -> GamingSurfaceVariant
                            }
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (isDone) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = null,
                            tint = Color.Black,
                            modifier = Modifier.size(16.dp)
                        )
                    } else {
                        Text(
                            text = "${index + 1}",
                            style = MaterialTheme.typography.labelSmall.copy(
                                fontWeight = FontWeight.Bold,
                                color = TextMuted,
                                fontSize = 11.sp
                            )
                        )
                    }
                }
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = stepLabel,
                    style = MaterialTheme.typography.labelSmall.copy(
                        fontWeight = if (isCurrent) FontWeight.Black else FontWeight.Normal,
                        color = if (isDone) TextPrimary else TextMuted,
                        fontSize = 11.sp
                    )
                )
            }

            if (index < steps.size - 1) {
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(2.dp)
                        .padding(horizontal = 4.dp)
                        .background(
                            if (status.stepIndex > index) StatusSuccess else Color(0x33FFFFFF)
                        )
                )
            }
        }
    }
}

private data class StatusVisual(
    val bgColor: Color,
    val textColor: Color,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector
)

@Composable
fun StatusBadge(status: OrderStatus) {
    val visual = when (status) {
        OrderStatus.PENDING -> StatusVisual(StatusPending.copy(alpha = 0.2f), StatusPending, "Pending", Icons.Default.HourglassEmpty)
        OrderStatus.PROCESSING -> StatusVisual(StatusProcessing.copy(alpha = 0.2f), StatusProcessing, "Processing", Icons.Default.Sync)
        OrderStatus.COMPLETED -> StatusVisual(StatusSuccess.copy(alpha = 0.2f), StatusSuccess, "Completed", Icons.Default.CheckCircle)
        OrderStatus.CANCELLED -> StatusVisual(StatusCancelled.copy(alpha = 0.2f), StatusCancelled, "Cancelled", Icons.Default.Cancel)
    }

    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(visual.bgColor)
            .padding(horizontal = 8.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = visual.icon,
            contentDescription = null,
            tint = visual.textColor,
            modifier = Modifier.size(12.dp)
        )
        Spacer(modifier = Modifier.width(4.dp))
        Text(
            text = visual.label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = visual.textColor,
                fontSize = 11.sp
            )
        )
    }
}

@Composable
private fun OrderHistoryRow(
    order: OrderEntity,
    onClick: () -> Unit
) {
    val dateFormat = SimpleDateFormat("dd MMM, hh:mm a", Locale.getDefault())
    val dateStr = dateFormat.format(Date(order.createdAt))

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(10.dp))
            .background(GamingSurfaceVariant.copy(alpha = 0.5f))
            .clickable { onClick() }
            .padding(10.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(32.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(Color(0xFF0F172A)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.Default.Diamond,
                    contentDescription = null,
                    tint = CyanNeon,
                    modifier = Modifier.size(18.dp)
                )
            }

            Spacer(modifier = Modifier.width(10.dp))

            Column {
                Text(
                    text = "${order.packageName} (UID: ${order.playerUid})",
                    style = MaterialTheme.typography.bodySmall.copy(
                        fontWeight = FontWeight.Bold,
                        color = TextPrimary
                    )
                )
                Text(
                    text = "${order.orderId} • $dateStr",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextMuted,
                        fontSize = 10.sp
                    )
                )
            }
        }

        Column(horizontalAlignment = Alignment.End) {
            Text(
                text = "৳ ${order.priceBdt.toInt()}",
                style = MaterialTheme.typography.labelMedium.copy(
                    fontWeight = FontWeight.Black,
                    color = AmberGold
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            StatusBadge(status = order.status)
        }
    }
}

@Composable
private fun DetailRow(label: String, value: String) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                color = TextMuted,
                fontSize = 11.sp
            )
        )
        Text(
            text = value,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                fontSize = 11.sp
            )
        )
    }
}

@Composable
private fun HistoryFilterChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(6.dp))
            .background(if (isSelected) CyanNeon else GamingSurfaceVariant)
            .clickable { onClick() }
            .padding(horizontal = 8.dp, vertical = 3.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall.copy(
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.Black else TextSecondary,
                fontSize = 10.sp
            )
        )
    }
}
