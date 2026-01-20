package domain;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.hibernate.annotations.CreationTimestamp;
import org.springframework.util.CollectionUtils;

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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;
import resource.ShowResource;
import resource.ShowSeatsResource;


@Getter
@Setter
@Entity
@Table(name="show_seats")
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class ShowSeat {
	 
	 @Id
	 @GeneratedValue(strategy=GenerationType.IDENTITY)
	 private long id;
	 
	 @Column(name="seat_number",nullable=false)
	 private String seatNumber;
	 
	 @Column(name="rate",nullable=false)
	 private int rate;
	 
	 @Enumerated(EnumType.STRING)
	 @Column(name="seat_type",nullable=false)
	 private SeatType seatType;
	 
	 @Column(name="is_booked",columnDefinition="bit(1) default 0",nullable=false)
	 private boolean booked;
	 
	 @CreationTimestamp
	 @Column(name="booked_at")
	 private LocalDateTime bookedAt;
	 
	 @ManyToOne
	 @JsonIgnore
	 private Show show;
	 
	 @ManyToOne
	 @JsonIgnore
	 private Ticket ticket;
	 
	 
	 
	 public static List<ShowSeatsResource> toResource(List<ShowSeat> seats){
		    if(!CollectionUtils.isEmpty(seats)) {
		    	return seats.stream().map(ShowSeat::toResource).collect(Collectors.toList());
		    }
		    return new ArrayList<>();
	  }
	  
	  public static ShowSeatsResource toResource(ShowSeat seatsEntity) {
		   return ShowSeatsResource.builder().id(seatsEntity.getId()).seatNumber(seatsEntity.getSeatNumber()).rate(seatsEntity.getRate()).seatType(seatsEntity.getSeatType()).booked(seatsEntity.isBooked()).bookedAt(seatsEntity.getBookedAt()).build();
	  }
}
