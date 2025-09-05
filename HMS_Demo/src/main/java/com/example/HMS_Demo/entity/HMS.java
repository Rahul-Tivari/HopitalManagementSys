package com.example.HMS_Demo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Invoice")
public class HMS {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private long id;
@Column(nullable = false)
private String Patient_Name;
@Column(nullable = false)
private String Doctor_Name;
private Long Bill_Amt;
public HMS() {}
public HMS(String Patient_Name,String Doctor_Name,Long Bill_Amt) {
	this.Patient_Name=Patient_Name;
	this.Doctor_Name=Doctor_Name;
	this.Bill_Amt=Bill_Amt;
}
public long getId() {
	return id;
}
public void setId(long id) {
	this.id = id;
}
public String getPatient_Name() {
	return Patient_Name;
}
public void setPatient_Name(String patient_Name) {
	this.Patient_Name = patient_Name;
}
public String getDoctor_Name() {
	return Doctor_Name;
}
public void setDoctor_Name(String doctor_Name) {
	this.Doctor_Name = doctor_Name;
}
public long getBill_Amt() {
	return Bill_Amt;
}
public void setBill_Amt(long bill_Amt) {
	this.Bill_Amt = bill_Amt;
}

}
