package com.example.solarmonitor;

import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;

public class GraphsFragment extends Fragment {

    // 🔑 REPLACE THESE WITH YOUR ACTUAL THINGSPEAK CREDENTIALS
    private static final String CHANNEL_ID = "3067974"; // e.g. "987654"
    private static final String READ_API_KEY = "USGMOAMYAUDNQOW3"; // e.g. "ABCDEFGHIJKLM1234567890"

    private ImageView[] imageViews = new ImageView[8];

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_graphs, container, false);

        // Initialize all ImageViews
        imageViews[0] = view.findViewById(R.id.ivGraph1);
        imageViews[1] = view.findViewById(R.id.ivGraph2);
        imageViews[2] = view.findViewById(R.id.ivGraph3);
        imageViews[3] = view.findViewById(R.id.ivGraph4);
        imageViews[4] = view.findViewById(R.id.ivGraph5);
        imageViews[5] = view.findViewById(R.id.ivGraph6);
        imageViews[6] = view.findViewById(R.id.ivGraph7);
        imageViews[7] = view.findViewById(R.id.ivGraph8);

        loadGraphs();
        return view;
    }

    private void loadGraphs() {
        for (int i = 0; i < 8; i++) {
            final int fieldNumber = i + 1;
            final String url = buildGraphUrl(fieldNumber);

            // Log URL for debugging
            Log.d("ThingSpeakGraph", "Loading graph for Field " + fieldNumber + ": " + url);

            Glide.with(this)
                    .load(url)
                    .diskCacheStrategy(DiskCacheStrategy.NONE) // Disable cache for fresh data
                    .skipMemoryCache(true)
                    .placeholder(R.drawable.ic_show_chart) // Show placeholder while loading
                    .error(R.drawable.ic_show_chart)       // Show placeholder if error
                    .into(imageViews[i]);
        }
    }

    private String buildGraphUrl(int fieldNumber) {
        return "https://thingspeak.com/channels/" + CHANNEL_ID + "/charts/" + fieldNumber +
                "?api_key=" + READ_API_KEY +
                "&width=400&height=200&days=2&dynamic=true";
    }

    @Override
    public void onResume() {
        super.onResume();
        loadGraphs(); // Refresh graphs when tab is opened
    }
}