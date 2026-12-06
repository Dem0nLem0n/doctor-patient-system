import repository.DoctorRepository
import repository.PatientRepository
import service.DoctorService
import service.PatientService
import userInterface.ConsoleUI

fun main() {
    val doctorRepository = DoctorRepository()
    val patientRepository = PatientRepository()

    val doctorService = DoctorService(doctorRepository)
    val patientService = PatientService(patientRepository)

    val consoleUI = ConsoleUI(doctorService, patientService)

    consoleUI.start()
}