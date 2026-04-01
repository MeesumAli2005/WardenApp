package com.example.warden.ui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.warden.R;
import com.example.warden.data.model.Visitor;

import java.util.List;

public class AlertAdapter extends RecyclerView.Adapter<AlertAdapter.ViewHolder> {

    private final List<Visitor> overstayingVisitors;
    private final OnAlertActionListener listener;

    public interface OnAlertActionListener {
        void onContactHost(Visitor visitor);
        void onLogExit(Visitor visitor);
    }

    public AlertAdapter(List<Visitor> overstayingVisitors, OnAlertActionListener listener) {
        this.overstayingVisitors = overstayingVisitors;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_alert, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Visitor visitor = overstayingVisitors.get(position);

        holder.tvVisitorName.setText(visitor.getName());
        holder.tvHostInfo.setText("Host: " + visitor.getHostName());
        holder.tvDepartureTime.setText("Approved departure: " + visitor.getEndTime());
        holder.tvOverstayDuration.setText("Overstay: 45min");

        holder.btnContactHost.setOnClickListener(v -> {
            if (listener != null) {
                listener.onContactHost(visitor);
            }
        });

        holder.btnLogExit.setOnClickListener(v -> {
            if (listener != null) {
                listener.onLogExit(visitor);
            }
        });
    }

    @Override
    public int getItemCount() {
        return overstayingVisitors != null ? overstayingVisitors.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvVisitorName;
        final TextView tvHostInfo;
        final TextView tvDepartureTime;
        final TextView tvOverstayDuration;
        final Button btnContactHost;
        final Button btnLogExit;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvVisitorName = itemView.findViewById(R.id.tv_visitor_name);
            tvHostInfo = itemView.findViewById(R.id.tv_host_info);
            tvDepartureTime = itemView.findViewById(R.id.tv_departure_time);
            tvOverstayDuration = itemView.findViewById(R.id.tv_overstay_duration);
            btnContactHost = itemView.findViewById(R.id.btn_contact_host);
            btnLogExit = itemView.findViewById(R.id.btn_log_exit);
        }
    }
}
