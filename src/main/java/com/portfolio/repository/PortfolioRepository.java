package com.portfolio.repository;

import com.portfolio.model.Investment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PortfolioRepository extends JpaRepository<Investment,Long>{
}