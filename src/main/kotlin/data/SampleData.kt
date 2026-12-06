package data

import model.Doctor
import model.Patient
import java.time.LocalDate

object SampleData {

    val doctors = listOf(
        Doctor(1, "James", "Murphy", "0850000001", "james.murphy@example.com", "Waterford", "Cardiology"),
        Doctor(2, "Sarah", "Kelly", "0850000002", "sarah.kelly@example.com", "Dublin", "Dermatology"),
        Doctor(3, "Michael", "Byrne", "0850000003", "michael.byrne@example.com", "Cork", "Neurology"),
        Doctor(4, "Emma", "Walsh", "0850000004", "emma.walsh@example.com", "Waterford", "Pediatrics"),
        Doctor(5, "Daniel", "Ryan", "0850000005", "daniel.ryan@example.com", "Galway", "Orthopedics"),
        Doctor(6, "Olivia", "Doyle", "0850000006", "olivia.doyle@example.com", "Kilkenny", "General Practice")
    )

    val patients = listOf(
        Patient(1, "John", "Smith", LocalDate.of(1990, 5, 12), "0850000011", "Waterford"),
        Patient(2, "Emily", "Brown", LocalDate.of(1985, 8, 23), "0850000012", "Dublin"),
        Patient(3, "Liam", "Wilson", LocalDate.of(2001, 2, 14), "0850000013", "Cork"),
        Patient(4, "Sophie", "Taylor", LocalDate.of(1998, 11, 3), "0850000014", "Waterford"),
        Patient(5, "Noah", "Martin", LocalDate.of(1975, 7, 29), "0850000015", "Galway"),
        Patient(6, "Grace", "Thomas", LocalDate.of(2005, 4, 17), "0850000016", "Kilkenny")
    )
}
