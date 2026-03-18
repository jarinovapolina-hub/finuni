package ru.finuniver.cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.finuniver.cinema.model.Film;

import java.time.LocalDateTime;
import java.util.List;

public interface FilmRepository extends JpaRepository<Film, Long> {
    List<Film> findByTitleContainingIgnoreCase(String title);
    List<Film> findByGenre(String genre);
    List<Film> findTop10ByOrderByRatingDesc();

    @Query("SELECT f FROM Film f JOIN f.sessions s WHERE s.startTime BETWEEN :start AND :end")
    List<Film> findFilmsWithSessionsBetween(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );

    @Query("SELECT DISTINCT f FROM Film f JOIN f.sessions s WHERE s.startTime BETWEEN :start AND :end")
    List<Film> findDistinctFilmsWithSessionsBetween(
            @Param("start") LocalDateTime start,
            @Param("end") LocalDateTime end
    );
}