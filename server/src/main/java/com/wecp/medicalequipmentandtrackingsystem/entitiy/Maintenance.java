package com.wecp.medicalequipmentandtrackingsystem.entitiy;


import javax.persistence.*;

import java.time.LocalDate;
import java.util.Date;

@Entity
@Table(name = "maintenances") // do not change table name
public class Maintenance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "maintenance_id")
    private Long id;

    private Date scheduledDate;

    private Date completedDate;

    private String description;

    private String status;

    @ManyToOne
    //@JoinColumn(name="equipment_id") //, nullable = false
    private Equipment equipment;

    public Maintenance() {
    }

    public Maintenance(Long id, Date scheduledDate, Date completedDate, String description, String status,
            Equipment equipment) {
        this.id = id;
        this.scheduledDate = scheduledDate;
        this.completedDate = completedDate;
        this.description = description;
        this.status = status;
        this.equipment = equipment;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getScheduledDate() {
        return scheduledDate;
    }

    public void setScheduledDate(Date scheduledDate) {
        this.scheduledDate = scheduledDate;
    }

    public Date getCompletedDate() {
        return completedDate;
    }

    public void setCompletedDate(Date completedDate) {
        this.completedDate = completedDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public void setEquipment(Equipment equipment) {
        this.equipment = equipment;
    }

    
}














// package com.wecp.medicalequipmentandtrackingsystem.entitiy;


// import javax.persistence.*;

// import java.time.LocalDate;
// import java.util.Date;

// @Entity
// @Table(name = "maintenances") // do not change table name
// public class Maintenance {
//     @Id
//     @GeneratedValue(strategy = GenerationType.IDENTITY)
//     @Column(name = "maintenance_id")
//     private Long id;

//     private LocalDate scheduledDate;

//     private LocalDate completedDate;

//     private String description;

//     private String status;

//     @ManyToOne
//     @JoinColumn(name="equipment_id", nullable = false)
//     private Equipment equipment;

//     public Maintenance() {
//     }

//     public Maintenance(Long id, LocalDate scheduledDate, LocalDate completedDate, String description, String status,
//             Equipment equipment) {
//         this.id = id;
//         this.scheduledDate = scheduledDate;
//         this.completedDate = completedDate;
//         this.description = description;
//         this.status = status;
//         this.equipment = equipment;
//     }

//     public Long getId() {
//         return id;
//     }

//     public void setId(Long id) {
//         this.id = id;
//     }

//     public LocalDate getScheduledDate() {
//         return scheduledDate;
//     }

//     public void setScheduledDate(LocalDate scheduledDate) {
//         this.scheduledDate = scheduledDate;
//     }

//     public LocalDate getCompletedDate() {
//         return completedDate;
//     }

//     public void setCompletedDate(LocalDate completedDate) {
//         this.completedDate = completedDate;
//     }

//     public String getDescription() {
//         return description;
//     }

//     public void setDescription(String description) {
//         this.description = description;
//     }

//     public String getStatus() {
//         return status;
//     }

//     public void setStatus(String status) {
//         this.status = status;
//     }

//     public Equipment getEquipment() {
//         return equipment;
//     }

//     public void setEquipment(Equipment equipment) {
//         this.equipment = equipment;
//     }

    
// }
