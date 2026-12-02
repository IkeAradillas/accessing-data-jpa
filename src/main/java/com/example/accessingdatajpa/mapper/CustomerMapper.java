package com.example.accessingdatajpa.mapper;

import com.example.accessingdatajpa.dto.CustomerDTO;
import com.example.accessingdatajpa.dto.IncidentDTO;
import com.example.accessingdatajpa.expections.EmailNotValidException;
import com.example.accessingdatajpa.model.Customer;
import com.example.accessingdatajpa.model.Incident;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDTO toDTO(Customer c);
    Customer toEntity(CustomerDTO cdto) throws EmailNotValidException;
    List<CustomerDTO> toDTO(List<Customer> c);
    List<IncidentDTO> toIncidentDTO(List<Incident> i);
}
