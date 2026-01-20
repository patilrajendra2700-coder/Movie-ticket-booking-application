package domain;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import enums.Genre;
import enums.SeatType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="theater_seats")
@NoArgsConstructor
@Builder
@AllArgsConstructor
@Data
public class TheaterSeats {
	   
	   @Id
	   @GeneratedValue(strategy=GenerationType.IDENTITY)
       private long id;
       
	   @Column(name="seat_number",nullable=false)
       private String seatNumber;
	   
	   @Enumerated(EnumType.STRING)
	   @Column(name="seat_type",nullable=false)
       private SeatType seatType;
       
	   @ManyToOne
	   @JsonIgnore
       private Theater theater;
}
