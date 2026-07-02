package com.chinatravel.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "route_items")
public class RouteItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "destination_id", nullable = false)
    @JsonIgnore
    private Destination destination;

    @Column(nullable = false)
    private Integer day;

    @Column(name = "sort_order", nullable = false)
    private Integer sortOrder;

    @Column(name = "name_zh", nullable = false)
    private String nameZh;

    @Column(name = "name_en", nullable = false)
    private String nameEn;

    @Column(name = "desc_zh", columnDefinition = "TEXT")
    private String descZh;

    @Column(name = "desc_en", columnDefinition = "TEXT")
    private String descEn;

    @Column(length = 512)
    private String image;

    @Column(name = "duration_zh")
    private String durationZh;

    @Column(name = "duration_en")
    private String durationEn;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Destination getDestination() { return destination; }
    public void setDestination(Destination destination) { this.destination = destination; }
    public Integer getDay() { return day; }
    public void setDay(Integer day) { this.day = day; }
    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }
    public String getNameZh() { return nameZh; }
    public void setNameZh(String nameZh) { this.nameZh = nameZh; }
    public String getNameEn() { return nameEn; }
    public void setNameEn(String nameEn) { this.nameEn = nameEn; }
    public String getDescZh() { return descZh; }
    public void setDescZh(String descZh) { this.descZh = descZh; }
    public String getDescEn() { return descEn; }
    public void setDescEn(String descEn) { this.descEn = descEn; }
    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }
    public String getDurationZh() { return durationZh; }
    public void setDurationZh(String durationZh) { this.durationZh = durationZh; }
    public String getDurationEn() { return durationEn; }
    public void setDurationEn(String durationEn) { this.durationEn = durationEn; }
}
