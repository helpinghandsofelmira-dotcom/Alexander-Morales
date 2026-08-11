package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Handshake
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.ui.components.BusinessContactCard
import com.example.ui.components.ContactInquiryForm
import com.example.ui.components.TestimonialsCarousel

@Composable
fun AboutContactScreen(
    onCallClick: () -> Unit,
    onEmailClick: () -> Unit,
    onBookNowClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val teamImgRes = context.resources.getIdentifier("img_care_team_1786424247108", "drawable", context.packageName)

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 16.dp)
            .testTag("about_screen"),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Business Contact Card (Owner / CEO Alexander Morales, Phone 607-208-8063, Email Alexander.helpingnewyork@gmail.com)
        BusinessContactCard(
            onCallClick = onCallClick,
            onEmailClick = onEmailClick
        )

        // Company Identity & Story Card
        ElevatedCard(
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.elevatedCardColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.3f)
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                if (teamImgRes != 0) {
                    Image(
                        painter = painterResource(id = teamImgRes),
                        contentDescription = "Care Team",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(150.dp)
                            .clip(RoundedCornerShape(16.dp))
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                }

                Text(
                    text = "Our Community Commitment",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "Helping Hands Of Elmira LLC provides friendly, dependable non-medical assistance for homes, seniors, busy working adults, and families throughout Elmira, Horseheads, Big Flats, Southport, and Chemung County NY.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 22.sp
                )
            }
        }

        // Testimonials Section
        TestimonialsCarousel()

        // Quick Contact Inquiry Form
        ContactInquiryForm(
            onSubmitInquiry = { service, name, contact, message ->
                // Inquiry processed
            }
        )

        // CTA Banner
        Button(
            onClick = onBookNowClick,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("Book An Appointment Today", fontWeight = FontWeight.Bold, fontSize = 16.sp)
        }

        // FAQ Section
        Card(
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            elevation = CardDefaults.cardElevation(2.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                modifier = Modifier.padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Frequently Asked Questions",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                FaqItem(
                    question = "Who is the owner of Helping Hands Of Elmira LLC?",
                    answer = "Helping Hands Of Elmira LLC is owned and operated by Alexander Morales. You can reach Alexander directly at 607-208-8063 or Alexander.helpingnewyork@gmail.com."
                )

                FaqItem(
                    question = "What services do you provide?",
                    answer = "We offer Landscaping, Pet Walking, Small Home Repair & Furniture Put-Together, Paperwork & Filing Help, Food/Grocery Pickup, Moving Help, Packing/Unpacking, House Cleaning, and Custom Requests ('And More')."
                )

                FaqItem(
                    question = "How quickly can I schedule an appointment?",
                    answer = "You can request appointments for Today (Same Day Rush), Tomorrow, or any upcoming day directly in the app or by calling us."
                )

                FaqItem(
                    question = "Where are you located?",
                    answer = "We are locally owned and operated right here in Elmira, NY, serving Elmira, Horseheads, Big Flats, Southport, and surrounding Chemung County neighborhoods."
                )
            }
        }

        Spacer(modifier = Modifier.height(60.dp))
    }
}

@Composable
fun FaqItem(question: String, answer: String) {
    var expanded by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.4f))
            .clickable { expanded = !expanded }
            .padding(12.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = question,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.weight(1f)
            )
            Icon(
                imageVector = if (expanded) Icons.Default.ExpandLess else Icons.Default.ExpandMore,
                contentDescription = null
            )
        }

        AnimatedVisibility(visible = expanded) {
            Column {
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = answer,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
