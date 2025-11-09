package com.example.newspaper.ch;

import android.content.Intent;
import android.os.Bundle;
import android.widget.GridView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.newspaper.R;

import java.util.ArrayList;
import java.util.List;

public class CategoryCourseActivity extends AppCompatActivity {

    private GridView courseGrid;
    private CourseAdapter courseAdapter;
    private List<Course> courseList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_category_course);

        String categoryName = getIntent().getStringExtra("category_name");

        TextView tvTitle = findViewById(R.id.tv_category_title);
        tvTitle.setText(categoryName + "课程");

        initViews();
        loadCategoryCourses(categoryName);
    }

    private void initViews() {
        courseGrid = findViewById(R.id.category_course_grid);
        courseAdapter = new CourseAdapter(this, courseList);
        courseGrid.setAdapter(courseAdapter);

        courseGrid.setOnItemClickListener((parent, view, position, id) -> {
            Course course = courseList.get(position);
            Intent intent = new Intent(this, CourseDetailActivity.class);
            intent.putExtra("course_id", "course_" + position);
            intent.putExtra("title", course.getTitle());
            intent.putExtra("image_url", course.getImageUrl());
            intent.putExtra("teacher", course.getTeacher());
            intent.putExtra("level", course.getLevel());
            intent.putExtra("score", course.getScore());
            startActivity(intent);
        });
    }

    private void loadCategoryCourses(String categoryName) {
        courseList.clear();

        // 根据分类加载不同的课程数据
        switch (categoryName) {
            case "编程":
                courseList.add(new Course(
                        "https://ts3.tc.mm.bing.net/th/id/OIP-C.c_LPubFg48HJEQjwJTeU-wHaEo?rs=1&pid=ImgDetMain&o=7&rm=3",
                        "Java编程入门",
                        "张老师",
                        "初级",
                        4.7f
                ));
                courseList.add(new Course(
                        "https://ts1.tc.mm.bing.net/th/id/OIP-C.bahNN00_mWvwRUHoSpgWlgHaEo?rs=1&pid=ImgDetMain&o=7&rm=3",
                        "Python数据分析",
                        "李老师",
                        "中级",
                        4.8f
                ));
                break;
            case "设计":
                courseList.add(new Course(
                        "https://img.yutu.cn/ueditor/image/2023/20230626/1687765612984625.png",
                        "UI设计基础",
                        "王老师",
                        "初级",
                        4.6f
                ));
                courseList.add(new Course(
                        "https://ts3.tc.mm.bing.net/th/id/OIP-C.PHkynpq3Sw-2HF8j6H4gJAHaEK?rs=1&pid=ImgDetMain&o=7&rm=3",
                        "交互设计进阶",
                        "陈老师",
                        "中级",
                        4.9f
                ));
                break;
            case "营销":
                courseList.add(new Course(
                        "https://image-prod.officeplus.cn/cms-public/5b60e2bd-ee87-e075-e420-3a0f64a990cd.png?basic=800w_.webp",
                        "数字营销策略",
                        "刘老师",
                        "初级",
                        4.5f
                ));
                break;
            case "语言":
                courseList.add(new Course(
                        "https://image.zhihuishu.com/zhs/zhihuishu_creatCourse_h5/SOURCENAME/202307/8f567de265e74afe972c35f265826f4a_s1.jpg",
                        "英语口语提升",
                        "赵老师",
                        "初级",
                        4.7f
                ));
                break;
        }

        courseAdapter.updateData(courseList);
    }
}