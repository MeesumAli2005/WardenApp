package com.example.warden.ui.guard;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;

import com.example.warden.R;
import com.example.warden.data.mock.MockDataProvider;
import com.example.warden.data.model.Visitor;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class GuardLogEntryFragment extends Fragment {

    private MockDataProvider mockData;
    private boolean isEntryMode = true;
    private View cardConfirmation;
    private MaterialButton btnConfirm;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_guard_log_entry, container, false);
        mockData = MockDataProvider.getInstance();

        cardConfirmation = view.findViewById(R.id.card_confirmation);
        btnConfirm = view.findViewById(R.id.btn_confirm);

        // Toggle entry/exit mode
        MaterialButtonToggleGroup toggleGroup = view.findViewById(R.id.toggle_entry_exit);
        toggleGroup.addOnButtonCheckedListener((group, checkedId, isChecked) -> {
            if (isChecked) {
                isEntryMode = (checkedId == R.id.btn_entry);
                // Hide confirmation card when mode changes
                cardConfirmation.setVisibility(View.GONE);
            }
        });

        // Search field
        TextInputEditText etSearch = view.findViewById(R.id.et_search);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String query = s.toString().trim();
                if (query.length() >= 2) {
                    List<Visitor> results = mockData.searchVisitors(query);
                    if (!results.isEmpty()) {
                        showVisitorConfirmation(view, results.get(0));
                    } else {
                        cardConfirmation.setVisibility(View.GONE);
                    }
                } else {
                    cardConfirmation.setVisibility(View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {}
        });

        return view;
    }

    private void showVisitorConfirmation(View rootView, Visitor visitor) {
        cardConfirmation.setVisibility(View.VISIBLE);

        // Visitor info
        TextView tvAvatar = rootView.findViewById(R.id.tv_avatar);
        TextView tvVisitorName = rootView.findViewById(R.id.tv_visitor_name);
        TextView tvRequestId = rootView.findViewById(R.id.tv_request_id);

        tvAvatar.setText(visitor.getInitials());
        tvVisitorName.setText(visitor.getName());
        tvRequestId.setText(visitor.getRequestId());

        // Detail rows
        View rowTimeWindow = rootView.findViewById(R.id.row_time_window);
        View rowHost = rootView.findViewById(R.id.row_host);
        View rowCurrentTime = rootView.findViewById(R.id.row_current_time);

        String currentTime = new SimpleDateFormat("h:mm a", Locale.getDefault()).format(new Date());

        if (isEntryMode) {
            // Entry mode: show time window, host, current time
            setDetailRow(rowTimeWindow, "Time Window", visitor.getStartTime() + " - " + visitor.getEndTime());
            setDetailRow(rowHost, "Host", visitor.getHostName());
            setDetailRow(rowCurrentTime, "Current Time", currentTime);
            btnConfirm.setText("Confirm Entry");
        } else {
            // Exit mode: show entry time and duration
            String entryTime = visitor.getEntryTime() != null ? visitor.getEntryTime() : "N/A";
            setDetailRow(rowTimeWindow, "Entry Time", entryTime);
            setDetailRow(rowHost, "Duration", entryTime.equals("N/A") ? "N/A" : "In campus");
            setDetailRow(rowCurrentTime, "Exit Time", currentTime);
            btnConfirm.setText("Confirm Exit");
        }

        // Time status indicator
        ImageView ivTimeStatusIcon = rootView.findViewById(R.id.iv_time_status_icon);
        TextView tvTimeStatus = rootView.findViewById(R.id.tv_time_status);

        if ("Approved".equals(visitor.getStatus())) {
            ivTimeStatusIcon.setImageResource(android.R.drawable.ic_input_add);
            ivTimeStatusIcon.setColorFilter(ContextCompat.getColor(requireContext(), R.color.tertiary));
            tvTimeStatus.setText("Within approved time window");
            tvTimeStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.tertiary));
        } else {
            ivTimeStatusIcon.setImageResource(android.R.drawable.ic_dialog_alert);
            ivTimeStatusIcon.setColorFilter(ContextCompat.getColor(requireContext(), R.color.secondary));
            tvTimeStatus.setText("Outside approved time window");
            tvTimeStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.secondary));
        }

        // Confirm button action
        btnConfirm.setOnClickListener(v -> {
            if (isEntryMode) {
                Toast.makeText(getContext(), "Entry logged", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(getContext(), "Exit logged", Toast.LENGTH_SHORT).show();
            }
            cardConfirmation.setVisibility(View.GONE);
        });
    }

    private void setDetailRow(View rowView, String label, String value) {
        TextView tvLabel = rowView.findViewById(R.id.tv_label);
        TextView tvValue = rowView.findViewById(R.id.tv_value);
        tvLabel.setText(label);
        tvValue.setText(value);
    }
}
