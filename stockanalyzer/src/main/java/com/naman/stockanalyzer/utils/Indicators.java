package com.naman.stockanalyzer.utils;
import java.util.*;

public class Indicators {
    public static List<Double> calculateSMA(List<Double> prices,int period){
        List<Double> sma=new ArrayList<>();
        for(int i=0;i<=prices.size()-period;i++){
            double sum=0;
            for(int j=i;j<i+period;j++){
                sum+=prices.get(j);
            }
            sma.add(sum/period);
        }
        return sma;
    }
    public static List<Double> calculateEMA(List<Double>prices,int period){
        List<Double> ema=new ArrayList<>();
        double multiplier=2.0/(period+1);
        double emaPrev=prices.get(0);
        ema.add(emaPrev);
        for(int i=1;i<prices.size();i++){
            double emaCurrent=(prices.get(i)-emaPrev)*multiplier+emaPrev;
            ema.add(emaCurrent);
            emaPrev=emaCurrent;
        }
        return ema;
    }
    public static List<Double> calculateRSI(List<Double> prices,int period){
        List<Double> rsi=new ArrayList<>();
        for(int i=period;i<prices.size();i++){
            double gain=0,loss=0;
            for(int j=i-period+1;j<=i;j++){
                double change=prices.get(j)-prices.get(j-1);
                if(change>0){
                    gain+=change;
                }
                else{
                    loss-=change;
                }
            }
            double rs=(loss==0) ? 100:gain/loss;
            rsi.add(100-(100/(1+rs)));
        }
        return rsi;
    }
}
