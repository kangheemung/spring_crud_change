import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmployeeService {
//なおしたほうがいい？
    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployeesData() {
        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployeeById(Integer empId) {
        return employeeRepository.findByEmpId(empId);
    }
}
