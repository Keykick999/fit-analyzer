package com.keykick.fit_analyzer.entity.command;

import com.keykick.fit_analyzer.entity.BodyProfile;
import com.keykick.fit_analyzer.entity.Goal;

public record BodyProfileSaveCommand(String name, int height, int weight, int muscleMass, int bodyFatPercentage, Goal goal) {
    public BodyProfile toEntity() {
        return new BodyProfile(name, height, weight, muscleMass, bodyFatPercentage, goal);
    }
}