package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.HomeRepairService
import androidx.compose.material.icons.filled.Message
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Send
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ServicesRepository

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ContactInquiryForm(
    onSubmitInquiry: (serviceName: String, name: String, contact: String, message: String) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedServiceName by remember { mutableStateOf(ServicesRepository.services.first().title) }
    var dropdownExpanded by remember { mutableStateOf(false) }

    var senderName by remember { mutableStateOf("") }
    var senderContact by remember { mutableStateOf("") }
    var inquiryMessage by remember { mutableStateOf("") }

    var isSubmitted by remember { mutableStateOf(false) }
    var errorText by remember { mutableStateOf<String?>(null) }

    Card(
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = modifier
            .fillMaxWidth()
            .testTag("contact_inquiry_form")
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Quick Contact & Service Inquiry",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurface
            )

            Text(
                text = "Have a question or custom job? Select a service below and send a direct inquiry to Alexander Morales & team.",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            if (isSubmitted) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.5f),
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Success",
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(40.dp)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "Inquiry Sent Successfully!",
                            style = MaterialTheme.typography.titleSmall,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Thank you $senderName! Alexander Morales will contact you at $senderContact regarding your $selectedServiceName request shortly.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        Spacer(modifier = Modifier.height(12.dp))
                        OutlinedButton(
                            onClick = {
                                isSubmitted = false
                                senderName = ""
                                senderContact = ""
                                inquiryMessage = ""
                            }
                        ) {
                            Text("Send Another Inquiry")
                        }
                    }
                }
            } else {
                // Dropdown for selecting service
                Text(
                    text = "Select Service of Interest",
                    style = MaterialTheme.typography.labelMedium,
                    fontWeight = FontWeight.Bold
                )

                ExposedDropdownMenuBox(
                    expanded = dropdownExpanded,
                    onExpandedChange = { dropdownExpanded = !dropdownExpanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = selectedServiceName,
                        onValueChange = {},
                        readOnly = true,
                        leadingIcon = {
                            Icon(
                                imageVector = Icons.Default.HomeRepairService,
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary
                            )
                        },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = dropdownExpanded) },
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth()
                            .testTag("inquiry_service_dropdown"),
                        shape = RoundedCornerShape(12.dp)
                    )

                    ExposedDropdownMenu(
                        expanded = dropdownExpanded,
                        onDismissRequest = { dropdownExpanded = false }
                    ) {
                        ServicesRepository.services.forEach { service ->
                            DropdownMenuItem(
                                text = { Text(service.title, fontWeight = FontWeight.Medium) },
                                onClick = {
                                    selectedServiceName = service.title
                                    dropdownExpanded = false
                                }
                            )
                        }
                    }
                }

                // Name Input
                OutlinedTextField(
                    value = senderName,
                    onValueChange = {
                        senderName = it
                        if (errorText != null) errorText = null
                    },
                    label = { Text("Your Name *") },
                    leadingIcon = { Icon(Icons.Default.Person, contentDescription = null) },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("inquiry_input_name"),
                    shape = RoundedCornerShape(12.dp)
                )

                // Contact (Phone or Email) Input
                OutlinedTextField(
                    value = senderContact,
                    onValueChange = {
                        senderContact = it
                        if (errorText != null) errorText = null
                    },
                    label = { Text("Your Phone Number or Email *") },
                    leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null) },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email, imeAction = ImeAction.Next),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("inquiry_input_contact"),
                    shape = RoundedCornerShape(12.dp)
                )

                // Inquiry Message Input
                OutlinedTextField(
                    value = inquiryMessage,
                    onValueChange = {
                        inquiryMessage = it
                        if (errorText != null) errorText = null
                    },
                    label = { Text("Inquiry / Message Details *") },
                    placeholder = { Text("Describe what you need help with, preferred schedule, or ask a question...") },
                    leadingIcon = { Icon(Icons.Default.Message, contentDescription = null) },
                    maxLines = 4,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("inquiry_input_message"),
                    shape = RoundedCornerShape(12.dp)
                )

                if (errorText != null) {
                    Text(
                        text = errorText!!,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Button(
                    onClick = {
                        if (senderName.isBlank() || senderContact.isBlank() || inquiryMessage.isBlank()) {
                            errorText = "Please fill in your name, contact info, and message."
                        } else {
                            errorText = null
                            onSubmitInquiry(selectedServiceName, senderName, senderContact, inquiryMessage)
                            isSubmitted = true
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("btn_send_inquiry"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Default.Send, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Submit Inquiry", fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}
