

class AirBnBBooking (
    booking: String,
    title: String,
    status: BookingStatus,
    var hostName: String,
    var propertyAddress: String,
    var checkInInstruction: String,
):Booking(booking, title, status) {

    override fun displayDetails() {
        println("Air BnB Booking Details:")
        println("Booking ID: $bookingId")
        println("Title: $title")
        println("Status: $status")
        println("HostName: $hostName")
        println("PropertyAddress: $propertyAddress")
        println("CheckInInstruction: $checkInInstruction")

        timeSlot?.let{
            println("Start Time: ${it.startTime}")
            println("End Time: ${it.endTime}")
            println("Type: ${it.type}")
        }

        contactInfo?.let{
            println("Contact: ${it.phoneNumber}")
        }

        confirmationInfo?.let{
            println("Confirmation #: ${it.confirmationNumber}")
        }
    }
}