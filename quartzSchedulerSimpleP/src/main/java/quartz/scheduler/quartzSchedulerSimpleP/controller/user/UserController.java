package quartz.scheduler.quartzSchedulerSimpleP.controller.user;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UserDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UserListDto;
import quartz.scheduler.quartzSchedulerSimpleP.service.user.UserService;

import java.util.List;


@RestController()
@RequestMapping("/api/v1/user/")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    @PostMapping("add/new")
    public ResponseEntity addNewUser(@RequestBody UserDto userDto){
        userService.addNewUser(userDto);
       return ResponseEntity.noContent().build();
    }

    @GetMapping("get/all")
    ResponseEntity<List<UserListDto>> getAllUsers(){
       return ResponseEntity.status(200).body(userService.getAllUsers());
    }
}
