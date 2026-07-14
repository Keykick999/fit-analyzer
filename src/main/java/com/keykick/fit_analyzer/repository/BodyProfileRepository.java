package com.keykick.fit_analyzer.repository;

import com.keykick.fit_analyzer.entity.BodyProfile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BodyProfileRepository extends JpaRepository<BodyProfile, Long> {}
