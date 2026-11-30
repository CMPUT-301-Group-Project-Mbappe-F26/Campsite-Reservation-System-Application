package com.example.campsitereservationapp.model

/*
 * Model class for a campsite listing, stored at campsites/{id} in Firestore.
 *
 * Outstanding issues: none known.
 */

/**
 * Stores information about a campsite and its owner.
 *
 * @property id Unique ID of the campsite.
 * @property ownerId ID of the campsite owner.
 * @property name Name of the campsite.
 * @property location Location of the campsite.
 * @property description Description provided by the owner.
 * @property latitude Latitude of the campsite.
 * @property longitude Longitude of the campsite.
 * @property maxOccupancy Maximum number of guests allowed.
 * @property pricePerNight Price per night.
 * @property tags Tags used to describe the campsite.
 * @property amenities Amenities available at the campsite.
 * @property imageUrls URLs of uploaded campsite images.
 * @property published Whether the campsite is visible to users.
 * @property availableDays Days of the week when the campsite is available.
 * @property availableFrom First date of the campsite's available season.
 * @property availableUntil Last date of the campsite's available season.
 * @property rules Rules set by the campsite owner.
 * @property cancellationPolicy Cancellation policy for reservations.
 * @property requireRulesAcceptance Whether users must accept the rules before booking.
 * @property averageRating Average rating of the campsite.
 * @property ratingCount Number of ratings submitted.
 * @property ratingTotal Total stars received from all ratings.
 * @property lastRatingId ID of the most recent rating.
 */
data class Campsite(
    val id: String = "",
    val ownerId: String = "",
    val name: String = "",
    val location: String = "",
    val description: String = "",
    val latitude: Double = 0.0,
    val longitude: Double = 0.0,
    val maxOccupancy: Int? = null,
    val pricePerNight: Double = 0.0,
    val tags: List<String> = emptyList(),
    val amenities: List<String> = emptyList(),
    val imageUrls: List<String> = emptyList(),
    val published: Boolean = false,
    val availableDays: List<Int> = emptyList(),
    val availableFrom: String = "",
    val availableUntil: String = "",
    val rules: String = "",
    val cancellationPolicy: String = "Flexible",
    val requireRulesAcceptance: Boolean = true,
    val averageRating: Double? = null,  // Average campsite rating
    val ratingCount: Int = 0,  // Number of ratings behind the average
    val ratingTotal: Int = 0,  // Sum of their stars
    val lastRatingId: String = ""  // Newest rating, so Firestore rules can check it against the average
) {
    /**
     * Checks whether this user owns the campsite and can use its owner-only options.
     *
     * @param userId ID of the user being checked.
     * @return True if the user owns this campsite, otherwise false.
     */
    fun isOwnedBy(userId: String?): Boolean = !userId.isNullOrBlank() && ownerId == userId
}
