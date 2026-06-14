package com.example.volunteermanagemnet.service;

import com.example.volunteermanagemnet.dto.VolunteerDto;
import com.example.volunteermanagemnet.entity.Volunteer;
import com.example.volunteermanagemnet.exception.ResourceNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.example.volunteermanagemnet.repo.VolunteerRepo;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VolunteerService {
    private final VolunteerRepo volunteerRepo;
    public  VolunteerDto createVolunteer(VolunteerDto volunteerDto)
    {
        if(volunteerRepo.existsByEmail(volunteerDto.getEmail()))
        {
            throw new IllegalArgumentException(
                    "Volunteer already exists with email "
                            + volunteerDto.getEmail());
        }
          Volunteer volunteer=maptoEntity(volunteerDto);
          volunteerRepo.save(volunteer);
          return mapToDto(volunteer);
    }
    public VolunteerDto findVolunteerById(Long id)
    {
        Volunteer volunteer=volunteerRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Volunteer Not Found With Id "+ id));
        return mapToDto(volunteer);
    }
    public VolunteerDto findVolunteerByEmail(String email)
    {
        Volunteer volunteer=volunteerRepo.findVolunteerByEmail(email).orElseThrow(()->new ResourceNotFoundException("Volunteer Not Found With email "+ email));
        return mapToDto(volunteer);
    }

    public List<VolunteerDto> findVolunteerByAvailability(Boolean avail)
    {
        List<Volunteer> volunteers=volunteerRepo.findVolunteerByAvailability(avail);
        return volunteers.stream().map(this::mapToDto).collect(Collectors.toList());
    }
    public List<VolunteerDto> findVolunteerByCity(String City)
    {
        List<Volunteer> volunteers=volunteerRepo.findByCity(City);
        return volunteers.stream().map(this::mapToDto).collect(Collectors.toList());
    }
    public List<VolunteerDto> findAllVolunteers()
    {
        List<Volunteer> volunteers=volunteerRepo.findAll();
        return volunteers.stream().map(this::mapToDto).collect(Collectors.toList());
    }

    public VolunteerDto updateVolunteer(Long id, VolunteerDto volunteerDto)
    {
        Volunteer volunteer=volunteerRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Volunteer Not found with id "+id));
        volunteer.setName(volunteerDto.getName());

        if(!volunteer.getEmail().equals(volunteerDto.getEmail())
                && volunteerRepo.existsByEmail(volunteerDto.getEmail()))
        {
            throw new IllegalArgumentException(
                    "Volunteer already exists with email "
                            + volunteerDto.getEmail());
        }

        volunteer.setEmail(volunteerDto.getEmail());
        volunteer.setAvailability(volunteerDto.getAvailability());
        volunteer.setCity(volunteerDto.getCity());
        volunteer.setGender(volunteerDto.getGender());
        volunteer.setPhone(volunteerDto.getPhone());
        Volunteer updatedVolunteer=volunteerRepo.save(volunteer);
        return mapToDto(updatedVolunteer);
    }

    public void deleteVolunteer(Long id)
    {
        Volunteer volunteer=volunteerRepo.findById(id).orElseThrow(()->new ResourceNotFoundException("Volunteer Not Found With Id "+ id));
        volunteerRepo.delete(volunteer);
    }
    private VolunteerDto mapToDto(Volunteer volunteer)
    {
        VolunteerDto volunteerDto=new VolunteerDto();
        volunteerDto.setName(volunteer.getName());
        volunteerDto.setEmail(volunteer.getEmail());
        volunteerDto.setGender(volunteer.getGender());
        volunteerDto.setCity(volunteer.getCity());
        volunteerDto.setAvailability(volunteer.getAvailability());
        volunteerDto.setPhone(volunteer.getPhone());
        return volunteerDto;
    }
    private Volunteer maptoEntity(VolunteerDto volunteerDto)
    {
        Volunteer volunteer=new Volunteer();
        volunteer.setName(volunteerDto.getName());
        volunteer.setEmail(volunteerDto.getEmail());
        volunteer.setAvailability(volunteerDto.getAvailability());
        volunteer.setCity(volunteerDto.getCity());
        volunteer.setGender(volunteerDto.getGender());
        volunteer.setPhone(volunteerDto.getPhone());
        return volunteer;

    }
}
