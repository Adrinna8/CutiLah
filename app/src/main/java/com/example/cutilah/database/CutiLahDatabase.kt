package com.example.cutilah.database

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Database
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(db: SupportSQLiteDatabase) {
        db.execSQL("ALTER TABLE LeaveApplication ADD COLUMN leave_remark TEXT")
        db.execSQL("ALTER TABLE LeaveApplication ADD COLUMN leave_decidedBy TEXT")
        db.execSQL("ALTER TABLE LeaveApplication ADD COLUMN leave_decisionDate TEXT")
    }
}

@Database(
    entities = [
        EmployeeEntity::class,
        LeaveApplicationEntity::class,
        LeaveBalanceEntity::class,
        LeavePolicyEntity::class
    ],
    version = 2,
    exportSchema = false
)
abstract class CutiLahDatabase : RoomDatabase() {
    abstract fun leaveDao(): LeaveDao

    companion object {
        @Volatile
        private var INSTANCE: CutiLahDatabase? = null

        fun getDatabase(context: Context): CutiLahDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    CutiLahDatabase::class.java,
                    "cutilah_database"
                ).addMigrations(MIGRATION_1_2)
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}