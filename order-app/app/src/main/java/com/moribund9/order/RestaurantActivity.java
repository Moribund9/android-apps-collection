// RestaurantActivity.java
package com.moribund9.order;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import androidx.appcompat.app.AppCompatActivity;

public class RestaurantActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.restaurant);

        // 获取控件实例
        CheckBox checkboxOption1 = findViewById(R.id.checkboxOption1);
        CheckBox checkboxOption2 = findViewById(R.id.checkboxOption2);
        CheckBox checkboxOption3 = findViewById(R.id.checkboxOption3);
        Button btnConfirm = findViewById(R.id.btnConfirm);
        Button btnBackToOrder = findViewById(R.id.btnBackToOrder);

        // 为确认按钮设置点击事件
        btnConfirm.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 处理确认按钮的逻辑
                String selectedRestaurant = "";
                if (checkboxOption1.isChecked()) {
                    selectedRestaurant = "饭店1";
                } else if (checkboxOption2.isChecked()) {
                    selectedRestaurant = "饭店2";
                } else if (checkboxOption3.isChecked()) {
                    selectedRestaurant = "饭店3";
                }

                // 创建Intent，将选中的饭店名传递回OrderActivity
                Intent resultIntent = new Intent();
                resultIntent.putExtra("selectedRestaurant", selectedRestaurant);

                // 设置结果码为RESULT_OK，表示操作成功
                setResult(RESULT_OK, resultIntent);

                // 关闭当前Activity，返回到OrderActivity
                finish();
            }
        });

        // 为返回按钮设置点击事件
        btnBackToOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 返回到OrderActivity页面
                finish();
            }
        });
    }
}
