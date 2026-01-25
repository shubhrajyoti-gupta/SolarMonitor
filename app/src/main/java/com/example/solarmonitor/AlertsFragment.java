package com.example.solarmonitor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class AlertsFragment extends Fragment {

    private static List<Alert> alertList = new ArrayList<>();
    private RecyclerView recyclerViewAlerts;
    private AlertAdapter alertAdapter;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_alerts, container, false);
        recyclerViewAlerts = view.findViewById(R.id.recyclerViewAlerts);

        alertAdapter = new AlertAdapter(alertList);
        recyclerViewAlerts.setLayoutManager(new LinearLayoutManager(getContext()));
        recyclerViewAlerts.setAdapter(alertAdapter);

        return view;
    }

    public static void addAlert(String title, String message, String color) {
        for (Alert alert : alertList) {
            if (alert.getTitle().equals(title)) {
                return;
            }
        }
        alertList.add(new Alert(title, message, color));
    }

    public static void clearAlerts() {
        alertList.clear();
    }
}