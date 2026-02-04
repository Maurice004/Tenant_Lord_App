package com.tenantlord.app.data

import java.time.LocalDate

object SampleData {
    val featuredListings = listOf(
        Listing(
            id = "listing-1",
            landlordId = "landlord-1",
            title = "Modern 2BR Apartment",
            description = "Bright space near transit with in-unit laundry.",
            price = 1200,
            bedrooms = 2,
            bathrooms = 1,
            address = "Oak Street, Downtown",
            status = ListingStatus.VACANT,
            availableFrom = LocalDate.now().plusDays(10),
            imageUrl = ""
        ),
        Listing(
            id = "listing-2",
            landlordId = "landlord-2",
            title = "Cozy Studio Loft",
            description = "Perfect for students, utilities included.",
            price = 750,
            bedrooms = 0,
            bathrooms = 1,
            address = "Riverside, West End",
            status = ListingStatus.VACANT,
            availableFrom = LocalDate.now().plusDays(3),
            imageUrl = ""
        )
    )

    val messagePreviews = listOf(
        MessagePreview(
            id = "thread-1",
            listingTitle = "Modern 2BR Apartment",
            lastMessage = "Is Saturday morning available for a viewing?",
            lastUpdated = "2h ago"
        ),
        MessagePreview(
            id = "thread-2",
            listingTitle = "Cozy Studio Loft",
            lastMessage = "Yes, utilities are included in the rent.",
            lastUpdated = "1d ago"
        )
    )
}
