package za.ac.mycput.appointmentsbackend.controller;

import org.springframework.web.bind.annotation.*;
import za.ac.mycput.appointmentsbackend.model.Session;
import za.ac.mycput.appointmentsbackend.service.SessionService;

import java.util.List;

@RestController
@RequestMapping("/api/sessions")
public class SessionController {

    private final SessionService service;

    public SessionController(SessionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Session> getAllSessions() {
        return service.getAllSessions();
    }

    @PostMapping
    public Session createSession(@RequestBody Session session) {
        return service.createSession(session);
    }
}
