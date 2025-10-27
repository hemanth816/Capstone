package com.wecp.medicalequipmentandtrackingsystem.service;


import com.wecp.medicalequipmentandtrackingsystem.entitiy.Equipment;
import com.wecp.medicalequipmentandtrackingsystem.entitiy.Hospital;
import com.wecp.medicalequipmentandtrackingsystem.repository.EquipmentRepository;
import com.wecp.medicalequipmentandtrackingsystem.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
public class EquipmentService {
    @Autowired
    private EquipmentRepository equipmentRepository;

    @Autowired 
    private HospitalRepository hospitalRepository;

    public Equipment createEquipment(Long hospitalId, Equipment equipment){
        Hospital mappedHospital= hospitalRepository.findById(hospitalId).get();
        if(mappedHospital!=null){
            
            equipment.setHospital(mappedHospital);
            return equipmentRepository.save(equipment);
        }
        throw new RuntimeException("Hospital cannot Found");
        
    }

    public List<Equipment> getAllHospitals(Long hospitalId){
        return equipmentRepository.findAllByHospitalId(hospitalId);
    }

    public Equipment getEquipmentById(Long equipmentId){
        return equipmentRepository.findById(equipmentId).get();
    }
}
