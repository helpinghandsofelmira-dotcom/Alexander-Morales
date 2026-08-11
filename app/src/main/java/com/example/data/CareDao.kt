package com.example.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface CareDao {
    // Care Bookings
    @Query("SELECT * FROM care_bookings ORDER BY createdAt DESC")
    fun getAllBookings(): Flow<List<CareBooking>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBooking(booking: CareBooking): Long

    @Query("UPDATE care_bookings SET status = :status WHERE id = :id")
    suspend fun updateBookingStatus(id: Int, status: String)

    @Query("DELETE FROM care_bookings WHERE id = :id")
    suspend fun deleteBooking(id: Int)

    // Care Tasks
    @Query("SELECT * FROM care_tasks ORDER BY isCompleted ASC, id ASC")
    fun getAllTasks(): Flow<List<CareTask>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: CareTask)

    @Update
    suspend fun updateTask(task: CareTask)

    @Query("DELETE FROM care_tasks WHERE id = :id")
    suspend fun deleteTask(id: Int)

    // Emergency Contacts
    @Query("SELECT * FROM emergency_contacts ORDER BY isPrimary DESC, id ASC")
    fun getAllEmergencyContacts(): Flow<List<EmergencyContact>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertContact(contact: EmergencyContact)

    @Query("DELETE FROM emergency_contacts WHERE id = :id")
    suspend fun deleteContact(id: Int)
}
