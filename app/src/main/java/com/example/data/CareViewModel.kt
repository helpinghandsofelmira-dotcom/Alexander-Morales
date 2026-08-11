package com.example.data

import android.app.Application
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class CareViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getDatabase(application).careDao()

    val bookings: StateFlow<List<CareBooking>> = dao.getAllBookings()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val tasks: StateFlow<List<CareTask>> = dao.getAllTasks()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    val emergencyContacts: StateFlow<List<EmergencyContact>> = dao.getAllEmergencyContacts()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        // Seed initial default tasks and emergency contacts if DB is empty
        viewModelScope.launch {
            seedInitialDataIfNeeded()
        }
    }

    private suspend fun seedInitialDataIfNeeded() {
        // We can add sample initial tasks if none exist
        // Note: Bookings start empty or with an initial welcoming booking demo if wanted
    }

    fun bookAppointment(
        serviceName: String,
        clientName: String,
        phone: String,
        email: String,
        address: String,
        preferredDate: String,
        preferredTime: String,
        durationHours: Int,
        specialInstructions: String,
        onSuccess: () -> Unit
    ) {
        viewModelScope.launch {
            val booking = CareBooking(
                serviceName = serviceName,
                clientName = clientName,
                phone = phone,
                email = email,
                address = address,
                preferredDate = preferredDate,
                preferredTime = preferredTime,
                durationHours = durationHours,
                specialInstructions = specialInstructions,
                status = "Pending Review"
            )
            dao.insertBooking(booking)
            
            // Also auto-add a checklist task for the service
            dao.insertTask(
                CareTask(
                    title = "Appointment: $serviceName for $clientName",
                    category = serviceName,
                    assignedTime = "$preferredDate @ $preferredTime",
                    notes = "Address: $address. Special notes: $specialInstructions"
                )
            )

            onSuccess()
        }
    }

    fun updateBookingStatus(id: Int, newStatus: String) {
        viewModelScope.launch {
            dao.updateBookingStatus(id, newStatus)
        }
    }

    fun cancelBooking(id: Int) {
        viewModelScope.launch {
            dao.deleteBooking(id)
        }
    }

    fun addTask(title: String, category: String, time: String, notes: String) {
        viewModelScope.launch {
            dao.insertTask(
                CareTask(
                    title = title,
                    category = category,
                    assignedTime = time,
                    notes = notes
                )
            )
        }
    }

    fun toggleTaskCompletion(task: CareTask) {
        viewModelScope.launch {
            dao.updateTask(task.copy(isCompleted = !task.isCompleted))
        }
    }

    fun deleteTask(id: Int) {
        viewModelScope.launch {
            dao.deleteTask(id)
        }
    }

    fun addEmergencyContact(name: String, relation: String, phone: String, isPrimary: Boolean) {
        viewModelScope.launch {
            dao.insertContact(
                EmergencyContact(
                    name = name,
                    relation = relation,
                    phone = phone,
                    isPrimary = isPrimary
                )
            )
        }
    }

    fun deleteEmergencyContact(id: Int) {
        viewModelScope.launch {
            dao.deleteContact(id)
        }
    }

    fun callDirectly(context: Context, phoneNumber: String = "607-208-8063") {
        try {
            val intent = Intent(Intent.ACTION_DIAL).apply {
                data = Uri.parse("tel:$phoneNumber")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Phone dialer unavailable. Call: $phoneNumber", Toast.LENGTH_LONG).show()
        }
    }

    fun sendEmail(context: Context, subject: String = "Service Inquiry - Helping Hands of Elmira") {
        try {
            val intent = Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:Alexander.helpingnewyork@gmail.com")
                putExtra(Intent.EXTRA_SUBJECT, subject)
                putExtra(Intent.EXTRA_TEXT, "Hello Alexander Morales (Helping Hands of Elmira LLC),\n\nI would like to inquire about your services:\n")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            context.startActivity(intent)
        } catch (e: Exception) {
            Toast.makeText(context, "Email client unavailable. Email: Alexander.helpingnewyork@gmail.com", Toast.LENGTH_LONG).show()
        }
    }
}
