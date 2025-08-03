package com.lamine.soap.config;

import java.util.Properties;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.ws.config.annotation.EnableWs;
import org.springframework.ws.config.annotation.WsConfigurerAdapter;
import org.springframework.ws.soap.server.endpoint.SoapFaultDefinition;
import org.springframework.ws.soap.server.endpoint.SoapFaultMappingExceptionResolver;
import org.springframework.ws.transport.http.MessageDispatcherServlet;
import org.springframework.ws.wsdl.wsdl11.DefaultWsdl11Definition;
import org.springframework.xml.xsd.SimpleXsdSchema;
import org.springframework.xml.xsd.XsdSchema;

import com.lamine.soap.exception.DetailSoapFaultDefinitionExceptionResolver;
import com.lamine.soap.exception.NotFoundException;
import com.lamine.soap.exception.ValidationException;

@EnableWs
@Configuration
public class SoapWebServiceConfig extends WsConfigurerAdapter {
    @Value("${namespace.uri}")
    private String NAMESPACE_URI;

    @Bean
    public ServletRegistrationBean<MessageDispatcherServlet> messageDispatcherServlet(ApplicationContext context) {
        MessageDispatcherServlet servlet = new MessageDispatcherServlet();
        servlet.setApplicationContext(context);
        servlet.setTransformWsdlLocations(true);
        return new ServletRegistrationBean<>(servlet, "/soapWS/*");
    }

    @Bean(name = "classesSchema")
    public XsdSchema classesSchema() {
        return new SimpleXsdSchema(new ClassPathResource("schema/classes.xsd"));
    }

    @Bean(name = "sectorsSchema")
    public XsdSchema sectorsSchema() {
        return new SimpleXsdSchema(new ClassPathResource("schema/sectors.xsd"));
    }

    @Bean(name = "classes")
    public DefaultWsdl11Definition classesWsdl11Definition(XsdSchema classesSchema) {
        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();
        definition.setSchema(classesSchema);
        definition.setLocationUri("/soapWS");
        definition.setPortTypeName("ClassesServicePort");
        definition.setTargetNamespace(NAMESPACE_URI);
        return definition;
    }

    @Bean(name = "sectors")
    public DefaultWsdl11Definition sectorsWsdl11Definition(XsdSchema sectorsSchema) {
        DefaultWsdl11Definition definition = new DefaultWsdl11Definition();
        definition.setSchema(sectorsSchema);
        definition.setLocationUri("/soapWS");
        definition.setPortTypeName("SectorsServicePort");
        definition.setTargetNamespace(NAMESPACE_URI);
        return definition;
    }

    @Bean
    public SoapFaultMappingExceptionResolver exceptionResolver() {
        SoapFaultMappingExceptionResolver exceptionResolver = new DetailSoapFaultDefinitionExceptionResolver();

        SoapFaultDefinition faultDefinition = new SoapFaultDefinition();
        faultDefinition.setFaultCode(SoapFaultDefinition.SERVER);
        exceptionResolver.setDefaultFault(faultDefinition);

        Properties errorMappings = new Properties();
        errorMappings.setProperty(NotFoundException.class.getName(), SoapFaultDefinition.CLIENT.toString());
        errorMappings.setProperty(ValidationException.class.getName(), SoapFaultDefinition.CLIENT.toString());
        exceptionResolver.setExceptionMappings(errorMappings);
        // exceptionResolver.setOrder(1);

        return exceptionResolver;
    }
}