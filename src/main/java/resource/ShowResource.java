package resource;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.deser.LocalDateTimeDeserializer;
import com.fasterxml.jackson.datatype.jsr310.ser.LocalDateTimeSerializer;

import enums.SeatType;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@NoArgsConstructor
@Builder
@AllArgsConstructor
@ToString
public class ShowResource {
          private long id;
          
          @NotNull(message="Show time is Mandatory")
          @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd'T'HH:mm:ss")
          @JsonSerialize(using=LocalDateTimeSerializer.class)
          @JsonDeserialize(using=LocalDateTimeDeserializer.class)
          private LocalDateTime showTime;
          
          @NotNull(message="Movie is Mandatory for Show")
          private long movieId;
          
          @NotNull(message="Theater is Mandatory for Show")
          private long theaterId;
          
          @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd'T'HH:mm:ss[.SSS][.SS][.S]")
          @JsonSerialize(using=LocalDateTimeSerializer.class)
          @JsonDeserialize(using=LocalDateTimeDeserializer.class)
          private LocalDateTime createdAt;
          
          @JsonFormat(shape=JsonFormat.Shape.STRING, pattern="yyyy-MM-dd'T'HH:mm:ss[.SSS][.SS][.S]")
          @JsonSerialize(using=LocalDateTimeSerializer.class)
          @JsonDeserialize(using=LocalDateTimeDeserializer.class)
          private LocalDateTime updatedAt;
          
          private MovieResource movieResource;
          
          private TheaterResource theaterResource;
          
          private List<ShowSeatsResource> seats;
}
