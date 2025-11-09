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

public class NewsAdapter extends BaseAdapter {
    private Context context;
    private List<News> newsList;
    private LayoutInflater inflater;

    public NewsAdapter(Context context, List<News> newsList) {
        this.context = context;
        this.newsList = newsList;
        this.inflater = LayoutInflater.from(context);
    }

    public void updateData(List<News> newNewsList) {
        this.newsList = newNewsList;
        notifyDataSetChanged();
    }

    @Override
    public int getCount() {
        return newsList != null ? newsList.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return newsList != null ? newsList.get(position) : null;
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        ViewHolder holder;
        if (convertView == null) {
            convertView = inflater.inflate(R.layout.item_news, parent, false);
            holder = new ViewHolder(convertView);
            convertView.setTag(holder);
        } else {
            holder = (ViewHolder) convertView.getTag();
        }

        News news = newsList.get(position);

        // 设置文本内容
        holder.tvTitle.setText(news.getTitle());
        holder.tvSummary.setText(news.getSummary());
        holder.tvTime.setText(news.getTime());
        holder.tvSource.setText(news.getSource());

        // 使用Glide加载图片
        Glide.with(context)
                .load(news.getImageUrl())
                .placeholder(R.drawable.ic_image_placeholder) // 占位图
                .error(R.drawable.ic_error_image) // 错误图
                .centerCrop()
                .into(holder.ivImage);

        return convertView;
    }

    private static class ViewHolder {
        ImageView ivImage;
        TextView tvTitle;
        TextView tvSummary;
        TextView tvTime;
        TextView tvSource;

        ViewHolder(View view) {
            ivImage = view.findViewById(R.id.iv_news_image);
            tvTitle = view.findViewById(R.id.tv_news_title);
            tvSummary = view.findViewById(R.id.tv_news_summary);
            tvTime = view.findViewById(R.id.tv_news_time);
            tvSource = view.findViewById(R.id.tv_news_source);
        }
    }
}
