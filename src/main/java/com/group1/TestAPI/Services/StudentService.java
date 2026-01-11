package com.group1.TestAPI.Services;

import com.group1.TestAPI.Models.Student;
import com.group1.TestAPI.Repositories.StudentRepository;
import com.group1.TestAPI.SaveSude;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // CREATE
    public Student createStudent(SaveSude student) {

        return studentRepository.save(student);
    }

    // GET ALL
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // GET BY ID
    public Optional<Student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }

    // UPDATE
    public Student updateStudent(Long id, Student newStudentData) {
        return studentRepository.findById(id).map(student -> {

            student.setFirstName(newStudentData.getFirstName());
            student.setLastName(newStudentData.getLastName());
            student.setGender(newStudentData.getGender());
            student.setAge(newStudentData.getAge());
            student.setContactAddress(newStudentData.getContactAddress());
            student.setStatus(newStudentData.getStatus());
            student.setCourse(newStudentData.getCourse());
            student.setSchoolYear(newStudentData.getSchoolYear());

            return studentRepository.save(student);

        }).orElse(null);
    }

    // DELETE
    public boolean deleteStudent(Long id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
