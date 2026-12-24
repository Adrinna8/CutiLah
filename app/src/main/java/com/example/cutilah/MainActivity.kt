package com.example.cutilah

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
<<<<<<< HEAD
=======
import androidx.compose.foundation.layout.Box
>>>>>>> origin/refactor/architecture-cleanup
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AddCircle
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.lifecycleScope
import com.example.cutilah.database.CutiLahDatabase
import com.example.cutilah.database.EmployeeEntity
import com.example.cutilah.database.LeaveApplicationEntity
import com.example.cutilah.database.LeaveBalanceEntity
import com.example.cutilah.database.LeavePolicyEntity
import com.example.cutilah.ui.theme.EmployeeDashboardScreen
import com.example.cutilah.ui.theme.LeaveApplicationScreen
import com.example.cutilah.ui.theme.LeaveHistoryScreen
import com.example.cutilah.ui.theme.LoginScreen
import com.example.cutilah.ui.theme.ManagerDashboardScreen
import com.example.cutilah.ui.theme.ProfileScreen
import com.example.cutilah.ui.theme.ViewAllRequestsScreen
import com.example.cutilah.ui.theme.AdminDashboardScreen
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
<<<<<<< HEAD
import com.example.cutilah.database.LeaveRepository
=======
>>>>>>> origin/refactor/architecture-cleanup
import kotlinx.coroutines.flow.first

class MainActivity : ComponentActivity() {

    enum class AppScreen {
        LOGIN,
        EMPLOYEE_DASHBOARD,
        LEAVE_APPLICATION_FORM,
        MANAGER_DASHBOARD,
        VIEW_ALL_REQUESTS,
        LEAVE_HISTORY,
        PROFILE,
        ADMIN_DBOARD
    }

    private var loggedInUserEntity by mutableStateOf<EmployeeEntity?>(null)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

<<<<<<< HEAD
        val cutiLahDatabase = CutiLahDatabase.getDatabase(this)
        val dao = cutiLahDatabase.leaveDao()
        val repository = LeaveRepository(dao)

        lifecycleScope.launch {
            repository.seedDefaultAccounts()
=======
        val database = CutiLahDatabase.getDatabase(this)
        val dao = database.leaveDao()

        lifecycleScope.launch {
            // Seed base system accounts cleanly if absent from SQLite storage
            dao.insertEmployee(EmployeeEntity("E001", "Adrinna", "eit001@comp.com", "0123456789", "eit001", "Software Engineering", "Lido", "EMPLOYEE"))
            dao.insertEmployee(EmployeeEntity("M001", "Sarah (Manager)", "mit001@comp.com", "0123456789", "mit001", "HR", "Penampang", "MANAGER"))
            dao.insertEmployee(EmployeeEntity("A001", "Admin", "admin01@comp.com", "0123456789", "admin01", "HR", "Kota Belud", "ADMIN"))
>>>>>>> origin/refactor/architecture-cleanup
        }

        setContent {
            MaterialTheme {
                var currentScreen by remember { mutableStateOf(AppScreen.LOGIN) }
                val currentEmpId = loggedInUserEntity?.emp_id ?: ""

                // Live data feeds dynamically linked to Database flow allocations
                val leaveBalances by dao.getAllLeaveBalancesStream(currentEmpId).collectAsState(initial = emptyList())
                val allPolicies by dao.getAllLeavePoliciesStream().collectAsState(initial = emptyList())
                val allEmployees by dao.getAllEmployeesStream().collectAsState(initial = emptyList())

                Scaffold(
                    bottomBar = {
                        if (currentScreen != AppScreen.LOGIN) {
                            NavigationBar(containerColor = Color.White, tonalElevation = 8.dp) {

                                if (loggedInUserEntity?.role?.uppercase() != "ADMIN") {
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.Home, contentDescription = "Home") },
                                        label = { Text("Home") },
                                        selected = currentScreen == AppScreen.EMPLOYEE_DASHBOARD || currentScreen == AppScreen.MANAGER_DASHBOARD || currentScreen == AppScreen.VIEW_ALL_REQUESTS,
                                        onClick = { currentScreen = if (loggedInUserEntity?.role == "MANAGER") AppScreen.MANAGER_DASHBOARD else AppScreen.EMPLOYEE_DASHBOARD },
                                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF2E7D32), selectedTextColor = Color(0xFF2E7D32), indicatorColor = Color(0xFFE8F5E9))
                                    )
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.AddCircle, contentDescription = "Apply") },
                                        label = { Text("Apply") },
                                        selected = currentScreen == AppScreen.LEAVE_APPLICATION_FORM,
                                        onClick = { currentScreen = AppScreen.LEAVE_APPLICATION_FORM },
                                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF2E7D32), selectedTextColor = Color(0xFF2E7D32), indicatorColor = Color(0xFFE8F5E9))
                                    )
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.DateRange, contentDescription = "History") },
                                        label = { Text("History") },
                                        selected = currentScreen == AppScreen.LEAVE_HISTORY,
                                        onClick = { currentScreen = AppScreen.LEAVE_HISTORY },
                                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF2E7D32), selectedTextColor = Color(0xFF2E7D32), indicatorColor = Color(0xFFE8F5E9))
                                    )
                                } else {
                                    NavigationBarItem(
                                        icon = { Icon(Icons.Default.Home, contentDescription = "Admin Dashboard") },
                                        label = { Text("Admin") },
                                        selected = currentScreen == AppScreen.ADMIN_DBOARD,
                                        onClick = { currentScreen = AppScreen.ADMIN_DBOARD },
                                        colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF2E7D32), selectedTextColor = Color(0xFF2E7D32), indicatorColor = Color(0xFFE8F5E9))
                                    )
                                }

                                NavigationBarItem(
                                    icon = { Icon(Icons.Default.Person, contentDescription = "Profile") },
                                    label = { Text("Profile") },
                                    selected = currentScreen == AppScreen.PROFILE,
                                    onClick = { currentScreen = AppScreen.PROFILE },
                                    colors = NavigationBarItemDefaults.colors(selectedIconColor = Color(0xFF2E7D32), selectedTextColor = Color(0xFF2E7D32), indicatorColor = Color(0xFFE8F5E9))
                                )
                            }
                        }
                    }
                ) { innerPadding ->
                    Surface(
                        modifier = Modifier.fillMaxSize().padding(innerPadding),
                        color = MaterialTheme.colorScheme.background
                    ) {
                        when (currentScreen) {
                            AppScreen.LOGIN -> {
                                LoginScreen(onLoginClick = { email, password ->
                                    lifecycleScope.launch {
<<<<<<< HEAD
                                        val user = repository.loginUser(email, password)
=======
                                        val user = dao.loginUser(email, password)
>>>>>>> origin/refactor/architecture-cleanup
                                        if (user != null) {
                                            loggedInUserEntity = user
                                            currentScreen = when (user.role.uppercase()) {
                                                "ADMIN" -> AppScreen.ADMIN_DBOARD
                                                "MANAGER" -> AppScreen.MANAGER_DASHBOARD
                                                else -> AppScreen.EMPLOYEE_DASHBOARD
                                            }
                                        }
                                    }
                                })
                            }

                            AppScreen.PROFILE -> {
                                ProfileScreen(
                                    user = loggedInUserEntity,
                                    onUpdateProfile = { name, phone, address ->
                                        lifecycleScope.launch {
                                            val empId = loggedInUserEntity?.emp_id ?: return@launch
                                            dao.updateProfileInfo(empId, name, phone, address)
                                            loggedInUserEntity = dao.loginUser(loggedInUserEntity!!.emp_email, loggedInUserEntity!!.emp_password)
                                        }
                                    },
                                    onUpdatePassword = { oldPassword, newPassword ->
                                        lifecycleScope.launch {
                                            val empId = loggedInUserEntity?.emp_id ?: return@launch
                                            val rowsAffected = dao.updatePassword(empId, oldPassword, newPassword)
                                            if (rowsAffected > 0) {
                                                loggedInUserEntity = dao.loginUser(loggedInUserEntity!!.emp_email, newPassword)
                                            }
                                        }
                                    },
                                    onLogout = {
                                        loggedInUserEntity = null
                                        currentScreen = AppScreen.LOGIN
                                    }
                                )
                            }

                            AppScreen.EMPLOYEE_DASHBOARD -> {
                                EmployeeDashboardScreen(
                                    empName = loggedInUserEntity?.emp_name ?: "Employee",
                                    empDepartment = loggedInUserEntity?.emp_department ?: "Staff",
                                    balances = leaveBalances,
                                    onNavigateToApplyLeave = { currentScreen = AppScreen.LEAVE_APPLICATION_FORM },
                                    onNavigateToHistory = { currentScreen = AppScreen.LEAVE_HISTORY }
                                )
                            }

                            AppScreen.LEAVE_APPLICATION_FORM -> {
                                LeaveApplicationScreen(
                                    availableBalances = leaveBalances,
                                    onSubmitApplication = { type, start, end, reason, attachment ->
                                        lifecycleScope.launch {
                                            val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
                                            val newApplication = LeaveApplicationEntity(
                                                emp_id_fk = currentEmpId,
                                                leave_type = type, leave_start = start, leave_end = end,
                                                leave_reason = reason, leave_attachment = null,
                                                leave_status = "Pending", leave_applyDate = today
                                            )
                                            dao.submitLeaveApplication(newApplication)
                                            currentScreen = if (loggedInUserEntity?.role == "MANAGER") AppScreen.MANAGER_DASHBOARD else AppScreen.EMPLOYEE_DASHBOARD
                                        }
                                    },
                                    onNavigateBack = { currentScreen = if (loggedInUserEntity?.role == "MANAGER") AppScreen.MANAGER_DASHBOARD else AppScreen.EMPLOYEE_DASHBOARD }
                                )
                            }

                            AppScreen.LEAVE_HISTORY -> {
                                val historyList by dao.getLeaveHistoryStream(currentEmpId).collectAsState(initial = emptyList())
                                LeaveHistoryScreen(
                                    historyList = historyList,
                                    onCancelApplication = { id -> lifecycleScope.launch { dao.deleteLeaveApplication(id) } },
                                    onNavigateBack = { currentScreen = if (loggedInUserEntity?.role == "MANAGER") AppScreen.MANAGER_DASHBOARD else AppScreen.EMPLOYEE_DASHBOARD }
                                )
                            }

                            AppScreen.MANAGER_DASHBOARD -> {
                                val allTeamRequests by dao.getAllLeaveApplicationsStream().collectAsState(initial = emptyList())
                                ManagerDashboardScreen(
                                    managerName = loggedInUserEntity?.emp_name ?: "Manager",
                                    managerDept = loggedInUserEntity?.emp_department ?: "Management",
                                    allRequests = allTeamRequests,
                                    balances = leaveBalances,
                                    onNavigateToApplyLeave = { currentScreen = AppScreen.LEAVE_APPLICATION_FORM },
                                    onNavigateToMyHistory = { currentScreen = AppScreen.LEAVE_HISTORY },
                                    onNavigateToViewAllRequests = { currentScreen = AppScreen.VIEW_ALL_REQUESTS }
                                )
                            }

                            AppScreen.VIEW_ALL_REQUESTS -> {
                                val allTeamRequests by dao.getAllLeaveApplicationsStream().collectAsState(initial = emptyList())
                                ViewAllRequestsScreen(
                                    department = loggedInUserEntity?.emp_department ?: "Management",
                                    allRequests = allTeamRequests,
                                    onApprove = { id, remark ->
                                        lifecycleScope.launch {
<<<<<<< HEAD
                                            repository.approveLeaveApplication(id)
                                        }
                                    },
                                    onReject = { id ->
                                        lifecycleScope.launch {
                                            repository.rejectLeaveApplication(id)
                                        }
                                    },
                                    onNavigateBack = {
                                        currentScreen = AppScreen.MANAGER_DASHBOARD
                                    }
=======
                                            val application = dao.getLeaveApplicationById(id)
                                            if (application != null) {
                                                val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(java.util.Date())
                                                dao.updateApplicationStatus(id, "Approved", remark.ifBlank { null }, loggedInUserEntity?.emp_id, today)
                                                try {
                                                    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                                                    val start = sdf.parse(application.leave_start)
                                                    val end = sdf.parse(application.leave_end)
                                                    if (start != null && end != null) {
                                                        val timeDelta = end.time - start.time
                                                        val daysTaken = (timeDelta / (1000 * 60 * 60 * 24)).toInt() + 1

                                                        val targetBalancesList = dao.getAllLeaveBalancesStream(application.emp_id_fk).first()
                                                        val targetBalanceRow = targetBalancesList.firstOrNull { it.bal_type == application.leave_type }

                                                        if (targetBalanceRow != null) {
                                                            val currentDays = targetBalanceRow.bal_leave
                                                            val newDaysLeft = (currentDays - daysTaken).coerceAtLeast(0)
                                                            dao.updateLeaveBalanceDays(application.emp_id_fk, application.leave_type, newDaysLeft.toString())
                                                        }
                                                    }
                                                } catch (e: Exception) {
                                                    e.printStackTrace()
                                                }
                                            }
                                        }
                                    },
                                    onReject = { id, remark ->
                                        lifecycleScope.launch {
                                            val today = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(java.util.Date())
                                            dao.updateApplicationStatus(id, "Rejected", remark, loggedInUserEntity?.emp_id, today)
                                        }
                                    },
                                    onNavigateBack = { currentScreen = AppScreen.MANAGER_DASHBOARD }
>>>>>>> origin/refactor/architecture-cleanup
                                )
                            }

                            AppScreen.ADMIN_DBOARD -> {
                                AdminDashboardScreen(
                                    policies = allPolicies,
                                    employees = allEmployees,
                                    balances = leaveBalances,
                                    onAddPolicy = { name, days, desc ->
                                        lifecycleScope.launch {
                                            dao.insertLeavePolicy(LeavePolicyEntity(policy_id = 0, policy_leaveType = name, policy_maxDay = days, policy_description = desc))
                                            val allStaffMembers = dao.getAllEmployeesStream().first()
                                            val balancedBatch = allStaffMembers.map { worker ->
                                                LeaveBalanceEntity(0, worker.emp_id, name, days, days)
                                            }
                                            if (balancedBatch.isNotEmpty()) {
                                                dao.insertLeaveBalancesBatch(balancedBatch)
                                            }
                                        }
                                    },
                                    onEditPolicy = { updatedPolicy -> lifecycleScope.launch { dao.updateLeavePolicy(updatedPolicy) } },
                                    onDeletePolicy = { policyId -> lifecycleScope.launch { dao.deleteLeavePolicyById(policyId) } },
                                    onAddEmployee = { id, name, email, phone, password, dept, address, role ->
                                        lifecycleScope.launch {
                                            dao.insertEmployee(EmployeeEntity(id, name, email, phone, password, dept, address, role))
                                            val currentPolicies = dao.getAllLeavePoliciesSnapshot()
                                            val automatedBalances = currentPolicies.map { policy ->
                                                LeaveBalanceEntity(0, id, policy.policy_leaveType, policy.policy_maxDay, policy.policy_maxDay)
                                            }
                                            if (automatedBalances.isNotEmpty()) dao.insertLeaveBalancesBatch(automatedBalances)
                                        }
                                    },
                                    onEditEmployee = { updatedEmployee -> lifecycleScope.launch { dao.updateEmployeeInfo(updatedEmployee) } },
                                    onResetPassword = { empId, newPassword -> lifecycleScope.launch { dao.resetEmployeePassword(empId, newPassword) } },
                                    onDeleteEmployee = { empId -> lifecycleScope.launch { dao.deleteEmployeeById(empId) } }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}