package com.wecp.medicalequipmentandtrackingsystem.service;


import com.wecp.medicalequipmentandtrackingsystem.entitiy.Equipment;
import com.wecp.medicalequipmentandtrackingsystem.entitiy.Maintenance;
import com.wecp.medicalequipmentandtrackingsystem.repository.EquipmentRepository;
import com.wecp.medicalequipmentandtrackingsystem.repository.MaintenanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;

@Service
public class MaintenanceService {
    @Autowired
    private MaintenanceRepository maintenanceRepository;

    @Autowired
    private EquipmentRepository equipmentRepository;

    public Maintenance createMaintenance(Long equipmentId, Maintenance maintenance){
        Equipment existingEquipment= equipmentRepository.findById(equipmentId).get();
        if(existingEquipment==null){
            throw new RuntimeException("Cannot find the Equipment");
        }
        maintenance.setEquipment(existingEquipment);
        return maintenanceRepository.save(maintenance);
    }

    public List<Maintenance> getAllMaintenances(){
        return maintenanceRepository.findAll();
    }

    public Maintenance updateMaintenance(Long id, Maintenance maintenance){
        Maintenance currentMaintenance= maintenanceRepository.findById(id).get();
        if(currentMaintenance==null){
            throw new RuntimeException("Maintenance ID does not exist");
        }    
        maintenance.setId(id);
        return maintenanceRepository.save(maintenance);
    }

    public Maintenance getById(Long id){
        return maintenanceRepository.findById(id).get();
    }
}
