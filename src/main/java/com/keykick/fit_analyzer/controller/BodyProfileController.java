package com.keykick.fit_analyzer.controller;

import com.keykick.fit_analyzer.dto.BodyProfileResponseDto;
import com.keykick.fit_analyzer.dto.BodyProfileSaveDto;
import com.keykick.fit_analyzer.entity.BodyProfile;
import com.keykick.fit_analyzer.entity.command.BodyProfileSaveCommand;
import com.keykick.fit_analyzer.service.BodyProfileService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequiredArgsConstructor
@RequestMapping("/body-profiles")
public class BodyProfileController {

    private final BodyProfileService bodyProfileService;

    // 신체 정보 등록
    @PostMapping
    public ResponseEntity<Void> saveBodyProfile(@Valid @RequestBody BodyProfileSaveDto dto) {
        BodyProfileSaveCommand command = dto.toCommand();
        Long id = bodyProfileService.saveBodyProfile(command);

        URI location = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(id)
                .toUri();

        return ResponseEntity.created(location).build();
    }

    // 신체 정보 조회
    @GetMapping("/{id}")
    public ResponseEntity<BodyProfileResponseDto> getBodyProfileById(@PathVariable("id") Long id) {
        BodyProfile bodyProfile = bodyProfileService.getBodyProfileById(id);
        BodyProfileResponseDto bodyProfileResponseDto = new BodyProfileResponseDto(bodyProfile.getName(),
                bodyProfile.getHeight(),
                bodyProfile.getWeight(),
                bodyProfile.getMuscleMass(),
                bodyProfile.getBodyFatPercentage(),
                bodyProfile.getGoal());

        return ResponseEntity.ok(bodyProfileResponseDto);
    }
}