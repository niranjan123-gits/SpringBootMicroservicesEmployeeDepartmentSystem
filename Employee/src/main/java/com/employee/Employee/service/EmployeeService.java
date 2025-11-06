package com.employee.Employee.service;


import com.employee.Employee.clientconfig.WebClientConfig;
import com.employee.Employee.dto.DepartmentDto;
import com.employee.Employee.dto.EmployeeDTO;
import com.employee.Employee.exception.NotFoundException;
import com.employee.Employee.model.Employee;
import com.employee.Employee.repository.EmployeeRepository;
import com.employee.Employee.util.ApiResponse;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private WebClient webClient;

    public EmployeeDTO createEmployeeData(EmployeeDTO employeeDTO){
        Employee employee=modelMapper.map(employeeDTO, Employee.class);
        Employee saved= employeeRepository.save(employee);
        return modelMapper.map(saved,EmployeeDTO.class);
    }

    public EmployeeDTO getById(Long id){
        Optional<Employee> employeeData=Optional.ofNullable(employeeRepository.findById(id)).orElseThrow(()->new NotFoundException("Employee Not Found with Id:"+id));
        return modelMapper.map(employeeData, EmployeeDTO.class);
    }

    public List<EmployeeDTO> getAllEmployees() {
        List<Employee> employees = employeeRepository.findAll();
        List<EmployeeDTO> dtos = new ArrayList<>();
        for (Employee e : employees) {
            EmployeeDTO dto = modelMapper.map(e, EmployeeDTO.class);
            dtos.add(dto);
        }

        return dtos;
    }

    public EmployeeDTO update(Long id, EmployeeDTO employeeDTO){
            Optional<Employee>employee=Optional.ofNullable(employeeRepository.findById(id)).orElseThrow(()->new NotFoundException("Employee Not Found wiht Id:"+id));
            Employee ems=employee.get();
            ems.setFirstname(employeeDTO.getFirstName());
            ems.setLastname(employeeDTO.getLastName());
            ems.setEmail(employeeDTO.getEmail());
            ems.setPosition(employeeDTO.getPosition());
            ems.setSalary(employeeDTO.getSalary());
            employeeRepository.save(ems);
            return modelMapper.map(ems,EmployeeDTO.class);
    }

    public EmployeeDTO getEmployeeDetail(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Employee not found with id: " + employeeId));

        DepartmentDto departmentDTO = null;

        if (employee.getDepartmentId() != null) {
            try {
                departmentDTO = webClient.get()
                        .uri("/api/department/{id}", employee.getDepartmentId())
                        .retrieve()
                        .onStatus(HttpStatusCode::is4xxClientError,
                                response -> response.bodyToMono(String.class)
                                        .map(body -> new RuntimeException("Client error: " + body)))
                        .onStatus(HttpStatusCode::is5xxServerError,
                                response -> response.bodyToMono(String.class)
                                        .map(body -> new RuntimeException("Server error: " + body)))
                        .bodyToMono(DepartmentDto.class)
                        .block();
            } catch (Exception ex) {
                System.out.println("Error calling department-service: " + ex.getMessage());
            }
        }
        EmployeeDTO response = new EmployeeDTO();
        response.setId(employee.getId());
        response.setFirstName(employee.getFirstname());
        response.setLastName(employee.getLastname());
        response.setEmail(employee.getEmail());
        response.setPosition(employee.getPosition());
        response.setSalary(employee.getSalary());
        response.setDepartment(departmentDTO);
        return response;
    }




    public void  deleteById(Long id){
        employeeRepository.deleteById(id);
    }




}

