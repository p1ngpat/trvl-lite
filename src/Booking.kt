/**
 * Action:
 * Abstract base class for all booking types in the travel assistant system.
 * Stores common booking information shared by flights, hotels, rentals,
 * restaurant reservations, and other booking categories.
 *
 * Parameters:
 * bookingId: Unique identifier for the booking
 * title: Title or label for the booking
 * status: Current booking status
 *
 * Returns:
 * Booking object to be extended by specific booking types
 *
 * Preconditions:
 * bookingId and title should not be blank
 */
abstract class Booking(
    val bookingId: String,
    var title: String,
    var status: BookingStatus,

) {
    var timeSlot: TimeSlot? = null
    var contactInfo: ContactInfo? = null
    var confirmationInfo: ConfirmationInfo? = null

    // update booking status
    fun updateStatus(newStatus: BookingStatus) {
        status = newStatus
    }

    // display booking details
    abstract fun displayDetails()
}