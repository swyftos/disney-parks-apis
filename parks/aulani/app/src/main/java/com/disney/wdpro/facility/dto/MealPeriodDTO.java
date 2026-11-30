package com.disney.wdpro.facility.dto;

import java.util.List;

/* JADX INFO: loaded from: aulani-dex\classes4.dex */
public class MealPeriodDTO {
    private String experience;
    private String id;
    private String mealType;
    private String price;
    private List<RestaurantScheduleDTO> schedules;
    private String type;

    public String getExperience() {
        return this.experience;
    }

    public String getId() {
        return this.id;
    }

    public String getMealType() {
        return this.mealType;
    }

    public String getPrice() {
        return this.price;
    }

    public String getType() {
        return this.type;
    }

    public List<RestaurantScheduleDTO> getSchedules() {
        return this.schedules;
    }
}
