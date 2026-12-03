package model

import java.time.LocalDate //to store date of birth

data class Patient(
    val id: Int = 0,
    var firstName: String = "",
    var lastName: String = "",
    var dateOfBirth: LocalDate? = null,
    var phoneNumber: String = "",
    var city: String = ""
)
