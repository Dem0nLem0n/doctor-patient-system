import data.SampleData
import repository.DoctorRepository
import repository.PatientRepository
import service.DoctorService
import service.PatientService
import userInterface.ConsoleUI

fun main() {
    val doctorRepository = DoctorRepository(SampleData.doctors)
    val patientRepository = PatientRepository(SampleData.patients)

    val doctorService = DoctorService(doctorRepository)
    val patientService = PatientService(patientRepository)

    val consoleUI = ConsoleUI(doctorService, patientService)

    consoleUI.start()
}