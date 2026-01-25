package com.example.solarmonitor;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.fragment.app.Fragment;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

public class AnalyticsFragment extends Fragment {

    // 🔑 REPLACE WITH YOUR KEYS
    private static final String CHANNEL_ID = "3067974";
    private static final String READ_API_KEY = "USGMOAMYAUDNQOW3";
    private static final String URL = "https://api.thingspeak.com/channels/" + CHANNEL_ID + "/feeds/last.json?api_key=" + READ_API_KEY;

    private TextView tvPanelVoltage, tvPanelPower, tvPanelEnergy;
    private TextView tvBatteryVoltage, tvBatteryPercentage;
    private TextView tvLoadCurrent, tvLoadPower;
    private SwipeRefreshLayout swipeRefresh;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_analytics, container, false);
        initViews(view);
        setupSwipeRefresh(view);
        fetchData();
        return view;
    }

    private void initViews(View view) {
        tvPanelVoltage = view.findViewById(R.id.tvPanelVoltage);
        tvPanelPower = view.findViewById(R.id.tvPanelPower);
        tvPanelEnergy = view.findViewById(R.id.tvPanelEnergy);

        tvBatteryVoltage = view.findViewById(R.id.tvBatteryVoltage);
        tvBatteryPercentage = view.findViewById(R.id.tvBatteryPercentage);

        tvLoadCurrent = view.findViewById(R.id.tvLoadCurrent);
        tvLoadPower = view.findViewById(R.id.tvLoadPower);

        swipeRefresh = view.findViewById(R.id.swipeRefresh);
    }

    private void setupSwipeRefresh(View view) {
        swipeRefresh = view.findViewById(R.id.swipeRefresh);
        swipeRefresh.setOnRefreshListener(this::fetchData);
    }

    private void fetchData() {
        swipeRefresh.setRefreshing(true);

        RequestQueue queue = Volley.newRequestQueue(requireContext());
        JsonObjectRequest request = new JsonObjectRequest(Request.Method.GET, URL, null,
                response -> {
                    swipeRefresh.setRefreshing(false);
                    Log.d("ThingSpeak", "Raw Response: " + response.toString());
                    parseData(response);
                },
                error -> {
                    swipeRefresh.setRefreshing(false);
                    Toast.makeText(getContext(), "❌ Failed to load data", Toast.LENGTH_SHORT).show();

                    if (error.networkResponse != null) {
                        Log.e("ThingSpeak", "HTTP Status: " + error.networkResponse.statusCode);
                        Log.e("ThingSpeak", "Error Response: " + new String(error.networkResponse.data));
                    } else {
                        Log.e("ThingSpeak", "Network Error: " + error.getMessage());
                    }
                });

        queue.add(request);
    }

    private void parseData(JSONObject response) {
        try {
            String f1 = response.optString("field1", "N/A");
            String f3 = response.optString("field3", "N/A");
            String f4 = response.optString("field4", "N/A");
            String f5 = response.optString("field5", "N/A");
            String f6 = response.optString("field6", "N/A");
            String f7 = response.optString("field7", "N/A");
            String f8 = response.optString("field8", "N/A");

            Log.d("ThingSpeak", "Field5: " + f5 + ", Field6: " + f6 + ", Field7: " + f7);

            // ✅ UPDATE UI
            tvPanelVoltage.setText(f1 + " V");
            tvPanelPower.setText(f3 + " W");
            tvPanelEnergy.setText(f4 + " Wh");

            tvBatteryVoltage.setText(f5 + " °C");
            tvBatteryPercentage.setText(f6 + " %");

            tvLoadCurrent.setText(f7 + " A");
            tvLoadPower.setText(f8 + " W");

            // ✅ ALERT LOGIC — Add after setting UI values

            // Parse values as numbers
            double batteryTemp = safeParseDouble(f5, -1);
            double batteryPercent = safeParseDouble(f6, -1);
            double loadCurrent = safeParseDouble(f7, -1);

            // 1. High Temperature Alert (>55°C)
            if (batteryTemp > 55) {
                AlertsFragment.addAlert(
                        "🔥 High Temperature Alert",
                        "Battery temperature exceeded 55°C. Risk of damage!",
                        "#E53935"
                );
            }

            // 2. Low Battery Alert
            if (batteryPercent < 40) {
                if (loadCurrent < 0.01) { // No load
                    AlertsFragment.addAlert(
                            "⚠️ Low Battery",
                            "Battery level below 40%. No load detected.",
                            "#FDD835"
                    );
                } else { // Load is ON
                    AlertsFragment.addAlert(
                            "🔌 Turn Off Non-Essential Loads",
                            "Battery level below 40% with active load. Conserve power!",
                            "#FB8C00"
                    );
                }
            }

        } catch (Exception e) {
            Toast.makeText(getContext(), "Error parsing data", Toast.LENGTH_SHORT).show();
            Log.e("ThingSpeak", "Parse Error", e);
        }
    }

    private double safeParseDouble(String str, double defaultValue) {
        if (str == null || "N/A".equals(str)) return defaultValue;
        try {
            return Double.parseDouble(str);
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}