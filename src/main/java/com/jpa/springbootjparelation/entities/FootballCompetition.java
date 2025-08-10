package com.jpa.springbootjparelation.entities;
import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FootballCompetition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(name="cuantity_price")
    private Integer cuantityPrice;
    @Column(name="start_date",columnDefinition="DATE")
    private LocalDate startDate;
    @Column(name="end_date",columnDefinition="DATE")
    private LocalDate endDate;

}
