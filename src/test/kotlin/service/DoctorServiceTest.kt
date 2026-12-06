package service

import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*
import repository.DoctorRepository

class DoctorServiceTest {
    private lateinit var repository: DoctorRepository
    private lateinit var service: DoctorService

    @BeforeEach
    fun setUp() {
        repository = DoctorRepository()
        service = DoctorService(repository)
    }

    @Test
    fun `should add doctor with automatically generated id`() {
        val result = service.addDoctor(
            "Dmytro",
            "Hrynchenko",
            "0851234567",
            "dima@gmail.com",
            "Waterford",
            "Cardiology"
        )

        assertTrue(result)

        val doctor = repository.getDoctorById(1)

        assertNotNull(doctor)
        assertEquals(1, doctor!!.id)
        assertEquals("Dmytro", doctor.firstName)
        assertEquals("Hrynchenko", doctor.lastName)
    }

    @Test
    fun `should generate unique ids for multiple doctors`() {
        service.addDoctor(
            "Dmytro", "Hrynchenko", "0851234567",
            "dima@gmail.com", "Waterord", "Cardiology"
        )

        service.addDoctor(
            "James", "Murphy", "086425687",
            "james@gmail.com", "Cork", "Neurology"
        )

        assertNotNull(repository.getDoctorById(1))
        assertNotNull(repository.getDoctorById(2))
    }

    @Test
    fun `should delete doctor successfully`() {
        service.addDoctor(
            "Dmytro", "Hrynchenko", "0851234567",
            "dima@gmail.com", "Waterford", "Cardiology"
        )

        val result = service.deleteDoctor(1)

        assertTrue(result)
        assertNull(repository.getDoctorById(1))
    }

    @Test
    fun `should filter doctors by city`() {
        service.addDoctor(
            "Dmytro", "Hrynchenko", "0851234567",
            "dima@gmail.com", "Waterford", "Cardiology"
        )

        service.addDoctor(
            "David", "Brown", "0857654321",
            "david@gmail.com", "Dublin", "Neurology"
        )

        val result = service.filterDoctorsByCity("Waterford")

        assertEquals(1, result.size)
        assertEquals("Dmytro", result[0].firstName)
    }

    @Test
    fun `should filter doctors by specialization`() {
        service.addDoctor(
            "Dmytro", "Hrynchenko", "0851234567",
            "dima@gmail.com", "Waterford", "Cardiology"
        )

        service.addDoctor(
            "David", "Brown", "0857654321",
            "david@gmail.com", "Dublin", "Neurology"
        )

        val result = service.filterDoctorsBySpecialization("Cardiology")

        assertEquals(1, result.size)
        assertEquals("Dmytro", result[0].firstName)
    }

    @Test
    fun `should search doctor by id`() {
        service.addDoctor(
            "James",
            "Murphy",
            "0850000001",
            "james@example.com",
            "Waterford",
            "Cardiology"
        )

        val result = service.searchDoctorById(1)

        assertNotNull(result)
        assertEquals("James", result!!.firstName)
        assertEquals("Murphy", result.lastName)
    }

    @Test
    fun `should return null when doctor id does not exist`() {
        val result = service.searchDoctorById(999)

        assertNull(result)
    }

    @Test
    fun `should search doctors by last name`() {
        service.addDoctor(
            "James",
            "Murphy",
            "0850000001",
            "james@example.com",
            "Waterford",
            "Cardiology"
        )

        service.addDoctor(
            "Sarah",
            "Kelly",
            "0850000002",
            "sarah@example.com",
            "Dublin",
            "Dermatology"
        )

        val result = service.searchDoctorsByLastName("Mur")

        assertEquals(1, result.size)
        assertEquals("Murphy", result[0].lastName)
    }

    @Test
    fun `should return multiple doctors with the same last name`() {
        service.addDoctor(
            "James",
            "Murphy",
            "0850000001",
            "james@example.com",
            "Waterford",
            "Cardiology"
        )

        service.addDoctor(
            "Daniel",
            "Murphy",
            "0850000002",
            "daniel@example.com",
            "Dublin",
            "Neurology"
        )

        val result = service.searchDoctorsByLastName("Murphy")

        assertEquals(2, result.size)
    }
}