package com.example.accessingdatajpa.service;

import com.example.accessingdatajpa.dto.IncidentDTO;
import com.example.accessingdatajpa.mapper.CustomerMapper;
import com.example.accessingdatajpa.model.Incident;
import com.example.accessingdatajpa.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentService {
    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private CustomerMapper cm;

    public List<IncidentDTO> getAllIncidents() {
        List<Incident> li = incidentRepository.findAll();
        //return li.stream().map(i -> new IncidentDTO(i.getTitol(), i.getDescripcio(), i.getEstat(), i.getDataObertura().toString())).toList();
        return cm.toIncidentDTO(li);
    }
}
