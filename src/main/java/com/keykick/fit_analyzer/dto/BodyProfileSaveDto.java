package com.keykick.fit_analyzer.dto;

import com.keykick.fit_analyzer.entity.Goal;
import com.keykick.fit_analyzer.entity.command.BodyProfileSaveCommand;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record BodyProfileSaveDto(
        @NotBlank(message = "이름은 필수입니다.") String name,
        @Min(100) @Max(250) Integer height,
        @Min(20) @Max(300) Integer weight,
        @Min(0) @Max(100) Integer muscleMass,
        @Min(0) @Max(100) Integer bodyFatPercentage,
        @NotNull Goal goal) {
    public BodyProfileSaveCommand toCommand() {
        return new BodyProfileSaveCommand(name, height, weight, muscleMass, bodyFatPercentage, goal);
    }
}