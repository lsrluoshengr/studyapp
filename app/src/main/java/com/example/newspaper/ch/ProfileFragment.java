package com.example.newspaper.ch;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.newspaper.R;

public class ProfileFragment extends Fragment {

    private TextView tvUserName;
    private LinearLayout layoutMyCourses, layoutMyFavorites, layoutSettings, layoutAbout;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_profile, container, false);

        initViews(view);
        setupClickListeners();
        loadUserData();

        return view;
    }

    private void initViews(View view) {
        tvUserName = view.findViewById(R.id.tv_user_name);
        layoutMyCourses = view.findViewById(R.id.layout_my_courses);
        layoutMyFavorites = view.findViewById(R.id.layout_my_favorites);
        layoutSettings = view.findViewById(R.id.layout_settings);
        layoutAbout = view.findViewById(R.id.layout_about);
    }

    private void setupClickListeners() {
        layoutMyCourses.setOnClickListener(v -> showToast("我的课程"));
        layoutMyFavorites.setOnClickListener(v -> showToast("我的收藏"));
        layoutSettings.setOnClickListener(v -> showToast("设置"));
        layoutAbout.setOnClickListener(v -> showToast("关于我们"));
    }

    private void loadUserData() {
        // 模拟用户数据
        tvUserName.setText("学习达人");
    }

    private void showToast(String message) {
        android.widget.Toast.makeText(requireContext(), message, android.widget.Toast.LENGTH_SHORT).show();
    }
}