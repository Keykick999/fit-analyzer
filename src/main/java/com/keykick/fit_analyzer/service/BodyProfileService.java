package com.keykick.fit_analyzer.service;

import com.keykick.fit_analyzer.entity.BodyProfile;
import com.keykick.fit_analyzer.entity.command.BodyProfileSaveCommand;
import com.keykick.fit_analyzer.repository.BodyProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class BodyProfileService {

    private final BodyProfileRepository bodyProfileRepository;

    // 신체 정보 등록
    public Long saveBodyProfile(BodyProfileSaveCommand command) {
        BodyProfile bodyProfile = command.toEntity();

        bodyProfileRepository.save(bodyProfile);
        return bodyProfile.getId();
    }

    // 신체 정보 조회
    public BodyProfile getBodyProfileById(Long id) {
        // TODO custom exception으로 바꾸기
        return bodyProfileRepository.findById(id)
                .orElseThrow(() -> new IllegalStateException("body profile not found"));
    }
}
