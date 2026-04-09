/**
 * Action:
 * Represents a hotel reservation in the travel assistant system.
 */
class HotelBooking(
    bookingId: String,
    title: String,
    status: BookingStatus,
    var hotelName: String,
    var roomType: String,
    var address: String,
) : Booking(bookingId, title, status) {
    override fun displayDetails() {
        println("Booking details")
        println("Booking ID: $bookingId")
        println("Title: $title")
        println("Status: $status")
        println("Hotel Name: $hotelName")
        println("Address: $address")

        timeSlot?.let {
            println("Start time slot: ${it.startTime}")
            println("End time slot: ${it.endTime}")
            println("Time slot: ${it.startTime}")
        }

        contactInfo?.let{
            println("Contact Info: $it.phoneNumber")
        }

        confirmationInfo?.let{
            println("Confirmation Info: $it.confirmationNumber")
        }

    }
}