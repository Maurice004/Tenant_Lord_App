package com.tenantlord.app.data

import java.time.LocalDate

enum class ListingStatus {
    VACANT,
    OCCUPIED
}

data class UserProfile(
    val id: String,
    val role: UserRole,
    val name: String,
    val phone: String,
    val email: String
)

enum class UserRole {
    LANDLORD,
    TENANT
}

data class Listing(
    val id: String,
    val landlordId: String,
    val title: String,
    val description: String,
    val price: Int,
    val bedrooms: Int,
    val bathrooms: Int,
    val address: String,
    val status: ListingStatus,
    val availableFrom: LocalDate,
    val imageUrl: String
)

data class MessagePreview(
    val id: String,
    val listingTitle: String,
    val lastMessage: String,
    val lastUpdated: String
)
