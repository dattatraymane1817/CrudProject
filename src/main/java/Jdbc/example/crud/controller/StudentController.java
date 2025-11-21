package Jdbc.example.crud.controller;

import Jdbc.example.crud.dto.StudentResponse;
import Jdbc.example.crud.entity.StudentEntity;
import Jdbc.example.crud.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;   // ✔ Correct injection

    @PostMapping("/saveStudent")
    public ResponseEntity<List<StudentEntity>> insertStudent(@RequestBody List<StudentEntity> student) {
        return new ResponseEntity<>(studentService.insertData(student), HttpStatus.CREATED);
    }

    @PutMapping("/updateStudent/{id}")
    public ResponseEntity<StudentEntity> updateStudent(@RequestBody StudentEntity studentEntity, @PathVariable int id) {
        return new ResponseEntity<>(studentService.update(studentEntity, id), HttpStatus.OK);
    }

    public void display(){

    }
    @DeleteMapping("/deleteStudent/{id}")
    public void deleteStudent(@PathVariable int id) {
        studentService.delete(id);
    }

    @GetMapping("/getAllStudent")
    public ResponseEntity<List<StudentEntity>> getAll(){
        return new ResponseEntity<>(studentService.findAll(), HttpStatus.OK);
    }

    @GetMapping("/usingDtoGetAllStudent")
    public List<StudentResponse> getAllStudents(){
       return studentService.getAllStudents();
    }
}
