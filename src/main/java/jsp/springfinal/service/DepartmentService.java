package jsp.springfinal.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Department;
import jsp.springfinal.exception.IdNotFoundException;
import jsp.springfinal.exception.NoRecordFoundException;
import jsp.springfinal.repository.DepartmentRepository;

@Service
public class DepartmentService {
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	//Insert one record
	public ResponseStructure<Department> saveDepartment(Department department){
		Department d=departmentRepository.save(department);
		ResponseStructure<Department> res=new ResponseStructure<Department>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Successfully saved the record");
		res.setData(d);
		return res;
	}
	
	
	//Insert multiple records
	public ResponseStructure<List<Department>> saveAllDepartment(List<Department> department){
		List<Department> d=departmentRepository.saveAll(department);
		ResponseStructure<List<Department>> res=new ResponseStructure<List<Department>>();
		res.setStatusCode(HttpStatus.CREATED.value());
		res.setMessage("Records are successfully inserted");
		res.setData(d);
		return res;
	}
	
	//Fetch data By Id
	public ResponseStructure<Department> getDepartmentById(int id) {

	    Department department = departmentRepository.findById(id)
	            .orElseThrow(() -> new IdNotFoundException("Department ID " + id + " not found"));

	    ResponseStructure<Department> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Department fetched successfully");
	    response.setData(department);

	    return response;
	}
	
	
	//Fetch All Departments 
	public ResponseStructure<List<Department>> getAllDepartments() {

	    List<Department> departments = departmentRepository.findAll();

	    if (departments.isEmpty()) {
	        throw new NoRecordFoundException("No Departments Found");
	    }

	    ResponseStructure<List<Department>> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Departments fetched successfully");
	    response.setData(departments);

	    return response;
	}
	
	//update DepartmentName
	public ResponseStructure<Department> updateDepartmentName(int id, String departmentName) {

	    Department department = departmentRepository.findById(id)
	            .orElseThrow(() -> new IdNotFoundException("Department ID " + id + " not found"));

	    department.setDepartmentName(departmentName);

	    Department updatedDepartment = departmentRepository.save(department);

	    ResponseStructure<Department> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Department name updated successfully");
	    response.setData(updatedDepartment);

	    return response;
	}
	
	//get department By departmentName
	public ResponseStructure<Department> getDepartmentByName(String departmentName) {

	    Department department = departmentRepository.getDepartmentByName(departmentName)
	            .orElseThrow(() -> new IdNotFoundException(
	                    "Department name " + departmentName + " not found"));

	    ResponseStructure<Department> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Department fetched successfully");
	    response.setData(department);

	    return response;
	}
	
	//delete Department By Id
	public ResponseStructure<String> deleteDepartmentById(int id) {

	    Department department = departmentRepository.findById(id)
	            .orElseThrow(() -> new IdNotFoundException(
	                    "Department ID " + id + " not found"));

	    departmentRepository.delete(department);

	    ResponseStructure<String> response = new ResponseStructure<>();
	    response.setStatusCode(HttpStatus.OK.value());
	    response.setMessage("Department deleted successfully");
	    response.setData("Department ID " + id + " deleted successfully");

	    return response;
	}
}
