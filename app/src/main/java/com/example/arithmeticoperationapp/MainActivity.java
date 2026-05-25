package com.example.arithmeticoperationapp;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }
    public void Add (View v){
        EditText txt1,txt2;
        txt1=findViewById(R.id.num1);
        txt2=findViewById(R.id.num2);
        float num1,num2;
        num1=Float.parseFloat(txt1.getText().toString());
        num2=Float.parseFloat(txt2.getText().toString());
        TextView add=findViewById(R.id.ans);
        add.setText(""+(num1+num2));
        Toast.makeText(this, ""+(num1+num2), Toast.LENGTH_SHORT).show();
    }
    public void Minus (View v){
        EditText txt1,txt2;
        txt1=findViewById(R.id.num1);
        txt2=findViewById(R.id.num2);
        float num1,num2;
        num1=Float.parseFloat(txt1.getText().toString());
        num2=Float.parseFloat(txt2.getText().toString());
        TextView add=findViewById(R.id.ans);
        add.setText(""+(num1-num2));
        Toast.makeText(this, ""+(num1-num2), Toast.LENGTH_SHORT).show();
    }
    public void Multiply (View v){
        EditText txt1,txt2;
        txt1=findViewById(R.id.num1);
        txt2=findViewById(R.id.num2);
        float num1,num2;
        num1=Float.parseFloat(txt1.getText().toString());
        num2=Float.parseFloat(txt2.getText().toString());
        TextView add=findViewById(R.id.ans);
        add.setText(""+(num1*num2));
        Toast.makeText(this, ""+(num1*num2), Toast.LENGTH_SHORT).show();
    }
    public void Divide (View v){
        EditText txt1,txt2;
        txt1=findViewById(R.id.num1);
        txt2=findViewById(R.id.num2);
        float num1,num2;
        num1=Float.parseFloat(txt1.getText().toString());
        num2=Float.parseFloat(txt2.getText().toString());
        TextView add=findViewById(R.id.ans);
        add.setText(""+(num1/num2));
        Toast.makeText(this, ""+(num1/num2), Toast.LENGTH_SHORT).show();
    }

}