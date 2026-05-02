package com.klef.fsad.exam.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Transport;
import com.klef.fsad.exam.service.TransportService;

@RestController
@RequestMapping("/transport")
public class TransportController 
{
    @Autowired
    private TransportService service;

    @PostMapping("/add")
    public String addTransport(@RequestBody Transport t) 
    {
        if(t.getTransportId() == null) 
        {
            return "Transport ID must not be null";
        }

        service.addTransport(t);
        return "Transport added successfully";
    }

    @DeleteMapping("/delete/{id}")
    public String deleteTransport(@PathVariable Integer id) 
    {
        return service.deleteTransport(id);
    }
}