package com.gaancafe.wellomcemessage.studend.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/taleh")
public class CasheController {
  @CacheEvict(value = "taleh", allEntries = true)
  @DeleteMapping("/huseyn-silindi")

  public String talehIsDeleted(){
    return "Talehi sildik";
  }
}
