package service

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import repository.PatientRepository
import java.time.LocalDate

class PatientServiceTest {
    private lateinit var repository: PatientRepository
    private lateinit var service: PatientService

    @BeforeEach
    fun setUp() {
        repository = PatientRepository()
        service = PatientService(repository)
    }

    @Test
    fun `should add patient with automatically generated id`() {
        val result = service.addPatient(
            "Dmytro",
            "Hrynchenko",
            LocalDate.of(2004,8,8),
            "0877822309",
            "Waterford",
        )

        assertTrue(result)

        val patient = repository.getPatientById(1)

        assertNotNull(patient)
        assertEquals(1, patient!!.id)
        assertEquals("Dmytro", patient.firstName)
        assertEquals("Hrynchenko", patient.lastName)
    }

    @Test
    fun `should generate unique ids for multiple patients`() {
        service.addPatient(
            "Dmytro", "Hrynchenko", LocalDate.of(2004,8,8),
            "0877822309", "Waterford"
        )

        service.addPatient(
            "James", "Murphy", LocalDate.of(2001,11,4),
            "0866782314", "Cork"
        )

        assertNotNull(repository.getPatientById(1))
        assertNotNull(repository.getPatientById(2))
    }

    @Test
    fun `should delete patient successfully`() {
        service.addPatient(
            "Dmytro", "Hrynchenko", LocalDate.of(2004,8,8),
            "0877822309", "Waterford"
        )

        val result = service.deletePatient(1)

        assertTrue(result)
        assertNull(repository.getPatientById(1))
    }
}