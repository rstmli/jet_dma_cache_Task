package com.gaancafe.wellomcemessage.studend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class StudentResponseDto {
  private String name;
  private String surname;
  private Integer age;
  private String cityCode;
}
