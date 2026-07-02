package com.chinatravel.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "destinations")
public class Destination {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name_zh", nullable = false)
    private String nameZh;

    @Column(name = "name_en", nullable = false)
    private String nameEn;

    @Column(name = "cover_image", nullable = false, length = 512)
    private String coverImage;

    @Column(name = "desc_zh", columnDefinition = "TEXT")
    private String descZh;

    @Column(name = "desc_en", columnDefinition = "TEXT")
    private String descEn;

    @Column(name = "location_zh")
    private String locationZh;

    @Column(name = "location_en")
    private String locationEn;

    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL, orphanRemoval = true)
    @OrderBy("day ASC, sortOrder ASC")
    private List<RouteItem> routeItems = new ArrayList<>();

    @OneToMany(mappedBy = "destination", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Food> foods = new ArrayList<>();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNameZh() { return nameZh; }
    public void setNameZh(String nameZh) { this.nameZh = nameZh; }
    public String getNameEn() { return nameEn; }
    public void setNameEn(String nameEn) { this.nameEn = nameEn; }
    public String getCoverImage() { return coverImage; }
    public void setCoverImage(String coverImage) { this.coverImage = coverImage; }
    public String getDescZh() { return descZh; }
    public void setDescZh(String descZh) { this.descZh = descZh; }
    public String getDescEn() { return descEn; }
    public void setDescEn(String descEn) { this.descEn = descEn; }
    public String getLocationZh() { return locationZh; }
    public void setLocationZh(String locationZh) { this.locationZh = locationZh; }
    public String getLocationEn() { return locationEn; }
    public void setLocationEn(String locationEn) { this.locationEn = locationEn; }
    public List<RouteItem> getRouteItems() { return routeItems; }
    public void setRouteItems(List<RouteItem> routeItems) { this.routeItems = routeItems; }
    public List<Food> getFoods() { return foods; }
    public void setFoods(List<Food> foods) { this.foods = foods; }
}
