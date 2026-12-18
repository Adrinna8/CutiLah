package com.example.cutilah.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "LeavePolicy")
data class LeavePolicyEntity(
    @PrimaryKey
    val policy_id: Int,
    val policy_leaveType: String,
    val policy_maxDay: Int, // Maximum threshold limit
    val policy_description: String
)