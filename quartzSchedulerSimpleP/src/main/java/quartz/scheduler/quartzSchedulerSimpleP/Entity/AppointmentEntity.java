package quartz.scheduler.quartzSchedulerSimpleP.Entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class AppointmentEntity {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    private boolean Active;
    private String name;
    private String description;
    private LocalDateTime startAppo;
    private LocalDateTime endAppo;
    private LocalDateTime createdAt=LocalDateTime.now();

    @ManyToOne
    @JsonIgnore
    private UserEntity user;
}
