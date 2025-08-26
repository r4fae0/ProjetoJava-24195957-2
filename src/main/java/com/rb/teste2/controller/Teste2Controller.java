package com.rb.teste2.controller;

import com.rb.teste2.model.Teste2Model;
import com.rb.teste2.repository.Teste2Repository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/add")
@RestController
public class Teste2Controller {

    @Autowired
    private Teste2Repository testeRepository;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<Teste2Model> findAll(){
        return testeRepository.findAll();

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Teste2Model save(@RequestBody Teste2Model teste2Model){
        return testeRepository.save(teste2Model);
    }



}
