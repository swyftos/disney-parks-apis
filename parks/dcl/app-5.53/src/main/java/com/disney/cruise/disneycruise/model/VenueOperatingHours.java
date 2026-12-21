package com.disney.cruise.disneycruise.model;

import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class VenueOperatingHours {
    private String date;
    private boolean diningVenue;
    private String displayHours;
    private LinkedHashMap<String, String> displayMealPeriods;
    private String endTime;
    private boolean isPreAssignedSeating;
    private String mealPeriod;
    private String mealPeriodName;
    private String mealPeriodType;
    private List<String> menus;
    private Boolean roomService;
    private String scheduleTimeId;
    private String startTime;
    private boolean theatre;

    public VenueOperatingHours() {
    }

    public VenueOperatingHours(String scheduleTimeId, String displayHours, String date, String startTime, String endTime, String mealPeriodName, boolean diningVenue, boolean theatre, String mealPeriod, String mealPeriodType, List<String> menus, Boolean roomService, boolean isPreAssignedSeating) {
        this.scheduleTimeId = scheduleTimeId;
        this.displayHours = displayHours;
        this.date = date;
        this.startTime = startTime;
        this.endTime = endTime;
        this.mealPeriodName = mealPeriodName;
        this.diningVenue = diningVenue;
        this.theatre = theatre;
        this.mealPeriod = mealPeriod;
        this.mealPeriodType = mealPeriodType;
        this.menus = menus;
        this.roomService = roomService;
        this.isPreAssignedSeating = isPreAssignedSeating;
    }

    public String getScheduleTimeId() {
        return this.scheduleTimeId;
    }

    public void setScheduleTimeId(String scheduleTimeId) {
        this.scheduleTimeId = scheduleTimeId;
    }

    public String getDisplayHours() {
        return this.displayHours;
    }

    public void setDisplayHours(String displayHours) {
        this.displayHours = displayHours;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
    }

    public String getMealPeriodName() {
        return this.mealPeriodName;
    }

    public void setMealPeriodName(String mealPeriodName) {
        this.mealPeriodName = mealPeriodName;
    }

    public boolean isDiningVenue() {
        return this.diningVenue;
    }

    public void setDiningVenue(boolean diningVenue) {
        this.diningVenue = diningVenue;
    }

    public boolean isTheatre() {
        return this.theatre;
    }

    public void setTheatre(boolean theatre) {
        this.theatre = theatre;
    }

    public boolean isInOperatingHours() {
        long time = OnBoardDateUtils.getCurrentDate().getTime();
        return time >= DateUtils.parseLocalDateTime(this.date, this.startTime).getTime() && time <= DateUtils.parseLocalDateTime(this.date, this.endTime).getTime();
    }

    public String getMealPeriod() {
        return this.mealPeriod;
    }

    public void setMealPeriod(String mealPeriod) {
        this.mealPeriod = mealPeriod;
    }

    public String getMealPeriodType() {
        return this.mealPeriodType;
    }

    public void setMealPeriodType(String mealPeriodType) {
        this.mealPeriodType = mealPeriodType;
    }

    public List<String> getMenus() {
        return this.menus;
    }

    public void setMenus(List<String> menus) {
        this.menus = menus;
    }

    public Boolean getRoomService() {
        return this.roomService;
    }

    public void setRoomService(Boolean roomService) {
        this.roomService = roomService;
    }

    public boolean isPreAssignedSeating() {
        return this.isPreAssignedSeating;
    }

    public void setPreAssignedSeating(boolean preAssignedSeating) {
        this.isPreAssignedSeating = preAssignedSeating;
    }

    public HashMap<String, String> getDisplayMealPeriods() {
        return this.displayMealPeriods;
    }

    public void setDisplayMealPeriods(LinkedHashMap<String, String> displayMealPeriods) {
        this.displayMealPeriods = displayMealPeriods;
    }
}
