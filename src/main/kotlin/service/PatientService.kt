package service

import repository.PatientRepository
import model.Patient
import java.time.LocalDate

class PatientService(private val patientRepository: PatientRepository) {

    fun getPatientById(id: Int): Patient? {
        return patientRepository.getPatientById(id)
    }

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

    fun updatePatient(
        id: Int,
        firstName: String,
        lastName: String,
        dateOfBirth: LocalDate,
        phoneNumber: String,
        city: String
    ): Boolean {

        val updatedPatient = Patient(
            id = id,
            firstName = firstName,
            lastName = lastName,
            dateOfBirth = dateOfBirth,
            phoneNumber = phoneNumber,
            city = city,
        )

        return patientRepository.updatePatient(id, updatedPatient)
    }

    fun listAllPatients(): MutableList<Patient> {
        return patientRepository.listAllPatients()
    }

    fun filterPatientsByCity(city: String): List<Patient> {
        return patientRepository.listAllPatients().filter { it.city.equals(city, ignoreCase = true) }
    }

    fun searchPatientById(id: Int): Patient? {
        return patientRepository.getPatientById(id)
    }

    fun searchPatientsByLastName(lastName: String): List<Patient> {
        return patientRepository.listAllPatients()
            .filter { it.lastName.contains(lastName, ignoreCase = true) }
    }

    fun sortPatientsByLastName(): List<Patient> {
        return patientRepository.listAllPatients().sortedBy { it.lastName.lowercase() }
    }

}