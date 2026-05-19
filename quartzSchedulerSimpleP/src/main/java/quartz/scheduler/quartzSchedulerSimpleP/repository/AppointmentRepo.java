package quartz.scheduler.quartzSchedulerSimpleP.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import quartz.scheduler.quartzSchedulerSimpleP.Entity.AppointmentEntity;

public interface AppointmentRepo extends JpaRepository<AppointmentEntity,Integer> {
    void deleteByIdAndUserId(Integer id,Integer userId);
}
