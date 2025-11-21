package Jdbc.example.crud.service;

import Jdbc.example.crud.dto.StudentResponse;
import Jdbc.example.crud.entity.StudentEntity;
import Jdbc.example.crud.mapper.StudentMapper;
import Jdbc.example.crud.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
//This will only work with private final field construrctor injection
@RequiredArgsConstructor
public class StudentImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Override
    public List<StudentEntity> insertData(List<StudentEntity> studentEntity) {
        return studentRepository.saveAll(studentEntity);
    }

//    @Override
//    public StudentEntity update(StudentEntity studentEntity, int id) {
//        StudentEntity oldData = studentRepository.findById(id)
//                .orElseThrow(() -> new RuntimeException("id not found"));
//
//        oldData.setName(studentEntity.getName());
//        oldData.setAge(studentEntity.getAge());
//        oldData.setClgName(studentEntity.getClgName());
//        oldData.setLocation(studentEntity.getLocation());
//
//        return studentRepository.save(oldData);
//    }

    @Override
    public void delete(int id) {
        if (!studentRepository.existsById(id)) {
            throw new RuntimeException("Student with id " + id + " not found!");
        }
        studentRepository.deleteById(id);
    }

    @Override
    public List<StudentResponse> getAllStudents() {
        return studentRepository.findAll()
                .stream()
                .map(studentMapper::toResponse)
                .toList();
    }

    @Override
    public List<StudentEntity> findAll() {
        List<StudentEntity> students=studentRepository.findAll();
        return students;
    }

    @Override
    public StudentEntity update(StudentEntity studentEntity, int id) {
        return null;
    }


}
