package com.example.cutilah.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutilah.database.LeaveApplicationEntity
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.ui.platform.LocalContext
import com.example.cutilah.database.CutiLahDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TeamRequestsScreen(
    allRequests: List<LeaveApplicationEntity>,
    onActionClicked: (id: Int, status: String) -> Unit,
    onNavigateBack: () -> Unit
) {
    var selectedFilter by remember { mutableStateOf("Pending") }
    val filteredRequests = allRequests.filter {
        it.leave_status.equals(selectedFilter, ignoreCase = true)
    }
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
    ) {
        // Tha Header of the Screen
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFF2E7D32), shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .padding(top = 20.dp, bottom = 24.dp, start = 16.dp, end = 16.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onNavigateBack,
                        colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White.copy(alpha = 0.15f))
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = "Team Requests", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }

                Spacer(modifier = Modifier.height(20.dp))

                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf("Pending", "Approved", "Rejected").forEach { status ->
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

        // List Of Employee Application Request (Pending, Approved, Rejected)
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            if (filteredRequests.isEmpty()) {
                item {
                    Box(modifier = Modifier.fillParentMaxSize(), contentAlignment = Alignment.Center) {
                        Text(text = "No $selectedFilter requests found.", color = Color.Gray)
                    }
                }
            } else {
                items(filteredRequests) { request ->
                    DetailedRequestCard(request = request, onAction = onActionClicked)
                }
            }
        }
    }
}

@Composable
fun DetailedRequestCard(request: LeaveApplicationEntity, onAction: (Int, String) -> Unit) {
    var justificationComment by remember { mutableStateOf("") }

    var applicantName by remember { mutableStateOf("Loading...") }

    val context = LocalContext.current
    val dao = remember { CutiLahDatabase.getDatabase(context).leaveDao() }

    // Fetch Employee Name from Database
    LaunchedEffect(request.emp_id_fk) {
        withContext(Dispatchers.IO) {
            val employee = dao.getEmployeeById(request.emp_id_fk)
            if (employee != null) {
                applicantName = employee.emp_name
            } else {
                applicantName = "User (${request.emp_id_fk})" // Fallback safety name string
            }
        }
    }
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            // Header Info Row
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(
                        modifier = Modifier.size(42.dp),
                        shape = CircleShape,
                        color = Color(0xFFEAF6ED)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Icon(
                                imageVector = androidx.compose.material.icons.Icons.Default.Person,
                                contentDescription = "Profile Picture",
                                tint = Color(0xFF2E7D32),
                                modifier = Modifier.fillMaxSize().padding(6.dp) // Scales down to look like a clean avatar silhouette
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column {
                        Text(text = applicantName, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F2C59))
                        Text(text = "${request.leave_type} Leave", fontSize = 13.sp, color = Color.Gray)
                    }
                }

                // View Details Label block style
                Surface(
                    color = Color(0xFFEAF6ED),
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = "View Details ", color = Color(0xFF2E7D32), fontSize = 12.sp, fontWeight = FontWeight.Medium)
                        Icon(Icons.Default.KeyboardArrowDown, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(14.dp))
                    }
                }
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Leave Application (Start Date - End Date)
            Surface(modifier = Modifier.fillMaxWidth(), color = Color(0xFFF8F9FA), shape = RoundedCornerShape(10.dp)) {
                Row(modifier = Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.DateRange, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(text = "${request.leave_start} - ${request.leave_end}", fontSize = 14.sp, color = Color(0xFF343A40), fontWeight = FontWeight.Medium)
                }
            }

            // Input Fields for Justification Comment by Manager
            if (request.leave_status.equals("Pending", ignoreCase = true)) {
                Spacer(modifier = Modifier.height(14.dp))
                OutlinedTextField(
                    value = justificationComment,
                    onValueChange = { justificationComment = it },
                    placeholder = { Text("Add a justification comment...", fontSize = 14.sp, color = Color.Gray) },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedContainerColor = Color(0xFFF8F9FA),
                        unfocusedContainerColor = Color(0xFFF8F9FA),
                        focusedBorderColor = Color(0xFFE9ECEF),
                        unfocusedBorderColor = Color(0xFFE9ECEF)
                    )
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Action Button for Leave Application
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    // Reject Button
                    OutlinedButton(
                        onClick = { onAction(request.leave_id, "Rejected") },
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFC62828)),
                        border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFFFFEBEE))
                    ) {
                        Text("Reject", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }

                    // Approve Button
                    Button(
                        onClick = { onAction(request.leave_id, "Approved") },
                        modifier = Modifier.weight(1f).height(48.dp),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                    ) {
                        Text("Approve", fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color.White)
                    }
                }
            } else {
                Spacer(modifier = Modifier.height(14.dp))
                HorizontalDivider(color = Color(0xFFF1F3F5))
                Spacer(modifier = Modifier.height(10.dp))
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(text = "Decision: ", fontSize = 14.sp, color = Color.Gray)
                    Text(
                        text = request.leave_status.uppercase(),
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = if (request.leave_status.equals("Approved", ignoreCase = true)) Color(0xFF2E7D32) else Color(0xFFC62828)
                    )
                }
            }
        }
    }
}