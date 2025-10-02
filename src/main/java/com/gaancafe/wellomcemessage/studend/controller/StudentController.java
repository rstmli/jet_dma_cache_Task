package com.gaancafe.wellomcemessage.studend.controller;

import com.gaancafe.wellomcemessage.studend.dao.entity.StudentEntity;
import com.gaancafe.wellomcemessage.studend.dto.StudentRequestDto;
import com.gaancafe.wellomcemessage.studend.dto.StudentResponseDto;
import com.gaancafe.wellomcemessage.studend.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/student")
@RequiredArgsConstructor
public class StudentController {
  private final StudentService service;


  @PostMapping("/add")
  public void studentCreate(@RequestBody StudentRequestDto dto){
    service.addStudent(dto);
  }

  @GetMapping("/get")
  public List<StudentResponseDto> getStudent(
          @RequestParam(value = "name",required = false) String name,
          @RequestParam(value = "surname",required = false) String surname){
    return service.getStudent(name,surname);
  }

}
