package com.example.HMS_Demo.service;

import java.util.List;

import com.example.HMS_Demo.entity.HMS;

public interface HMS_Service {
HMS saveHms(HMS hms);
List<HMS>getHms();
HMS getHmsById(Long id);
HMS updateHms(Long id,HMS hms);
void deleteHms(Long id);
}
