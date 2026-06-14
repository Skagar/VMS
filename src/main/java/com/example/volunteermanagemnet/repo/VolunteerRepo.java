package com.example.volunteermanagemnet.repo;

import com.example.volunteermanagemnet.entity.Volunteer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface VolunteerRepo extends JpaRepository<Volunteer, Long> {
    List<Volunteer> findVolunteerByAvailability(Boolean availability);
    Optional<Volunteer> findVolunteerByEmail(String email);
    boolean existsByEmail(String email);
    List<Volunteer> findByCity(String city);
}
