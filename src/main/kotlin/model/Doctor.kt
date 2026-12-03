package model

data class Doctor(
    val id: Int = 0,
    var firstName: String = "",
    var lastName: String = "",
    var phoneNumber: String = "",
    var email: String = "",
    var city: String = "",
    var specialization: String = ""
)