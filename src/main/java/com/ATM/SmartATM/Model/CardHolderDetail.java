package com.ATM.SmartATM.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CardHolderDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    private String Bank_Name;

    private double balance;

    @OneToOne
    @JoinColumn(name="card_id", nullable = false)
    private CardDetails cardDetails;
}
