package quartz.scheduler.quartzSchedulerSimpleP.controller.appointment;

import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.AppointmentListDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.CreateAppoitmentDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UpdateAppointmentDto;
import quartz.scheduler.quartzSchedulerSimpleP.service.appointment.AppointmentService;

import java.util.List;

@RestController
@RequestMapping("/api/v1/Appointment/")
@AllArgsConstructor
public class AppointmentController {
    private final AppointmentService appointmentService;
    @DeleteMapping("delete/{appointmentId}")
    public ResponseEntity delete(@PathVariable Integer appointmentId,@RequestBody Integer userId){
        appointmentService.DeleteAppointmentById(appointmentId,userId);
        return ResponseEntity.noContent().build();
    }
    @PostMapping("add/{userId}")
    public ResponseEntity add(@PathVariable Integer userId,@RequestBody CreateAppoitmentDto createAppoitmentDto){
        appointmentService.CreateNewAppointment(userId,createAppoitmentDto);
        return ResponseEntity.noContent().build();
    }
    @PatchMapping("update")
    public ResponseEntity update(@RequestBody UpdateAppointmentDto updateAppointmentDto){
        appointmentService.UpdateAppointment(updateAppointmentDto);
        return ResponseEntity.noContent().build();
    }
    @GetMapping("all/{userid}")
    public ResponseEntity<List<AppointmentListDto>> getAll(@PathVariable Integer userid){
        appointmentService.getAllAppointment(userid);
        return ResponseEntity.noContent().build();
    }
}
