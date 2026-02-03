package com.projectoperations.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.projectoperations.entity.Translation;

public interface TranslationRepository  extends JpaRepository<Translation, Long> {

    Optional<Translation> findByLocation_CodeAndLanguage(String code, String language);

}
