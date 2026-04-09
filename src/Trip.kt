import java.time.LocalDate

/**
 * Action:
 * Represents a travel trip that contains trip details and an itinerary.
 *
 * Parameters:
 * tripId: Unique identifier for the trip
 * name: Name of the trip
 * startDate: Start date of the trip
 * endDate: End date of the trip
 *
 * Returns:
 * Trip object with associated itinerary
 *
 * Preconditions:
 * startDate should be before endDate
 */
class Trip(
    val tripId: String,
    var name: String,
    var startDate: LocalDate,
    var endDate: LocalDate
) {
    val itinerary: Itinerary = Itinerary(generateItineraryId())

    // Add booking
    fun addBooking(booking: Booking){
        itinerary.addBooking(booking)
    }


    // remove booking
    fun removeBooking(booking: Booking){
        itinerary.removeBooking(booking)
    }

    // return booking lin itinerary
    fun getBookings(): List<Booking> {
        return itinerary.getBookings()
    }

    // update trip dates
    fun updateDates(start: LocalDate, end: LocalDate){
        if (start.isAfter(end)){
            throw IllegalArgumentException("Start date must be after $end")
        }
        startDate = start
        endDate = end
    }
    private fun generateItineraryId(): String {
        return "ITIN-$tripId"
    }

    // Display trip details
    fun displayTripInfo(){
        println("Trip ID: $tripId")
        println("Name: $name")
        println("StartDate: $startDate")
        println("EndDate: $endDate")
        println("Number of Bookings: $itinerary.getBookings().size")
    }

}



