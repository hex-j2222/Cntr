package com.myapp.surveillance.ui;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.myapp.surveillance.R;
import com.myapp.surveillance.service.PersistentService;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // ابدأ الخدمة الدائمة فور فتح التطبيق
        startPersistentService();

        setupUI();
    }

    private void startPersistentService() {
        Intent serviceIntent = new Intent(this, PersistentService.class);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            startForegroundService(serviceIntent);
        } else {
            startService(serviceIntent);
        }
    }

    private void setupUI() {
        // زر قائمة الجانب
        ImageButton menuButton = findViewById(R.id.btn_menu);
        if (menuButton != null) {
            menuButton.setOnClickListener(v -> openSideMenu());
        }

        // خيار "أنشئ صورة"
        View createImageOption = findViewById(R.id.option_create_image);
        if (createImageOption != null) {
            createImageOption.setOnClickListener(v -> {
                // سيتم التطوير لاحقاً
            });
        }

        // خيار "الكتابة أو التحرير"
        View writeOption = findViewById(R.id.option_write);
        if (writeOption != null) {
            writeOption.setOnClickListener(v -> {
                // سيتم التطوير لاحقاً
            });
        }

        // خيار "ابحث عن شيء ما"
        View searchOption = findViewById(R.id.option_search);
        if (searchOption != null) {
            searchOption.setOnClickListener(v -> {
                // سيتم التطوير لاحقاً
            });
        }
    }

    private void openSideMenu() {
        startActivity(new Intent(this, SideMenuActivity.class));
        overridePendingTransition(R.anim.slide_in_right, 0);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // الخدمة تستمر حتى بعد إغلاق التطبيق
    }
}
