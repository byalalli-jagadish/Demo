package demo.service;

import demo.dto.EmployeeDTO;
import demo.entity.Employee;
import demo.exception.ResourceAlreadyExistsException;
import demo.exception.ResourceNotFoundException;
import demo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;

    public EmployeeService(
            EmployeeRepository employeeRepository) {

        this.employeeRepository = employeeRepository;
    }

    // CREATE
    public EmployeeDTO createEmployee(
            EmployeeDTO employeeDTO) {

        if (employeeRepository.existsByEmail(
                employeeDTO.getEmail())) {

            throw new ResourceAlreadyExistsException(
                    "Employee already exists with email "
                            + employeeDTO.getEmail());
        }

        Employee employee =
                convertToEntity(employeeDTO);

        Employee savedEmployee =
                employeeRepository.save(employee);

        return convertToDTO(savedEmployee);
    }

    // READ ALL
    public List<EmployeeDTO> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .toList();
    }

    // READ BY ID
    public EmployeeDTO getEmployeeById(
            Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found with id " + id));

        return convertToDTO(employee);
    }

    // UPDATE
    public EmployeeDTO updateEmployee(
            Long id,
            EmployeeDTO employeeDTO) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found with id " + id));

        employee.setName(employeeDTO.getName());
        employee.setEmail(employeeDTO.getEmail());
        employee.setSalary(employeeDTO.getSalary());

        Employee updatedEmployee =
                employeeRepository.save(employee);

        return convertToDTO(updatedEmployee);
    }

    // DELETE
    public void deleteEmployee(
            Long id) {

        Employee employee =
                employeeRepository.findById(id)
                        .orElseThrow(() ->
                                new ResourceNotFoundException(
                                        "Employee not found with id " + id));

        employeeRepository.delete(employee);
    }

    private Employee convertToEntity(
            EmployeeDTO dto) {

        Employee employee = new Employee();

        employee.setName(dto.getName());
        employee.setEmail(dto.getEmail());
        employee.setSalary(dto.getSalary());

        return employee;
    }

    private EmployeeDTO convertToDTO(
            Employee employee) {

        EmployeeDTO dto = new EmployeeDTO();

        dto.setId(employee.getId());
        dto.setName(employee.getName());
        dto.setEmail(employee.getEmail());
        dto.setSalary(employee.getSalary());

        return dto;
    }
}