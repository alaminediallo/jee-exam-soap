package com.lamine.soap.endpoint;

import com.lamine.soap.entity.ClasseEntity;
import com.lamine.soap.entity.SectorEntity;
import com.lamine.soap.service.ClasseService;
import com.lamine.soap.models.*;
import lombok.RequiredArgsConstructor;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import java.util.List;

@Endpoint
@RequiredArgsConstructor
public class ClasseEndpoint {
    private static final String NAMESPACE_URI = "http://lamine.com/soap";
    private final ClasseService classService;

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetClasseRequest")
    @ResponsePayload
    public GetClasseResponse getClass(@RequestPayload GetClasseRequest request) {
        GetClasseResponse response = new GetClasseResponse();
        classService.getClassById(request.getId())
                .ifPresent(entity -> response.setClasse(mapToClassesType(entity)));
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "CreateClasseRequest")
    @ResponsePayload
    public CreateClasseResponse createClass(@RequestPayload CreateClasseRequest request) {
        CreateClasseResponse response = new CreateClasseResponse();

        ClassesType classesType = request.getClasse();
        ClasseEntity entity = new ClasseEntity();
        entity.setClassName(classesType.getClassName());
        entity.setDescription(classesType.getDescription());

        SectorEntity sector = new SectorEntity();
        sector.setId(classesType.getSectorID());
        entity.setSector(sector);

        ClasseEntity savedEntity = classService.createClass(entity);
        response.setClasse(mapToClassesType(savedEntity));

        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "GetAllClassesRequest")
    @ResponsePayload
    public GetAllClassesResponse getAllClasses(@RequestPayload GetAllClassesRequest request) {
        GetAllClassesResponse response = new GetAllClassesResponse();

        List<ClassesType> classes = classService.getAllClasses().stream()
                .map(this::mapToClassesType)
                .toList();

        response.getClasses().addAll(classes);
        return response;
    }

    private ClassesType mapToClassesType(ClasseEntity entity) {
        ClassesType classesType = new ClassesType();
        classesType.setId(entity.getId());
        classesType.setClassName(entity.getClassName());
        classesType.setDescription(entity.getDescription());
        classesType.setSectorID(entity.getSector().getId());
        return classesType;
    }
}