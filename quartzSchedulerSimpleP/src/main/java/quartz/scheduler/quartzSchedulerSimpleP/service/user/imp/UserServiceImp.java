package quartz.scheduler.quartzSchedulerSimpleP.service.user.imp;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UserDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UserInfoDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UserListDto;
import quartz.scheduler.quartzSchedulerSimpleP.Entity.UserEntity;
import quartz.scheduler.quartzSchedulerSimpleP.repository.UserRepo;
import quartz.scheduler.quartzSchedulerSimpleP.service.user.UserService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class UserServiceImp implements UserService {
    private final UserRepo userRepo;
    @Override
    public void addNewUser(UserDto userDto) {
        try {
            UserEntity user = userRepo.findByUserName(userDto.getUserName());
            if (user==null){
                UserEntity newUser= UserEntity.builder()
                                .userName(userDto.getUserName())
                                        .build();
                userRepo.save(newUser);
            }else {
                throw new RuntimeException("this user name found try another name");
            }
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<UserListDto> getAllUsers() {
        try {
            List<UserInfoDto> userListDtos=new ArrayList<>();
            return userRepo.findAll().stream().map(obj->{
                UserInfoDto userInfoDto=UserInfoDto.builder()
                        .userName(obj.getUserName())
                        .id(obj.getId())
                        .build();
                userListDtos.add(userInfoDto);
                return UserListDto.builder().userInfoDtoList(userListDtos).build();

            }).collect(Collectors.toList());
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }
}
