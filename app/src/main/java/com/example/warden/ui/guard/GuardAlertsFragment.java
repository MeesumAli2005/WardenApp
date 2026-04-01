package com.example.warden.ui.guard;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.warden.R;
import com.example.warden.data.mock.MockDataProvider;
import com.example.warden.data.model.Visitor;
import com.example.warden.ui.adapter.AlertAdapter;

import java.util.List;

public class GuardAlertsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_guard_alerts, container, false);
        MockDataProvider mockData = MockDataProvider.getInstance();

        // Get overstaying visitors
        List<Visitor> overstayingVisitors = mockData.getOverstayingVisitors();

        // Set overstay count text
        TextView tvOverstayCount = view.findViewById(R.id.tv_overstay_count);
        tvOverstayCount.setText(String.format("%d visitor(s) overstaying", overstayingVisitors.size()));

        // Set up RecyclerView
        RecyclerView rvAlerts = view.findViewById(R.id.rv_alerts);
        rvAlerts.setLayoutManager(new LinearLayoutManager(getContext()));

        AlertAdapter adapter = new AlertAdapter(overstayingVisitors, new AlertAdapter.OnAlertActionListener() {
            @Override
            public void onContactHost(Visitor visitor) {
                Toast.makeText(getContext(), "Contacting host: " + visitor.getHostName(), Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onLogExit(Visitor visitor) {
                Toast.makeText(getContext(), "Exit logged", Toast.LENGTH_SHORT).show();
            }
        });
        rvAlerts.setAdapter(adapter);

        return view;
    }
}
