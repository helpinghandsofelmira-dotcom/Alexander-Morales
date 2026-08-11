package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Checklist
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.CareViewModel
import com.example.data.ServiceItem
import com.example.data.ServicesRepository
import com.example.ui.components.BookingForm
import com.example.ui.components.ServiceDetailSheet
import com.example.ui.screens.AboutContactScreen
import com.example.ui.screens.BookingsListScreen
import com.example.ui.screens.ServicesScreen
import com.example.ui.screens.TaskChecklistScreen
import com.example.ui.theme.HelpingHandsTheme

class MainActivity : ComponentActivity() {
    private val viewModel: CareViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HelpingHandsTheme {
                MainAppScreen(viewModel = viewModel)
            }
        }
    }
}

enum class AppTab(val title: String) {
    SERVICES("Services"),
    BOOK("Book"),
    MY_BOOKINGS("Appointments"),
    TASKS("Tasks"),
    ABOUT("About & Contact")
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MainAppScreen(viewModel: CareViewModel) {
    var currentTab by remember { mutableStateOf(AppTab.SERVICES) }
    var selectedServiceForBooking by remember { mutableStateOf<ServiceItem?>(null) }
    var selectedServiceForDetail by remember { mutableStateOf<ServiceItem?>(null) }

    val context = LocalContext.current
    val bookings by viewModel.bookings.collectAsStateWithLifecycle()
    val tasks by viewModel.tasks.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Surface(
                            shape = CircleShape,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(36.dp)
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Default.Handshake,
                                    contentDescription = null,
                                    tint = Color.White,
                                    modifier = Modifier.size(20.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Helping Hands",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Elmira LLC • Home Care",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                },
                actions = {
                    IconButton(
                        onClick = { viewModel.callDirectly(context) },
                        modifier = Modifier.testTag("top_bar_btn_call")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Call,
                            contentDescription = "Call Us",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                    IconButton(
                        onClick = { viewModel.sendEmail(context) },
                        modifier = Modifier.testTag("top_bar_btn_email")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Email,
                            contentDescription = "Email Us",
                            tint = MaterialTheme.colorScheme.secondary
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = MaterialTheme.colorScheme.surface,
                tonalElevation = 8.dp,
                modifier = Modifier.testTag("bottom_navigation_bar")
            ) {
                NavigationBarItem(
                    selected = (currentTab == AppTab.SERVICES),
                    onClick = { currentTab = AppTab.SERVICES },
                    icon = { Icon(Icons.Default.HomeRepairService, contentDescription = null) },
                    label = { Text("Services", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_tab_services")
                )

                NavigationBarItem(
                    selected = (currentTab == AppTab.BOOK),
                    onClick = { currentTab = AppTab.BOOK },
                    icon = { Icon(Icons.Default.CalendarMonth, contentDescription = null) },
                    label = { Text("Book Now", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_tab_book")
                )

                NavigationBarItem(
                    selected = (currentTab == AppTab.MY_BOOKINGS),
                    onClick = { currentTab = AppTab.MY_BOOKINGS },
                    icon = {
                        BadgedBox(
                            badge = {
                                if (bookings.isNotEmpty()) {
                                    Badge { Text(bookings.size.toString()) }
                                }
                            }
                        ) {
                            Icon(Icons.Default.Checklist, contentDescription = null)
                        }
                    },
                    label = { Text("Appointments", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_tab_my_bookings")
                )

                NavigationBarItem(
                    selected = (currentTab == AppTab.TASKS),
                    onClick = { currentTab = AppTab.TASKS },
                    icon = { Icon(Icons.Default.MoreHoriz, contentDescription = null) },
                    label = { Text("Tasks", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_tab_tasks")
                )

                NavigationBarItem(
                    selected = (currentTab == AppTab.ABOUT),
                    onClick = { currentTab = AppTab.ABOUT },
                    icon = { Icon(Icons.Default.Info, contentDescription = null) },
                    label = { Text("About", fontSize = 11.sp) },
                    modifier = Modifier.testTag("nav_tab_about")
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when (currentTab) {
                AppTab.SERVICES -> {
                    ServicesScreen(
                        onBookService = { service ->
                            selectedServiceForBooking = service
                            currentTab = AppTab.BOOK
                        },
                        onViewDetail = { service ->
                            selectedServiceForDetail = service
                        },
                        onCallClick = { viewModel.callDirectly(context) },
                        onEmailClick = { viewModel.sendEmail(context) }
                    )
                }

                AppTab.BOOK -> {
                    BookingForm(
                        initialService = selectedServiceForBooking,
                        onSubmitBooking = { serviceName, clientName, phone, email, address, preferredDate, preferredTime, durationHours, specialInstructions ->
                            viewModel.bookAppointment(
                                serviceName = serviceName,
                                clientName = clientName,
                                phone = phone,
                                email = email,
                                address = address,
                                preferredDate = preferredDate,
                                preferredTime = preferredTime,
                                durationHours = durationHours,
                                specialInstructions = specialInstructions,
                                onSuccess = {
                                    // Saved
                                }
                            )
                        }
                    )
                }

                AppTab.MY_BOOKINGS -> {
                    BookingsListScreen(
                        bookings = bookings,
                        onCancelBooking = { id -> viewModel.cancelBooking(id) },
                        onCallClick = { viewModel.callDirectly(context) },
                        onBookNewClick = {
                            selectedServiceForBooking = null
                            currentTab = AppTab.BOOK
                        }
                    )
                }

                AppTab.TASKS -> {
                    TaskChecklistScreen(
                        tasks = tasks,
                        onToggleTask = { task -> viewModel.toggleTaskCompletion(task) },
                        onAddTask = { title, category, time, notes ->
                            viewModel.addTask(title, category, time, notes)
                        },
                        onDeleteTask = { id -> viewModel.deleteTask(id) }
                    )
                }

                AppTab.ABOUT -> {
                    AboutContactScreen(
                        onCallClick = { viewModel.callDirectly(context) },
                        onEmailClick = { viewModel.sendEmail(context) },
                        onBookNowClick = { currentTab = AppTab.BOOK }
                    )
                }
            }
        }
    }

    // Detail Bottom Sheet
    selectedServiceForDetail?.let { service ->
        ServiceDetailSheet(
            service = service,
            onDismiss = { selectedServiceForDetail = null },
            onBookNow = { s ->
                selectedServiceForDetail = null
                selectedServiceForBooking = s
                currentTab = AppTab.BOOK
            },
            onCallClick = { viewModel.callDirectly(context) },
            onEmailClick = { viewModel.sendEmail(context) }
        )
    }
}
