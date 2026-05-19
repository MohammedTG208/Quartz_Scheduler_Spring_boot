package quartz.scheduler.quartzSchedulerSimpleP.service.appointment.imp;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.AppointmentDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.AppointmentListDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.CreateAppoitmentDto;
import quartz.scheduler.quartzSchedulerSimpleP.Dtos.UpdateAppointmentDto;
import quartz.scheduler.quartzSchedulerSimpleP.Entity.AppointmentEntity;
import quartz.scheduler.quartzSchedulerSimpleP.Entity.UserEntity;
import quartz.scheduler.quartzSchedulerSimpleP.repository.AppointmentRepo;
import quartz.scheduler.quartzSchedulerSimpleP.repository.UserRepo;
import quartz.scheduler.quartzSchedulerSimpleP.service.appointment.AppointmentService;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class AppointmentServiceImp implements AppointmentService{
    private final AppointmentRepo appointmentRepo;
    private final UserRepo userRepo;

    @Override
    public void CreateNewAppointment(Integer userId, CreateAppoitmentDto appointmentDto) {
        try {
            UserEntity user=userRepo.findById(userId).orElseThrow(()->new RuntimeException("User by this Id "+userId+" not found"));
            AppointmentEntity appointment=AppointmentEntity.builder()
                    .name(appointmentDto.getName())
                    .Active(appointmentDto.isActive())
                    .description(appointmentDto.getDescription())
                    .user(user)
                    .build();

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void UpdateAppointment(UpdateAppointmentDto updateAppointmentDto) {
        try {
            UserEntity user=userRepo.findById(updateAppointmentDto.getUserId()).orElseThrow(()->new RuntimeException("User by this Id "+updateAppointmentDto.getUserId()+" not found"));
            AppointmentEntity appointment=appointmentRepo.getReferenceById(updateAppointmentDto.getAppointmentId());
            AppointmentEntity updateAppointment=appointment.toBuilder()
                    .name(updateAppointmentDto.getName())
                    .Active(updateAppointmentDto.isActive())
                    .description(updateAppointmentDto.getDescription())
                    .endAppo(updateAppointmentDto.getEndAppo())
                    .startAppo(updateAppointmentDto.getStartAppo())
                    .build();
            appointmentRepo.save(updateAppointment);

        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void DeleteAppointmentById(Integer appoId, Integer userId) {
        try {
            appointmentRepo.deleteByIdAndUserId(appoId,userId);
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public List<AppointmentListDto> getAllAppointment(Integer userId) {
        try {
            List<AppointmentDto> appointmentDtos=new ArrayList<>();
            UserEntity user =userRepo.findById(userId).orElseThrow(()->new RuntimeException("User by this Id "+userId+" not found"));;
            return user.getAppointmentList().stream().map(obj->{
                AppointmentDto appointmentDto=AppointmentDto.builder()
                        .startAppo(obj.getStartAppo())
                        .Active(obj.isActive())
                        .name(obj.getName())
                        .description(obj.getDescription())
                        .endAppo(obj.getEndAppo())
                        .Id(obj.getId())
                        .build();
                appointmentDtos.add(appointmentDto);
                return AppointmentListDto.builder().appointmentDtoList(appointmentDtos).build();
            }).collect(Collectors.toList());
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public AppointmentDto getAppointmentById(Integer appoId) {
        try {
            AppointmentEntity appointment=appointmentRepo.getReferenceById(appoId);
            return AppointmentDto.builder()
                   .Id(appointment.getId())
                   .startAppo(appointment.getStartAppo())
                   .endAppo(appointment.getEndAppo())
                   .name(appointment.getName())
                   .description(appointment.getDescription())
                   .Active(appointment.isActive())
                   .build();
        } catch (RuntimeException e) {
            throw new RuntimeException(e);
        }
    }


}
