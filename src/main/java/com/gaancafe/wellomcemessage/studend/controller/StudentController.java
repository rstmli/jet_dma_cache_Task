package com.gaancafe.wellomcemessage.studend.controller;

import com.gaancafe.wellomcemessage.studend.dto.StudentRequestDto;
import com.gaancafe.wellomcemessage.studend.dto.StudentResponseDto;
import com.gaancafe.wellomcemessage.studend.service.StudentService;
import lombok.RequiredArgsConstructor;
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
  public List<StudentResponseDto> getStudent(){
    return service.getStudent();
  }

}
