package com.lamine.soap.service;

import com.lamine.soap.entity.SectorEntity;

import java.util.List;
import java.util.Optional;

public interface ISectorService {
    SectorEntity createSector(SectorEntity sector);

    Optional<SectorEntity> getSectorById(Long id);

    List<SectorEntity> getAllSectors();
}
