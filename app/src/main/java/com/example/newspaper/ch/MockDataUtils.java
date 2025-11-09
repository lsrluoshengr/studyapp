package com.example.newspaper.ch;



import java.util.ArrayList;
import java.util.List;

public class MockDataUtils {

    public static List<News> getMockNewsList() {
        List<News> newsList = new ArrayList<>();

        newsList.add(new News(
                "https://picsum.photos/200/150?random=1",
                "人工智能技术在各行业应用广泛",
                "近年来，人工智能技术在医疗、金融、教育等行业得到广泛应用，大大提高了工作效率。",
                "2024-01-15 10:30",
                "科技日报"
        ));

        newsList.add(new News(
                "https://picsum.photos/200/150?random=2",
                "新能源汽车市场持续增长",
                "随着环保意识增强，新能源汽车销量持续攀升，各大厂商纷纷推出新款电动车型。",
                "2024-01-15 09:15",
                "汽车之家"
        ));

        newsList.add(new News(
                "https://picsum.photos/200/150?random=3",
                "5G网络覆盖范围进一步扩大",
                "国内5G基站建设加速，主要城市已实现5G网络全覆盖，用户体验显著提升。",
                "2024-01-14 16:45",
                "通信世界"
        ));

        // 可以继续添加更多模拟数据...

        return newsList;
    }

    public static String getMockNewsJson() {
        return "{\n" +
                "  \"code\": 200,\n" +
                "  \"data\": [\n" +
                "    {\n" +
                "      \"imageUrl\": \"https://picsum.photos/200/150?random=1\",\n" +
                "      \"title\": \"人工智能技术在各行业应用广泛\",\n" +
                "      \"summary\": \"近年来，人工智能技术在医疗、金融、教育等行业得到广泛应用，大大提高了工作效率。\",\n" +
                "      \"time\": \"2024-01-15 10:30\",\n" +
                "      \"source\": \"科技日报\"\n" +
                "    },\n" +
                "    {\n" +
                "      \"imageUrl\": \"https://picsum.photos/200/150?random=2\",\n" +
                "      \"title\": \"新能源汽车市场持续增长\",\n" +
                "      \"summary\": \"随着环保意识增强，新能源汽车销量持续攀升，各大厂商纷纷推出新款电动车型。\",\n" +
                "      \"time\": \"2024-01-15 09:15\",\n" +
                "      \"source\": \"汽车之家\"\n" +
                "    }\n" +
                "  ]\n" +
                "}";
    }
}