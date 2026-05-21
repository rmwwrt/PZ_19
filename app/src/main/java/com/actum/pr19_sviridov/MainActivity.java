package com.actum.pr19_sviridov;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    private TextView dateTimeText;

    private final Calendar calendar = Calendar.getInstance();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dateTimeText = findViewById(R.id.dateTimeText);

        Button dateButton = findViewById(R.id.dateButton);
        Button timeButton = findViewById(R.id.timeButton);
        Button customDialogButton = findViewById(R.id.customDialogButton);

        updateDateTimeText();

        dateButton.setOnClickListener(v -> showDateDialog());
        timeButton.setOnClickListener(v -> showTimeDialog());
        customDialogButton.setOnClickListener(v -> showCustomDialog());
    }

    private void updateDateTimeText() {
        SimpleDateFormat format = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
        String formattedDate = format.format(calendar.getTime());
        dateTimeText.setText(getString(R.string.current_date_time, formattedDate));
    }

    private void showDateDialog() {
        DatePickerDialog dateDialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {
                    calendar.set(year, month, dayOfMonth);
                    updateDateTimeText();
                    Toast.makeText(this, "Дата изменена", Toast.LENGTH_SHORT).show();
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dateDialog.show();
    }

    private void showTimeDialog() {
        TimePickerDialog timeDialog = new TimePickerDialog(
                this,
                (view, hourOfDay, minute) -> {
                    calendar.set(Calendar.HOUR_OF_DAY, hourOfDay);
                    calendar.set(Calendar.MINUTE, minute);
                    updateDateTimeText();
                    Toast.makeText(this, "Время изменено", Toast.LENGTH_SHORT).show();
                },
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
        );

        timeDialog.show();
    }

    private void showCustomDialog() {

        AlertDialog.Builder builder = new AlertDialog.Builder(this);

        builder.setTitle("Введите данные");

        final android.view.View dialogView =
                getLayoutInflater().inflate(R.layout.dialog_input, null);

        final EditText input =
                dialogView.findViewById(R.id.inputEditText);

        builder.setView(dialogView);

        builder.setPositiveButton("OK", (dialog, which) -> {

            String userText = input.getText().toString();

            dateTimeText.setText(getString(R.string.dialog_result, userText));
        });

        builder.setNegativeButton("Отмена", null);

        builder.show();
    }
}