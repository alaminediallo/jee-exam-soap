package com.lamine.soap.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lamine.soap.dao.IClasseDao;
import com.lamine.soap.dao.ISectorDao;
import com.lamine.soap.entity.ClasseEntity;
import com.lamine.soap.exception.NotFoundException;
import com.lamine.soap.exception.ValidationException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClasseService implements IClasseService {
    private final IClasseDao classeDao;
    private final ISectorDao sectorDao;

    public ClasseEntity createClasse(ClasseEntity classe) {
        Long sectorId = classe.getSector().getId();

        if (!sectorDao.existsById(sectorId)) {
            throw new ValidationException("Sector with ID " + sectorId + " does not exist");
        }

        return classeDao.save(classe);
    }

    public ClasseEntity getClasseById(Long id) {
        return classeDao.findById(id)
                .orElseThrow(() -> new NotFoundException("Class with ID " + id + " does not exist"));
    }

    public List<ClasseEntity> getAllClasses() {
        return classeDao.findAll();
    }
}