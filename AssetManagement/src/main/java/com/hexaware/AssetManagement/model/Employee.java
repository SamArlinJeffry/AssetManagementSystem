package com.hexaware.AssetManagement.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.List;

@Entity
@Table(name = "employees")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String password;
    private String gender;
    private String contactNumber;
    private String address;

    private String role;

    @OneToMany(mappedBy = "employee")
    private List<AssetAllocation> allocations;

    @OneToMany(mappedBy = "employee")
    private List<ServiceRequest> serviceRequests;

    @OneToMany(mappedBy = "employee")
    private List<Audit> audits;
}
