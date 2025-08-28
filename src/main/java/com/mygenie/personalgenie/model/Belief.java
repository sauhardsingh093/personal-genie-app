// src/main/java/com/mygenie/personalgenie.model/Belief.java
package com.mygenie.personalgenie.model;

// Remove Lombok imports
// import lombok.Data;
// import lombok.NoArgsConstructor;
// import lombok.AllArgsConstructor;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;

// Remove Lombok annotations
// @Data
// @NoArgsConstructor
// @AllArgsConstructor

public class Belief {
    @Id
    private Long id;

    @Column("limiting_belief")
    private String limitingBelief;

    @Column("empowering_belief")
    private String empoweringBelief;

    // Manually added No-argument constructor
    public Belief() {
    }

    // Manually added All-argument constructor
    public Belief(Long id, String limitingBelief, String empoweringBelief) {
        this.id = id;
        this.limitingBelief = limitingBelief;
        this.empoweringBelief = empoweringBelief;
    }

    // Manually added Getters
    public Long getId() {
        return id;
    }

    public String getLimitingBelief() {
        return limitingBelief;
    }

    public String getEmpoweringBelief() {
        return empoweringBelief;
    }

    // Manually added Setters
    public void setId(Long id) {
        this.id = id;
    }

    public void setLimitingBelief(String limitingBelief) {
        this.limitingBelief = limitingBelief;
    }

    public void setEmpoweringBelief(String empoweringBelief) {
        this.empoweringBelief = empoweringBelief;
    }

    // You might also want to add a toString() method manually for better logging
    @Override
    public String toString() {
        return "Belief{" +
                "id=" + id +
                ", limitingBelief='" + limitingBelief + '\'' +
                ", empoweringBelief='" + empoweringBelief + '\'' +
                '}';
    }
}