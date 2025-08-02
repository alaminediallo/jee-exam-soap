package com.lamine.soap.endpoint;

import com.lamine.soap.entity.SectorEntity;
import com.lamine.soap.models.*;
import com.lamine.soap.service.SectorService;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
public class SectorEndpoint {
    private static final String NAMESPACE_URI = "http://lamine.com/soap";

    private final SectorService sectorService;

    public SectorEndpoint(SectorService sectorService) {
        this.sectorService = sectorService;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetSectorRequest")
    @ResponsePayload
    public GetSectorResponse getSector(@RequestPayload GetSectorRequest request) {
        GetSectorResponse response = new GetSectorResponse();
        sectorService.getSectorById(request.getId())
                .ifPresent(entity -> response.setSector(mapToSectorType(entity)));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateSectorRequest")
    @ResponsePayload
    public CreateSectorResponse createSector(@RequestPayload CreateSectorRequest request) {
        CreateSectorResponse response = new CreateSectorResponse();

        SectorEntity entity = new SectorEntity();
        entity.setName(request.getSector().getName());

        SectorEntity savedEntity = sectorService.createSector(entity);
        response.setSector(mapToSectorType(savedEntity));

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetAllSectorsRequest")
    @ResponsePayload
    public GetAllSectorsResponse getAllSectors(@RequestPayload GetAllSectorsRequest request) {
        GetAllSectorsResponse response = new GetAllSectorsResponse();

        List<SectorType> sectors = sectorService.getAllSectors().stream()
                .map(this::mapToSectorType)
                .toList();

        response.getSectors().addAll(sectors);
        return response;
    }

    private SectorType mapToSectorType(SectorEntity entity) {
        SectorType sectorType = new SectorType();
        sectorType.setId(entity.getId());
        sectorType.setName(entity.getName());
        return sectorType;
    }
}