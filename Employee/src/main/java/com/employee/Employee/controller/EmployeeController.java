package com.employee.Employee.controller;


import com.employee.Employee.dto.EmployeeDTO;
import com.employee.Employee.exception.NotFoundException;
import com.employee.Employee.service.EmployeeService;
import com.employee.Employee.util.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

import java.util.Optional;

@RestController
@RequestMapping("/v1/employees")

public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @PostMapping
    public ResponseEntity<ApiResponse<EmployeeDTO>>createEmployee(@RequestBody EmployeeDTO employeeDTO){

        EmployeeDTO created=employeeService.createEmployeeData(employeeDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("employee created",created));

    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<EmployeeDTO>>getByempId(@PathVariable Long id){

        Optional<EmployeeDTO> employeeData= Optional.ofNullable(Optional.ofNullable(employeeService.getById(id)).orElseThrow(() -> new NotFoundException("Employee Not Found with Id:" + id)));
        return ResponseEntity.ok(ApiResponse.success("Data Fetched Sucessfully", employeeData.get()));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<EmployeeDTO>>>getempbyall(){
        List<EmployeeDTO>list=employeeService.getAllEmployees();
        return ResponseEntity.ok(ApiResponse.success("Employees Fetched",list));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Optional<EmployeeDTO>>> update(@PathVariable Long id, @RequestBody  EmployeeDTO employeeDTO){
        EmployeeDTO ems= employeeService.update(id, employeeDTO);
        return ResponseEntity.ok(ApiResponse.success("Employees Fetched per Id:", Optional.ofNullable(ems)));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteById(@PathVariable Long id) {
        employeeService.deleteById(id);
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(ApiResponse.success("Employee deleted successfully", null));
    }

    @GetMapping("/{id}/detail")
    public ResponseEntity<EmployeeDTO> getEmployeeDetail(@PathVariable Long id) {
        EmployeeDTO dto = employeeService.getEmployeeDetail(id);
        return ResponseEntity.ok(dto);
    }
}
