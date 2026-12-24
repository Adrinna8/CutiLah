
package com.example.cutilah.database

import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.Locale

class LeaveRepository(
    private val leaveDao: LeaveDao
) {

    suspend fun loginUser(
        email: String,
        password: String
    ): EmployeeEntity? {
        return leaveDao.loginUser(email, password)
    }

    suspend fun seedDefaultAccounts() {
        leaveDao.insertEmployee(
            EmployeeEntity(
                "E001", "Adrinna", "eit001@comp.com",
                "0123456789", "eit001",
                "Software Engineering", "Lido", "EMPLOYEE"
            )
        )

        leaveDao.insertEmployee(
            EmployeeEntity(
                "M001", "Sarah (Manager)", "mit001@comp.com",
                "0123456789", "mit001",
                "HR", "Penampang", "MANAGER"
            )
        )

        leaveDao.insertEmployee(
            EmployeeEntity(
                "A001", "Admin", "admin01@comp.com",
                "0123456789", "admin01",
                "HR", "Kota Belud", "ADMIN"
            )
        )
    }

    suspend fun approveLeaveApplication(id: Int) {
        val application = leaveDao.getLeaveApplicationById(id)

        if (application != null) {
            leaveDao.updateApplicationStatus(id, "Approved")

            try {
                val sdf = SimpleDateFormat(
                    "yyyy-MM-dd",
                    Locale.getDefault()
                )

                val start = sdf.parse(application.leave_start)
                val end = sdf.parse(application.leave_end)

                if (start != null && end != null) {
                    val timeDelta = end.time - start.time

                    val daysTaken =
                        (timeDelta / (1000 * 60 * 60 * 24)).toInt() + 1

                    val balances = leaveDao
                        .getAllLeaveBalancesStream(application.emp_id_fk)
                        .first()

                    val balance = balances.firstOrNull {
                        it.bal_type == application.leave_type
                    }

                    if (balance != null) {
                        val newDaysLeft =
                            (balance.bal_leave - daysTaken).coerceAtLeast(0)

                        leaveDao.updateLeaveBalanceDays(
                            application.emp_id_fk,
                            application.leave_type,
                            newDaysLeft.toString()
                        )
                    }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    suspend fun rejectLeaveApplication(id: Int) {
        leaveDao.updateApplicationStatus(id, "Rejected")
    }
}
