package com.lamine.soap.service;

import com.lamine.soap.entity.ClasseEntity;

import java.util.List;
import java.util.Optional;

public interface IClasseService {
     ClasseEntity createClass(ClasseEntity classe);

     Optional<ClasseEntity> getClassById(Long id);

     List<ClasseEntity> getAllClasses();
}
