package com.example.TP1Springboot.config;



import com.example.TP1Springboot.service.EtudiantService;
import com.example.TP1Springboot.service.MatiereService;
import com.example.TP1Springboot.service.NoteService;


import jakarta.xml.ws.Endpoint;
import org.apache.cxf.Bus;
import org.apache.cxf.jaxws.EndpointImpl;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;


@Configuration
public class SoapConfig {

    @Bean
    public Endpoint etudiantEndpoint(Bus bus, EtudiantService service) {
        EndpointImpl e = new EndpointImpl(bus, service);
        e.publish("/EtudiantService");//(url)
        return e;
    }

    @Bean
    public Endpoint matiereEndpoint(Bus bus, MatiereService service) {
        EndpointImpl e = new EndpointImpl(bus, service);
        e.publish("/MatiereService");
        return e;
    }

    @Bean
    public Endpoint noteEndpoint(Bus bus, NoteService service) {
        EndpointImpl e = new EndpointImpl(bus, service);
        e.publish("/NoteService");
        return e;
    }
}
