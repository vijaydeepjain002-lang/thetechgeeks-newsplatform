package com.thetechgeeks.Entitiy;

import jakarta.persistence.*;
import lombok.Data;

import java.sql.Timestamp;


    @Data
    @Entity
    @Table(name = "userdetail")
    public class UserDetail {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer accountId;

        private String username;      // unique
        private String displayname;   // new added
        private String accountstatus; // new added
        private String description;   // new added
        private String usertype;
        private String phoneNumber;
        private String email;
        private String city;
        private String countryCode;

        private Timestamp createdAt;
        private Timestamp modifiedAt;

        @PrePersist
        protected void onCreate() {
            this.createdAt = new Timestamp(System.currentTimeMillis());
            this.modifiedAt = this.createdAt;
        }

        @PreUpdate
        protected void onUpdate() {
            this.modifiedAt = new Timestamp(System.currentTimeMillis());
        }
    }


