package com.disney.cruise.disneycruise.model;

import android.text.TextUtils;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ScheduleTime implements Serializable {
    private String activityId;
    private String arriveByTime;
    private List<String> categories;
    private String date;
    private String displayAgeGroup;
    private String displayCategoryName;
    private String displayDuration;
    private String displayHours;
    private String duration;
    private String endTime;

    @SerializedName("myFavorite")
    private Boolean favorite;
    private Boolean favoriteFromTravelWith;
    private Boolean hasMenu;
    private String id;
    private Integer incrementalId;
    private Boolean isPreAssignedSeating;
    private String mealPeriod;
    private String mealPeriodType;
    private String meetingLocation;
    private List<String> menus;
    private Boolean roomService;
    private String startTime;
    private Boolean synced;
    private String venueId;
    private String venueIdDateHashCode;

    public ScheduleTime() {
        Boolean bool = Boolean.FALSE;
        this.favorite = bool;
        this.hasMenu = bool;
        this.roomService = bool;
        this.favoriteFromTravelWith = bool;
        this.synced = Boolean.TRUE;
        this.isPreAssignedSeating = bool;
    }

    public Boolean isRoomService() {
        return this.roomService;
    }

    public void setRoomService(Boolean roomService) {
        this.roomService = roomService;
    }

    public Boolean hasMenu() {
        return this.hasMenu;
    }

    public void setHasMenu(Boolean hasMenu) {
        this.hasMenu = hasMenu;
    }

    public Integer getIncrementalId() {
        return this.incrementalId;
    }

    public void setIncrementalId(Integer autoIncrementalId) {
        this.incrementalId = autoIncrementalId;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public void setActivityId(String activityId) {
        this.activityId = activityId;
    }

    public String getVenueId() {
        return this.venueId;
    }

    public void setVenueId(String venueId) {
        this.venueId = venueId;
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

    public String getDuration() {
        return this.duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getMeetingLocation() {
        return this.meetingLocation;
    }

    public void setMeetingLocation(String meetingLocation) {
        this.meetingLocation = meetingLocation;
    }

    public String getArriveByTime() {
        return this.arriveByTime;
    }

    public void setArriveByTime(String arriveByTime) {
        this.arriveByTime = arriveByTime;
    }

    public String getDisplayDuration() {
        return this.displayDuration;
    }

    public void setDisplayDuration(String displayDuration) {
        this.displayDuration = displayDuration;
    }

    public String getDisplayAgeGroup() {
        return this.displayAgeGroup;
    }

    public void setDisplayAgeGroup(String displayAgeGroup) {
        this.displayAgeGroup = displayAgeGroup;
    }

    public String getDisplayHours() {
        return this.displayHours;
    }

    public void setDisplayHours(String displayHours) {
        this.displayHours = displayHours;
    }

    public String getDisplayCategoryName() {
        return this.displayCategoryName;
    }

    public void setDisplayCategoryName(String displayCategoryName) {
        this.displayCategoryName = displayCategoryName;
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

    public List<String> getCategories() {
        return this.categories;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public List<String> getMenus() {
        return this.menus;
    }

    public void setMenus(List<String> menus) {
        this.menus = menus;
    }

    public Boolean isFavorite() {
        return this.favorite;
    }

    public void setFavorite(Boolean favorite) {
        this.favorite = favorite;
    }

    public String getVenueIdDateHashCode() {
        return this.venueIdDateHashCode;
    }

    public void setVenueIdDateHashCode(String venueIdDateHashCode) {
        this.venueIdDateHashCode = venueIdDateHashCode;
    }

    public Boolean getFavoriteFromTravelWith() {
        return this.favoriteFromTravelWith;
    }

    public void setFavoriteFromTravelWith(Boolean favoriteFromTravelWith) {
        this.favoriteFromTravelWith = favoriteFromTravelWith;
    }

    public Boolean getSynced() {
        return this.synced;
    }

    public void setSynced(Boolean synced) {
        this.synced = synced;
    }

    public Boolean getPreAssignedSeating() {
        return this.isPreAssignedSeating;
    }

    public void setPreAssignedSeating(Boolean preAssignedSeating) {
        this.isPreAssignedSeating = preAssignedSeating;
    }

    public boolean isPastDisplayHour() {
        Date dateAddTimeToDate;
        Date time = OnBoardDateUtils.getCurrentCalendar().getTime();
        Date localDateTime = DateUtils.parseLocalDateTime(this.date, this.startTime);
        if (!TextUtils.isEmpty(this.endTime)) {
            dateAddTimeToDate = DateUtils.parseLocalDateTime(this.date, this.endTime);
        } else {
            dateAddTimeToDate = DateUtils.addTimeToDate(DateUtils.parseLocalDate(this.date), TimeUnit.DAYS.toMillis(1L));
        }
        if (dateAddTimeToDate.before(localDateTime)) {
            dateAddTimeToDate = DateUtils.addTimeToDate(dateAddTimeToDate, TimeUnit.DAYS.toMillis(1L));
        }
        return dateAddTimeToDate.before(time);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ScheduleTime) {
            ScheduleTime scheduleTime = (ScheduleTime) obj;
            if (TextUtils.equals(scheduleTime.id, this.id) && TextUtils.equals(scheduleTime.activityId, this.activityId) && TextUtils.equals(scheduleTime.venueId, this.venueId) && CollectionsUtils.equals(scheduleTime.menus, this.menus) && CollectionsUtils.equals(scheduleTime.categories, this.categories)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.incrementalId, this.id, this.activityId, this.venueId, this.date, this.startTime, this.endTime, this.duration, this.meetingLocation, this.arriveByTime, this.displayDuration, this.displayAgeGroup, this.displayHours, this.mealPeriod, this.mealPeriodType, this.categories, this.menus, this.favorite, this.hasMenu, this.roomService, this.venueIdDateHashCode, this.favoriteFromTravelWith, this.synced, this.isPreAssignedSeating);
    }

    public String toString() {
        return "ScheduleTime{incrementalId=" + this.incrementalId + ", id='" + this.id + "', activityId='" + this.activityId + "', venueId='" + this.venueId + "', date='" + this.date + "', startTime='" + this.startTime + "', endTime='" + this.endTime + "', duration='" + this.duration + "', meetingLocation='" + this.meetingLocation + "', arriveByTime='" + this.arriveByTime + "', displayDuration='" + this.displayDuration + "', displayAgeGroup='" + this.displayAgeGroup + "', displayHours='" + this.displayHours + "', mealPeriod='" + this.mealPeriod + "', mealPeriodType='" + this.mealPeriodType + "', categories=" + this.categories + ", menus=" + this.menus + ", favorite=" + this.favorite + ", hasMenu=" + this.hasMenu + ", roomService=" + this.roomService + ", venueIdDateHashCode='" + this.venueIdDateHashCode + "', favoriteFromTravelWith=" + this.favoriteFromTravelWith + ", synced=" + this.synced + ", isPreAssignedSeating=" + this.isPreAssignedSeating + '}';
    }
}
