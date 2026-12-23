package com.example.cutilah.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.example.cutilah.database.EmployeeEntity
import com.example.cutilah.database.LeavePolicyEntity
import com.example.cutilah.database.LeaveBalanceEntity

@Composable
fun AdminDashboardScreen(
    policies: List<LeavePolicyEntity>,
    employees: List<EmployeeEntity>,
    balances: List<LeaveBalanceEntity>,
    onAddPolicy: (String, Int, String) -> Unit,
    onEditPolicy: (LeavePolicyEntity) -> Unit,
    onDeletePolicy: (Int) -> Unit,
    onAddEmployee: (String, String, String, String, String, String, String, String) -> Unit,
    onEditEmployee: (EmployeeEntity) -> Unit,
    onResetPassword: (String, String) -> Unit,
    onDeleteEmployee: (String) -> Unit
) {
    var currentPanel by remember { mutableStateOf("dashboard") }

    Box(modifier = Modifier.fillMaxSize()) {
        when (currentPanel) {
            "dashboard" -> AdminDashboardPanel(
                balances = balances,
                onNavigateToPolicies = { currentPanel = "policies" },
                onNavigateToEmployees = { currentPanel = "employees" }
            )
            "policies" -> ManageLeavePoliciesPanel(
                policies = policies,
                onBack = { currentPanel = "dashboard" },
                onAddPolicy = onAddPolicy,
                onEditPolicy = onEditPolicy,
                onDeletePolicy = onDeletePolicy
            )
            "employees" -> ManageEmployeesPanel(
                employees = employees,
                onBack = { currentPanel = "dashboard" },
                onAddEmployee = onAddEmployee,
                onEditEmployee = onEditEmployee,
                onResetPassword = onResetPassword,
                onDeleteEmployee = onDeleteEmployee
            )
        }
    }
}

@Composable
fun AdminDashboardPanel(
    balances: List<LeaveBalanceEntity>,
    onNavigateToPolicies: () -> Unit,
    onNavigateToEmployees: () -> Unit
) {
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
                Text(text = "HR", color = Color.Gray, fontSize = 14.sp, fontWeight = FontWeight.Bold)
                Text(text = "Hello, System", color = Color(0xFF0F2C59), fontSize = 26.sp, fontWeight = FontWeight.Bold)
            }
            Box(
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFE8F5E9), CircleShape)
                    .border(1.dp, Color(0xFFC8E6C9), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(text = "S", color = Color(0xFF2E7D32), fontSize = 18.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(text = "My Personal Leave Quota", fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF0F2C59))
        Spacer(modifier = Modifier.height(10.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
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
                        Column(modifier = Modifier.padding(14.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = balance.bal_type, fontSize = 12.sp, color = Color.Gray, fontWeight = FontWeight.Medium)
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = "${balance.bal_leave} Days", modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center, fontWeight = FontWeight.Bold, fontSize = 16.sp, color = Color(0xFF2E7D32))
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
                    Icon(Icons.Default.Refresh, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(20.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(text = "Quick Links", fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59), fontSize = 16.sp)
                }
                HorizontalDivider(color = Color(0xFFF1F3F5))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToPolicies() }
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Manage Leave Types", color = Color(0xFF1A237E), fontWeight = FontWeight.Medium, fontSize = 15.sp)
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.LightGray)
                }
                HorizontalDivider(color = Color(0xFFF1F3F5))

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onNavigateToEmployees() }
                        .padding(20.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "Manage Employees", color = Color(0xFF1A237E), fontWeight = FontWeight.Medium, fontSize = 15.sp)
                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = Color.LightGray)
                }
            }
        }

        Spacer(modifier = Modifier.height(32.dp))
        Text(text = "Request Summary (All Depts)", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
        Spacer(modifier = Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SummaryCounterCard(modifier = Modifier.weight(1f), count = "2", statusLabel = "PENDING", containerColor = Color(0xFFFFF3E0), fontColor = Color(0xFFE65100))
            SummaryCounterCard(modifier = Modifier.weight(1f), count = "2", statusLabel = "APPROVED", containerColor = Color(0xFFE8F5E9), fontColor = Color(0xFF2E7D32))
            SummaryCounterCard(modifier = Modifier.weight(1f), count = "0", statusLabel = "REJECTED", containerColor = Color(0xFFFFEBEE), fontColor = Color(0xFFC62828))
        }
    }
}

@Composable
fun ManageLeavePoliciesPanel(
    policies: List<LeavePolicyEntity>,
    onBack: () -> Unit,
    onAddPolicy: (String, Int, String) -> Unit,
    onEditPolicy: (LeavePolicyEntity) -> Unit,
    onDeletePolicy: (Int) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var editingPolicy by remember { mutableStateOf<LeavePolicyEntity?>(null) }
    var policyToDelete by remember { mutableStateOf<LeavePolicyEntity?>(null) }
    var showSuccessAlert by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F9FA))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .background(Color(0xFF2E7D32))
                .padding(start = 16.dp, bottom = 16.dp, end = 16.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                ) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.White) }
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = "Manage Leave Types", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Refresh, contentDescription = null, tint = Color(0xFF2E7D32))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Leave Policies", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
            }
            Button(
                onClick = { showAddDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8F5E9), contentColor = Color(0xFF2E7D32)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Policy", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(policies) { item ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.border(1.dp, Color(0xFFE9ECEF), RoundedCornerShape(14.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(text = item.policy_leaveType, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(text = item.policy_description, fontSize = 13.sp, color = Color.Gray)
                            }
                            Box(
                                modifier = Modifier.background(Color(0xFFE8F5E9), RoundedCornerShape(12.dp)).padding(horizontal = 10.dp, vertical = 4.dp)
                            ) {
                                Text(text = "${item.policy_maxDay} Days", color = Color(0xFF2E7D32), fontSize = 12.sp, fontWeight = FontWeight.Bold)
                            }
                        }
                        Spacer(modifier = Modifier.height(14.dp))
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                            OutlinedButton(onClick = { editingPolicy = item }, shape = RoundedCornerShape(8.dp), modifier = Modifier.height(32.dp)) {
                                Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Edit", fontSize = 12.sp)
                            }
                            Spacer(modifier = Modifier.width(10.dp))
                            OutlinedButton(onClick = { policyToDelete = item }, shape = RoundedCornerShape(8.dp), colors = ButtonDefaults.outlinedButtonColors(contentColor = Color(0xFFC62828)), modifier = Modifier.height(32.dp)) {
                                Icon(Icons.Default.Delete, contentDescription = null, modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text("Delete", fontSize = 12.sp)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        PolicyFormDialog(title = "Add Leave Policy", actionText = "Create Policy", onDismiss = { showAddDialog = false }) { name, days, desc ->
            onAddPolicy(name, days, desc)
            showAddDialog = false
        }
    }

    editingPolicy?.let { policy ->
        PolicyFormDialog(title = "Edit Leave Policy", actionText = "Save Changes", policy = policy, onDismiss = { editingPolicy = null }) { name, days, desc ->
            onEditPolicy(LeavePolicyEntity(policy_id = policy.policy_id, policy_leaveType = name, policy_maxDay = days, policy_description = desc))
            editingPolicy = null
        }
    }

    policyToDelete?.let { policy ->
        DeleteConfirmationModal(policyName = policy.policy_leaveType, onDismiss = { policyToDelete = null }) {
            onDeletePolicy(policy.policy_id)
            policyToDelete = null
            showSuccessAlert = true
        }
    }

    if (showSuccessAlert) {
        SuccessConfirmationModal { showSuccessAlert = false }
    }
}

fun onDeletePolicy(p1: String) {}

@Composable
fun ManageEmployeesPanel(
    employees: List<EmployeeEntity>,
    onBack: () -> Unit,
    onAddEmployee: (String, String, String, String, String, String, String, String) -> Unit,
    onEditEmployee: (EmployeeEntity) -> Unit,
    onResetPassword: (String, String) -> Unit,
    onDeleteEmployee: (String) -> Unit
) {
    var showAddDialog by remember { mutableStateOf(false) }
    var editingStaff by remember { mutableStateOf<EmployeeEntity?>(null) }
    var passwordResetStaff by remember { mutableStateOf<EmployeeEntity?>(null) }
    var staffToDelete by remember { mutableStateOf<EmployeeEntity?>(null) }

    Column(modifier = Modifier.fillMaxSize().background(Color(0xFFF8F9FA))) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(110.dp)
                .clip(RoundedCornerShape(bottomStart = 24.dp, bottomEnd = 24.dp))
                .background(Color(0xFF2E7D32))
                .padding(start = 16.dp, bottom = 16.dp, end = 16.dp),
            contentAlignment = Alignment.BottomStart
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier.background(Color.White.copy(alpha = 0.2f), RoundedCornerShape(12.dp))
                ) { Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null, tint = Color.White) }
                Spacer(modifier = Modifier.width(16.dp))
                Text(text = "Manage Employees", color = Color.White, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF2E7D32))
                Spacer(modifier = Modifier.width(8.dp))
                Text(text = "Employee List", fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
            }
            Button(
                onClick = { showAddDialog = true },
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE8F5E9), contentColor = Color(0xFF2E7D32)),
                shape = RoundedCornerShape(8.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                Spacer(modifier = Modifier.width(4.dp))
                Text("Add Employee", fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = PaddingValues(horizontal = 20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            items(employees) { staff ->
                Card(
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = Color.White),
                    modifier = Modifier.border(1.dp, Color(0xFFE9ECEF), RoundedCornerShape(14.dp))
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(modifier = Modifier.size(42.dp).background(Color(0xFFF1F3F5), CircleShape), contentAlignment = Alignment.Center) {
                                Text(text = staff.emp_name.firstOrNull()?.toString() ?: "U", fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(text = staff.emp_name, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF343A40))
                                    if (staff.role.uppercase() == "ADMIN") {
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(14.dp))
                                    }
                                }
                                Text(text = "${staff.role} • ${staff.emp_department}", fontSize = 13.sp, color = Color.Gray)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFF8F9FA), RoundedCornerShape(10.dp)).padding(10.dp)) {
                            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                Text(text = "Email: ${staff.emp_email}", fontSize = 11.sp, color = Color.Gray)
                                Text(text = "Phone: ${staff.emp_hpnum}", fontSize = 11.sp, color = Color.Gray)
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End, verticalAlignment = Alignment.CenterVertically) {
                            IconButton(onClick = { passwordResetStaff = staff }) { Icon(Icons.Default.Lock, contentDescription = "Reset Password", tint = Color(0xFFEF6C00), modifier = Modifier.size(18.dp)) }
                            IconButton(onClick = { editingStaff = staff }) { Icon(Icons.Default.Edit, contentDescription = "Edit Profile", tint = Color(0xFF2E7D32), modifier = Modifier.size(18.dp)) }
                            IconButton(onClick = { staffToDelete = staff }) { Icon(Icons.Default.Delete, contentDescription = "Delete", tint = Color(0xFFC62828), modifier = Modifier.size(18.dp)) }
                        }
                    }
                }
            }
        }
    }

    if (showAddDialog) {
        EmployeeFormDialog(
            onDismiss = { showAddDialog = false },
            onSave = { id, name, email, phone, password, dept, address, role ->
                onAddEmployee(id, name, email, phone, password, dept, address, role)
                showAddDialog = false
            }
        )
    }

    editingStaff?.let { staff ->
        EditEmployeeFormDialog(
            employee = staff,
            onDismiss = { editingStaff = null },
            onSave = { updatedStaff ->
                onEditEmployee(updatedStaff)
                editingStaff = null
            }
        )
    }

    passwordResetStaff?.let { staff ->
        PasswordResetDialog(
            employeeName = staff.emp_name,
            onDismiss = { passwordResetStaff = null },
            onConfirmReset = { newPass ->
                onResetPassword(staff.emp_id, newPass)
                passwordResetStaff = null
            }
        )
    }

    staffToDelete?.let { staff ->
        DeleteEmployeeConfirmationDialog(
            employee = staff,
            onDismiss = { staffToDelete = null },
            onConfirmDelete = {
                onDeleteEmployee(staff.emp_id)
            }
        )
    }
}

@Composable
fun EmployeeFormDialog(
    onDismiss: () -> Unit,
    onSave: (String, String, String, String, String, String, String, String) -> Unit
) {
    var id by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var department by remember { mutableStateOf("Software Engineering") }
    var address by remember { mutableStateOf("") }
    var role by remember { mutableStateOf("EMPLOYEE") }

    var roleExpanded by remember { mutableStateOf(false) }
    val roles = listOf("EMPLOYEE", "MANAGER", "ADMIN")

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth().padding(8.dp)) {
            Column(
                modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Add New Employee", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, contentDescription = null, tint = Color.LightGray) }
                }

                OutlinedTextField(value = id, onValueChange = { id = it }, label = { Text("Employee ID") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email Address") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = password, onValueChange = { password = it }, label = { Text("Password") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = department, onValueChange = { department = it }, label = { Text("Department") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Home Address") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))

                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = role,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Role") },
                        trailingIcon = { Icon(Icons.Default.ArrowDropDown, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(10.dp)
                    )
                    Box(modifier = Modifier.matchParentSize().clickable { roleExpanded = true })
                    DropdownMenu(expanded = roleExpanded, onDismissRequest = { roleExpanded = false }) {
                        roles.forEach { r ->
                            DropdownMenuItem(text = { Text(r) }, onClick = { role = r; roleExpanded = false })
                        }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = { if (id.isNotEmpty() && name.isNotEmpty()) onSave(id, name, email, phone, password, department, address, role) },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                ) { Text("Save Employee", fontWeight = FontWeight.Bold, color = Color.White) }
            }
        }
    }
}

@Composable
fun PolicyFormDialog(title: String, actionText: String, policy: LeavePolicyEntity? = null, onDismiss: () -> Unit, onAction: (String, Int, String) -> Unit) {
    var name by remember { mutableStateOf(policy?.policy_leaveType ?: "") }
    var maxDays by remember { mutableStateOf(policy?.policy_maxDay?.toString() ?: "") }
    var desc by remember { mutableStateOf(policy?.policy_description ?: "") }
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth().padding(12.dp)) {
            Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text(text = title, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, contentDescription = null, tint = Color.LightGray) }
                }
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Leave Type Name") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
                OutlinedTextField(value = maxDays, onValueChange = { maxDays = it }, label = { Text("Maximum Days") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp))
                OutlinedTextField(value = desc, onValueChange = { desc = it }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth().height(100.dp), shape = RoundedCornerShape(12.dp))
                Button(onClick = { onAction(name, maxDays.toIntOrNull() ?: 0, desc) }, modifier = Modifier.fillMaxWidth().height(48.dp), shape = RoundedCornerShape(12.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))) { Text(actionText, color = Color.White, fontWeight = FontWeight.Bold) }
            }
        }
    }
}

@Composable
fun DeleteConfirmationModal(policyName: String, onDismiss: () -> Unit, onDeleteConfirmed: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFD32F2F), modifier = Modifier.size(28.dp))
                Text("Delete Leave Policy?", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(onClick = onDismiss, modifier = Modifier.weight(1f).height(46.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF1F3F5), contentColor = Color(0xFF0F2C59))) { Text("Cancel") }
                    Button(onClick = onDeleteConfirmed, modifier = Modifier.weight(1f).height(46.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F))) { Text("Delete", color = Color.White) }
                }
            }
        }
    }
}

@Composable
fun SuccessConfirmationModal(onDismiss: () -> Unit) {
    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(24.dp), colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth().padding(16.dp)) {
            Column(modifier = Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(28.dp))
                Text("Success", fontSize = 20.sp, fontWeight = FontWeight.Bold)
                Button(onClick = onDismiss, modifier = Modifier.fillMaxWidth().height(46.dp), colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))) { Text("Done", color = Color.White) }
            }
        }
    }
}

@Composable
fun SummaryCounterCard(modifier: Modifier, count: String, statusLabel: String, containerColor: Color, fontColor: Color) {
    Box(
        modifier = modifier
            .height(100.dp)
            .background(containerColor, RoundedCornerShape(16.dp))
            .border(1.dp, fontColor.copy(alpha = 0.15f), RoundedCornerShape(16.dp)),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(text = count, fontSize = 28.sp, fontWeight = FontWeight.Bold, color = fontColor)
            Spacer(modifier = Modifier.height(2.dp))
            Text(text = statusLabel, fontSize = 11.sp, fontWeight = FontWeight.Bold, color = fontColor)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditEmployeeFormDialog(
    employee: EmployeeEntity,
    onDismiss: () -> Unit,
    onSave: (EmployeeEntity) -> Unit
) {
    var name by remember { mutableStateOf(employee.emp_name) }
    var email by remember { mutableStateOf(employee.emp_email) }
    var phone by remember { mutableStateOf(employee.emp_hpnum) }
    var department by remember { mutableStateOf(employee.emp_department) }
    var address by remember { mutableStateOf(employee.emp_address) }
    var role by remember { mutableStateOf(employee.role) }
    var roleExpanded by remember { mutableStateOf(false) }
    val roles = listOf("EMPLOYEE", "MANAGER", "ADMIN")

    Dialog(onDismissRequest = onDismiss) {
        Card(shape = RoundedCornerShape(20.dp), colors = CardDefaults.cardColors(containerColor = Color.White), modifier = Modifier.fillMaxWidth().padding(8.dp)) {
            Column(modifier = Modifier.padding(20.dp).verticalScroll(rememberScrollState()), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Text("Edit Employee Info", fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                    IconButton(onClick = onDismiss) { Icon(Icons.Default.Close, contentDescription = null, tint = Color.LightGray) }
                }

                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Full Name") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email Address") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = phone, onValueChange = { phone = it }, label = { Text("Phone Number") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = department, onValueChange = { department = it }, label = { Text("Department") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))
                OutlinedTextField(value = address, onValueChange = { address = it }, label = { Text("Home Address") }, modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp))

                Box(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = role, onValueChange = {}, readOnly = true, label = { Text("Role") },
                        trailingIcon = { Icon(Icons.Default.ArrowDropDown, contentDescription = null) },
                        modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(10.dp)
                    )
                    Box(modifier = Modifier.matchParentSize().clickable { roleExpanded = true })
                    DropdownMenu(expanded = roleExpanded, onDismissRequest = { roleExpanded = false }) {
                        roles.forEach { r -> DropdownMenuItem(text = { Text(r) }, onClick = { role = r; roleExpanded = false }) }
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))
                Button(
                    onClick = {
                        if (name.isNotEmpty() && email.isNotEmpty()) {
                            onSave(employee.copy(emp_name = name, emp_email = email, emp_hpnum = phone, emp_department = department, emp_address = address, role = role))
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                    shape = RoundedCornerShape(12.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32))
                ) { Text("Save Changes", fontWeight = FontWeight.Bold, color = Color.White) }
            }
        }
    }
}

@Composable
fun PasswordResetDialog(
    employeeName: String,
    onDismiss: () -> Unit,
    onConfirmReset: (String) -> Unit
) {
    var generatedPassword by remember { mutableStateOf<String?>(null) }

    if (generatedPassword == null) {
        Dialog(onDismissRequest = onDismiss) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(
                        modifier = Modifier.size(56.dp).background(Color(0xFFFFF9C4), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFEF6C00), modifier = Modifier.size(28.dp))
                    }

                    Text(text = "Reset Temporary Password?", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59), textAlign = TextAlign.Center)
                    Text(text = "Are you sure you want to reset this employee's temporary password?", fontSize = 14.sp, color = Color(0xFF5A6A85), textAlign = TextAlign.Center)

                    Spacer(modifier = Modifier.height(8.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            onClick = onDismiss, modifier = Modifier.weight(1f).height(46.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF1F3F5), contentColor = Color(0xFF0F2C59)),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Cancel", fontWeight = FontWeight.Bold) }

                        Button(
                            onClick = {
                                val allowedChars = ('A'..'Z') + ('0'..'9')
                                generatedPassword = "TMP" + (1..6).map { allowedChars.random() }.joinToString("")
                            },
                            modifier = Modifier.weight(1f).height(46.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Yes", fontWeight = FontWeight.Bold, color = Color.White) }
                    }
                }
            }
        }
    } else {
        Dialog(onDismissRequest = {
            onConfirmReset(generatedPassword!!)
            onDismiss()
        }) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(modifier = Modifier.size(56.dp).background(Color(0xFFE8F5E9), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(28.dp))
                    }

                    Text(text = "Password Reset Successful", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59), textAlign = TextAlign.Center)
                    Text(text = employeeName, fontSize = 15.sp, fontWeight = FontWeight.SemiBold, color = Color(0xFF343A40), textAlign = TextAlign.Center)

                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(Color(0xFFE8F5E9), RoundedCornerShape(16.dp))
                            .border(1.dp, Color(0xFFC8E6C9), RoundedCornerShape(16.dp))
                            .padding(vertical = 16.dp, horizontal = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = "TEMPORARY PASSWORD", fontSize = 11.sp, fontWeight = FontWeight.Bold, color = Color(0xFF1B5E20), letterSpacing = 1.sp)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(text = generatedPassword!!, fontSize = 24.sp, fontWeight = FontWeight.Bold, color = Color(0xFF2E7D32), letterSpacing = 1.5.sp)
                        }
                    }

                    Box(modifier = Modifier.fillMaxWidth().background(Color(0xFFF8F9FA), RoundedCornerShape(12.dp)).padding(12.dp), contentAlignment = Alignment.Center) {
                        Text(text = "The employee must change this password upon next login.", fontSize = 11.sp, color = Color(0xFF5A6A85), textAlign = TextAlign.Center)
                    }

                    Spacer(modifier = Modifier.height(4.dp))

                    Button(
                        onClick = {
                            onConfirmReset(generatedPassword!!)
                            onDismiss()
                        },
                        modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)),
                        shape = RoundedCornerShape(12.dp)
                    ) { Text("Done", fontWeight = FontWeight.Bold, color = Color.White) }
                }
            }
        }
    }
}

@Composable
fun DeleteEmployeeConfirmationDialog(
    employee: EmployeeEntity,
    onDismiss: () -> Unit,
    onConfirmDelete: () -> Unit
) {
    var isDeleted by remember { mutableStateOf(false) }

    if (!isDeleted) {
        Dialog(onDismissRequest = onDismiss) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(modifier = Modifier.size(56.dp).background(Color(0xFFFFEBEE), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.Warning, contentDescription = null, tint = Color(0xFFD32F2F), modifier = Modifier.size(28.dp))
                    }

                    Text(text = "Delete Employee?", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59), textAlign = TextAlign.Center)
                    Text(text = "Are you sure you want to delete this employee?", fontSize = 14.sp, color = Color(0xFF5A6A85), textAlign = TextAlign.Center)

                    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color(0xFFF8F9FA)), shape = RoundedCornerShape(16.dp)) {
                        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = employee.emp_name, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = employee.emp_department, fontSize = 13.sp, color = Color(0xFF5A6A85))
                        }
                    }

                    Text(text = "This action cannot be undone.", fontSize = 12.sp, fontWeight = FontWeight.Medium, color = Color(0xFFD32F2F), textAlign = TextAlign.Center)

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            onClick = onDismiss, modifier = Modifier.weight(1f).height(46.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF1F3F5), contentColor = Color(0xFF0F2C59)),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Cancel", fontWeight = FontWeight.Bold) }

                        Button(
                            onClick = {
                                onConfirmDelete()
                                isDeleted = true
                            },
                            modifier = Modifier.weight(1f).height(46.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFD32F2F)),
                            shape = RoundedCornerShape(12.dp)
                        ) { Text("Delete", fontWeight = FontWeight.Bold, color = Color.White) }
                    }
                }
            }
        }
    } else {
        Dialog(onDismissRequest = onDismiss) {
            Card(
                shape = RoundedCornerShape(24.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    Box(modifier = Modifier.size(56.dp).background(Color(0xFFE8F5E9), CircleShape), contentAlignment = Alignment.Center) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF2E7D32), modifier = Modifier.size(28.dp))
                    }

                    Text(text = "Employee Deleted Successfully", fontSize = 20.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59), textAlign = TextAlign.Center)

                    Card(modifier = Modifier.fillMaxWidth(), colors = CardDefaults.cardColors(containerColor = Color.White), shape = RoundedCornerShape(16.dp)) {
                        Column(modifier = Modifier.fillMaxWidth().padding(16.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(text = employee.emp_name, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Color(0xFF0F2C59))
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(text = employee.emp_department, fontSize = 13.sp, color = Color(0xFF5A6A85))
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = onDismiss, modifier = Modifier.fillMaxWidth().height(48.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF2E7D32)), shape = RoundedCornerShape(12.dp)
                    ) { Text("Done", fontWeight = FontWeight.Bold, color = Color.White) }
                }
            }
        }
    }
}