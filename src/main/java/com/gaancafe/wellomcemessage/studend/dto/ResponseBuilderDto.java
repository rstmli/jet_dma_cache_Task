package com.gaancafe.wellomcemessage.studend.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class ResponseBuilderDto {
  List<StudentResponseDto> students;
  Integer pageNumber;
  Integer TotalPage;

}

