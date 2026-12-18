package com.example.cutilah.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Database

@Database(
    entities = [
        EmployeeEntity::class,
        LeaveApplicationEntity::class,
        LeaveBalanceEntity::class,
        LeavePolicyEntity::class
    ],
    version = 1,
    exportSchema = false
)

abstract class CutiLahDatabase : RoomDatabase() {
    abstract fun leaveDao(): LeaveDao

    companion object{
        @Volatile
        private var INSTANCE: CutiLahDatabase? = null
         fun getDatabase(context: Context): CutiLahDatabase {
             return INSTANCE ?: synchronized(this) {
                 val instance = Room.databaseBuilder(
                     context.applicationContext,
                     CutiLahDatabase::class.java,
                     "cutilah_database"
                 ).fallbackToDestructiveMigration()
                     .build()
                 INSTANCE = instance
                 instance
             }
         }
    }
}