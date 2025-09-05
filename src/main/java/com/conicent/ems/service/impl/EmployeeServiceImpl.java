package com.conicent.ems.service.impl;

import com.conicent.ems.model.Employee;
import com.conicent.ems.repository.EmployeeRepository;
import com.conicent.ems.service.EmployeeService;
import com.conicent.ems.web.error.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeServiceImpl(EmployeeRepository repository) {
        this.repository = repository;
    }

    @Override
    @Transactional(readOnly = true)
    public List<Employee> findAll() {
        return repository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public Employee findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new NotFoundException("Employee not found"));
    }

    @Override
    public Employee create(Employee employee) {
        if (employee.getId() != null) employee.setId(null);
        return repository.save(employee);
    }

    @Override
    public Employee update(Long id, Employee updated) {
        Employee existing = findById(id);
        existing.setFirstName(updated.getFirstName());
        existing.setLastName(updated.getLastName());
        existing.setEmail(updated.getEmail());
        existing.setDepartment(updated.getDepartment());
        existing.setSalary(updated.getSalary());
        existing.setHireDate(updated.getHireDate());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        Employee existing = findById(id);
        repository.delete(existing);
    }
}
