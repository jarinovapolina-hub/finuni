package ru.finuniver.cinema.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import ru.finuniver.cinema.model.Film;
import ru.finuniver.cinema.model.Session;
import ru.finuniver.cinema.repository.FilmRepository;
import ru.finuniver.cinema.repository.SessionRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Controller
public class ScheduleController {

    private final SessionRepository sessionRepository;
    private final FilmRepository filmRepository;

    public ScheduleController(SessionRepository sessionRepository, FilmRepository filmRepository) {
        this.sessionRepository = sessionRepository;
        this.filmRepository = filmRepository;
    }

    @GetMapping("/schedule")
    public String getSchedule(Model model) {
        // Получаем сеансы на сегодня
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(23, 59, 59);

        List<Session> sessions = sessionRepository.findByStartTimeBetweenOrderByStartTime(startOfDay, endOfDay);

        // Группируем сеансы по фильмам
        List<Film> filmsWithSessions = filmRepository.findDistinctFilmsWithSessionsBetween(startOfDay, endOfDay);

        model.addAttribute("sessions", sessions);
        model.addAttribute("films", filmsWithSessions);
        model.addAttribute("today", today);
        model.addAttribute("title", "Расписание сеансов");

        return "schedule";
    }

    @GetMapping("/schedule/tomorrow")
    public String getScheduleTomorrow(Model model) {
        LocalDate tomorrow = LocalDate.now().plusDays(1);
        LocalDateTime startOfDay = tomorrow.atStartOfDay();
        LocalDateTime endOfDay = tomorrow.atTime(23, 59, 59);

        List<Session> sessions = sessionRepository.findByStartTimeBetweenOrderByStartTime(startOfDay, endOfDay);
        List<Film> filmsWithSessions = filmRepository.findDistinctFilmsWithSessionsBetween(startOfDay, endOfDay);

        model.addAttribute("sessions", sessions);
        model.addAttribute("films", filmsWithSessions);
        model.addAttribute("today", tomorrow);
        model.addAttribute("title", "Расписание сеансов на завтра");

        return "schedule";
    }
}