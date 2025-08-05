package org.example.usermanagementsoftwareexercise32.Model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Check;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Check(constraints = "length(name) >= 4 and length(username) >= 4 and role in ('admin','user')")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotEmpty(message = "User First Name Cannot Be Empty ")
    @Size(min = 4,message = "User First Name Length Is 4 or Above")
    @Column(columnDefinition = "varchar(20) not null")
    private String name;

    @NotEmpty(message = "User username Cannot Be Empty")
    @Size(min = 4,message = "Length of Username is 4 or above")
    @Column(columnDefinition = "varchar(100) not null unique")
    private String username;

    @NotEmpty(message = "User Password Cannot Be Empty")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[!@#$%^&+=]).{8,20}$")
    @Column(columnDefinition = "varchar(100) not null")
    private String password;

    @NotEmpty(message = "User Email Cannot Be Empty")
    @Email(message = "User email should be valid")
    @Column(columnDefinition = "varchar(200) not null unique")
    private String email;

    @NotEmpty(message = "User Role Cannot Be Empty")
    @Pattern(regexp = "^(user|admin)$",message = "User Role Can Only be Admin or User")
    @Column(columnDefinition = "varchar(10) not null")
    private String role;


    @NotNull(message = "User Age Cannot Be Empty")
    @Column(columnDefinition = "int not null")
    private Integer age;

}
