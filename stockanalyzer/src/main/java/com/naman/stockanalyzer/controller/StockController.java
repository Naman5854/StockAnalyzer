package com.naman.stockanalyzer.controller;
import com.naman.stockanalyzer.service.StockService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/stocks")
@CrossOrigin
public class StockController {
    //http://localhost:8080/api/stocks/TCS.BSE
    //http://localhost:8080/api/stocks/analysis/TCS.BSE
    @Autowired
    private StockService stockService;

    @GetMapping("/{symbol}")
    public Map<String,Double> getPrices(@PathVariable String symbol){
        return stockService.fetchDailyPrices(symbol);
    }
    @GetMapping("/analysis/{symbol}")
    public Map<String,Object> getAnalysis(@PathVariable String symbol){
        return stockService.getStockAnalysis(symbol);
    }
}
