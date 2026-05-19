package quartz.scheduler.quartzSchedulerSimpleP.Dtos;

import lombok.*;

import java.util.ArrayList;
import java.util.List;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder=true)
public class AppointmentListDto {
    List<AppointmentDto> appointmentDtoList=new ArrayList();
}
