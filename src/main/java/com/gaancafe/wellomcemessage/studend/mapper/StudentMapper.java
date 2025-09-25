package com.gaancafe.wellomcemessage.studend.mapper;

import com.gaancafe.wellomcemessage.studend.dao.entity.StudentEntity;
import com.gaancafe.wellomcemessage.studend.dto.StudentResponseDto;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class StudentMapper {
  public StudentResponseDto entityToDto(StudentEntity e){
    return StudentResponseDto.builder()
            .name(e.getName())
            .surname(e.getSurname())
            .age(e.getAge())
            .cityCode(e.getCityCode())
            .build();
  }

  public List<StudentResponseDto> entityToListDto(List<StudentEntity> entities){
    List<StudentResponseDto> dtos = new ArrayList<>();
    for(StudentEntity e : entities){
      dtos.add(entityToDto(e));
    }
    return dtos;
  }
}
