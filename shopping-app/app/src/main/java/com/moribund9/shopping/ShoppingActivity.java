package com.moribund9.shopping;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

//public class ShoppingActivity extends AppCompatActivity {
//
//    private List<TextView> productNameTextViews;
//    private List<TextView> priceTextViews;
//    private List<TextView> totalTextViews;
//    private List<EditText> quantityEditTexts;
//    private Button buttonAddToCart;
//
//    private List<Product> productList;
//    private int currentProductIndex = 0;
//
//    @Override
//    protected void onCreate(Bundle savedInstanceState) {
//        super.onCreate(savedInstanceState);
//        setContentView(R.layout.shopping);
//
//        productNameTextViews = new ArrayList<>();
//        priceTextViews = new ArrayList<>();
//        totalTextViews = new ArrayList<>();
//        quantityEditTexts = new ArrayList<>();
//
//        for (int i = 1; i <= 5; i++) {
//            productNameTextViews.add(findViewById(getResources().getIdentifier("textViewProductName" + i, "id", getPackageName())));
//            priceTextViews.add(findViewById(getResources().getIdentifier("textViewPrice" + i, "id", getPackageName())));
//            totalTextViews.add(findViewById(getResources().getIdentifier("textViewTotal" + i, "id", getPackageName())));
//            EditText quantityEditText = findViewById(getResources().getIdentifier("editTextQuantity" + i, "id", getPackageName()));
//            quantityEditTexts.add(quantityEditText);
//            quantityEditText.addTextChangedListener(new QuantityTextWatcher(i - 1));
//        }
//
////        buttonAddToCart = findViewById(R.id.buttonAddToCart);
//
//        productList = new ArrayList<>();
//        productList.add(new Product("苹果", 50));
//        productList.add(new Product("香蕉", 30));
//        productList.add(new Product("梨子", 20));
//        productList.add(new Product("杨桃", 70));
//        productList.add(new Product("桃", 50));
//
//        displayProductDetails(productList.get(currentProductIndex));
//
//        buttonAddToCart.setOnClickListener(new View.OnClickListener() {
//            @Override
//            public void onClick(View v) {
//                addToCart(productList.get(currentProductIndex));
//            }
//        });
//    }
//
//    private void displayProductDetails(Product product) {
//        for (int i = 0; i < productList.size(); i++) {
//            productNameTextViews.get(i).setText(product.getName());
//            priceTextViews.get(i).setText(String.format("%.2f", product.getPrice()));
//            totalTextViews.get(i).setText(String.format("%.2f", 0.0));
//        }
//    }
//
//    private void addToCart(Product product) {
//        int quantity = Integer.parseInt(quantityEditTexts.get(currentProductIndex).getText().toString());
//        double total = quantity * product.getPrice();
//
//        // TODO: 将商品信息添加到购物车数据结构中
//        // 可以使用列表(List)、数据库等来存储购物车中的商品信息
//
//        // 更新总价显示
//        totalTextViews.get(currentProductIndex).setText( String.format("%.2f", total));
//    }
//
//    private static class Product {
//        private String name;
//        private double price;
//
//        public Product(String name, double price) {
//            this.name = name;
//            this.price = price;
//        }
//
//        public String getName() {
//            return name;
//        }
//
//        public double getPrice() {
//            return price;
//        }
//    }
//
//    private class QuantityTextWatcher implements TextWatcher {
//        private int index;
//
//        public QuantityTextWatcher(int index) {
//            this.index = index;
//        }
//
//        @Override
//        public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//            // Do nothing
//        }
//
//        @Override
//        public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
//            // Do nothing
//        }
//
//        @Override
//        public void afterTextChanged(Editable editable) {
//            try {
//                int quantity = Integer.parseInt(editable.toString());
//                double total = quantity * productList.get(index).getPrice();
//                totalTextViews.get(index).setText("总价: $" + String.format("%.2f", total));
//            } catch (NumberFormatException e) {
//                // Handle the case where the input is not a valid number
//            }
//        }
//    }
//}
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ShoppingActivity extends AppCompatActivity {

    // 声明相关控件
    private TextView textViewGrandTotal;
    private EditText editTextQuantity1, editTextQuantity2, editTextQuantity3, editTextQuantity4, editTextQuantity5;
    private TextView textViewTotal1, textViewTotal2, textViewTotal3, textViewTotal4, textViewTotal5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.shopping);

        // 初始化控件
        textViewGrandTotal = findViewById(R.id.textViewGrandTotal);
        editTextQuantity1 = findViewById(R.id.editTextQuantity1);
        editTextQuantity2 = findViewById(R.id.editTextQuantity2);
        editTextQuantity3 = findViewById(R.id.editTextQuantity3);
        editTextQuantity4 = findViewById(R.id.editTextQuantity4);
        editTextQuantity5 = findViewById(R.id.editTextQuantity5);

        textViewTotal1 = findViewById(R.id.textViewTotal1);
        textViewTotal2 = findViewById(R.id.textViewTotal2);
        textViewTotal3 = findViewById(R.id.textViewTotal3);
        textViewTotal4 = findViewById(R.id.textViewTotal4);
        textViewTotal5 = findViewById(R.id.textViewTotal5);

        // 添加文本改变监听器，以便在输入数量时更新总价
        addTextWatcher(editTextQuantity1, textViewTotal1);
        addTextWatcher(editTextQuantity2, textViewTotal2);
        addTextWatcher(editTextQuantity3, textViewTotal3);
        addTextWatcher(editTextQuantity4, textViewTotal4);
        addTextWatcher(editTextQuantity5, textViewTotal5);

        // 添加加入购物车按钮的点击监听器
        // TODO: 添加相关逻辑
    }

    // 添加文本改变监听器
    private void addTextWatcher(final EditText quantityEditText, final TextView totalTextView) {
        quantityEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // 不需要实现
            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                // 不需要实现
            }

            @Override
            public void afterTextChanged(Editable editable) {
                updateTotalPrice();
            }
        });
    }

    // 更新总价显示
    private void updateTotalPrice() {
        // TODO: 根据输入的数量和商品单价更新总价显示
        // 可以使用相应的逻辑来计算总价并更新 textViewGrandTotal 的文本内容
    }

    // TODO: 添加加入购物车按钮的点击逻辑

    // 其他可能需要的方法和逻辑
}
