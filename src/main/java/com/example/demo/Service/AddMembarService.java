package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Repository.AddMembarRepository;

@Service
public class AddMembarService {
    @Autowired
    private AddMembarRepository addMembarRepository;
    
    public void addMembar(com.example.demo.Entity.AddMembar addMembar) {
        addMembarRepository.save(addMembar);
    }
}
