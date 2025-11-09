package com.example.newspaper.ch;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.bumptech.glide.Glide;
import com.example.newspaper.R;

public class CourseDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_course_detail);

        // 获取传递的数据
        String courseId = getIntent().getStringExtra("course_id");
        String title = getIntent().getStringExtra("title");
        String imageUrl = getIntent().getStringExtra("image_url");
        String teacher = getIntent().getStringExtra("teacher");
        String level = getIntent().getStringExtra("level");
        float score = getIntent().getFloatExtra("score", 4.5f);

        initViews(title, imageUrl, teacher, level, score);
    }

    private void initViews(String title, String imageUrl, String teacher, String level, float score) {
        ImageView ivCourse = findViewById(R.id.iv_course_detail);
        TextView tvTitle = findViewById(R.id.tv_course_detail_title);
        TextView tvTeacher = findViewById(R.id.tv_course_detail_teacher);
        TextView tvLevel = findViewById(R.id.tv_course_detail_level);
        TextView tvScore = findViewById(R.id.tv_course_detail_score);

        // 设置数据
        tvTitle.setText(title);
        tvTeacher.setText("讲师: " + teacher);
        tvLevel.setText("难度: " + level);
        tvScore.setText("评分: " + score);

        // 加载图片
        Glide.with(this)
                .load(imageUrl)
                .placeholder(R.drawable.ic_image_placeholder)
                .error(R.drawable.ic_error_image)
                .into(ivCourse);
    }
}