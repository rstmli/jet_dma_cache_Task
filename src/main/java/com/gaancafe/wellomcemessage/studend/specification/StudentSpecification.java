package com.gaancafe.wellomcemessage.studend.specification;

import com.gaancafe.wellomcemessage.studend.dao.entity.StudentEntity;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

import java.util.Locale;

@Component
public class StudentSpecification {

  public static Specification<StudentEntity> hasName(String name) {
    return (r, q, c) ->
            name == null
                    ? c.conjunction()
                    : c.like(r.get("name".toLowerCase(Locale.ROOT)), "%" + name + "%");
  }

  public static Specification<StudentEntity> hasSurname(String surname){
    return (r,q,c) -> surname == null ? c.conjunction() : c.equal(r.get("surname".toLowerCase()),surname.toLowerCase());
  }

}
