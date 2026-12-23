package com.example.cutilah.database

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "LeaveBalance",
    foreignKeys = [
        ForeignKey(
            entity = EmployeeEntity::class,
            parentColumns = ["emp_id"],
            childColumns = ["emp_id_fk"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class LeaveBalanceEntity(
    @PrimaryKey(autoGenerate = true)
    val bal_id: Int = 0,
    val emp_id_fk: String,
    val bal_type: String, // Ex. Annual Live
    val bal_TotEntitlement: Int, // Total days allowed
    val bal_leave: Int //Days remain
)