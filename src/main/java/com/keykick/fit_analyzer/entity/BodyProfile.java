package com.keykick.fit_analyzer.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@NoArgsConstructor  // proxy 생성, jpa 기능 사용을 위해 기본 생성자 정의
@Getter
public class BodyProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String name;

    // TODO Integer vs int
    @Column
    private int height;

    @Column
    private int weight;

    @Column
    private int muscleMass;

    @Column
    private int bodyFatPercentage;

    @Column
    @Enumerated(EnumType.STRING)
    private Goal goal;

    public BodyProfile(String name, int height, int weight, int muscleMass, int bodyFatPercentage, Goal goal) {
        this.name = name;
        this.height = height;
        this.weight = weight;
        this.muscleMass = muscleMass;
        this.bodyFatPercentage = bodyFatPercentage;
        this.goal = goal;
    }
}
