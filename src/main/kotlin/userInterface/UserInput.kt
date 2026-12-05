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

    fun deleteDoctor() {
        print("Enter ID of the doctor you want to delete: ")
        val id = readlnOrNull()?.toIntOrNull()
        if(id == null) {
            println("Invalid ID!")
            return
        }

        val result = doctorService.deleteDoctor(id)

        if(result) {
            println("Doctor successfully deleted!")
        } else {
            println("Doctor not found!")
        }
    }
}