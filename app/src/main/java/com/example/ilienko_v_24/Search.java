package com.example.ilienko_v_24;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton; // <-- Важно! Импорт CompoundButton
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

public class Search extends AppCompatActivity {

    private Switch switchLowRise;
    private Switch switchModern;
    private Switch switchBrick;
    private Button btnResetSettings;
    private Toolbar toolbar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        switchLowRise = findViewById(R.id.switch_low_rise);
        switchModern = findViewById(R.id.switch_modern);
        switchBrick = findViewById(R.id.switch_brick);
        btnResetSettings = findViewById(R.id.btn_reset_settings);
        toolbar = findViewById(R.id.toolbar);

        if (toolbar != null) {
            toolbar.setNavigationOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    finish();
                }
            });
        }

        CompoundButton.OnCheckedChangeListener switchListener = new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                String message = "";
                if (isChecked) {
                    message = "Выбрано отображение ";
                } else {
                    message = "Отменено отображение ";
                }

                if (buttonView.getId() == R.id.switch_low_rise) {
                    message += "малоэтажных строений";
                } else if (buttonView.getId() == R.id.switch_modern) {
                    message += "современных высоток";
                } else if (buttonView.getId() == R.id.switch_brick) {
                    message += "кирпичных строений";
                }

                Toast.makeText(Search.this, message, Toast.LENGTH_SHORT).show();
            }
        };

        switchLowRise.setOnCheckedChangeListener(switchListener);
        switchModern.setOnCheckedChangeListener(switchListener);
        switchBrick.setOnCheckedChangeListener(switchListener);

        btnResetSettings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                switchLowRise.setChecked(false);
                switchModern.setChecked(false);
                switchBrick.setChecked(false);

                Toast.makeText(Search.this, "Настройки сброшены", Toast.LENGTH_SHORT).show();
            }
        });
    }
}