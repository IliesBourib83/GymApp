package com.example.gymapp;

import static com.example.gymapp.TrainingActivity.TRAINING_KEY;

import android.app.AlertDialog;
import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class PlanDetailsDialog extends DialogFragment {
    public interface PassPlanInterface{
        void getPlan(Plan plan);
    }

    private PassPlanInterface passPlanInterface;
    private TextView txtName;
    private Button btnCancel, btnAdd;
    private Spinner spinnerDay;
    private EditText edtTxtMinutes;

    @NonNull
    @Override
    public Dialog onCreateDialog(@Nullable Bundle savedInstanceState) {
        View view = getActivity().getLayoutInflater().inflate(R.layout.dialog_plan_details, null);
        initViews(view);

        AlertDialog.Builder builder = new AlertDialog.Builder(getActivity())
                .setView(view)
                .setTitle("Details angeben");

        Bundle bundle = getArguments();

        if (null != bundle)  {
            Training training = bundle.getParcelable(TRAINING_KEY);
            if (training != null) {
                txtName.setText(training.getName());
                btnCancel.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        dismiss();
                    }
                });
                btnAdd.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        String day = spinnerDay.getSelectedItem().toString();
                        int minutes = Integer.valueOf(edtTxtMinutes.getText().toString());
                        Plan plan = new Plan(training, minutes, day, false);
                        try {
                            passPlanInterface = (PassPlanInterface) getActivity();
                            passPlanInterface.getPlan(plan);
                        } catch (ClassCastException e) {
                            e.printStackTrace();
                            dismiss();
                        }

                    }
                });
            }
        }

        return builder.create();
    }

    private void initViews(View view) {
        txtName = view.findViewById(R.id.txtName);
        btnAdd = view.findViewById(R.id.btnAdd);
        btnCancel = view.findViewById(R.id.btnCancel);
        edtTxtMinutes = view.findViewById(R.id.edtTxtMinutes);
        spinnerDay = view.findViewById(R.id.spinnerDays);

    }
}
