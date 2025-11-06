package com.Department.Department.controllers;


import com.Department.Department.dto.DepartmentDto;
import com.Department.Department.service.DepartmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/department")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<DepartmentDto>createdBy(@RequestBody DepartmentDto request){
        DepartmentDto dto=departmentService.createDepartment(request);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);

    }

    @GetMapping("/{id}")
    public ResponseEntity<DepartmentDto> findbyid(@PathVariable Long id){
                        DepartmentDto dto = departmentService.findById(id);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }

    @GetMapping("/name/{name}")
    public ResponseEntity<DepartmentDto> getByName(@PathVariable String name) {
        DepartmentDto dto = departmentService.findByName(name);
        if (dto == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(dto);
    }
}
