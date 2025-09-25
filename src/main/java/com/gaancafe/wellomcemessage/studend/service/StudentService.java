package com.gaancafe.wellomcemessage.studend.service;

import com.gaancafe.wellomcemessage.studend.dao.entity.StudentEntity;
import com.gaancafe.wellomcemessage.studend.dao.repository.StudentRepository;
import com.gaancafe.wellomcemessage.studend.dto.StudentRequestDto;
import com.gaancafe.wellomcemessage.studend.dto.StudentResponseDto;
import com.gaancafe.wellomcemessage.studend.mapper.StudentMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
  private final StudentRepository studentRepository;
  private final StudentMapper studentMapper;

  public void addStudent(StudentRequestDto dto){
    var entity = StudentEntity.builder()
            .name(dto.getName())
            .surname(dto.getSurname())
            .age(dto.getAge())
            .cityCode(dto.getCityCode())
            .build();
    studentRepository.save(entity);
  }


  public List<StudentResponseDto> getStudent(){
    return studentMapper.entityToListDto(studentRepository.findAll());
  }
}
