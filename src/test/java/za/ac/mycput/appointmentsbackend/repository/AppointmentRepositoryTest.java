package za.ac.mycput.appointmentsbackend.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import za.ac.mycput.appointmentsbackend.model.Appointment;

import java.time.LocalDate;
import java.time.LocalTime;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class AppointmentRepositoryTest {

    @Autowired
    private AppointmentRepository appointmentRepository;

    @Test
    void testCreateAppointment() {
        // Arrange - create a test appointment
        Appointment appointment = new Appointment();
        appointment.setUserId(1L);
        appointment.setCounselorId(2L);
        appointment.setDate(LocalDate.of(2025, 8, 25));
        appointment.setTime(LocalTime.of(10, 30));
        appointment.setStatus("Confirmed");

        // Act - save appointment
        Appointment saved = appointmentRepository.save(appointment);

        // Assert - verify saved
        assertThat(saved).isNotNull();
        assertThat(saved.getId()).isNotNull(); // ID should be auto-generated
        assertThat(saved.getStatus()).isEqualTo("Confirmed");
    }
}
