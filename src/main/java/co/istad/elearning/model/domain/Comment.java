package co.istad.elearning.model.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Setter
@Getter
@NoArgsConstructor
@Entity
@Table(name = "comments")
public class Comment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDate createAt;
    private  Boolean isDeleted;
    private String text;

    @ManyToOne
    private Comment parentComment;

    @ManyToOne
    private Video video;

}
