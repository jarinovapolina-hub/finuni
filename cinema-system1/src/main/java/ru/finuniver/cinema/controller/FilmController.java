package ru.finuniver.cinema.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import ru.finuniver.cinema.model.Film;
import ru.finuniver.cinema.repository.FilmRepository;

import java.util.List;

@Controller
public class FilmController {

    private final FilmRepository filmRepository;

    public FilmController(FilmRepository filmRepository) {
        this.filmRepository = filmRepository;
    }

    @GetMapping("/films")
    public String getAllFilms(Model model) {
        List<Film> films = filmRepository.findAll();
        model.addAttribute("films", films);
        model.addAttribute("title", "Афиша фильмов");
        return "films";
    }

    @GetMapping("/films/{id}")
    public String getFilmById(@PathVariable Long id, Model model) {
        Film film = filmRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Фильм не найден"));
        model.addAttribute("film", film);
        model.addAttribute("title", film.getTitle());
        return "film-details";
    }
}