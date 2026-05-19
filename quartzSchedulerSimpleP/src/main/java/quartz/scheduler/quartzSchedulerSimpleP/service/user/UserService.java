package quartz.scheduler.quartzSchedulerSimpleP.service.user;

import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UserDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UserListDto;

import java.util.List;


public interface UserService {

    void addNewUser(UserDto userDto);
    List<UserListDto> getAllUsers();
}
