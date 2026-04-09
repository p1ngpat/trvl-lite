class Itinerary(
    val itineraryId: String,
    var notes: String = ""
) {
    private val bookings = mutableListOf<Booking>()

    // add booking to itinerary
    fun addBooking(booking: Booking){
        bookings.add(booking)
    }

    // remove booking
    fun removeBooking(booking: Booking){
        bookings.remove(booking)
    }

    //returns all bookings in itinerary
    fun getBookings() : List<Booking>{
        return bookings
    }

    // find booking by ID
    fun findBookingByID(bookingId: String) : Booking? {
        return bookings.find {it.bookingId == bookingId}
    }

    // Display itinerary details
    fun displayItinerary(){
        println("Itinerary ID: $itineraryId")
        println("Booking ID: $itineraryId")
        println("Booking notes: $notes")

        if (bookings.isNotEmpty()){
            println("No bookings found")
        } else {
            for (booking in bookings) {
                println("- ${booking.title} [${booking.status}] ")
            }
        }
    }
}