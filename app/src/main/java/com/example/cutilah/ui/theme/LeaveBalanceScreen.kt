package com.example.cutilah.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutilah.database.LeaveBalanceEntity

@Composable
fun LeaveBalanceScreen(
    balances: List<LeaveBalanceEntity>,
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
            .padding(20.dp)
    ) {
        // --- HEADER SECTION ---
        Text(
            text = "My Leave Balances",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF0F2C59)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = "Balances automatically update once an application is approved.",
            fontSize = 13.sp,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(24.dp))

        // --- ENTITLEMENTS GRID ---
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(balances) { balance ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(1.dp, Color(0xFFE9ECEF), RoundedCornerShape(14.dp)),
                    elevation = CardDefaults.cardElevation(defaultElevation = 0.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.Start
                    ) {
                        // Leave Title (Fixed property to match your entity)
                        Text(
                            text = "${balance.bal_type} Leave",
                            fontSize = 15.sp,
                            fontWeight = FontWeight.SemiBold,
                            color = Color(0xFF0F2C59)
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Remaining / Available big indicator
                        Text(
                            text = "${balance.bal_leave}",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF2E7D32)
                        )

                        Text(
                            text = "Days Available",
                            fontSize = 12.sp,
                            color = Color.Gray,
                            fontWeight = FontWeight.Medium
                        )

                        Spacer(modifier = Modifier.height(12.dp))
                        // Replaced deprecated Divider with HorizontalDivider
                        HorizontalDivider(color = Color(0xFFF1F3F5), thickness = 1.dp)
                        Spacer(modifier = Modifier.height(8.dp))

                        // Small subtext tracking the total allocation boundary
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = "Total Allocated:",
                                fontSize = 11.sp,
                                color = Color.Gray
                            )
                            Text(
                                text = "${balance.bal_TotEntitlement} Days",
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF343A40)
                            )
                        }
                    }
                }
            }
        }
    }
}