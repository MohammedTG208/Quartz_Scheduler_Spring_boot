package quartz.scheduler.quartzSchedulerSimpleP.Dtos;

import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder=true)
public class UserListDto {
    List<UserInfoDto> userInfoDtoList=new ArrayList();
}
