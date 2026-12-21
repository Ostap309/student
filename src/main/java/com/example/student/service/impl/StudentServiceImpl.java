package com.example.student.service.impl;

import com.example.student.dto.*;
import com.example.student.exception.EntityNotFoundException;
import com.example.student.mapper.StudentMapper;
import com.example.student.model.Student;
import com.example.student.repository.StudentRepository;
import com.example.student.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.MessageFormat;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    @Transactional
    @Override
    public StudentResponse save(StudentRequest studentRequest) {
        log.info("Сохранение студента: {} {}", studentRequest.getName(), studentRequest.getSurname());
        Student student = studentMapper.requestToStudent(studentRequest);
        log.debug("Запрос преобразован в студента с id={}", student.getId());
        return studentMapper.studentToResponse(
                studentRepository.save(student));
    }

    @Transactional(readOnly = true)
    @Override
    public StudentFullResponse findById(Long id) {
        log.info("Производится поиск студента с id={}", id);
        Student student = getStudentById(id);
        log.debug("Найден студент с id={}", id);
        return studentMapper.studentToFullResponse(student);
    }

    @Transactional(readOnly = true)
    @Override
    public StudentResponseList findAll() {
        log.info("Производится поиск всех студентов");
        List<Student> students = studentRepository.findAll();
        log.debug("Список студенов сформирован");
        return studentMapper.studentListToStudentResponseList(students);
    }

    @Transactional
    @Override
    public StudentResponse update(Long id, StudentUpdateRequest request) {
        log.info("Производится обновление данных по id={}", id);
        Student existedStudent = getStudentById(id);
        if(request.getPhoneNumber() != null) {
            existedStudent.setPhoneNumber(request.getPhoneNumber());
            log.trace("id={} | Вставлен новый номер телефона", id);
        }
        if(request.getEmail() != null) {
            existedStudent.setEmail(request.getEmail());
            log.trace("id={} | Вставлен новый адрес электронной почты", id);
        }
        return studentMapper.studentToResponse(studentRepository.save(existedStudent));
    }

    @Override
    public void deleteById(Long id) {
        log.warn("Удаление студента с id={}", id);
        studentRepository.deleteById(id);
        log.debug("Студент с id={} был удалён", id);
    }

    private Student getStudentById(Long id) {
        return studentRepository.findById(id).orElseThrow(()->new EntityNotFoundException(
                MessageFormat.format("Student with ID {0} not found!", id)
        ));
    }
}
