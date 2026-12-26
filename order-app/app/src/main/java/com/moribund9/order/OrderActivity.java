package com.moribund9.order;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

public class OrderActivity extends AppCompatActivity {

    private TextView txtSelectedRestaurant;
    private TextView txtSelectedDish;
    private TextView txtSelectedDishTime;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.order);

        // 获取界面元素实例
        txtSelectedRestaurant = findViewById(R.id.txtSelectedRestaurant);
        txtSelectedDish = findViewById(R.id.txtSelectedDish);
        txtSelectedDishTime = findViewById(R.id.txtSelectedDishTime);

        // 设置选择饭店按钮的点击事件
        Button btnSelectRestaurant = findViewById(R.id.btnSelectRestaurant);
        btnSelectRestaurant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 启动RestaurantActivity并等待结果
                startActivityForResult(new Intent(OrderActivity.this, RestaurantActivity.class), 1);
            }
        });

        // 选择菜品按钮的点击事件
        Button btnSelectDish = findViewById(R.id.btnSelectDish);
        btnSelectDish.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 获取当前选择的饭店名
                String selectedRestaurant = txtSelectedRestaurant.getText().toString();

                // 启动MenuActivity并传递饭店名
                Intent menuIntent = new Intent(OrderActivity.this, MenuActivity.class);
                menuIntent.putExtra("selectedRestaurant", selectedRestaurant);
                startActivityForResult(menuIntent, 2); // 使用 startActivityForResult 以获取菜品选择结果
            }
        });
    }

    // 处理从其他Activity返回的结果
    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        // 判断请求码和结果码
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            // 获取从RestaurantActivity返回的饭店名
            String selectedRestaurant = data.getStringExtra("selectedRestaurant");

            // 在界面上显示勾选的饭店名
            txtSelectedRestaurant.setText("选择的饭店：" + selectedRestaurant);
        } else if (requestCode == 2 && resultCode == RESULT_OK && data != null) {
            // 获取从MenuActivity返回的菜品信息
            String selectedDish = data.getStringExtra("selectedDish");
            int selectedDishTime = data.getIntExtra("selectedDishTime", 0);

            // 在界面上显示勾选的菜品信息和所需时间
            txtSelectedDish.setText("选择的菜品：" + selectedDish);
            txtSelectedDishTime.setText("所需时间：" + selectedDishTime + "分钟");
        }
    }
}

