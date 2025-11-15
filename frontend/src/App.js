import React, { useState } from "react";
import axios from "axios";
import './App.css';
import {
    LineChart, Line, XAxis, YAxis, CartesianGrid, Tooltip, ResponsiveContainer
} from "recharts";

function App() {
    const [symbol, setSymbol] = useState("");
    const [data, setData] = useState(null);

    const fetchStockData = async () => {
        try {
            const res = await axios.get(`http://localhost:8080/api/stocks/analysis/${symbol}`);
            console.log("API Response:", res.data);
            setData(res.data);
        } catch (error) {
            console.error("Error fetching data:", error);
        }
    };

    // Convert object {date: price} to array [{date, price}]
    const chartData = data?.prices
        ? Object.entries(data.prices).map(([date, price]) => ({ date, price }))
        : [];

    return (
        <div className="App">
            <h1>📈 Smart Stock Market Analyzer</h1>
            <input
                type="text"
                placeholder="Enter Stock Symbol (e.g., TCS.BSE)"
                value={symbol}
                onChange={(e) => setSymbol(e.target.value)}
            />
            <button onClick={fetchStockData}>Analyze</button>

            {data && (
                <>
                    <div className="results">
                        <h3>🔮 Predicted Price: ₹{data.predicted?.toFixed(2) || "N/A"}</h3>
                        <p>📊 SMA: {data.sma?.length ? data.sma.slice(-1)[0].toFixed(2) : "N/A"}</p>
                        <p>📊 EMA: {data.ema?.length ? data.ema.slice(-1)[0].toFixed(2) : "N/A"}</p>
                        <p>📊 RSI: {data.rsi?.length ? data.rsi.slice(-1)[0].toFixed(2) : "N/A"}</p>
                    </div>

                    <div style={{ width: "100%", height: 300 }}>
                        <ResponsiveContainer>
                            <LineChart data={chartData}>
                                <CartesianGrid strokeDasharray="3 3" />
                                <XAxis dataKey="date" hide />
                                <YAxis domain={["auto", "auto"]} />
                                <Tooltip />
                                <Line type="monotone" dataKey="price" stroke="#8884d8" dot={false} />
                            </LineChart>
                        </ResponsiveContainer>
                    </div>
                </>
            )}
        </div>
    );
}

export default App;
