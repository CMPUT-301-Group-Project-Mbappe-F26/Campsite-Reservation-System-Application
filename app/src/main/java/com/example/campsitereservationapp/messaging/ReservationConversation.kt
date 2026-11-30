package com.example.campsitereservationapp.messaging

import com.example.campsitereservationapp.model.RESERVATION_CONFIRMED
import com.example.campsitereservationapp.model.Reservation

/*
 * Rules for messaging between an entrant and a campsite owner about a reservation: who can read a
 * conversation, who can send, and message length limits.
 *
 * Outstanding issues: none known.
 */

/**
 * A conversation between an entrant and a campsite owner about one reservation. Both sides use the
 * reservation ID as the conversation ID.
 *
 * @property reservation The reservation the conversation is about.
 * @property ownerId ID of the campsite owner taking part.
 */
internal data class ReservationConversation(val reservation: Reservation, val ownerId: String) {
    /** True when [userId] is the reservation's entrant or the campsite owner. */
    fun canRead(userId: String): Boolean = userId.isNotBlank() && ownerId.isNotBlank() &&
        (userId == reservation.entrantId || userId == ownerId)

    /**
     * Why [userId] cannot send a message, or null when they can. The owner can always reply;
     * the entrant can only send while the reservation is confirmed.
     */
    fun sendError(userId: String): String? = when {
        !canRead(userId) -> "You can only message about your own reservations."
        userId == ownerId -> null
        reservation.status != RESERVATION_CONFIRMED -> "This reservation is no longer confirmed. You can still read your messages."
        else -> null
    }
}

/** True when an entrant can start messaging the owner about [reservation]. */
internal fun canMessageOwner(reservation: Reservation): Boolean = reservation.status == RESERVATION_CONFIRMED

/** Longest message, in characters, that can be sent. */
internal const val MAX_MESSAGE_LENGTH = 1000

/** Why [draft] cannot be sent, or null when it is a valid message. */
internal fun messageTextError(draft: String): String? = when {
    draft.isBlank() -> "Write a message first."
    draft.trim().length > MAX_MESSAGE_LENGTH -> "Keep your message under 1,000 characters."
    else -> null
}
