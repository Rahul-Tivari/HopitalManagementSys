package com.example.HMS_Demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HMS_Demo.entity.HMS;
import com.example.HMS_Demo.repository.HMS_Repository;

@Service
public class HMS_ServiceImpl implements HMS_Service {
@Autowired
private HMS_Repository hms_Repository;
@Override 
public HMS saveHms(HMS hms) {
	return hms_Repository.save(hms);
}
@Override
public HMS getHmsById(Long id) {
	return hms_Repository.findById(id)
			.orElseThrow(()->new RuntimeException("Patient Not Regeistered"));
}
@Override
public List<HMS>getHms(){
	return hms_Repository.findAll();
}
@Override
public HMS updateHms(Long id,HMS hms) {
	HMS existingHms=hms_Repository.findById(id)
			.orElseThrow(()->new RuntimeException("Patient Not Regeistered"));
	existingHms.setPatient_Name(hms.getPatient_Name());
	existingHms.setDoctor_Name(hms.getDoctor_Name());
    existingHms.setBill_Amt(hms.getBill_Amt());
return hms_Repository.save(existingHms);
}
@Override
public void deleteHms(Long id) {
	hms_Repository.deleteById(id);
}
}
