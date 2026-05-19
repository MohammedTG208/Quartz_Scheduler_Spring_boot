package quartz.scheduler.quartzSchedulerSimpleP.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Builder(toBuilder = true)
@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Users")
public class UserEntity {

    @Id()
    @Column(name = "Id")
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;
    @Column(nullable = false)
    private String userName;

    @OneToMany(cascade = CascadeType.ALL)
    List<AppointmentEntity> appointmentList=new ArrayList<>();
}
