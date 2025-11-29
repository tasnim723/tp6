package org.mdw32.tp_3.repository;

import org.mdw32.tp_3.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;


public interface StudentRepository extends JpaRepository<Student, Long> {}
