package com.Department.Department.service;

import com.Department.Department.dto.DepartmentDto;
import com.Department.Department.model.Department;
import com.Department.Department.respository.DepartmentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;
    @Autowired
    private ModelMapper modelMapper;

    public DepartmentDto findById(Long id){
        Department  department=departmentRepository.findById(id).orElse(null);
        return modelMapper.map(department, DepartmentDto.class);
    }

    public DepartmentDto findByName(String name) {
        Department dept = departmentRepository.findByName(name).orElse(null);
        return modelMapper.map(dept, DepartmentDto.class);
    }

    public DepartmentDto createDepartment(DepartmentDto dto) {
        Department dept = modelMapper.map(dto, Department.class);
        Department saved = departmentRepository.save(dept);
        return modelMapper.map(saved, DepartmentDto.class);
    }
}
