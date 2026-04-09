import java.time.LocalDateTime

data class TimeSlot(
    var startTime: LocalDateTime,
    var endTime: LocalDateTime,
    var type: TimeSlotType
)
