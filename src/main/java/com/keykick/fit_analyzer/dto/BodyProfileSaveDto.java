package com.keykick.fit_analyzer.dto;

import com.keykick.fit_analyzer.entity.Goal;
import com.keykick.fit_analyzer.entity.command.BodyProfileSaveCommand;

public record BodyProfileSaveDto(String name, int height, int weight, int muscleMass, int bodyFatPercentage, Goal goal) {
    public BodyProfileSaveCommand toCommand() {
        return new BodyProfileSaveCommand(name, height, weight, muscleMass, bodyFatPercentage, goal);
    }
}