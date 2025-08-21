package com.example.loginpage.Activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.loginpage.R;

public class MainActivity extends AppCompatActivity {

EditText et_Email, et_Password;
Button btn_Login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        et_Email = findViewById(R.id.et_Email);
        et_Password = findViewById(R.id.et_Password);
        btn_Login = findViewById(R.id.btn_Login);


       btn_Login.setOnClickListener(view ->{
                   String Email = et_Email.getText().toString();
                   String Password = et_Password.getText().toString();

if(Email.isEmpty() || Password.isEmpty()){
    Toast.makeText(this,"All fields are required",Toast.LENGTH_LONG ).show();
}
else{
    Intent intent = new Intent(MainActivity.this, RegisterActivity.class);
    startActivity(intent);
}

               }
               );

    }
}