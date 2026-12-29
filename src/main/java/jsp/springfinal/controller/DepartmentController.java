package jsp.springfinal.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import jsp.springfinal.dto.ResponseStructure;
import jsp.springfinal.entity.Department;
import jsp.springfinal.repository.DepartmentRepository;
import jsp.springfinal.service.DepartmentService;

@RestController
@RequestMapping("/department")
public class DepartmentController {
	
	@Autowired
	private DepartmentRepository departmentRepository;
	
	@Autowired
	private DepartmentService departmentService;
	
	@PostMapping
	public ResponseEntity<ResponseStructure<Department>> saveDepartment(@RequestBody Department department){
		
		return new ResponseEntity<ResponseStructure<Department>>(departmentService.saveDepartment(department),HttpStatus.CREATED);
		
	}
	@PostMapping("/all")
	public ResponseEntity<ResponseStructure<List<Department>>> saveAllDepartment(@RequestBody List<Department> department){
		return new ResponseEntity<ResponseStructure<List<Department>>>(departmentService.saveAllDepartment(department),HttpStatus.CREATED);
	}
	
	//Fetch Data By Id
	@GetMapping("/{id}")
	public ResponseStructure<Department> getDepartmentById(@PathVariable int id) {
	    return departmentService.getDepartmentById(id);
	}
	
	//Fetch All Departments
	@GetMapping
	public ResponseStructure<List<Department>> getAllDepartments() {
	    return departmentService.getAllDepartments();
	}
	
	//update DepartmentName
	@PutMapping("/{id}")
	public ResponseStructure<Department> updateDepartmentName(
	        @PathVariable int id,
	        @RequestBody Department department) {

	    return departmentService.updateDepartmentName(id, department.getDepartmentName());
	}
	
	//get Department By departmentName
	@GetMapping("/search")
	public ResponseStructure<Department> getDepartmentByName(
	        @RequestParam String departmentName) {
		

	    return departmentService.getDepartmentByName(departmentName);
	}
	
	//delete Department By ID
	@DeleteMapping("/{id}")
	public ResponseStructure<String> deleteDepartmentById(@PathVariable int id) {

	    return departmentService.deleteDepartmentById(id);
	}
	
}
