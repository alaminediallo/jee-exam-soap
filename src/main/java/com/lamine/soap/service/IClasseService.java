package com.lamine.soap.service;

import com.lamine.soap.entity.ClasseEntity;

import java.util.List;

public interface IClasseService {
     ClasseEntity createClasse(ClasseEntity classe);

     ClasseEntity getClasseById(Long id);

     List<ClasseEntity> getAllClasses();
}
