package com.example.app1;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.*;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText firstNum , secondNum;
    TextView tvAns;
    Button Add , Subtract , Multiply , Divide;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        firstNum=findViewById(R.id.firstNum);
        secondNum=findViewById(R.id.secondNum);
        tvAns=findViewById(R.id.tvAns);
        Add=findViewById(R.id.Add);
        Subtract=findViewById(R.id.Subtract);
        Multiply=findViewById(R.id.Multiply);
        Divide=findViewById(R.id.Divide);

        Add.setOnClickListener(new View.OnClickListener(){
                public void onClick(View v){
                int firstVal ,secondVal, ans;
                firstVal=Integer.parseInt(firstNum.getText().toString());
                secondVal=Integer.parseInt(secondNum.getText().toString());
                ans=firstVal+secondVal;

                tvAns.setText("Answer is: "+ans);
                }
        });
        Subtract.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v) {
                int firstVal, secondVal, ans;
                firstVal = Integer.parseInt(firstNum.getText().toString());
                secondVal = Integer.parseInt(secondNum.getText().toString());
                ans = firstVal - secondVal;

                tvAns.setText("Answer is: " + ans);
            }
        });
        Multiply.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v) {
                int firstVal, secondVal, ans;
                firstVal = Integer.parseInt(firstNum.getText().toString());
                secondVal = Integer.parseInt(secondNum.getText().toString());
                ans = firstVal * secondVal;

                tvAns.setText("Answer is: " + ans);
            }
        });
        Divide.setOnClickListener(new View.OnClickListener(){
            public void onClick(View v) {
                int firstVal, secondVal, ans;
                firstVal = Integer.parseInt(firstNum.getText().toString());
                secondVal = Integer.parseInt(secondNum.getText().toString());
                ans = firstVal / secondVal;

                tvAns.setText("Answer is: " + ans);
            }
        });
    }
}