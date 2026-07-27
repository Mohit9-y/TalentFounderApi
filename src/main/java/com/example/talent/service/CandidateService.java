package com.example.talent.service;

import com.example.talent.dto.CandidateRequestDto;
import com.example.talent.dto.CandidateResponseDto;
import com.example.talent.entity.Candidate;
import com.example.talent.entity.Role;
import com.example.talent.entity.User;
import com.example.talent.repository.CandidateRepository;
import com.example.talent.repository.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;


@Service
public class CandidateService {
    private CandidateRepository candidateRepository;
    private PasswordEncoder passwordEncoder;
    private UserRepository userRepository;
    public CandidateService(CandidateRepository candidateRepository,UserRepository userRepository, PasswordEncoder passwordEncoder){
            this.candidateRepository = candidateRepository;
            this.passwordEncoder = passwordEncoder;
            this.userRepository = userRepository;
    }

    @Transactional
    public CandidateResponseDto registerCandidate(CandidateRequestDto candidateRequestDto){

        if (userRepository.existsByEmail(candidateRequestDto.getEmail())) {
            throw new IllegalArgumentException("Email already registered: " + candidateRequestDto.getEmail());
        }

        User user = new User(candidateRequestDto.getFullName(),
                candidateRequestDto.getEmail(),
                passwordEncoder.encode(candidateRequestDto.getPassword()),
                Role.valueOf("CANDIDATE".toUpperCase()));


        Candidate candidate = new Candidate(user,
                candidateRequestDto.getHeadline(),
                candidateRequestDto.getGithubUrl(),
                candidateRequestDto.getSkillRatings());

        userRepository.save(user);
        candidateRepository.save(candidate);

        return new CandidateResponseDto(candidate,user);
    }

    public CandidateResponseDto getCandidate(Long id){
        Candidate candidate = candidateRepository.findById(id)
                    .orElseThrow(()->new RuntimeException("Candidate not found with id: " + id));
        User user = candidate.getUser();
        if (Boolean.TRUE.equals(user.getDeleted())) {
            throw new RuntimeException("Candidate not found with id: " + id);
        }
        if(user.getDeleted()) throw new RuntimeException("Candidate not found with id: " + id);
        return new CandidateResponseDto(candidate,user);
    }


    @Transactional
    public void deleteCandidate(Long id){
        Candidate candidate = candidateRepository.findById(id).orElseThrow(()->new RuntimeException("candidate not found with id : " + id));
        candidate.getUser().setDeleted(true);
    }



}
