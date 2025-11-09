package com.example.newspaper.ch;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.bumptech.glide.Glide;
import com.example.newspaper.R;

import java.util.List;

public class CategoryAdapter extends BaseAdapter {

    private Context context;
    private List<Category> categoryList;

    public CategoryAdapter(Context context, List<Category> categoryList) {
        this.context = context;
        this.categoryList = categoryList;
    }

    public void updateData(List<Category> newCategoryList) {
        this.categoryList = newCategoryList;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return categoryList.size();
    }

    @Override
    public Object getItem(int position) {
        return categoryList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_category, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        Category category = categoryList.get(position);

        Glide.with(context)
                .load(category.getIconUrl())
                .placeholder(R.drawable.ic_image_placeholder)
                .error(R.drawable.ic_error_image)
                .into(holder.ivIcon);

        holder.tvName.setText(category.getName());

        return convertView;
    }

    private static class ViewHolder {
        ImageView ivIcon;
        TextView tvName;

        ViewHolder(View view) {
            ivIcon = view.findViewById(R.id.iv_category_icon);
            tvName = view.findViewById(R.id.tv_category_name);
        }
    }
}