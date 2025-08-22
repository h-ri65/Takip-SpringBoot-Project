package com.TATA._STRIVE.TAKIP.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "client")
public class Client {

        @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Integer clientId;

        private String name;
        private String email;

        @ManyToOne
        @JoinColumn(name = "ceo_id")
        private Ceo ceo;

    }








