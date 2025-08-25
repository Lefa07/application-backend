package za.ac.mycput.appointmentsbackend.service;

import org.springframework.stereotype.Service;
import za.ac.mycput.appointmentsbackend.model.Session;
import za.ac.mycput.appointmentsbackend.repository.SessionRepository;

import java.util.List;

@Service
public class SessionService {

    private final SessionRepository repository;

    public SessionService(SessionRepository repository) {
        this.repository = repository;
    }

    public List<Session> getAllSessions() {
        return repository.findAll();
    }

    public Session createSession(Session session) {
        return repository.save(session);
    }
}
