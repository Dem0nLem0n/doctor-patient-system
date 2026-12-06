package userInterface

import java.time.LocalDate
import java.time.format.DateTimeFormatter
import service.DoctorService
import service.PatientService
import java.time.format.DateTimeParseException

class UserInput(private val doctorService: DoctorService, private val patientService: PatientService) {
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

    fun addPatient() {
        print("First name: ")
        val firstName = readlnOrNull() ?: ""

        print("Last name: ")
        val lastName = readlnOrNull() ?: ""

        print("Date of birth (dd/mm/yyyy): ")
        val birthDate = readlnOrNull() ?: ""
        val format = DateTimeFormatter.ofPattern("dd/MM/yyyy")

        val dateOfBirth = try { //try catch prevents errors if user enters invalid data
            LocalDate.parse(birthDate, format)
        } catch (e: DateTimeParseException) {
            println("Invalid date!")
            return
        }

        print("Phone number: ")
        val phoneNumber = readlnOrNull() ?: ""

        print("City: ")
        val city = readlnOrNull() ?: ""

       patientService.addPatient(firstName, lastName, dateOfBirth, phoneNumber, city)
    }

    fun deletePatient(id: Int) {
        print("Enter ID of the patient you want to delete: ")
        val id = readlnOrNull()?.toIntOrNull()
        if(id == null) {
            println("Invalid ID!")
            return
        }

        val result = patientService.deletePatient(id)

        if(result) {
            println("Patient successfully deleted!")
        } else {
            println("Patient not found!")
        }
    }
}