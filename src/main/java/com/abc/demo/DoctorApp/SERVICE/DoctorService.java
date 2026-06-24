package com.abc.demo.DoctorApp.SERVICE;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.abc.demo.DoctorApp.DTO.DoctorDTO;
import com.abc.demo.DoctorApp.DTO.HospitalDTO;
import com.abc.demo.DoctorApp.ENTITY.DoctorEntity;
import com.abc.demo.DoctorApp.REPOSITORY.DoctorRepository;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public String createDoctor(DoctorEntity doctor) {
        doctorRepository.save(doctor);
        return "Doctor record created successfully!";
    }

    public List<DoctorEntity> readAllDoctors() {
        return doctorRepository.findAll();
    }

    public ArrayList<Object> readParticularDoctor(int id) {
        DoctorEntity doctorInfo = doctorRepository.findById(id).orElse(null);

        if (doctorInfo == null) {
            return null; // doctor not found
        }

        // Map entity → DTO
        DoctorDTO dto = new DoctorDTO();
        dto.setDoctorID(doctorInfo.getDoctorId());
        dto.setDoctorName(doctorInfo.getDoctorName());
        dto.setDoctorAge(doctorInfo.getDoctorAge());
        dto.setDoctorSpecilaity(doctorInfo.getDoctorSpeciality());
        dto.setHospitalID(doctorInfo.getHospitalID());

        ArrayList<Object> allDetails = new ArrayList<>();
        allDetails.add(dto);

        int receivedHospitalID = doctorInfo.getHospitalID();

        // Only call Hospital service if hospitalID is valid (>0)
        if (receivedHospitalID > 0) {
            RestTemplate template = new RestTemplate();
            try {
                HospitalDTO hospitalDetails = template.getForEntity(
                        "http://localhost:8083/hospitals/id/" + receivedHospitalID,
                        HospitalDTO.class
                ).getBody();

                if (hospitalDetails != null) {
                    allDetails.add(hospitalDetails);
                } else {
                    allDetails.add("Hospital not found for ID " + receivedHospitalID);
                }
            } catch (Exception e) {
                allDetails.add("Error fetching hospital details: " + e.getMessage());
            }
        } else {
            allDetails.add("No hospital assigned to this doctor");
        }

        return allDetails;
    }

    public void deleteDoctor(int id) {
        doctorRepository.deleteById(id);
    }
}
