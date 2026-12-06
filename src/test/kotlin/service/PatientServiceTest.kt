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

    @Test
    fun `should filter patients by city`() {
        service.addPatient(
            "Dmytro",
            "Hrynchenko",
            LocalDate.of(2004,8,8),
            "0877822309",
            "Waterford",
        )

        service.addPatient(
            "David",
            "Brown",
            LocalDate.of(1995, 8, 20),
            "0857654321",
            "Dublin"
        )

        val result = service.filterPatientsByCity("Waterford")

        assertEquals(1, result.size)
        assertEquals("Dmytro", result[0].firstName)
        assertEquals("Hrynchenko", result[0].lastName)
        assertEquals("Waterford", result[0].city)
    }

    @Test
    fun `should search patient by id`() {
        service.addPatient(
            "John",
            "Smith",
            LocalDate.of(1990, 5, 12),
            "0850000011",
            "Waterford"
        )

        val result = service.searchPatientById(1)

        assertNotNull(result)
        assertEquals("John", result!!.firstName)
        assertEquals("Smith", result.lastName)
    }

    @Test
    fun `should return null when patient id does not exist`() {
        val result = service.searchPatientById(999)

        assertNull(result)
    }

    @Test
    fun `should search patients by last name`() {
        service.addPatient(
            "John",
            "Smith",
            LocalDate.of(1990, 5, 12),
            "0850000011",
            "Waterford"
        )

        service.addPatient(
            "Emily",
            "Brown",
            LocalDate.of(1985, 8, 23),
            "0850000012",
            "Dublin"
        )

        val result = service.searchPatientsByLastName("Smi")

        assertEquals(1, result.size)
        assertEquals("Smith", result[0].lastName)
    }

    @Test
    fun `should return multiple patients with the same last name`() {
        service.addPatient(
            "John",
            "Smith",
            LocalDate.of(1990, 5, 12),
            "0850000011",
            "Waterford"
        )

        service.addPatient(
            "David",
            "Smith",
            LocalDate.of(1985, 8, 23),
            "0850000012",
            "Dublin"
        )

        val result = service.searchPatientsByLastName("Smith")

        assertEquals(2, result.size)
    }
}