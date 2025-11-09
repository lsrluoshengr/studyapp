package com.example.newspaper.ch;



import android.os.Handler;
import android.os.Looper;



import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class OkHttpManager {
    private static OkHttpManager instance;
    private OkHttpClient client;
    private Handler mainHandler;

    private OkHttpManager() {
        client = new OkHttpClient();
        mainHandler = new Handler(Looper.getMainLooper());
    }

    public static OkHttpManager getInstance() {
        if (instance == null) {
            synchronized (OkHttpManager.class) {
                if (instance == null) {
                    instance = new OkHttpManager();
                }
            }
        }
        return instance;
    }

    public void getNewsList(String url, final NewsCallback callback) {
        Request request = new Request.Builder()
                .url(url)
                .get()
                .build();

        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(Call call, IOException e) {
                mainHandler.post(() -> callback.onFailure(e.getMessage()));
            }

            @Override
            public void onResponse(Call call, Response response) throws IOException {
                if (response.isSuccessful()) {
                    String jsonData = response.body().string();
                    try {
                        List<News> newsList = parseNewsJson(jsonData);
                        mainHandler.post(() -> callback.onSuccess(newsList));
                    } catch (JSONException e) {
                        mainHandler.post(() -> callback.onFailure("数据解析失败"));
                    }
                } else {
                    mainHandler.post(() -> callback.onFailure("请求失败: " + response.code()));
                }
            }
        });
    }

    private List<News> parseNewsJson(String jsonData) throws JSONException {
        List<News> newsList = new ArrayList<>();

        // 根据实际的JSON结构进行解析
        // 这里假设JSON结构为：
        // {
        //   "code": 200,
        //   "data": [
        //     {
        //       "imageUrl": "...",
        //       "title": "...",
        //       "summary": "...",
        //       "time": "...",
        //       "source": "..."
        //     }
        //   ]
        // }

        JSONObject jsonObject = new JSONObject(jsonData);
        int code = jsonObject.getInt("code");

        if (code == 200) {
            JSONArray dataArray = jsonObject.getJSONArray("data");
            for (int i = 0; i < dataArray.length(); i++) {
                JSONObject newsObj = dataArray.getJSONObject(i);

                String imageUrl = newsObj.getString("imageUrl");
                String title = newsObj.getString("title");
                String summary = newsObj.getString("summary");
                String time = newsObj.getString("time");
                String source = newsObj.getString("source");

                News news = new News(imageUrl, title, summary, time, source);
                newsList.add(news);
            }
        }

        return newsList;
    }

    public interface NewsCallback {
        void onSuccess(List<News> newsList);
        void onFailure(String errorMessage);
    }
}