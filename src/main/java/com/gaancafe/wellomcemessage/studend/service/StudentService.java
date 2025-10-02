package com.gaancafe.wellomcemessage.studend.service;

import com.gaancafe.wellomcemessage.studend.dao.entity.StudentEntity;
import com.gaancafe.wellomcemessage.studend.dao.repository.StudentRepository;
import com.gaancafe.wellomcemessage.studend.dto.StudentRequestDto;
import com.gaancafe.wellomcemessage.studend.dto.StudentResponseDto;
import com.gaancafe.wellomcemessage.studend.mapper.StudentMapper;
import com.gaancafe.wellomcemessage.studend.specification.StudentSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
  private final StudentRepository studentRepository;
  private final StudentMapper studentMapper;

  public void addStudent(StudentRequestDto dto) {
    var entity = StudentEntity.builder()
            .name(dto.getName())
            .surname(dto.getSurname())
            .age(dto.getAge())
            .cityCode(dto.getCityCode())
            .build();
    studentRepository.save(entity);
  }

  public List<StudentResponseDto> getStudent(String name,String surname) {



    return studentMapper.entityToListDto(studentRepository.findAll(Specification.allOf(StudentSpecification.hasName(name),StudentSpecification.hasSurname(surname))));
//    return studentMapper.entityToListDto(studentRepository.findAll(spes));
  }


  public Page<StudentEntity> getStudents(Integer page, Integer size) {
    Pageable pageable = PageRequest.of(page, size);

    var entity = studentRepository.findAll(pageable);
    return entity;
  }

}
