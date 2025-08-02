package com.lamine.soap.dao;

import com.lamine.soap.entity.SectorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ISectorDao extends JpaRepository<SectorEntity, Long> {
}
