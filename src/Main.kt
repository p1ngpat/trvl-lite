import java.time.LocalDate
import java.time.LocalDateTime

fun main() {
    val trip = Trip(
        "T001",
        "Summer Vacation",
        LocalDate.of(2026, 6, 1),
        LocalDate.of(2026, 6, 10)
    )

    val flight = FlightBooking(
        "B001",
        "Flight to Orlando",
        BookingStatus.CONFIRMED,
        "MCO",
        "Delta",
        "DL123"
    )

    val hotel = HotelBooking(
        "B002",
        "Hotel Stay",
        BookingStatus.RESERVED,
        "Marriott",
        "King Suite",
        "123 Beach Ave"
    )

    val rental = VehicleRentalBooking(
        "B003",
        "Rental Car",
        BookingStatus.PLANNED,
        "Enterprise",
        "SUV",
        "Airport Terminal A"
    )

    flight.timeSlot = TimeSlot(
            LocalDateTime.of(2026, 6, 1, 8, 0),
            LocalDateTime.of(2026, 6, 1, 11, 0),
            TimeSlotType.RESERVATION
        )


    flight.confirmationInfo = ConfirmationInfo("CONF12345")
    flight.contactInfo = ContactInfo("555-123-4567")

    trip.addBooking(flight)
    trip.addBooking(hotel)
    trip.addBooking(rental)

    trip.displayTripInfo()
    println()

    for (booking in trip.getBookings()) {
        booking.displayDetails()
        println()
    }
}