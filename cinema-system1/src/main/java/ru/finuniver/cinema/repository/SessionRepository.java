package ru.finuniver.cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.finuniver.cinema.model.Session;

import java.time.LocalDateTime;
import java.util.List;

public interface SessionRepository extends JpaRepository<Session, Long> {

    @Query("SELECT s FROM Session s WHERE s.startTime BETWEEN :start AND :end ORDER BY s.startTime")
    List<Session> findByStartTimeBetweenOrderByStartTime(@Param("start") LocalDateTime start,
                                                         @Param("end") LocalDateTime end);

    List<Session> findByFilmId(Long filmId);
}