package Jdbc.example.crud.service;

import Jdbc.example.crud.dto.StudentResponse;
import Jdbc.example.crud.entity.StudentEntity;

import java.util.List;


public interface StudentService {

    List<StudentEntity> insertData(List<StudentEntity> studentEntity);

    //StudentEntity update(StudentEntity studentEntity, int id);

    void delete(int id);

    List<StudentResponse> getAllStudents(); // required

    List<StudentEntity> findAll();

    StudentEntity update(StudentEntity studentEntity, int id);
}

