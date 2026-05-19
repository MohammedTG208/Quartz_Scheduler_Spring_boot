package quartz.scheduler.quartzSchedulerSimpleP.Dtos;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder=true)
public class UserInfoDto {
    private Integer id;
    private String userName;
}
