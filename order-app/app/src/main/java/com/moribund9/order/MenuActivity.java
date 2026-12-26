package com.moribund9.order;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    private CheckBox checkDish1, checkDish2, checkDish3, checkDish4;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.menu);

        checkDish1 = findViewById(R.id.checkDish1);
        checkDish2 = findViewById(R.id.checkDish2);
        checkDish3 = findViewById(R.id.checkDish3);
        checkDish4 = findViewById(R.id.checkDish4);

        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnCancel = findViewById(R.id.btnCancel);

        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Create an intent to pass data back to OrderActivity
                Intent resultIntent = new Intent();

                // Check which dishes are selected and add their information to the intent
                if (checkDish1.isChecked()) {
                    resultIntent.putExtra("selectedDish", "代糖");
                    resultIntent.putExtra("selectedDishTime", "10分钟");
                } else if (checkDish2.isChecked()) {
                    resultIntent.putExtra("selectedDish", "应急理智浓缩液");
                    resultIntent.putExtra("selectedDishTime", "15分钟");
                } else if (checkDish3.isChecked()) {
                    resultIntent.putExtra("selectedDish", "至纯源石");
                    resultIntent.putExtra("selectedDishTime", "15分钟");
                } else if (checkDish4.isChecked()) {
                    resultIntent.putExtra("selectedDish", "晶体电子单元");
                    resultIntent.putExtra("selectedDishTime", "15分钟");
                }

                // Set the result code and data
                setResult(RESULT_OK, resultIntent);

                // Finish the activity and return to OrderActivity
                finish();
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Handle the cancel button click event

                // Finish the activity and return to OrderActivity
                finish();
            }
        });
    }
}
