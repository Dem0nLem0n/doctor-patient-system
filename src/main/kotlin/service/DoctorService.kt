package service

import repository.DoctorRepository
import model.Doctor

class DoctorService(private val doctorRepository: DoctorRepository) {

    fun getDoctorById(id: Int): Doctor? {
        return doctorRepository.getDoctorById(id)
    }

    fun addDoctor(
        firstName: String,
        lastName: String,
        phoneNumber: String,
        email: String,
        city: String,
        specialization: String): Boolean {

        val doctor = Doctor(
            id = doctorRepository.generateID(),
            firstName = firstName,
            lastName = lastName,
            phoneNumber = phoneNumber,
            email = email,
            city = city,
            specialization = specialization
        )

        return doctorRepository.addDoctor(doctor)
    }

    fun deleteDoctor(id: Int): Boolean {
        return doctorRepository.deleteDoctor(id)
    }

    fun updateDoctor(
        id: Int,
        firstName: String,
        lastName: String,
        phoneNumber: String,
        email: String,
        city: String,
        specialization: String
    ): Boolean {

        val updatedDoctor = Doctor(
            id = id,
            firstName = firstName,
            lastName = lastName,
            phoneNumber = phoneNumber,
            email = email,
            city = city,
            specialization = specialization
        )

        return doctorRepository.updateDoctor(id, updatedDoctor)
    }

    fun listAllDoctors(): MutableList<Doctor> {
        return doctorRepository.listAllDoctors()
    }

    fun filterDoctorsByCity(city: String): List<Doctor> {
        return doctorRepository.listAllDoctors().filter { it.city.equals(city, ignoreCase = true) }
    }

    fun filterDoctorsBySpecialization(specialization: String): List<Doctor> {
        return doctorRepository.listAllDoctors().filter { it.specialization.equals(specialization, ignoreCase = true) }
    }

    fun searchDoctorById(id: Int): Doctor? {
        return doctorRepository.getDoctorById(id)
    }

    fun searchDoctorsByLastName(lastName: String): List<Doctor> {
        return doctorRepository.listAllDoctors().filter { it.lastName.contains(lastName, ignoreCase = true) }
    }

    fun sortDoctorsByLastName(): List<Doctor> {
        return doctorRepository.listAllDoctors().sortedBy { it.lastName.lowercase() }
    }

}