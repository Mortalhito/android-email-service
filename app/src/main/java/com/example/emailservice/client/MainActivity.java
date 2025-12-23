package com.example.emailservice.client;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.emailservice.client.adapter.ViewPagerAdapter;
import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class MainActivity extends AppCompatActivity {

    private com.example.emailservice.client.databinding.ActivityMainBinding binding;
    private long backPressedTime = 0;

    // 定义Tab标题
    private final String[] tabTitles = {"单个发送", "批量发送", "邮箱验证"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        binding = com.example.emailservice.client.databinding.ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        setupViewPager();
        setupTabLayout();
    }

    private void setupViewPager() {
        ViewPagerAdapter adapter = new ViewPagerAdapter(this);
        binding.viewPager.setAdapter(adapter);
    }

    private void setupTabLayout() {
        new TabLayoutMediator(binding.tabLayout, binding.viewPager,
                (tab, position) -> {
                    tab.setText(tabTitles[position]);
                }
        ).attach();

        // 设置Tab选中监听器来确保文字可见性
        binding.tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                // 确保选中状态文字可见
                if (tab.getCustomView() != null) {
                    android.widget.TextView textView = tab.getCustomView().findViewById(R.id.tab_title);
                    if (textView != null) {
                        textView.setTextColor(getResources().getColor(android.R.color.white));
                    }
                }
            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                // 确保未选中状态文字可见但稍淡
                if (tab.getCustomView() != null) {
                    android.widget.TextView textView = tab.getCustomView().findViewById(R.id.tab_title);
                    if (textView != null) {
                        textView.setTextColor(getResources().getColor(R.color.pink_100));
                    }
                }
            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {
                // Do nothing
            }
        });
    }

    @Override
    public void onBackPressed() {
        if (backPressedTime + 2000 > System.currentTimeMillis()) {
            super.onBackPressed();
            return;
        } else {
            Toast.makeText(this, "再按一次退出应用", Toast.LENGTH_SHORT).show();
        }
        backPressedTime = System.currentTimeMillis();
    }
}