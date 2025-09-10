package com.thetechgeeks.Entitiy;


import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "usersecret")
public class UserSecret {

    @Id
    private Integer accountId;

    @OneToOne
    @MapsId
    @JoinColumn(name = "account_id")
    private UserDetail user;

    private String password;

    // Getters and setters
}
