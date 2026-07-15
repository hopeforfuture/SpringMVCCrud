package com.src.dao;

import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.src.entity.Student;

@Repository
public class StudentDaoImpl implements StudentDao {

    @Autowired
    private SessionFactory sessionFactory;

    @Override
    public void save(Student student) {

        Session session = sessionFactory.getCurrentSession();

        session.persist(student);
    }

    @Override
    public void update(Student student) {

        Session session = sessionFactory.getCurrentSession();

        session.merge(student);
    }

    @Override
    public void delete(Long id) {

        Session session = sessionFactory.getCurrentSession();

        Student student = session.find(Student.class, id);

        if (student != null) {
            session.remove(student);
        }
    }

    @Override
    public Student findById(Long id) {

        Session session = sessionFactory.getCurrentSession();

        return session.find(Student.class, id);
    }

    @Override
    public List<Student> findAll() {

        Session session = sessionFactory.getCurrentSession();

        return session.createQuery(
                "from Student",
                Student.class)
                .getResultList();
    }
}