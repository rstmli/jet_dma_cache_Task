package com.gaancafe.wellomcemessage.studend.dao.repository;

import com.gaancafe.wellomcemessage.studend.dao.entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<StudentEntity,Long> {
}
