package repository

import model.Doctor
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.*

class DoctorRepositoryTest {

    private lateinit var repository: DoctorRepository

    private val doctor1 = Doctor(
        id = 1,
        firstName = "Dmytro",
        lastName = "Hrynchenko",
        phoneNumber = "0871234567",
        email = "dima@gmail.com",
        city = "Waterford",
        specialization = "Cardiology"
    )

    private val doctor2 = Doctor(
        id = 2,
        firstName = "Mark",
        lastName = "Masalitin",
        phoneNumber = "0877654321",
        email = "david@example.com",
        city = "Cork",
        specialization = "Neurology",
    )

    @BeforeEach
    fun setUp() {
        repository = DoctorRepository()
    }

    @Test
    fun `should add doctor successfully`() {
        val result = repository.addDoctor(doctor1)

        assertTrue(result)
        assertEquals(1, repository.listAllDoctors().size)
    }

    @Test
    fun `should return all doctors`() {
        val doctor1 = doctor1
        val doctor2 = doctor1.copy(id = 2, firstName = "Something")

        repository.addDoctor(doctor1)
        repository.addDoctor(doctor2)

        val result = repository.listAllDoctors()

        assertEquals(2, result.size)
        assertTrue(result.contains(doctor1))
        assertTrue(result.contains(doctor2))
    }

    /*@Test
    fun `should find right doctor by id`() {
        val doctor = doctor1
        repository.addDoctor(doctor)

        val result = repository.getDoctorById(1)

        assertEquals(doctor, result)
    } */

    @Test
    fun `should update doctor successfully`() {
        val doctor = doctor1
        repository.addDoctor(doctor)

        val updatedDoctor = doctor.copy(firstName = "James")

        val result = repository.updateDoctor(1, updatedDoctor)

        assertTrue(result)
        assertEquals("James", repository.getDoctorById(1)?.firstName)
    }

    @Test
    fun `should delete doctor successfully`() {
        repository.addDoctor(doctor1)

        val result = repository.deleteDoctor(1)

        assertTrue(result)
        assertTrue(repository.listAllDoctors().isEmpty())
    }


}
