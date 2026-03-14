package com.portfolio.service;

import com.portfolio.model.Investment;
import com.portfolio.repository.PortfolioRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PortfolioService {

    private final PortfolioRepository repository;

    public PortfolioService(PortfolioRepository repository){
        this.repository = repository;
    }

    public Investment addInvestment(Investment investment){
    	    System.out.print("Service");
        return repository.save(investment);
    }

    public List<Investment> getAll(){
        return repository.findAll();
    }

    public void delete(Long id){
        repository.deleteById(id);
    }
}