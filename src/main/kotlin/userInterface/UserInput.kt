package userInterface

import service.DoctorService


class UserInput(private val doctorService: DoctorService) {
    fun addDoctor() {
        print("First name: ")
        val firstName = readlnOrNull() ?: ""

        print("Last name: ")
        val lastName = readlnOrNull() ?: ""

        print("Phone number: ")
        val phoneNumber = readlnOrNull() ?: ""

        print("Email: ")
        val email = readlnOrNull() ?: ""

        print("City: ")
        val city = readlnOrNull() ?: ""

        print("Specialization: ")
        val specialization = readlnOrNull() ?: ""

        doctorService.addDoctor(firstName, lastName, phoneNumber, email, city, specialization)
    }

}