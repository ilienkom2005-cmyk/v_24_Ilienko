package com.example.ilienko_v_24;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class SessionManager extends AppCompatActivity {

    private EditText etUsername;
    private EditText etPassword;
    private Button btnRegister;
    private Button btnLogin;

    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        etUsername = findViewById(R.id.editTextUsername);
        etPassword = findViewById(R.id.editTextPassword);
        btnRegister = findViewById(R.id.buttonRegister);
        btnLogin = findViewById(R.id.buttonLogin);

        btnRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLoginOrRegister();
            }
        });

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performLoginOrRegister();
            }
        });
    }

    private void performLoginOrRegister() {
        String username = etUsername.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        if (username.isEmpty() || password.isEmpty()) {
            Toast.makeText(SessionManager.this, "Заполните имя и пароль", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean isUserExistsOrCreated = dbHelper.addUser(username, password);
        boolean isValid = isUserExistsOrCreated || dbHelper.checkLogin(username, password);

        if (isValid) {
            Intent intent = new Intent(SessionManager.this, PersonalData.class);
            intent.putExtra("USER_NAME", username);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(SessionManager.this, "Ошибка обработки данных", Toast.LENGTH_SHORT).show();
        }
    }
}