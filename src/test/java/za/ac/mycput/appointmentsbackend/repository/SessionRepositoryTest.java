package za.ac.mycput.appointmentsbackend.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import za.ac.mycput.appointmentsbackend.model.Session;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
public class SessionRepositoryTest {

    @Autowired
    private SessionRepository sessionRepository;

    @Test
    void testSaveAndRetrieveSession() {
        // Create a new session
        Session session = new Session();
        session.setUserName("Lefa");
        session.setCounsellorName("Dr. Smith");
        session.setDate(LocalDate.now().plusDays(1));
        session.setTime(LocalTime.of(14, 0));
        session.setStatus("Scheduled");

        // Save the session
        sessionRepository.save(session);

        // Retrieve all sessions
        List<Session> sessions = sessionRepository.findAll();
        assertThat(sessions).isNotEmpty();
        assertThat(sessions.get(0).getUserName()).isEqualTo("Lefa");

        // Retrieve by username
        List<Session> userSessions = sessionRepository.findByUserName("Lefa");
        assertThat(userSessions).hasSize(1);
        assertThat(userSessions.get(0).getCounsellorName()).isEqualTo("Dr. Smith");
    }

    @Test
    void testDeleteSession() {
        Session session = new Session();
        session.setUserName("TempUser");
        session.setCounsellorName("Dr. Test");
        session.setDate(LocalDate.now());
        session.setTime(LocalTime.of(10, 0));
        session.setStatus("Scheduled");

        sessionRepository.save(session);

        // Delete session
        sessionRepository.delete(session);

        List<Session> deleted = sessionRepository.findByUserName("TempUser");
        assertThat(deleted).isEmpty();
    }
}
