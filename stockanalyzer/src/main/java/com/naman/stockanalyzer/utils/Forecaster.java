package com.naman.stockanalyzer.utils;
import java.util.List;

public class Forecaster {
    public static double predictNextPrice(List<Double> prices){
        int n=prices.size();
        double sumX=0,sumY=0,sumXY=0,sumX2=0;
        for(int i=0;i<n;i++){
            sumX+=i;
            sumY+=prices.get(i);
            sumXY+=i*prices.get(i);
            sumX2+=i*i;
        }
        double slope=(n*sumXY -sumX*sumY)/(n*sumX2-sumX*sumX);
        double intercept=(sumY-slope *sumX)/n;

        return slope*n+intercept;
    }
}
