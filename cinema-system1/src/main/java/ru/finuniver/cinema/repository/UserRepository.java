package ru.finuniver.cinema.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.finuniver.cinema.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);

    @Query("SELECT u FROM User u JOIN u.bookings b WHERE b.session.hall.id = :hallId AND b.session.startTime = :sessionTime")
    List<User> findByHallAndSessionTime(@Param("hallId") Long hallId,
                                        @Param("sessionTime") java.time.LocalDateTime sessionTime);
}