package za.ac.mycput.appointmentsbackend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import za.ac.mycput.appointmentsbackend.model.Session;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {
    List<Session> findByUserName(String userName);
    List<Session> findByCounsellorName(String counsellorName);
}
