package za.ac.mycput.appointmentsbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import za.ac.mycput.appointmentsbackend.model.Appointment;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, Long> {

    // Custom query methods
    List<Appointment> findByUserId(Long userId);

    List<Appointment> findByCounselorId(Long counselorId);

    List<Appointment> findByDate(LocalDate date);

    List<Appointment> findByStatus(String status);
}
