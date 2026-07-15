package com.src.dao;

import java.util.List;
import com.src.entity.Student;

public interface StudentDao {

    void save(Student student);

    void update(Student student);

    void delete(Long id);

    Student findById(Long id);

    List<Student> findAll();
}