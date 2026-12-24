package com.example.cutilah.database

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.PrimaryKey

@Entity(
    tableName = "LeaveApplication",
    foreignKeys = [
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["emp_id"],
            childColumns = ["emp_id_fk"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class LeaveApplicationEntity(
    @PrimaryKey(autoGenerate = true)
    val leave_id: Int = 0,
    val emp_id_fk: String,
    val leave_type: String,
    val leave_start: String,
    val leave_end: String,
    val leave_reason: String,
    val leave_attachment: String? = null,// String text path pointing to the file system
    val leave_status: String, // Initial status: "Pending"
    val leave_applyDate: String,
    val leave_remark: String? = null,
    val leave_decidedBy: String? = null,
    val leave_decisionDate: String? = null
)