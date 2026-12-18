package com.example.cutilah.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cutilah.database.EmployeeEntity

@Composable
fun ProfileScreen(
    user: EmployeeEntity?,
    onUpdateProfile: (name: String, phone: String, address: String) -> Unit,
    onUpdatePassword: (old: String, new: String) -> Unit,
    onLogout: () -> Unit
) {
    var showEditDialog by remember { mutableStateOf(false) }
    var showPasswordDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF8F9FA))
            .verticalScroll(rememberScrollState())
    ) {
        // --- GREEN HEADER PANEL ---
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    Color(0xFF2E7D32),
                    shape = RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp)
                )
                .padding(top = 20.dp, bottom = 28.dp, start = 20.dp, end = 20.dp)
        ) {
            Column {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { /* Back handle */ },
                        colors = IconButtonDefaults.iconButtonColors(containerColor = Color.White.copy(alpha = 0.15f))
                    ) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Text(text = "Profile", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                }

                Spacer(modifier = Modifier.height(24.dp))

                Row(verticalAlignment = Alignment.CenterVertically) {
                    Surface(modifier = Modifier.size(76.dp), shape = CircleShape, color = Color(0xFFEAF6ED)) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = user?.emp_name?.take(1)?.uppercase() ?: "S",
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFF2E7D32)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column {
                        Text(text = user?.emp_name ?: "User Name", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text(
                            text = "${user?.role} • ${user?.emp_department}",
                            fontSize = 14.sp,
                            color = Color.White.copy(alpha = 0.75f)
                        )
                    }
                }
            }
        }

        //Profile Information List
        Column(modifier = Modifier.padding(20.dp)) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = "PERSONAL INFORMATION",
                        fontSize = 13.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF0F2C59),
                        modifier = Modifier.padding(bottom = 12.dp)
                    )

                    InfoDisplayRow(icon = Icons.Outlined.Person, label = "Full Name", value = user?.emp_name ?: "-")
                    HorizontalDivider(color = Color(0xFFF1F3F5), modifier = Modifier.padding(vertical = 12.dp))

                    InfoDisplayRow(icon = Icons.Outlined.Email, label = "Email Address", value = user?.emp_email ?: "-")
                    HorizontalDivider(color = Color(0xFFF1F3F5), modifier = Modifier.padding(vertical = 12.dp))

                    InfoDisplayRow(icon = Icons.Outlined.Phone, label = "Phone Number", value = user?.emp_hpnum ?: "-")
                    HorizontalDivider(color = Color(0xFFF1F3F5), modifier = Modifier.padding(vertical = 12.dp))

                    InfoDisplayRow(icon = Icons.Outlined.LocationOn, label = "Home Address", value = user?.emp_address ?: "-")
                    HorizontalDivider(color = Color(0xFFF1F3F5), modifier = Modifier.padding(vertical = 12.dp))

                    InfoDisplayRow(icon = Icons.Outlined.Home, label = "Department", value = user?.emp_department ?: "-")
                }
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Update Information List Button
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
            ) {
                Column {
                    MenuActionRow(icon = Icons.Outlined.Edit, title = "Edit Profile", iconColor = Color(0xFF2E7D32), onClick = { showEditDialog = true })
                    HorizontalDivider(color = Color(0xFFF1F3F5))
                    MenuActionRow(icon = Icons.Outlined.Lock, title = "Change Password", iconColor = Color(0xFF2E7D32), onClick = { showPasswordDialog = true })
                    HorizontalDivider(color = Color(0xFFF1F3F5))
                    MenuActionRow(icon = Icons.Outlined.ExitToApp, title = "Log Out", iconColor = Color(0xFFC62828), showArrow = false, onClick = onLogout)
                }
            }
        }
    }

    // Pop-up Box for Edit Profile
    if (showEditDialog) {
        var nameInput by remember { mutableStateOf(user?.emp_name ?: "") }
        var phoneInput by remember { mutableStateOf(user?.emp_hpnum ?: "") }
        var addressInput by remember { mutableStateOf(user?.emp_address ?: "") }

        AlertDialog(
            onDismissRequest = { showEditDialog = false },
            properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false),
            modifier = Modifier.padding(24.dp),
            containerColor = Color.White,
            shape = RoundedCornerShape(24.dp),
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Column {
                            Text(text = "Edit Profile", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                            Text(text = "Update your personal information.", fontSize = 13.sp, color = Color(0xFF6C757D))
                        }
                        IconButton(onClick = { showEditDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Gray)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    // Edit Name in the Pop-up Box
                    Text("FULL NAME", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6C757D))
                    OutlinedTextField(
                        value = nameInput,
                        onValueChange = { nameInput = it },
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8F9FA),
                            unfocusedContainerColor = Color(0xFFF8F9FA),
                            focusedBorderColor = Color(0xFFE9ECEF),
                            unfocusedBorderColor = Color(0xFFE9ECEF)
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    //Edit Phone Number in the Pop-up Box
                    Text("PHONE NUMBER", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6C757D))
                    OutlinedTextField(
                        value = phoneInput,
                        onValueChange = { phoneInput = it },
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8F9FA),
                            unfocusedContainerColor = Color(0xFFF8F9FA),
                            focusedBorderColor = Color(0xFFE9ECEF),
                            unfocusedBorderColor = Color(0xFFE9ECEF)
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    //Edit Home Address in the Pop-up Box
                    Text("HOME ADDRESS", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6C757D))
                    OutlinedTextField(
                        value = addressInput,
                        onValueChange = { addressInput = it },
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp).height(80.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8F9FA),
                            unfocusedContainerColor = Color(0xFFF8F9FA),
                            focusedBorderColor = Color(0xFFE9ECEF),
                            unfocusedBorderColor = Color(0xFFE9ECEF)
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    //Button to Save Profile Information Change
                    Button(
                        onClick = {
                            onUpdateProfile(nameInput, phoneInput, addressInput)
                            showEditDialog = false
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                    ) {
                        Text("Save Profile", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                }
            },
            confirmButton = {}
        )
    }

    //Pop-up Box for Change Password
    if (showPasswordDialog) {
        var currentPassword by remember { mutableStateOf("") }
        var newPassword by remember { mutableStateOf("") }

        AlertDialog(
            onDismissRequest = { showPasswordDialog = false },
            properties = androidx.compose.ui.window.DialogProperties(usePlatformDefaultWidth = false),
            modifier = Modifier.padding(24.dp),
            containerColor = Color.White,
            shape = RoundedCornerShape(24.dp),
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.Top) {
                        Column {
                            Text(text = "Change Password", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                            Text(text = "Please enter your new password.", fontSize = 13.sp, color = Color(0xFF6C757D))
                        }
                        IconButton(onClick = { showPasswordDialog = false }) {
                            Icon(Icons.Default.Close, contentDescription = "Close", tint = Color.Gray)
                        }
                    }

                    Spacer(modifier = Modifier.height(20.dp))

                    //Current Password Section in the Change Password Pop-up Box
                    Text("CURRENT PASSWORD", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6C757D))
                    OutlinedTextField(
                        value = currentPassword,
                        onValueChange = { currentPassword = it },
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        visualTransformation = PasswordVisualTransformation(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8F9FA),
                            unfocusedContainerColor = Color(0xFFF8F9FA),
                            focusedBorderColor = Color(0xFFE9ECEF),
                            unfocusedBorderColor = Color(0xFFE9ECEF)
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    //New Password Section in the Change Password Pop-up Box
                    Text("NEW PASSWORD", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF6C757D))
                    OutlinedTextField(
                        value = newPassword,
                        onValueChange = { newPassword = it },
                        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
                        shape = RoundedCornerShape(12.dp),
                        visualTransformation = PasswordVisualTransformation(),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor = Color(0xFFF8F9FA),
                            unfocusedContainerColor = Color(0xFFF8F9FA),
                            focusedBorderColor = Color(0xFFE9ECEF),
                            unfocusedBorderColor = Color(0xFFE9ECEF)
                        )
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    //Button to Save Password Change
                    Button(
                        onClick = {
                            onUpdatePassword(currentPassword, newPassword)
                            showPasswordDialog = false
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                    ) {
                        Text("Update Password", fontWeight = FontWeight.Bold, fontSize = 15.sp)
                    }
                }
            },
            confirmButton = {}
        )
    }
}

@Composable
fun InfoDisplayRow(icon: ImageVector, label: String, value: String) {
    Row(modifier = Modifier.fillMaxWidth(), verticalAlignment = Alignment.Top) {
        Icon(icon, contentDescription = null, tint = Color.Gray, modifier = Modifier.size(20.dp))
        Spacer(modifier = Modifier.width(14.dp))
        Column {
            Text(text = label, fontSize = 12.sp, color = Color.Gray)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = value, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = Color(0xFF343A40))
        }
    }
}

@Composable
fun MenuActionRow(icon: ImageVector, title: String, iconColor: Color, showArrow: Boolean = true, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 14.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Surface(modifier = Modifier.size(34.dp), shape = CircleShape, color = iconColor.copy(alpha = 0.1f)) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(icon, contentDescription = null, tint = iconColor, modifier = Modifier.size(18.dp))
                }
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(text = title, fontSize = 15.sp, fontWeight = FontWeight.Medium, color = if (!showArrow) Color(0xFFC62828) else Color(0xFF343A40))
        }
        if (showArrow) {
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.LightGray)
        }
    }
}