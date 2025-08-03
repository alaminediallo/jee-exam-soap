package com.lamine.soap.service;

import com.lamine.soap.entity.SectorEntity;

import java.util.List;

public interface ISectorService {
    SectorEntity createSector(SectorEntity sector);

    SectorEntity getSectorById(Long id);

    List<SectorEntity> getAllSectors();
}
