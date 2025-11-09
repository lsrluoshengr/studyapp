package com.example.newspaper.ch;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.GridView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.example.newspaper.R;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {

    private ViewPager2 bannerViewPager;
    private LinearLayout indicatorLayout;
    private GridView categoryGrid, courseGrid;
    private ProgressBar progressBar;
    private TextView tvLoading, tvError;

    private BannerAdapter bannerAdapter;
    private CategoryAdapter categoryAdapter;
    private CourseAdapter courseAdapter;

    private List<Banner> bannerList = new ArrayList<>();
    private List<Category> categoryList = new ArrayList<>();
    private List<Course> courseList = new ArrayList<>();

    private Handler autoScrollHandler = new Handler();
    private Runnable autoScrollRunnable;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);
        initViews(view);
        setupAdapters();
        loadHomeData();
        return view;
    }

    private void initViews(View view) {
        bannerViewPager = view.findViewById(R.id.banner_view_pager);
        indicatorLayout = view.findViewById(R.id.indicator_layout);
        categoryGrid = view.findViewById(R.id.category_grid);
        courseGrid = view.findViewById(R.id.course_grid);
        progressBar = view.findViewById(R.id.progress_bar);
        tvLoading = view.findViewById(R.id.tv_loading);
        tvError = view.findViewById(R.id.tv_error);
    }

    private void setupAdapters() {
        // 初始化适配器
        bannerAdapter = new BannerAdapter(requireContext(), bannerList);
        categoryAdapter = new CategoryAdapter(requireContext(), categoryList);
        courseAdapter = new CourseAdapter(requireContext(), courseList);

        // 设置适配器
        bannerViewPager.setAdapter(bannerAdapter);
        categoryGrid.setAdapter(categoryAdapter);
        courseGrid.setAdapter(courseAdapter);

        // 设置点击事件
        bannerAdapter.setOnBannerClickListener(this::onBannerClick);
        categoryGrid.setOnItemClickListener(this::onCategoryClick);
        courseGrid.setOnItemClickListener(this::onCourseClick);
    }

    private void loadHomeData() {
        showLoading(true);
        showError(false);

        // 模拟网络请求延迟
        new Handler().postDelayed(() -> {
            showLoading(false);

            // 加载轮播图数据
            loadBannerData();

            // 加载类别数据
            loadCategoryData();

            // 加载课程数据
            loadCourseData();

            Toast.makeText(requireContext(), "数据加载完成", Toast.LENGTH_SHORT).show();
        }, 1500);
    }

    private void loadBannerData() {
        bannerList.clear();
        // 模拟网络数据 - 添加courseId用于跳转
        bannerList.add(new Banner(
                "https://ts1.tc.mm.bing.net/th/id/OIP-C.GtrH6TEfvcBV4DuvoNs6HAHaEK?rs=1&pid=ImgDetMain&o=7&rm=3",
                "人工智能入门课程",
                "course_1"
        ));
        bannerList.add(new Banner(
                "https://image.zhihuishu.com/zhs/zhihuishu_creatCourse_h5/SOURCENAME/202212/65c97d58514247cfa55baeaeb2c916ad_s1.jpg",
                "前端开发实战",
                "course_2"
        ));
        bannerList.add(new Banner(
                "https://ts4.tc.mm.bing.net/th/id/OIP-C.zNqg9l2UlpMIwn6TBwYdlAHaEc?rs=1&pid=ImgDetMain&o=7&rm=3",
                "Java高级编程",
                "course_3"
        ));

        bannerAdapter.updateData(bannerList);
        setupBannerIndicators();
        startAutoScroll();
    }

    private void loadCategoryData() {
        categoryList.clear();
        // 模拟网络数据
        categoryList.add(new Category("编程", "https://ts3.tc.mm.bing.net/th/id/OIP-C.HhDIEcJWtWGzS1FGyDcwkwHaG4?rs=1&pid=ImgDetMain&o=7&rm=3", "programming"));
        categoryList.add(new Category("设计", "https://ts4.tc.mm.bing.net/th/id/OIP-C.J01fa6i45T3nhCJEIN6rZAAAAA?rs=1&pid=ImgDetMain&o=7&rm=3", "design"));
        categoryList.add(new Category("营销", "https://img95.699pic.com/photo/50459/2553.jpg_wh860.jpg", "marketing"));
        categoryList.add(new Category("语言", "https://bpic.588ku.com/back_origin_min_pic/23/06/20/0b8d0de9b42b065f3343560a96437429.jpg!/fw/750/quality/99/unsharp/true/compress/true", "language"));

        categoryAdapter.updateData(categoryList);
    }

    private void loadCourseData() {
        courseList.clear();
        // 模拟网络数据
        courseList.add(new Course(
                "https://ts1.tc.mm.bing.net/th/id/OIP-C.bahNN00_mWvwRUHoSpgWlgHaEo?rs=1&pid=ImgDetMain&o=7&rm=3",
                "Python数据分析",
                "张老师",
                "初级",
                4.8f
        ));
        courseList.add(new Course(
                "https://ts1.tc.mm.bing.net/th/id/OIP-C.qi7qtX2OM_AX1E-jIgTGRQHaEE?rs=1&pid=ImgDetMain&o=7&rm=3",
                "React Native开发",
                "李老师",
                "中级",
                4.6f
        ));
        courseList.add(new Course(
                "https://img.yutu.cn/ueditor/image/2023/20230626/1687765612984625.png",
                "UI设计基础",
                "王老师",
                "初级",
                4.7f
        ));
        courseList.add(new Course(
                "https://ts2.tc.mm.bing.net/th/id/OIP-C.TxiiEhq4QRGdH8-92i1_bwHaEK?rs=1&pid=ImgDetMain&o=7&rm=3",
                "机器学习实战",
                "陈老师",
                "高级",
                4.9f
        ));

        courseAdapter.updateData(courseList);
    }

    private void setupBannerIndicators() {
        indicatorLayout.removeAllViews();
        for (int i = 0; i < bannerList.size(); i++) {
            View indicator = new View(requireContext());
            int size = 16; // dp
            int margin = 8; // dp

            // 转换为像素
            float density = getResources().getDisplayMetrics().density;
            int sizePx = (int) (size * density);
            int marginPx = (int) (margin * density);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(sizePx, sizePx);
            params.setMargins(marginPx, 0, marginPx, 0);
            indicator.setLayoutParams(params);
            indicator.setBackgroundResource(i == 0 ? R.drawable.indicator_selected : R.drawable.indicator_unselected);
            indicatorLayout.addView(indicator);
        }
    }

    private void updateBannerIndicator(int position) {
        for (int i = 0; i < indicatorLayout.getChildCount(); i++) {
            View indicator = indicatorLayout.getChildAt(i);
            indicator.setBackgroundResource(
                    i == position ? R.drawable.indicator_selected : R.drawable.indicator_unselected
            );
        }
    }

    private void startAutoScroll() {
        autoScrollRunnable = new Runnable() {
            @Override
            public void run() {
                if (bannerList.size() > 0) {
                    int currentItem = bannerViewPager.getCurrentItem();
                    int nextItem = (currentItem + 1) % bannerList.size();
                    bannerViewPager.setCurrentItem(nextItem, true);
                    autoScrollHandler.postDelayed(this, 3000);
                }
            }
        };

        // 设置页面变化监听
        bannerViewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            @Override
            public void onPageSelected(int position) {
                updateBannerIndicator(position);
            }
        });

        // 开始自动轮播
        autoScrollHandler.postDelayed(autoScrollRunnable, 3000);
    }

    private void onBannerClick(Banner banner) {
        // 跳转到课程详情
        Intent intent = new Intent(requireContext(), CourseDetailActivity.class);
        intent.putExtra("course_id", banner.getLinkUrl());
        intent.putExtra("title", banner.getTitle());
        intent.putExtra("image_url", banner.getImageUrl());
        intent.putExtra("teacher", "专家讲师");
        intent.putExtra("level", "中级");
        intent.putExtra("score", 4.8f);
        startActivity(intent);
    }

    private void onCategoryClick(AdapterView<?> parent, View view, int position, long id) {
        Category category = categoryList.get(position);
        // 跳转到分类课程列表
        Intent intent = new Intent(requireContext(), CategoryCourseActivity.class);
        intent.putExtra("category_name", category.getName());
        startActivity(intent);
    }

    private void onCourseClick(AdapterView<?> parent, View view, int position, long id) {
        Course course = courseList.get(position);
        // 跳转到课程详情
        Intent intent = new Intent(requireContext(), CourseDetailActivity.class);
        intent.putExtra("course_id", "course_" + position);
        intent.putExtra("title", course.getTitle());
        intent.putExtra("image_url", course.getImageUrl());
        intent.putExtra("teacher", course.getTeacher());
        intent.putExtra("level", course.getLevel());
        intent.putExtra("score", course.getScore());
        startActivity(intent);
    }

    private void showLoading(boolean show) {
        progressBar.setVisibility(show ? View.VISIBLE : View.GONE);
        tvLoading.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    private void showError(boolean show) {
        tvError.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        // 停止自动轮播
        if (autoScrollHandler != null && autoScrollRunnable != null) {
            autoScrollHandler.removeCallbacks(autoScrollRunnable);
        }
    }
}