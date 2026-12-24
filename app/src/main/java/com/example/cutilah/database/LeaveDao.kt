package com.example.cutilah.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface LeaveDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEmployee(employee: EmployeeEntity)

    @Query("SELECT * FROM Employee WHERE emp_email = :email AND emp_password = :password LIMIT 1")
    suspend fun loginUser(email: String, password: String): EmployeeEntity?

    @Query("""
        SELECT TOTAL(CAST((julianday(leave_end) - julianday(leave_start) + 1) AS INT)) 
        FROM LeaveApplication 
        WHERE emp_id_fk = :empId AND leave_type = :leaveType AND leave_status = 'Approved'
    """)
    fun getApprovedLeaveDaysStream(empId: String, leaveType: String): Flow<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun submitLeaveApplication(leaveApplication: LeaveApplicationEntity)

    @Query("DELETE FROM LeaveApplication WHERE leave_id = :applicationId")
    suspend fun deleteLeaveApplication(applicationId: Int)

    @Query("SELECT * FROM LeaveApplication WHERE emp_id_fk = :empId")
    fun getLeaveHistory(empId: String): Flow<List<LeaveApplicationEntity>>

    @Query("SELECT * FROM LeaveApplication WHERE leave_status = 'Pending' ORDER BY leave_id DESC")
    fun getAllPendingRequests(): Flow<List<LeaveApplicationEntity>>

    @Update
    suspend fun updateLeaveStatus(leave: LeaveApplicationEntity)

    @Query("SELECT * FROM LeaveBalance WHERE emp_id_fk = :empId")
    fun getLeaveBalance(empId: String): Flow<List<LeaveBalanceEntity>>

    @Query("SELECT * FROM LeavePolicy")
    fun getAllLeavePolicies(): Flow<List<LeavePolicyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeaveApplication(application: LeaveApplicationEntity)

    @Query("SELECT * FROM LeaveBalance WHERE emp_id_fk = :empId")
    fun getAllLeaveBalancesStream(empId: String): Flow<List<LeaveBalanceEntity>>

    @Query("SELECT * FROM LeaveApplication WHERE emp_id_fk = :empId ORDER BY leave_id DESC")
    fun getLeaveHistoryStream(empId: String): Flow<List<LeaveApplicationEntity>>

    @Query("UPDATE Employee SET emp_name = :name, emp_hpnum = :phone, emp_address = :address WHERE emp_id = :empId")
    suspend fun updateProfileInfo(empId: String, name: String, phone: String, address: String)

    @Query("UPDATE Employee SET emp_password = :newPassword WHERE emp_id = :empId AND emp_password = :oldPassword")
    suspend fun updatePassword(empId: String, oldPassword: String, newPassword: String): Int

    @Query("SELECT * FROM Employee WHERE emp_id = :empId LIMIT 1")
    suspend fun getEmployeeById(empId: String): EmployeeEntity?

    @Query("SELECT * FROM LeaveApplication ORDER BY leave_id DESC")
    fun getAllLeaveApplicationsStream(): Flow<List<LeaveApplicationEntity>>

    @Query("UPDATE LeaveApplication SET leave_status = :status, leave_remark = :remark, leave_decidedBy = :decidedBy, leave_decisionDate = :date WHERE leave_id = :id")
    suspend fun updateApplicationStatus(id: Int, status: String, remark: String?, decidedBy: String?, date: String)

    @Query("SELECT * FROM LeavePolicy ORDER BY policy_id DESC")
    fun getAllLeavePoliciesStream(): Flow<List<LeavePolicyEntity>>

    @Update
    suspend fun updateLeavePolicy(policy: LeavePolicyEntity)

    @Query("DELETE FROM LeavePolicy WHERE policy_id = :policyId")
    suspend fun deleteLeavePolicyById(policyId: Int)

    @Query("SELECT * FROM Employee ORDER BY emp_id DESC")
    fun getAllEmployeesStream(): Flow<List<EmployeeEntity>>

    @Query("DELETE FROM Employee WHERE emp_id = :empId")
    suspend fun deleteEmployeeById(empId: String)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLeavePolicy(leavePolicyEntity: LeavePolicyEntity)

    @Update
    suspend fun updateEmployeeInfo(employee: EmployeeEntity)

    @Query("UPDATE Employee SET emp_password = :newPassword WHERE emp_id = :empId")
    suspend fun resetEmployeePassword(empId: String, newPassword: String)

    @Query("SELECT * FROM LeavePolicy")
    suspend fun getAllLeavePoliciesSnapshot(): List<LeavePolicyEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLeaveBalancesBatch(balances: List<LeaveBalanceEntity>)

    @Query("UPDATE LeaveBalance SET bal_leave = :daysLeft WHERE emp_id_fk = :empId AND bal_type = :leaveType")
    suspend fun updateLeaveBalanceDays(empId: String, leaveType: String, daysLeft: String)

    @Query("SELECT * FROM LeaveApplication WHERE leave_id = :id LIMIT 1")
    suspend fun getLeaveApplicationById(id: Int): LeaveApplicationEntity?
}