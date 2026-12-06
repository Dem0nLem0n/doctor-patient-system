package userInterface

import service.DoctorService
import service.PatientService
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.format.DateTimeParseException

class ConsoleUI(private val doctorService: DoctorService,
                private val patientService: PatientService) {

    fun start() {
        while(true) {
            println("\n===== DOCTOR-PATIENT APP =====")
            println("1. Doctor Management")
            println("2. Patient Management")
            println("0. Exit")

            print("Choose an option: ")

            when(readlnOrNull()) {
                "1" -> doctorMenu()
                "2" -> patientMenu()
                "0" -> {
                    println("Exiting app...")
                    return
                }
                else -> println("Invalid option!")
            }
        }
    }

    private fun doctorMenu() {
        while(true) {
            println("\n========== DOCTORS ==========")
            println("1. Add Doctor")
            println("2. List All Doctors")
            println("3. Update Doctor")
            println("4. Delete Doctor")
            println("5. Filter doctors")
            println("6. Search doctor by ID")
            println("7. Search doctor by last name")
            println("8. Sort doctors by last name (A-Z)")
            println("0. Back to Main Menu")

            print("Choose an option: ")

            when(readlnOrNull()) {
                "1" -> addDoctor()
                "2" -> listAllDoctors()
                "3" -> updateDoctor()
                "4" -> deleteDoctor()
                "5" -> filterDoctors()
                "6" -> searchDoctorById()
                "7" -> searchDoctorsByLastName()
                "8" -> sortDoctorsByLastName()
                "0" -> return
                else -> println("Invalid option!")
            }
        }
    }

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

    fun updateDoctor() {
        print("Enter Doctor ID: ")
        val id = readlnOrNull()?.toIntOrNull()

        if (id == null) {
            println("Invalid ID!")
            return
        }

        val doctor = doctorService.getDoctorById(id)

        if (doctor == null) {
            println("Doctor not found!")
            return
        }

        println("Please, enter new information below")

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

        val result = doctorService.updateDoctor(
            id, firstName, lastName, phoneNumber, email, city, specialization
        )

        if (result) {
            println("Doctor successfully updated!")
        } else {
            println("Failed to update doctor!")
        }
    }

    fun listAllDoctors() {
        val doctors = doctorService.listAllDoctors()

        if (doctors.isEmpty()) {
            println("No doctors found!")
            return
        }

        doctors.forEach { doctor ->
            println(doctor)
        }
    }

    fun filterDoctors() {
        println("Filter doctors by:")
        println("1. City")
        println("2. Specialization")

        print("Choose an option: ")

        when (readlnOrNull()?.toIntOrNull()) {
            1 -> {
                print("Enter city: ")
                val city = readlnOrNull() ?: ""

                val doctors = doctorService.filterDoctorsByCity(city)

                if (doctors.isEmpty()) {
                    println("No doctors found!")
                } else {
                    doctors.forEach { println(it) }
                }
            }

            2 -> {
                print("Enter specialization: ")
                val specialization = readlnOrNull() ?: ""

                val doctors = doctorService.filterDoctorsBySpecialization(specialization)

                if (doctors.isEmpty()) {
                    println("No doctors found!")
                } else {
                    doctors.forEach { println(it) }
                }
            }

            else -> println("Invalid option!")
        }
    }

    private fun searchDoctorById() {
        print("Enter doctor ID: ")
        val id = readlnOrNull()?.toIntOrNull()

        if (id == null) {
            println("Invalid ID!")
            return
        }

        val doctor = doctorService.searchDoctorById(id)

        if (doctor == null) {
            println("Doctor not found!")
        } else {
            println("Doctor found:")
            println(doctor)
        }
    }

    private fun searchDoctorsByLastName() {
        print("Enter doctor's last name: ")
        val lastName = readlnOrNull() ?: ""

        val doctors = doctorService.searchDoctorsByLastName(lastName)

        if (doctors.isEmpty()) {
            println("No doctors found!")
        } else {
            println("Found doctors:")

            doctors.forEach { doctor -> println(doctor) }
        }
    }

    private fun sortDoctorsByLastName() {
        val doctors = doctorService.sortDoctorsByLastName()

        if (doctors.isEmpty()) {
            println("No doctors found!")
        } else {
            println("Doctors sorted by last name:")

            doctors.forEach { doctor -> println(doctor) }
        }
    }

    //PATIENTS

    private fun patientMenu() {
        while (true) {
            println("\n========== PATIENTS ==========")
            println("1. Add Patient")
            println("2. List All Patients")
            println("3. Update Patient")
            println("4. Delete Patient")
            println("5. Filter patients")
            println("6. Search patient by ID")
            println("7. Search Patient by last name")
            println("8. Sort patient by last name (A-Z)")
            println("0. Back to Main Menu")

            print("Choose an option: ")

            when (readlnOrNull()) {
                "1" -> addPatient()
                "2" -> listAllPatients()
                "3" -> updatePatient()
                "4" -> deletePatient()
                "5" -> filterPatients()
                "6" -> searchPatientById()
                "7" -> searchPatientsByLastName()
                "8" -> sortPatientsByLastName()
                "0" -> return
                else -> println("Invalid option!")
            }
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

    fun deletePatient() {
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

    fun updatePatient() {
        print("Enter Patient ID: ")
        val id = readlnOrNull()?.toIntOrNull()

        if (id == null) {
            println("Invalid ID!")
            return
        }

        val patient = patientService.getPatientById(id)

        if (patient == null) {
            println("Patient not found!")
            return
        }

        println("Please, enter new information below")

        print("First name: ")
        val firstName = readlnOrNull() ?: ""

        print("Last name: ")
        val lastName = readlnOrNull() ?: ""

        print("Date of birth (dd/mm/yyyy): ")
        val birthDate = readlnOrNull() ?: ""
        val format = DateTimeFormatter.ofPattern("dd/MM/yyyy")

        val dateOfBirth = try {
            LocalDate.parse(birthDate, format)
        } catch (e: DateTimeParseException) {
            println("Invalid date!")
            return
        }

        print("Phone number: ")
        val phoneNumber = readlnOrNull() ?: ""

        print("City: ")
        val city = readlnOrNull() ?: ""

        val result = patientService.updatePatient(id, firstName, lastName, dateOfBirth, phoneNumber, city)

        if (result) {
            println("Patient successfully updated!")
        } else {
            println("Failed to update patient!")
        }
    }

    fun listAllPatients() {
        val patients = patientService.listAllPatients()

        if (patients.isEmpty()) {
            println("No patients found!")
            return
        }

        patients.forEach { patient ->
            println(patient)
        }
    }

    fun filterPatients() {
        print("Enter city: ")
        val city = readlnOrNull() ?: ""

        val patients = patientService.filterPatientsByCity(city)

        if (patients.isEmpty()) {
            println("No patients found!")
        } else {
            patients.forEach { println(it) }
        }
    }

    private fun searchPatientById() {
        print("Enter patient ID: ")
        val id = readlnOrNull()?.toIntOrNull()

        if (id == null) {
            println("Invalid ID!")
            return
        }

        val patient = patientService.searchPatientById(id)

        if (patient == null) {
            println("Patient not found!")
        } else {
            println("Patient found:")
            println(patient)
        }
    }

    private fun searchPatientsByLastName() {
        print("Enter patient's last name: ")
        val lastName = readlnOrNull() ?: ""

        val patients = patientService.searchPatientsByLastName(lastName)

        if (patients.isEmpty()) {
            println("No patients found!")
        } else {
            println("Found patients:")

            patients.forEach { patient -> println(patient) }
        }
    }

    private fun sortPatientsByLastName() {
        val patients = patientService.sortPatientsByLastName()

        if (patients.isEmpty()) {
            println("No patients found!")
        } else {
            println("Patients sorted by last name:")

            patients.forEach { patient ->
                println(patient)
            }
        }
    }

}