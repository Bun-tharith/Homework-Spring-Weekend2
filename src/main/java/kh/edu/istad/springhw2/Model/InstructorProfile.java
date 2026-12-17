package kh.edu.istad.springhw2.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "instructor_profiles")
public class InstructorProfile {
    @Id
    @Column(nullable = false)
    private String userId;

    private String biography;

    private String facebookLink;

    private String githubLink;

    private String jobTitle;

    private String phoneNumber;

    @OneToMany(mappedBy = "instructor")
    private List<Course> courses;
}