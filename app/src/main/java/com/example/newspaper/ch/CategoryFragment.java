package com.example.newspaper.ch;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.newspaper.R;

import java.util.ArrayList;
import java.util.List;

public class CategoryFragment extends Fragment {

    private GridView categoryGrid;
    private CategoryAdapter categoryAdapter;
    private List<Category> categoryList = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_category, container, false);

        categoryGrid = view.findViewById(R.id.category_grid);
        loadCategoryData();
        setupCategoryGrid();

        return view;
    }

    private void loadCategoryData() {
        categoryList.clear();
        // 更丰富的分类数据
        categoryList.add(new Category("编程开发", "https://ts3.tc.mm.bing.net/th/id/OIP-C.HhDIEcJWtWGzS1FGyDcwkwHaG4?rs=1&pid=ImgDetMain&o=7&rm=3", "programming"));
        categoryList.add(new Category("设计创作", "https://ts4.tc.mm.bing.net/th/id/OIP-C.J01fa6i45T3nhCJEIN6rZAAAAA?rs=1&pid=ImgDetMain&o=7&rm=3", "design"));
        categoryList.add(new Category("营销销售", "https://img95.699pic.com/photo/50459/2553.jpg_wh860.jpg", "marketing"));
        categoryList.add(new Category("语言学习", "https://bpic.588ku.com/back_origin_min_pic/23/06/20/0b8d0de9b42b065f3343560a96437429.jpg!/fw/750/quality/99/unsharp/true/compress/true", "language"));
        categoryList.add(new Category("考试认证", "https://ts1.tc.mm.bing.net/th/id/R-C.70ae0d7b3d58413adadfea3acba76fbd?rik=taZD%2bAY2i7RLRQ&riu=http%3a%2f%2fwww.ksbb88.com%2fzb_users%2fupload%2f2025%2f04%2f202504121744417953463782.jpeg&ehk=5%2fml1EmaYc%2fB9%2fJ5vLfnt4oIm7L0OY2tBPkkzN3IK%2bE%3d&risl=&pid=ImgRaw&r=0", "exam"));
        categoryList.add(new Category("生活兴趣", "https://img.shetu66.com/2023/07/04/1688458744753411.png", "life"));
        categoryList.add(new Category("职场技能", "https://ts1.tc.mm.bing.net/th/id/OIP-C.GpUgED8Vr1rWVx4j0sIWvgHaEv?rs=1&pid=ImgDetMain&o=7&rm=3", "career"));
        categoryList.add(new Category("人工智能", "https://img95.699pic.com/photo/50068/6452.jpg_wh860.jpg", "ai"));

        categoryAdapter = new CategoryAdapter(requireContext(), categoryList);
        categoryGrid.setAdapter(categoryAdapter);
    }

    private void setupCategoryGrid() {
        categoryGrid.setOnItemClickListener((parent, view, position, id) -> {
            Category category = categoryList.get(position);
            // 跳转到分类课程列表
            Intent intent = new Intent(requireContext(), CategoryCourseActivity.class);
            intent.putExtra("category_name", category.getName());
            startActivity(intent);
        });
    }
}