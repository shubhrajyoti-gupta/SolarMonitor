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

    // 🔑 REPLACE THESE WITH YOUR ACTUAL THINGSPEAK CREDENTIALS
    private static final String CHANNEL_ID = "3067974"; // e.g. "987654"
    private static final String READ_API_KEY = "USGMOAMYAUDNQOW3"; // e.g. "ABCDEFGHIJKLM1234567890"

    // ✅ CORRECT URL FORMAT — NO SPACES!
    private static final String URL = "https://api.thingspeak.com/channels/" + CHANNEL_ID + "/feeds/last.json?api_key=" + READ_API_KEY;

    private TextView tvPanelVoltage, tvPanelCurrent, tvPanelPower, tvPanelEnergy;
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
        tvPanelCurrent = view.findViewById(R.id.tvPanelCurrent);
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

                    // 🔍 DETAILED ERROR LOGGING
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
            // 🚨 CHECK IF FIELDS ARE "-1" → MEANS NO DATA OR INVALID KEY
            String f1 = response.optString("field1", "N/A");
            String f2 = response.optString("field2", "N/A");
            String f3 = response.optString("field3", "N/A");
            String f4 = response.optString("field4", "N/A");
            String f5 = response.optString("field5", "N/A");
            String f6 = response.optString("field6", "N/A");
            String f7 = response.optString("field7", "N/A");
            String f8 = response.optString("field8", "N/A");

            // 🚨 DEBUG: Log raw values
            Log.d("ThingSpeak", "Field1: " + f1 + ", Field8: " + f8);

            // If any field is "-1", show warning
            if ("-1".equals(f1) || "-1".equals(f8)) {
                Toast.makeText(getContext(), "⚠️ ThingSpeak returned -1. Check ESP32 or API Key.", Toast.LENGTH_LONG).show();
            }

            // ✅ UPDATE UI
            tvPanelVoltage.setText(f1 + " V");
            tvPanelCurrent.setText(f2 + " A");
            tvPanelPower.setText(f3 + " W");
            tvPanelEnergy.setText(f4 + " Wh");

            tvBatteryVoltage.setText(f5 + " V");
            tvBatteryPercentage.setText(f6 + " %");

            tvLoadCurrent.setText(f7 + " A");
            tvLoadPower.setText(f8 + " W");

        } catch (Exception e) {
            Toast.makeText(getContext(), "Error parsing data", Toast.LENGTH_SHORT).show();
            Log.e("ThingSpeak", "Parse Error", e);
        }
    }
}