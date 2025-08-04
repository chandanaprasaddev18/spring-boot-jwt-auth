package com.bezkoder.springjwt.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.bezkoder.springjwt.models.Employee;
import com.bezkoder.springjwt.repository.EmployeeRepository;

@Service
public class EmployeeService {

	private final EmployeeRepository repository;

	public EmployeeService(EmployeeRepository repository) {
		this.repository = repository;
	}

	public List<Employee> getAll() {
		return repository.findAll();
	}

	public Employee getById(Long id) {
		return repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
	}

	public Employee save(Employee employee) {
		return repository.save(employee);
	}

	public Employee update(Long id, Employee updatedEmployee) {
		Employee existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Employee not found"));
		existing.setName(updatedEmployee.getName());
		existing.setEmail(updatedEmployee.getEmail());
		existing.setDepartment(updatedEmployee.getDepartment());
		return repository.save(existing);
	}

	public void delete(Long id) {
		repository.deleteById(id);
	}
}