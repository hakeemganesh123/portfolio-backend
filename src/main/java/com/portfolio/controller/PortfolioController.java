package com.portfolio.controller;

import com.portfolio.model.Investment;
import com.portfolio.service.PortfolioService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/portfolio")
@CrossOrigin(origins="*")
public class PortfolioController {

    private final PortfolioService service;

    public PortfolioController(PortfolioService service){
        this.service = service;
    }

    @PostMapping
    public Investment add(@RequestBody Investment investment){
    	    System.out.print("Controller");
        return service.addInvestment(investment);
    }

    @GetMapping
    public List<Investment> getAll(){
        return service.getAll();
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id){
        service.delete(id);
    }
}