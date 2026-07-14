package com.keykick.fit_analyzer.dto;

import com.keykick.fit_analyzer.entity.Goal;

public record BodyProfileResponseDto(String name, int height, int weight, int muscleMass, int bodyFatPercentages, Goal goal) {}