package kh.edu.istad.restfulapi_lesson.model;

import jakarta.persistence.*;
import lombok.Getter;

import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table (name =
        "m1_customers")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id ;
    @Column(unique = true , nullable = false , length = 50)
    private String email;

    @Column(nullable = false)
    private  Boolean isDeleted;
}