package com.lamine.soap.service;


import com.lamine.soap.entity.SectorEntity;
import com.lamine.soap.dao.ISectorDao;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class SectorService implements ISectorService {
    private final ISectorDao sectorDao;

    public SectorEntity createSector(SectorEntity sector) {
        return sectorDao.save(sector);
    }

    public Optional<SectorEntity> getSectorById(Long id) {
        return sectorDao.findById(id);
    }

    public List<SectorEntity> getAllSectors() {
        return sectorDao.findAll();
    }
}