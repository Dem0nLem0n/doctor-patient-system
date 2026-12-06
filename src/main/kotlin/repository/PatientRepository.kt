package repository

import model.Patient

class PatientRepository(initialPatients: List<Patient> = emptyList()){
    private val patients = initialPatients.toMutableList()
    private var nextID = (patients.maxOfOrNull { it.id } ?: 0) + 1

    fun getPatientById(id: Int): Patient? {
        return patients.find { it.id == id }
    }

    fun generateID(): Int {
        return nextID++
    }

    fun addPatient(patient: Patient): Boolean {
        if(patients.any { it.id == patient.id }) {
            return false
        }

        patients.add(patient)
        return true
    }

    fun removePatient(patient: Patient): Boolean {
        return patients.remove(patient)
    }

    fun listAllPatients(): MutableList<Patient> {
        return patients
    }

    fun updatePatient(id: Int, updated: Patient): Boolean {
        val index = patients.indexOfFirst { it.id == id }
        if(index == -1) return false

        patients[index] = updated
        return true
    }

    fun deletePatient(id: Int): Boolean {
        return patients.removeIf { it.id == id }
    }
}