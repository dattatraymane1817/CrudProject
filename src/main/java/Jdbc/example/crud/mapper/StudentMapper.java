package Jdbc.example.crud.mapper;

import Jdbc.example.crud.dto.StudentResponse;
import Jdbc.example.crud.entity.StudentEntity;
import org.mapstruct.Mapper;
//before MapStruct ModelMapper is used but need a manual configuration
@Mapper(componentModel = "spring")
public interface StudentMapper {
    StudentResponse toResponse(StudentEntity entity);
}
