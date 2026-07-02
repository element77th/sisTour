package com.chinatravel.config;

import com.chinatravel.entity.Destination;
import com.chinatravel.entity.Food;
import com.chinatravel.entity.RouteItem;
import com.chinatravel.repository.DestinationRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final DestinationRepository destinationRepository;

    public DataSeeder(DestinationRepository destinationRepository) {
        this.destinationRepository = destinationRepository;
    }

    @Override
    public void run(String... args) {
        if (destinationRepository.count() > 0) {
            return;
        }
        seedBeijing();
        seedShanghai();
        seedXian();
        seedGuilin();
        seedChengdu();
    }

    private void seedBeijing() {
        Destination d = base(
                "北京", "Beijing",
                "https://images.unsplash.com/photo-1508804185872-d7badad00f7d?w=800",
                "千年古都，长城与紫禁城的故乡。",
                "Ancient capital home to the Great Wall and Forbidden City.",
                "华北地区", "North China"
        );
        addRoute(d, 1, 1, "天安门广场", "Tiananmen Square",
                "观看升旗仪式，感受首都庄严氛围。",
                "Watch the flag-raising ceremony at the heart of the capital.",
                "https://images.unsplash.com/photo-1547981609-4b84194fd0b7?w=800",
                "约 2 小时", "~2 hours");
        addRoute(d, 1, 2, "故宫博物院", "Forbidden City",
                "漫步明清皇家宫殿，领略帝王生活。",
                "Explore imperial palaces of the Ming and Qing dynasties.",
                "https://images.unsplash.com/photo-1508804185872-d7badad00f7d?w=800",
                "约 4 小时", "~4 hours");
        addRoute(d, 2, 1, "八达岭长城", "Badaling Great Wall",
                "登临世界奇迹，俯瞰群山蜿蜒。",
                "Climb one of the world's greatest wonders with panoramic views.",
                "https://images.unsplash.com/photo-1508804185872-d7badad00f7d?w=800",
                "全天", "Full day");
        addFood(d, "北京烤鸭", "Peking Duck",
                "皮脆肉嫩，配薄饼与甜面酱的经典名菜。",
                "Crispy skin duck served with pancakes and sweet bean sauce.",
                "https://images.unsplash.com/photo-1529692236671-f1f6cf9683ba?w=800");
        addFood(d, "炸酱面", "Zhajiang Noodles",
                "黄豆酱拌面，老北京家常味道。",
                "Hand-pulled noodles with savory soybean paste.",
                "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=800");
        destinationRepository.save(d);
    }

    private void seedShanghai() {
        Destination d = base(
                "上海", "Shanghai",
                "https://images.unsplash.com/photo-1538428494232-9c0d771a7a3a?w=800",
                "东方明珠，外滩夜景与摩登天际线。",
                "The Pearl of the Orient — Bund skyline and modern metropolis.",
                "华东地区", "East China"
        );
        addRoute(d, 1, 1, "外滩", "The Bund",
                "沿黄浦江漫步，欣赏万国建筑博览群。",
                "Stroll along the Huangpu River with colonial architecture views.",
                "https://images.unsplash.com/photo-1538428494232-9c0d771a7a3a?w=800",
                "约 2 小时", "~2 hours");
        addRoute(d, 1, 2, "豫园", "Yu Garden",
                "江南古典园林，品味老城厢韵味。",
                "Classical Jiangnan garden in the old city.",
                "https://images.unsplash.com/photo-1545893834-527a9d8a40d0?w=800",
                "约 3 小时", "~3 hours");
        addRoute(d, 2, 1, "陆家嘴", "Lujiazui",
                "登上海中心，俯瞰浦东金融区。",
                "Visit skyscrapers and observation decks in Pudong.",
                "https://images.unsplash.com/photo-1538428494232-9c0d771a7a3a?w=800",
                "约 4 小时", "~4 hours");
        addFood(d, "小笼包", "Soup Dumplings",
                "皮薄汁多，先开窗再喝汤的经典点心。",
                "Delicate dumplings filled with hot savory broth.",
                "https://images.unsplash.com/photo-1496116218417-1a781b1c416c?w=800");
        addFood(d, "生煎包", "Pan-Fried Buns",
                "底部焦脆，肉馅鲜美多汁。",
                "Crispy-bottom buns with juicy pork filling.",
                "https://images.unsplash.com/photo-1555126634-323283e09033?w=800");
        destinationRepository.save(d);
    }

    private void seedXian() {
        Destination d = base(
                "西安", "Xi'an",
                "https://images.unsplash.com/photo-1547981609-4b84194fd0b7?w=800",
                "十三朝古都，兵马俑与古城墙。",
                "Ancient capital of thirteen dynasties — Terracotta Army and city walls.",
                "西北地区", "Northwest China"
        );
        addRoute(d, 1, 1, "兵马俑博物馆", "Terracotta Army Museum",
                "探访秦始皇陵陪葬坑，震撼千年陶俑军阵。",
                "Marvel at thousands of life-sized warriors guarding the first emperor.",
                "https://images.unsplash.com/photo-1547981609-4b84194fd0b7?w=800",
                "约 4 小时", "~4 hours");
        addRoute(d, 2, 1, "西安城墙", "Xi'an City Wall",
                "骑行明代城墙，俯瞰古城格局。",
                "Cycle atop the best-preserved ancient city wall in China.",
                "https://images.unsplash.com/photo-1547981609-4b84194fd0b7?w=800",
                "约 3 小时", "~3 hours");
        addRoute(d, 2, 2, "回民街", "Muslim Quarter",
                "品尝地道小吃，感受多元文化交融。",
                "Food street blending Silk Road flavors and local snacks.",
                "https://images.unsplash.com/photo-1559339352-11d035aa65de?w=800",
                "约 2 小时", "~2 hours");
        addFood(d, "羊肉泡馍", "Yangrou Paomo",
                "掰馍入汤，西北风味代表。",
                "Bread soaked in rich lamb broth — a Xi'an staple.",
                "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=800");
        addFood(d, "肉夹馍", "Roujiamo",
                "腊汁肉夹馍，被誉为中式汉堡。",
                "Shredded pork in crispy flatbread, often called Chinese hamburger.",
                "https://images.unsplash.com/photo-1529692236671-f1f6cf9683ba?w=800");
        destinationRepository.save(d);
    }

    private void seedGuilin() {
        Destination d = base(
                "桂林", "Guilin",
                "https://images.unsplash.com/photo-1518509562902-7a0b409b0e42?w=800",
                "桂林山水甲天下，漓江竹筏与喀斯特峰林。",
                "Karst peaks and Li River cruises — China's most iconic landscape.",
                "华南地区", "South China"
        );
        addRoute(d, 1, 1, "漓江游船", "Li River Cruise",
                "阳朔至兴坪段，人民币20元背景取景地。",
                "Scenic cruise past karst mountains featured on the 20-yuan note.",
                "https://images.unsplash.com/photo-1518509562902-7a0b409b0e42?w=800",
                "约 4 小时", "~4 hours");
        addRoute(d, 2, 1, "阳朔西街", "West Street Yangshuo",
                "中西文化交融的背包客天堂。",
                "Lively pedestrian street popular with international travelers.",
                "https://images.unsplash.com/photo-1508804185872-d7badad00f7d?w=800",
                "约 3 小时", "~3 hours");
        addRoute(d, 2, 2, "龙脊梯田", "Longji Rice Terraces",
                "层层叠叠的壮族梯田，四季景色各异。",
                "Stunning terraced fields carved into mountain slopes.",
                "https://images.unsplash.com/photo-1518509562902-7a0b409b0e42?w=800",
                "全天", "Full day");
        addFood(d, "桂林米粉", "Guilin Rice Noodles",
                "卤水鲜香，干捞或汤粉皆宜。",
                "Rice noodles with fragrant broth or dry-tossed style.",
                "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=800");
        addFood(d, "啤酒鱼", "Beer Fish",
                "漓江鲜鱼配啤酒烹制，阳朔名菜。",
                "Fresh river fish stewed with beer — a Yangshuo specialty.",
                "https://images.unsplash.com/photo-1529692236671-f1f6cf9683ba?w=800");
        destinationRepository.save(d);
    }

    private void seedChengdu() {
        Destination d = base(
                "成都", "Chengdu",
                "https://images.unsplash.com/photo-1599571234909-29ed2d1f1e35?w=800",
                "天府之国，大熊猫与悠闲茶馆文化。",
                "Land of abundance — giant pandas and laid-back teahouse culture.",
                "西南地区", "Southwest China"
        );
        addRoute(d, 1, 1, "大熊猫繁育研究基地", "Giant Panda Base",
                "清晨观赏熊猫进食，最佳参观时段。",
                "Visit early morning when pandas are most active feeding.",
                "https://images.unsplash.com/photo-1599571234909-29ed2d1f1e35?w=800",
                "约 3 小时", "~3 hours");
        addRoute(d, 1, 2, "宽窄巷子", "Kuanzhai Alley",
                "清代古街区，体验老成都慢生活。",
                "Historic lanes with teahouses, snacks, and folk performances.",
                "https://images.unsplash.com/photo-1599571234909-29ed2d1f1e35?w=800",
                "约 2 小时", "~2 hours");
        addRoute(d, 2, 1, "都江堰", "Dujiangyan",
                "两千年前的水利工程，至今仍在灌溉成都平原。",
                "Ancient irrigation system still watering the Chengdu Plain.",
                "https://images.unsplash.com/photo-1508804185872-d7badad00f7d?w=800",
                "约 4 小时", "~4 hours");
        addFood(d, "火锅", "Hot Pot",
                "麻辣鲜香，成都人社交聚餐首选。",
                "Spicy bubbling broth for sharing — Chengdu's social dining icon.",
                "https://images.unsplash.com/photo-1582878826629-29ae43a5313c?w=800");
        addFood(d, "担担面", "Dan Dan Noodles",
                "花椒麻香，花生碎与肉末的经典组合。",
                "Noodles with chili oil, minced pork, and crushed peanuts.",
                "https://images.unsplash.com/photo-1569718212165-3a8278d5f624?w=800");
        destinationRepository.save(d);
    }

    private Destination base(String nameZh, String nameEn, String cover,
                             String descZh, String descEn, String locZh, String locEn) {
        Destination d = new Destination();
        d.setNameZh(nameZh);
        d.setNameEn(nameEn);
        d.setCoverImage(cover);
        d.setDescZh(descZh);
        d.setDescEn(descEn);
        d.setLocationZh(locZh);
        d.setLocationEn(locEn);
        return d;
    }

    private void addRoute(Destination d, int day, int order, String nameZh, String nameEn,
                          String descZh, String descEn, String image, String durZh, String durEn) {
        RouteItem item = new RouteItem();
        item.setDestination(d);
        item.setDay(day);
        item.setSortOrder(order);
        item.setNameZh(nameZh);
        item.setNameEn(nameEn);
        item.setDescZh(descZh);
        item.setDescEn(descEn);
        item.setImage(image);
        item.setDurationZh(durZh);
        item.setDurationEn(durEn);
        d.getRouteItems().add(item);
    }

    private void addFood(Destination d, String nameZh, String nameEn,
                         String descZh, String descEn, String image) {
        Food food = new Food();
        food.setDestination(d);
        food.setNameZh(nameZh);
        food.setNameEn(nameEn);
        food.setDescZh(descZh);
        food.setDescEn(descEn);
        food.setImage(image);
        d.getFoods().add(food);
    }
}
