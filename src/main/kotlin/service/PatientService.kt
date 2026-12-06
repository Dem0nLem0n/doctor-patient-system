package service

import repository.PatientRepository
import model.Patient
import java.time.LocalDate

class PatientService(private val patientRepository: PatientRepository) {
    fun addPatient(
        firstName: String,
        lastName: String,
        dateOfBirth: LocalDate,
        phoneNumber: String,
        city: String): Boolean {

        val patient = Patient(
            id = patientRepository.generateID(),
            firstName = firstName,
            lastName = lastName,
            dateOfBirth = dateOfBirth,
            phoneNumber = phoneNumber,
            city = city,
        )

        return patientRepository.addPatient(patient)
    }

    fun deletePatient(id: Int): Boolean {
        return patientRepository.deletePatient(id)
    }
}