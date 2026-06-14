package com.myapp.surveillance.ui;

import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.myapp.surveillance.R;

public class SideMenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_side_menu);

        // زر العودة - الضغط على الخلفية
        View rootView = findViewById(R.id.root_layout);
        if (rootView != null) {
            rootView.setOnClickListener(v -> finish());
        }

        setupMenuItems();
    }

    private void setupMenuItems() {
        View libraryItem = findViewById(R.id.menu_library);
        View projectsItem = findViewById(R.id.menu_projects);
        View appsItem = findViewById(R.id.menu_apps);
        View moreItem = findViewById(R.id.menu_more);

        if (libraryItem != null) libraryItem.setOnClickListener(v -> { /* لاحقاً */ });
        if (projectsItem != null) projectsItem.setOnClickListener(v -> { /* لاحقاً */ });
        if (appsItem != null) appsItem.setOnClickListener(v -> { /* لاحقاً */ });
        if (moreItem != null) moreItem.setOnClickListener(v -> { /* لاحقاً */ });
    }

    @Override
    public void finish() {
        super.finish();
        overridePendingTransition(0, R.anim.slide_out_right);
    }
}
