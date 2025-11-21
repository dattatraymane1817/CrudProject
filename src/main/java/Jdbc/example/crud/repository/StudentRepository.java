package Jdbc.example.crud.repository;

import Jdbc.example.crud.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<StudentEntity,Integer> {

//    List<StudentEntity> findByName(String name);
//    List<StudentEntity> findByNameStartingWith(String name);
//    List<StudentEntity> findByNameEndingWith(String name);
//    List<StudentEntity> findByNameContaining(String name);
//    List<StudentEntity>findByAge(int age);
//    List<StudentEntity>findByClgNameIn(List<String> clgName);
//    List<StudentEntity>findByClgName(String clgName);
//    List<StudentEntity>findByLocation(String location);
//    List<StudentEntity>findByLocationIn(List<String> location);
//
//   List<StudentEntity> findByLocationAndClgName(String location,String clgName);
//
//   List<StudentEntity> findByNameAndAge(String name,int age);
//   List<StudentEntity>findByAgeAndClgName(int age,String clgName);
//   List<StudentEntity> findByNameAndLocationGreaterThanAge(String name,String location,int age);
//   List<StudentEntity>findByAgeAndLocation(int age,String location);
//    List<StudentEntity>findByAgeOrLocation(int age,String location);
//   List<StudentEntity> findByAgeGreaterThan(int age);
//  List<StudentEntity> findByAgeBetween(int age);
}
