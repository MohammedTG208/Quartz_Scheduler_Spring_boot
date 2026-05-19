package quartz.scheduler.quartzSchedulerSimpleP.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import quartz.scheduler.quartzSchedulerSimpleP.Entity.UserEntity;


public interface UserRepo extends JpaRepository<UserEntity,Integer> {
    UserEntity findByUserName(String userName);
}
