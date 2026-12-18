package com.example.cutilah.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutilah.database.LeaveApplicationEntity
import com.example.cutilah.database.LeaveBalanceEntity

@Composable
fun ManagerDashboardScreen(
    managerName: String,
    managerDept: String,
    allRequests: List<LeaveApplicationEntity>,
    balances: List<LeaveBalanceEntity>,
    onNavigateToApplyLeave: () -> Unit,
    onNavigateToMyHistory: () -> Unit,
    onNavigateToViewAllRequests: () -> Unit
) {
    val pendingCount = allRequests.count {
        it.leave_status.uppercase() == "PENDING"
    }.toString()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = managerDept, color = Color.Gray, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(text = "Hello, $managerName", color = Color(0xFF0F2C59), fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFE8F5E9), CircleShape)
                    .border(1.dp, Color(0xFFC8E6C9), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = managerName.firstOrNull()?.toString() ?: "M",
                    color = Color(0xFF2E7D32),
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "My Personal Leave Quota",
            fontWeight = FontWeight.Bold,
            fontSize = 16.sp,
            color = Color(0xFF0F2C59)
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            if (balances.isEmpty()) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Box(modifier = Modifier.padding(16.dp), contentAlignment = Alignment.Center) {
                        Text("No active leave entitlements setup.", fontSize = 13.sp, color = Color.Gray)
                    }
                }
            } else {
                balances.forEach { balance ->
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .border(1.dp, Color(0xFFE9ECEF), RoundedCornerShape(14.dp)),
                        colors = CardDefaults.cardColors(containerColor = Color.White),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(text = balance.bal_type, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${balance.bal_leave} Days",
                                fontWeight = FontWeight.Bold,
                                fontSize = 16.sp,
                                color = Color(0xFF2E7D32)
                            )
                        }
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(28.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
        ) {
            Column(modifier = Modifier.fillMaxWidth()) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(Icons.Default.List, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Quick Actions", fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59), fontSize = 16.sp)
                }
                HorizontalDivider(color = Color(0xFFF1F3F5))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToApplyLeave() }
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Add, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "Apply Personal Leave", color = Color(0xFF343A40), fontWeight = FontWeight.Medium, fontSize = 15.sp)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.LightGray)
                }
                HorizontalDivider(color = Color(0xFFF1F3F5))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToMyHistory() }
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DateRange, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(text = "My Leave History", color = Color(0xFF343A40), fontWeight = FontWeight.Medium, fontSize = 15.sp)
                    }
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.LightGray)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Team Management Overview", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
        Spacer(modifier = Modifier.height(12.dp))

        Card(
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { onNavigateToViewAllRequests() }
                .border(1.dp, Color(0xFFE65100).copy(alpha = 0.15f), RoundedCornerShape(16.dp))
        ) {
            Row(
                modifier = Modifier.padding(20.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(text = pendingCount, fontSize = 32.sp, fontWeight = FontWeight.Bold, color = Color(0xFFE65100))
                    Text(text = "Pending Team Requests", fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFFE65100))
                    Text(text = "Click to view and approve applications", fontSize = 11.sp, color = Color(0xFFE65100).copy(alpha = 0.7f))
                }
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                    contentDescription = null,
                    tint = Color(0xFFE65100),
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}