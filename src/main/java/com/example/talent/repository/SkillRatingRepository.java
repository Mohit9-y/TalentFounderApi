package com.example.talent.repository;

import com.example.talent.entity.SkillRating;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SkillRatingRepository extends JpaRepository<SkillRating,Long> {
}
