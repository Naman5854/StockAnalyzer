package com.naman.stockanalyzer.service;
import com.fasterxml.jackson.databind.util.JSONPObject;
import com.naman.stockanalyzer.utils.Forecaster;
import com.naman.stockanalyzer.utils.Indicators;
import org.springframework.stereotype.Service;
import org.json.JSONObject;
import org.json.JSONException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.*;
import java.io.BufferedReader;
import java.io.InputStreamReader;
@Service
public class StockService {
    private final String API_KEY="24SZH6MYX9VOYS1C";
    public Map<String,Double> fetchDailyPrices(String symbol){
        Map<String,Double> prices=new TreeMap<>(Collections.reverseOrder());
        try{
            String url="https://www.alphavantage.co/query?function=TIME_SERIES_DAILY&symbol="+symbol+"&apikey="+API_KEY;
            HttpURLConnection conn=(HttpURLConnection) new URL(url).openConnection();
            conn.setRequestMethod("GET");

            BufferedReader in=new BufferedReader(new InputStreamReader(conn.getInputStream()));
            StringBuilder content=new StringBuilder();
            String line;
            while((line=in.readLine())!=null)
                content.append(line);
            in.close();

            JSONObject json = new JSONObject(content.toString());

            if (!json.has("Time Series (Daily)")) {
                System.out.println("Response does not contain 'Time Series (Daily)'. Full response:");
                System.out.println(json.toString(2));
                return prices;
            }

            JSONObject timeSeries = json.getJSONObject("Time Series (Daily)");


            for(String date:timeSeries.keySet()){
                double close=timeSeries.getJSONObject(date).getDouble("4. close");
                prices.put(date,close);
            }
        }  catch(Exception e){
            e.printStackTrace();
        }
        return prices;
    }
    public Map<String,Object> getStockAnalysis(String symbol){
        Map<String,Double>pricesMap=fetchDailyPrices(symbol);
        List<Double> prices=new ArrayList<>(pricesMap.values());

        Map<String,Object> result=new HashMap<>();
        result.put("prices",pricesMap);
        result.put("sma", Indicators.calculateSMA(prices,14));
        result.put("ema",Indicators.calculateEMA(prices,14));
        result.put("rsi",Indicators.calculateRSI(prices,14));
        result.put("predicted", Forecaster.predictNextPrice(prices));

        return result;
    }
}

