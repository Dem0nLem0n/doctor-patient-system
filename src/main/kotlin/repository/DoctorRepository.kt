package repository

import model.Doctor

class DoctorRepository(initialDoctors: List<Doctor> = emptyList()) {
    private val doctors = initialDoctors.toMutableList()
    private var nextID = (doctors.maxOfOrNull { it.id } ?: 0) + 1 //this function determines next available ID in the list

    fun generateID(): Int {
        return nextID++
    }

    fun addDoctor(doctor: Doctor): Boolean {
        if(doctors.any { it.id == doctor.id }) {
            return false
        }

        doctors.add(doctor)
        return true
    }

    fun removeDoctor(doctor: Doctor): Boolean {
        return doctors.remove(doctor)
    }

    fun listAllDoctors(): MutableList<Doctor> {
        return doctors
    }

    fun updateDoctor(id: Int, updated: Doctor): Boolean {
        val index = doctors.indexOfFirst { it.id == id }
        if(index == -1) return false

        doctors[index] = updated
        return true
    }

    fun getDoctorById(id: Int): Doctor? {
        return doctors.find { it.id == id }
    }

    fun deleteDoctor(id: Int): Boolean {
        return doctors.removeIf { it.id == id }
    }
}
