package kh.edu.istad.springhw2.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "videos")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String duration;

    private Boolean isDeleted = false;

    private Boolean isPublished = false;

    private String slug;

    private String thumbnail;

    private String title;

    private String youtube;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;

    @JsonIgnore
    @OneToMany(mappedBy = "video", cascade = CascadeType.ALL)
    private List<Comment> comments = new ArrayList<>();
}