package com.ATM.SmartATM.Model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CardDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    private String name;
    private long ac_no;
    private String card_type;
    private long card_no;
    private long month;
    private long year;
    private long cvv;

    @OneToOne
    @JoinColumn(name="account_id", nullable = false)
    private CardHolderDetail cardHolderDetail;

}
