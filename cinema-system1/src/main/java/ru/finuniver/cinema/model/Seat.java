package ru.finuniver.cinema.model;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

@Entity
@Table(name = "seats")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Seat {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "row_number", nullable = false)
    private Integer row;

    @Column(name = "seat_number", nullable = false)
    private Integer number;

    @Column(nullable = false, length = 20)
    private String zone; // VIP, STANDARD, BALCONY

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SeatStatus status = SeatStatus.AVAILABLE;

    @ManyToOne
    @JoinColumn(name = "hall_id", nullable = false)
    private Hall hall;

    public enum SeatStatus {
        AVAILABLE, BOOKED, OCCUPIED, MAINTENANCE
    }
}