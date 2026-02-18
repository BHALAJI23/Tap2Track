package com.tap2track;
import jakarta.persistence.*;
import lombok.Data;
@Entity
@Data
public class Bus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String busNumber;
    private String routeName;
    private Boolean isActive;

}
