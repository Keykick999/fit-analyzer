package com.keykick.fit_analyzer.service;

import com.keykick.fit_analyzer.common.exception.BusinessException;
import com.keykick.fit_analyzer.common.exception.ErrorCode;
import com.keykick.fit_analyzer.entity.BodyProfile;
import com.keykick.fit_analyzer.entity.command.BodyProfileSaveCommand;
import com.keykick.fit_analyzer.repository.BodyProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class BodyProfileService {

    private final BodyProfileRepository bodyProfileRepository;

    // 신체 정보 등록
    @Transactional
    public Long saveBodyProfile(BodyProfileSaveCommand command) {
        BodyProfile bodyProfile = command.toEntity();

        return bodyProfileRepository.save(bodyProfile).getId();
    }

    // 신체 정보 조회
    @Transactional(readOnly = true) // dirty checking 하지 않도록
    public BodyProfile getBodyProfileById(Long id) {
        return bodyProfileRepository.findById(id)
                .orElseThrow(() -> new BusinessException(ErrorCode.BODY_PROFILE_NOT_FOUND, "신체 정보가 존재하지 않습니다."));
    }
}
