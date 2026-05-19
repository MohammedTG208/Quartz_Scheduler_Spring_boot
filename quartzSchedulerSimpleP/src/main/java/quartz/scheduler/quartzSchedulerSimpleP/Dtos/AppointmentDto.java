package quartz.scheduler.quartzSchedulerSimpleP.Dtos;

import lombok.*;

import java.time.LocalDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder=true)
public class AppointmentDto {
    private Integer Id;
    private boolean Active;
    private String name;
    private String description;
    private LocalDateTime startAppo;
    private LocalDateTime endAppo;
}
