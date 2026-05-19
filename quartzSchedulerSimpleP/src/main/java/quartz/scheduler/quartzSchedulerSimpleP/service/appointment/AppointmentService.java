
package quartz.scheduler.quartzSchedulerSimpleP.service.appointment;

import quartz.scheduler.quartzSchedulerSimpleP.Dtos.AppointmentDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.AppointmentListDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.CreateAppoitmentDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UpdateAppointmentDto;

import java.util.List;

public interface AppointmentService {

    void CreateNewAppointment(Integer userId, CreateAppoitmentDto appointmentDto);

    void UpdateAppointment(UpdateAppointmentDto updateAppointmentDto);

    void DeleteAppointmentById(Integer appoId, Integer userId);

    List<AppointmentListDto> getAllAppointment(Integer userId);

    AppointmentDto getAppointmentById(Integer appoId);
}
