package repository

import model.Patient
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import java.time.LocalDate

class PatientRepositoryTest {
    private lateinit var repository: PatientRepository

    private val patient1 = Patient(
        id = 1,
        firstName = "Dmytro",
        lastName = "Hrynchenko",
        dateOfBirth = LocalDate.of(2004, 8, 8),
        phoneNumber = "0871234567",
        city = "Waterford",
    )

    private val patient2 = Patient(
        id = 2,
        firstName = "Mark",
        lastName = "Masalitin",
        dateOfBirth = LocalDate.of(2002, 11, 3),
        phoneNumber = "0877654321",
        city = "Cork",
    )

    @BeforeEach
    fun setUp() {
        repository = PatientRepository()
    }

    @Test
    fun `should add patient successfully`() {
        val result = repository.addPatient(patient1)

        assertTrue(result)
        assertEquals(1, repository.listAllPatients().size)
    }

    @Test
    fun `should return all patients`() {
        val patient1 = patient1
        val patient2 = patient2

        repository.addPatient(patient1)
        repository.addPatient(patient2)

        val result = repository.listAllPatients()

        assertEquals(2, result.size)
        assertTrue(result.contains(patient1))
        assertTrue(result.contains(patient2))
    }

    @Test
    fun `should update patient successfully`() {
        val doctor = patient1
        repository.addPatient(doctor)

        val updatedDoctor = doctor.copy(firstName = "James")

        val result = repository.updatePatient(1, updatedDoctor)

        assertTrue(result)
        assertEquals("James", repository.getPatientById(1)?.firstName)
    }

    @Test
    fun `should delete patient successfully`() {
        repository.addPatient(patient1)

        val result = repository.deletePatient(1)

        assertTrue(result)
        assertTrue(repository.listAllPatients().isEmpty())
    }

}