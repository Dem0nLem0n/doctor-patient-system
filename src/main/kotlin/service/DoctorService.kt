package service

import doctorRepository.DoctorRepository
import model.Doctor

class DoctorService(private val doctorRepository: DoctorRepository) {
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

}