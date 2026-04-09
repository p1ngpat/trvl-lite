/**
 * Action:
 * Represents a restaurant reservation in the travel assistant system.
 */

class RestaurantReservation(
    bookingId: String,
    title: String,
    status: BookingStatus,
    var restaurantName: String,
    var partySize: Int,
    var location: String
) : Booking(bookingId, title, status) {

    override fun displayDetails() {
        println("Restaurant Reservation Details:")
        println("Booking ID: $bookingId")
        println("Title: $title")
        println("Status: $status")
        println("Restaurant Name: $restaurantName")
        println("Party Size: $partySize")
        println("Location: $location")

        timeSlot?.let {
            println("Start Time: ${it.startTime}")
            println("End Time: ${it.endTime}")
            println("Type: ${it.type}")
        }

        contactInfo?.let {
            println("Contact: ${it.phoneNumber}")
        }

        confirmationInfo?.let {
            println("Confirmation #: ${it.confirmationNumber}")
        }
    }
}