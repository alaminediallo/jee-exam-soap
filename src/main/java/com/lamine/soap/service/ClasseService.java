package com.lamine.soap.service;

import com.lamine.soap.dao.IClasseDao;
import com.lamine.soap.dao.ISectorDao;
import com.lamine.soap.entity.ClasseEntity;
import com.lamine.soap.entity.SectorEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ClasseService implements IClasseService {
    private final IClasseDao classeDao;
    private final ISectorDao sectorRepository;

    public ClasseEntity createClass(ClasseEntity classe) {
        // Vérification de l'existence du secteur
        SectorEntity sector = sectorRepository.findById(classe.getSector().getId())
                .orElseThrow(() -> new IllegalArgumentException("Sector not found"));
        classe.setSector(sector);
        return classeDao.save(classe);
    }

    public Optional<ClasseEntity> getClassById(Long id) {
        return classeDao.findById(id);
    }

    public List<ClasseEntity> getAllClasses() {
        return classeDao.findAll();
    }
}