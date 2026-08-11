package com.example.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.CleaningServices
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Inventory
import androidx.compose.material.icons.filled.LocalFlorist
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.filled.Pets
import androidx.compose.material.icons.filled.ShoppingBag
import androidx.compose.ui.graphics.vector.ImageVector

data class ServiceItem(
    val id: String,
    val title: String,
    val categoryTag: String,
    val shortDescription: String,
    val fullDescription: String,
    val icon: ImageVector,
    val highlights: List<String>,
    val defaultDurationHours: Int = 2,
    val estimatedTag: String = "Popular Service",
    val drawableResName: String? = null
)

object ServicesRepository {
    val services = listOf(
        ServiceItem(
            id = "landscaping",
            title = "Landscaping & Yard Care",
            categoryTag = "Outdoor",
            shortDescription = "Lawn mowing, yard cleanup, weeding, hedge trimming, and seasonal garden care.",
            fullDescription = "Keep your curb appeal sharp year-round with Helping Hands of Elmira. We offer reliable lawn care, leaf raking, garden bed weeding, brush removal, hedge trimming, and seasonal snow shoveling/de-icing for residential properties in Chemung County.",
            icon = Icons.Default.LocalFlorist,
            highlights = listOf(
                "Lawn Mowing & Edging",
                "Leaf Raking & Yard Cleanup",
                "Garden Weeding & Mulching",
                "Seasonal Snow Shoveling & Salting"
            ),
            defaultDurationHours = 2,
            estimatedTag = "Flexible Hourly / Flat Quote",
            drawableResName = "img_companion_care_1786424228011"
        ),
        ServiceItem(
            id = "pet_walking",
            title = "Pet Walking & Care",
            categoryTag = "Pet Care",
            shortDescription = "Attentive dog walking, pet sitting, feeding, litter box maintenance, and check-ins.",
            fullDescription = "Your pets deserve compassionate care! Whether you're working long hours, traveling, or need help keeping up with energetic pups, Helping Hands provides safe dog walking, feeding, fresh water, medication delivery, and loving companionship right in your Elmira home.",
            icon = Icons.Default.Pets,
            highlights = listOf(
                "30 or 60 Min Dog Walks",
                "In-Home Pet Check-ins & Feeding",
                "Litter Box & Cage Cleaning",
                "Playtime & Medication Assistance"
            ),
            defaultDurationHours = 1,
            estimatedTag = "Daily & On-Demand",
            drawableResName = "img_companion_care_1786424228011"
        ),
        ServiceItem(
            id = "home_repair",
            title = "Small Home Repair & Assembly",
            categoryTag = "Handyman",
            shortDescription = "Furniture assembly, fixture updates, small household repairs, and TV mounting.",
            fullDescription = "Don't stress over complex furniture assembly instructions or honey-do lists. Our skilled handymen handle IKEA/Wayfair furniture put-together, picture frame hanging, TV mounting, door knob replacements, screen repairs, and light home upkeep.",
            icon = Icons.Default.Build,
            highlights = listOf(
                "Furniture & Cabinet Assembly",
                "TV Mounting & Shelf Installation",
                "Door Knobs, Locks & Hardware",
                "Minor Fixture Repairs & Patching"
            ),
            defaultDurationHours = 3,
            estimatedTag = "Most Requested",
            drawableResName = null
        ),
        ServiceItem(
            id = "paperwork",
            title = "Paperwork & Form Assistance",
            categoryTag = "Admin",
            shortDescription = "Mail sorting, form completion help, bill organizing, and file decluttering.",
            fullDescription = "Overwhelmed by stacks of mail or complicated forms? We assist seniors, busy parents, and individuals with organizing paperwork, sorting daily mail, filing receipts, filling out general non-legal applications, and organizing filing cabinets.",
            icon = Icons.Default.Description,
            highlights = listOf(
                "Mail Sorting & Filing",
                "Form Filling & Application Help",
                "Bill Payment Reminders & Tracking",
                "Document Decluttering & Archiving"
            ),
            defaultDurationHours = 2,
            estimatedTag = "Peace of Mind",
            drawableResName = null
        ),
        ServiceItem(
            id = "food_pickup",
            title = "Food Pick Up & Grocery Delivery",
            categoryTag = "Errands",
            shortDescription = "Local grocery shopping, restaurant takeout pickup, and pharmacy runs in Elmira.",
            fullDescription = "Enjoy convenient local errands without leaving home. We pick up groceries from local Elmira markets (Wegmans, Tops, Aldi), fulfill prescriptions at your pharmacy, collect takeout, and deliver items directly to your doorstep.",
            icon = Icons.Default.ShoppingBag,
            highlights = listOf(
                "Custom Grocery Shopping List",
                "Pharmacy Prescription Pickup",
                "Local Restaurant Order Pickup",
                "Household Essentials Delivery"
            ),
            defaultDurationHours = 1,
            estimatedTag = "Same-Day Available",
            drawableResName = "img_companion_care_1786424228011"
        ),
        ServiceItem(
            id = "moving_help",
            title = "Moving Help & Heavy Lifting",
            categoryTag = "Moving",
            shortDescription = "Truck loading/unloading, furniture repositioning, and moving labor.",
            fullDescription = "Need an extra pair of strong, careful hands for move day? Helping Hands provides reliable labor to load or unload rental trucks/trailers, move heavy furniture upstairs or down to the basement, and assist during transitions.",
            icon = Icons.Default.LocalShipping,
            highlights = listOf(
                "Truck Loading & Unloading",
                "Heavy Furniture Rearranging",
                "In-House Furniture Relocation",
                "Appliance & Box Moving"
            ),
            defaultDurationHours = 3,
            estimatedTag = "Reliable Team",
            drawableResName = "img_hero_banner_1786424212323"
        ),
        ServiceItem(
            id = "packing",
            title = "Packing & Unpacking Services",
            categoryTag = "Moving",
            shortDescription = "Box packing, fragile item wrapping, labeling, and post-move unpacking.",
            fullDescription = "Take the hassle out of moving or room renovations. Our team packages items securely into boxes, labels every box by room, wraps delicate dishes or glassware, and helps unpack and organize when you arrive in your new space.",
            icon = Icons.Default.Inventory,
            highlights = listOf(
                "Systematic Box Packing & Labeling",
                "Fragile Items Bubble Wrapping",
                "Unpacking & Shelf Setup",
                "Storage Unit Organization"
            ),
            defaultDurationHours = 3,
            estimatedTag = "Stress-Free Transition",
            drawableResName = null
        ),
        ServiceItem(
            id = "cleaning",
            title = "House Cleaning & Housekeeping",
            categoryTag = "Cleaning",
            shortDescription = "General cleaning, kitchen sanitation, vacuuming, mopping, and deep cleaning.",
            fullDescription = "Keep your living spaces fresh and comfortable. We offer regular or one-time housekeeping including dusting, vacuuming carpets, mopping hard floors, sanitizing kitchens and bathrooms, taking out trash, and deep clean touch-ups.",
            icon = Icons.Default.CleaningServices,
            highlights = listOf(
                "Kitchen Counter & Appliance Cleaning",
                "Bathroom Sanitization & Scrubbing",
                "Floor Vacuuming & Mopping",
                "Dusting & Trash Removal"
            ),
            defaultDurationHours = 3,
            estimatedTag = "Top Rated",
            drawableResName = "img_hero_banner_1786424212323"
        ),
        ServiceItem(
            id = "and_more",
            title = "And More! Custom Services",
            categoryTag = "Custom",
            shortDescription = "Holiday decorating, garage organizing, plant watering, and tailored errands.",
            fullDescription = "Have a unique request that doesn't fit a standard category? Helping Hands of Elmira LLC is here to assist! From seasonal holiday decor setup and garage cleanouts to plant watering during vacations or waiting for delivery drivers, we've got you covered.",
            icon = Icons.Default.MoreHoriz,
            highlights = listOf(
                "Holiday & Seasonal Decoration Setup",
                "Garage & Basement Cleanouts",
                "Plant Care & Vacation House Checks",
                "Custom Household Support"
            ),
            defaultDurationHours = 2,
            estimatedTag = "Customized Quote",
            drawableResName = "img_care_team_1786424247108"
        )
    )

    fun getServiceById(id: String): ServiceItem? {
        return services.find { it.id == id }
    }
}
