package com.wktn.studentmanagement;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository){
        this.repository = repository;
    }

    public List<Student> getAllStudents(){
        return repository.findAll();
    }

    public Student getStudentById(Long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));

    }

    public Student addStudent(Student student){
        return repository.save(student);
    }

    public Student updateStudent(Long id, Student student){
        Student existing = getStudentById(id);
        existing.setName(student.getName());
        existing.setCourse(student.getCourse());
        return repository.save(existing);
    }

    public void deleteStudent(Long id){
        if (!repository.existsById(id)){
            throw new RuntimeException("Student not found");
        }
        repository.deleteById(id);
    }

}
