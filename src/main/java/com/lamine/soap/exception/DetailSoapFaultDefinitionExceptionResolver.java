package com.lamine.soap.exception;

import javax.xml.namespace.QName;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.ws.soap.SoapFault;
import org.springframework.ws.soap.SoapFaultDetail;
import org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver;

public class DetailSoapFaultDefinitionExceptionResolver extends SoapFaultMappingExceptionResolver {
    @Value("${namespace.uri}")
    private String NAMESPACE_URI;

    @Override
    protected void customizeFault(Object endpoint, Exception ex, SoapFault fault) {
        if (ex instanceof NotFoundException) {
            SoapFaultDetail detail = fault.addFaultDetail();
            detail.addFaultDetailElement(new QName(NAMESPACE_URI, "not-found-error"))
                    .addText(ex.getMessage());
        } else if (ex instanceof ValidationException) {
            SoapFaultDetail detail = fault.addFaultDetail();
            detail.addFaultDetailElement(new QName(NAMESPACE_URI, "validation-error"))
                    .addText(ex.getMessage());
        }
    }
}
