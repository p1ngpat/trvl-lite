class VehicleRentalBooking(
    bookingId: String,
    title: String,
    status: BookingStatus,
    var companyName: String,
    var vehicleType: String,
    var pickupLocation: String,
) : Booking(bookingId, title, status) {

    override fun displayDetails() {
        println("Vehicle Rental Details:")
        println("BookingID: $bookingId")
        println("Title: $title")
        println("Status: $status")
        println("CompanyName: $companyName")
        println("VehicleType: $vehicleType")
        println("PickupLocation: $pickupLocation")

        timeSlot?.let{
            println("Start Time: ${it.startTime}")
            println("End Time: ${it.endTime}")
            println("Type: ${it.type}")
        }

        contactInfo?.let{
            println("Contact: ${it.phoneNumber}")
        }

        confirmationInfo?.let{
            println("confirmation #: ${it.confirmationNumber}")
        }
    }
}