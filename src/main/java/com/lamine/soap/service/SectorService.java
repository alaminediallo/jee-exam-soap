package com.lamine.soap.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.lamine.soap.dao.ISectorDao;
import com.lamine.soap.entity.SectorEntity;
import com.lamine.soap.exception.NotFoundException;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class SectorService implements ISectorService {
    private final ISectorDao sectorDao;

    public SectorEntity createSector(SectorEntity sector) {
        return sectorDao.save(sector);
    }

    public SectorEntity getSectorById(Long id) {
        return sectorDao.findById(id)
                .orElseThrow(() -> new NotFoundException("Sector with ID " + id + " not found"));
    }

    public List<SectorEntity> getAllSectors() {
        return sectorDao.findAll();
    }
}