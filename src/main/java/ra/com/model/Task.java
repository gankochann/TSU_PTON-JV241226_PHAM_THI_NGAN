package ra.com.model;

import lombok.*;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column( columnDefinition = "varchar(100)")
    private String task_name;
    @Column(columnDefinition = "varchar(100)")
    private String assigned_name;
    private LocalDate due_date;
    @Column(columnDefinition = "varchar(20)")
    private String priority;
    @Column(columnDefinition = "varchar(255)")
    private String attachment_url;
    @Column(columnDefinition = "text")
    private String description;
    private Byte status;

}
