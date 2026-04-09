/**
 * Action:
 * Represents a flight reservation in the travel assistant system.
 * Inherits from the abstract Booking class and includes flight-specific details.
 *
 * Parameters:
 * bookingId: Unique booking identifier
 * title: Title of the booking
 * status: Booking status
 * airportCode: Airport code (e.g., JFK, LAX)
 * airlineName: Name of the airline
 * flightNumber: Flight number
 *
 * Returns:
 * FlightBooking object
 *
 * Preconditions:
 * airportCode, airlineName, and flightNumber should not be empty
 */

class FlightBooking(
    bookingId: String,
    title: String,
    status: BookingStatus,
    var airportCode: String,
    var airlineName: String,
    var flightNumber: String
) : Booking(bookingId, title, status) {

    /**
     * Displays full flight booking details
     */
    override fun displayDetails() {
        println("Flight Booking Details:")
        println("Booking ID: $bookingId")
        println("Title: $title")
        println("Status: $status")
        println("Airport Code: $airportCode")
        println("Airline: $airlineName")
        println("Flight Number: $flightNumber")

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