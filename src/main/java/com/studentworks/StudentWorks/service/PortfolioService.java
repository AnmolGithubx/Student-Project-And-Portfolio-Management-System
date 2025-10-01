package com.studentworks.StudentWorks.service;

import java.util.List;

import com.studentworks.StudentWorks.model.Portfolio;

public interface PortfolioService
{
    public String AddPortfolio(Portfolio portfolio);
    public List<Portfolio> ViewAllPortfolios();
    public Portfolio GetPortfolioByID(int portfolioid);


}
