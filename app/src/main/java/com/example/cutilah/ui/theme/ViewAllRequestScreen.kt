package com.example.cutilah.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutilah.database.LeaveApplicationEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ViewAllRequestsScreen(
    department: String,
    allRequests: List<LeaveApplicationEntity>,
    onApprove: (Int, String) -> Unit,
    onReject: (Int, String) -> Unit,
    onNavigateBack: () -> Unit
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Pending", "History")

    // Filter requests based on selection state
    val filteredRequests = remember(allRequests, selectedTab) {
        if (selectedTab == 0) {
            allRequests.filter { it.leave_status.equals("Pending", ignoreCase = true) }
        } else {
            allRequests.filter { !it.leave_status.equals("Pending", ignoreCase = true) }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Team Requests - $department", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59)) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color(0xFF0F2C59))
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.White)
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(Color(0xFFF8F9FA))
                .padding(innerPadding)
        ) {
            // Tab Selection Header Row
            TabRow(
                selectedTabIndex = selectedTab,
                containerColor = Color.White,
                indicator = { tabPositions ->
                    TabRowDefaults.SecondaryIndicator(
                        Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                        color = Color(0xFF2E7D32)
                    )
                }
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        text = {
                            Text(
                                text = title,
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedTab == index) Color(0xFF2E7D32) else Color.Gray
                            )
                        }
                    )
                }
            }

            // Request Stream Builder Area
            if (filteredRequests.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No requests found.", color = Color.Gray, fontSize = 14.sp)
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredRequests, key = { it.leave_id }) { request ->
                        var remark by remember { mutableStateOf("") }
                        var remarkMissing by remember { mutableStateOf(false) }
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(14.dp),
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
                                        Text("Emp ID: ${request.emp_id_fk}", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFF0F2C59))
                                        Text("Applied on: ${request.leave_applyDate}", fontSize = 12.sp, color = Color.Gray)
                                    }

                                    // Status pill badge decoration
                                    Surface(
                                        color = when (request.leave_status.uppercase()) {
                                            "APPROVED" -> Color(0xFFEAF6ED)
                                            "REJECTED" -> Color(0xFFFFEBEE)
                                            else -> Color(0xFFFFF6ED)
                                        },
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text(
                                            text = request.leave_status.uppercase(),
                                            color = when (request.leave_status.uppercase()) {
                                                "APPROVED" -> Color(0xFF2E7D32)
                                                "REJECTED" -> Color(0xFFC62828)
                                                else -> Color(0xFFD97706)
                                            },
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }

                                Spacer(modifier = Modifier.height(10.dp))
                                HorizontalDivider(color = Color(0xFFF1F3F5))
                                Spacer(modifier = Modifier.height(10.dp))

                                Text("Type: ${request.leave_type}", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF495057))
                                Text("Duration: ${request.leave_start} to ${request.leave_end}", fontSize = 13.sp, color = Color(0xFF495057))
                                Text("Reason: ${request.leave_reason}", fontSize = 13.sp, color = Color.Gray)
                                request.leave_remark?.let {
                                    Text("Remark: $it", fontSize = 13.sp, color = Color.Gray)
                                }

                                // Render Action Items only on the Pending Tab view block
                                if (selectedTab == 0) {
                                    Spacer(modifier = Modifier.height(14.dp))
                                    OutlinedTextField(
                                        value = remark,
                                        onValueChange = { remark = it; remarkMissing = false },
                                        label = { Text("Remark (required to reject)") },
                                        isError = remarkMissing,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    if (remarkMissing) {
                                        Text("Enter a remark before rejecting.", fontSize = 12.sp, color = Color(0xFFC62828))
                                    }
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        Button(
                                            onClick = {
                                                if (remark.isBlank()) remarkMissing = true
                                                else onReject(request.leave_id, remark.trim())
                                            },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFFEBEE), contentColor = Color(0xFFC62828)),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier.height(36.dp)
                                        ) {
                                            Text("Reject", fontSize = 13.sp, fontWeight = FontWeight.Bold)
                                        }
                                        Spacer(modifier = Modifier.width(10.dp))
                                        Button(
                                            onClick = { onApprove(request.leave_id, remark.trim()) },
                                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                                            shape = RoundedCornerShape(8.dp),
                                            modifier = Modifier.height(36.dp)
                                        ) {
                                            Text("Approve", fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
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
}