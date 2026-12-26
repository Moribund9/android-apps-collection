//package com.moribund9.shopping;
//
//import android.content.Intent;
//import android.os.Bundle;
//import android.widget.TableLayout;
//import android.widget.TableRow;
//import android.widget.TextView;
//
//import androidx.appcompat.app.AppCompatActivity;
//
//import java.util.ArrayList;
//import java.util.List;
//
//public class ShoppingCartActivity extends AppCompatActivity {
//
//    private List<Product> cartItems;
//    private TableLayout cartTableLayout;
//    private TextView textViewCartTotal;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.shopping_cart);
//
//        cartItems = new ArrayList<>();
//
//
//        // 获取传递的购物车信息
//        Intent intent = getIntent();
//        if (intent != null && intent.hasExtra("cartItems")) {
//            cartItems = intent.getParcelableArrayListExtra("cartItems"
//        }
//        cartTableLayout = findViewById(R.id.cartTableLayout);
//        textViewCartTotal = findViewById(R.id.textViewCartTotal);
//
//        // 初始化购物车商品项
//        for (Product product : ShoppingActivity.productList) {
//            cartItems.add(new Product(product.getName(), product.getPrice(), 0, 0.0));
//        }
//
//        updateCartUI();
//
//        // 在这里你可以添加其他购物车相关的逻辑
//    }
//
//    // 更新购物车界面显示
//    private void updateCartUI() {
//        cartTableLayout.removeAllViews();
//
//        double cartTotal = 0.0;
//
//        for (Product product : cartItems) {
//            TableRow row = new TableRow(this);
//
//            TextView nameTextView = new TextView(this);
//            nameTextView.setText(product.getName());
//            nameTextView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 2f));
//            nameTextView.setGravity(android.view.Gravity.CENTER);
//
//            TextView priceTextView = new TextView(this);
//            priceTextView.setText("$" + String.format("%.2f", product.getPrice()));
//            priceTextView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 1f));
//            priceTextView.setGravity(android.view.Gravity.CENTER);
//
//            TextView quantityTextView = new TextView(this);
//            quantityTextView.setText(String.valueOf(product.getQuantity()));
//            quantityTextView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 2f));
//            quantityTextView.setGravity(android.view.Gravity.CENTER);
//
//            TextView totalTextView = new TextView(this);
//            totalTextView.setText("$" + String.format("%.2f", product.getTotal()));
//            totalTextView.setLayoutParams(new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, 2f));
//            totalTextView.setGravity(android.view.Gravity.CENTER);
//
//            row.addView(nameTextView);
//            row.addView(priceTextView);
//            row.addView(quantityTextView);
//            row.addView(totalTextView);
//
//            cartTableLayout.addView(row);
//
//            cartTotal += product.getTotal();
//        }
//
//        textViewCartTotal.setText("购物车总价: $" + String.format("%.2f", cartTotal));
//    }
//
//    // 在这里你可以添加其他购物车相关的逻辑
//
//    // Product 类定义和 ShoppingActivity 中的定义相同
//    // ...
//}
