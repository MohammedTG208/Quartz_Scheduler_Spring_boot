package quartz.scheduler.quartzSchedulerSimpleP.Dtos;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UpdateAppointmentDto {
    private Integer userId;
    private Integer appointmentId;
    private boolean Active;
    private String name;
    private String description;
    private LocalDateTime startAppo;
    private LocalDateTime endAppo;
}
