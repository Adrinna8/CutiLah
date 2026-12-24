package com.example.cutilah.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutilah.database.LeaveApplicationEntity
import androidx.compose.foundation.background
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.foundation.clickable
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.outlined.DateRange
import androidx.compose.material.icons.outlined.Info


@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LeaveHistoryScreen(
    historyList: List<LeaveApplicationEntity>,
    onCancelApplication: (id: Int) -> Unit,
    onNavigateBack: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf("All") }
    var expandedCardId by remember { mutableStateOf<Int?>(null) }

    val filteredList = if (selectedFilter == "All") historyList else historyList.filter {
        it.leave_status.equals(selectedFilter, ignoreCase = true)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFF2E7D32),
                    shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                )
                .padding(top = 20.dp, bottom = 24.dp, start = 16.dp, end = 16.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onNavigateBack,
                        colors = IconButtonDefaults.iconButtonColors(
                            containerColor = Color.White.copy(alpha = 0.15f)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(
                        text = "Leave History",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color.White
                    )
                }

                Spacer(modifier = Modifier.height(20.dp))

                // Filter Status Buttons
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("All", "Pending", "Approved", "Rejected").forEach { status ->
                        val isSelected = selectedFilter == status
                        FilterChip(
                            selected = isSelected,
                            onClick = { selectedFilter = status },
                            label = { Text(status, fontSize = 14.sp) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color.White,
                                selectedLabelColor = Color(0xFF2E7D32),
                                containerColor = Color.White.copy(alpha = 0.15f),
                                labelColor = Color.White.copy(alpha = 0.8f)
                            ),
                            border = null,
                            shape = RoundedCornerShape(20.dp)
                        )
                    }
                }
            }
        }
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (filteredList.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillParentMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "No $selectedFilter requests found.",
                            color = Color.Gray,
                            fontSize = 16.sp
                        )
                    }
                }
            } else {
                items(filteredList) { application ->
                    val isExpanded = expandedCardId == application.leave_id

                    // Purely decorative layout colors mapped from the item state
                    val (statusColor, statusBg) = when (application.leave_status) {
                        "Approved" -> Color(0xFF2E7D32) to Color(0xFFEAF6ED)
                        "Pending" -> Color(0xFFD97706) to Color(0xFFFFF6ED)
                        else -> Color(0xFFC62828) to Color(0xFFFFEBEE)
                    }

                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { expandedCardId = if (isExpanded) null else application.leave_id },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = "${application.leave_type} Leave",
                                            fontSize = 16.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF0F2C59)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))

                                        // Status Tag at the Current/Past Leave Application
                                        Surface(
                                            color = statusBg,
                                            shape = RoundedCornerShape(6.dp)
                                        ) {
                                            Text(
                                                text = application.leave_status.uppercase(),
                                                color = statusColor,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp),
                                                fontSize = 10.sp,
                                                fontWeight = FontWeight.Bold
                                            )
                                        }
                                    }

                                    Spacer(modifier = Modifier.height(6.dp))

                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            imageVector = Icons.Default.DateRange,
                                            contentDescription = null,
                                            tint = Color.LightGray,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = "${application.leave_start} - ${application.leave_end}",
                                            fontSize = 14.sp,
                                            color = Color.Gray
                                        )
                                    }
                                }

                                Icon(
                                    imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                                    contentDescription = null,
                                    tint = Color.LightGray
                                )
                            }

                            // Expandable Details Drawer
                            if (isExpanded) {
                                Spacer(modifier = Modifier.height(16.dp))

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    color = Color(0xFFF8F9FA),
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Row(verticalAlignment = Alignment.Top) {
                                            Icon(Icons.Outlined.Info, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Column {
                                                Text("Reason", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                                Text(
                                                    text = application.leave_reason ?: "No reason provided",
                                                    fontSize = 14.sp,
                                                    color = Color(0xFF343A40),
                                                    modifier = Modifier.padding(top = 2.dp)
                                                )
                                            }
                                        }

                                        if (application.leave_decisionDate != null) {
                                            Spacer(modifier = Modifier.height(12.dp))
                                            Text("Decision", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                            Text(
                                                text = "By ${application.leave_decidedBy ?: "-"} on ${application.leave_decisionDate}",
                                                fontSize = 14.sp,
                                                color = Color(0xFF343A40)
                                            )
                                            Text(
                                                text = "Remark: ${application.leave_remark ?: "None"}",
                                                fontSize = 14.sp,
                                                color = Color(0xFF343A40)
                                            )
                                        }

                                        if (!application.leave_attachment.isNullOrEmpty()) {
                                            Spacer(modifier = Modifier.height(12.dp))
                                            Row(verticalAlignment = Alignment.Top) {
                                                Icon(Icons.Outlined.DateRange, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Column {
                                                    Text("Attachment", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color.Gray)
                                                    Text(
                                                        text = application.leave_attachment.substringAfterLast("/"),
                                                        fontSize = 14.sp,
                                                        color = Color(0xFF2E7D32),
                                                        fontWeight = FontWeight.Medium,
                                                        modifier = Modifier.padding(top = 2.dp)
                                                    )
                                                }
                                            }
                                        }
                                    }
                                }

                                // Interactive action buttons display block triggers strictly when state is pending
                                if (application.leave_status.equals("Pending", ignoreCase = true)) {
                                    Spacer(modifier = Modifier.height(16.dp))
                                    OutlinedButton(
                                        onClick = { onCancelApplication(application.leave_id) },
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height(46.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFC62828)),
                                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFEBEE))
                                    ) {
                                        Text("Cancel Application", fontWeight = FontWeight.Bold, fontSize = 14.sp)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}