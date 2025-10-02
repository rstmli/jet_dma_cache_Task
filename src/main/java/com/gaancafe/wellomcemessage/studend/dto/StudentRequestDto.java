package com.gaancafe.wellomcemessage.studend.dto;

import lombok.*;
import lombok.experimental.FieldDefaults;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@FieldDefaults(level = AccessLevel.PRIVATE)
public class StudentRequestDto {
  @Size(min = 3,max = 16)
  String name;
  String surname;
  Integer age;
  String cityCode;

}
