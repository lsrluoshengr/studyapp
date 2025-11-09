package com.example.newspaper.ch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RatingBar;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.newspaper.R;

import java.util.List;

public class CourseAdapter extends BaseAdapter {

    private Context context;
    private List<Course> courseList;

    public CourseAdapter(Context context, List<Course> courseList) {
        this.context = context;
        this.courseList = courseList;
    }

    public void updateData(List<Course> newCourseList) {
        this.courseList = newCourseList;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return courseList.size();
    }

    @Override
    public Object getItem(int position) {
        return courseList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_course, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Course course = courseList.get(position);

        Glide.with(context)
                .load(course.getImageUrl())
                .placeholder(R.drawable.ic_image_placeholder)
                .error(R.drawable.ic_error_image)
                .centerCrop()
                .into(holder.ivCourse);

        holder.tvTitle.setText(course.getTitle());
        holder.tvTeacher.setText("讲师: " + course.getTeacher());
        holder.tvLevel.setText(course.getLevel());
        holder.ratingBar.setRating(course.getScore());
        holder.tvScore.setText(String.valueOf(course.getScore()));

        return convertView;
    }

    private static class ViewHolder {
        ImageView ivCourse;
        TextView tvTitle, tvTeacher, tvLevel, tvScore;
        RatingBar ratingBar;

        ViewHolder(View view) {
            ivCourse = view.findViewById(R.id.iv_course_image);
            tvTitle = view.findViewById(R.id.tv_course_title);
            tvTeacher = view.findViewById(R.id.tv_course_teacher);
            tvLevel = view.findViewById(R.id.tv_course_level);
            tvScore = view.findViewById(R.id.tv_course_score);
            ratingBar = view.findViewById(R.id.rating_bar);
        }
    }
}