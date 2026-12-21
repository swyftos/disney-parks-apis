package com.disney.cruise.disneycruise.model;

import android.text.TextUtils;
import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ScheduleElement implements Serializable, RecyclerViewType {
    private String activityId;
    private String activityName;
    private String ageGroup;
    private String area;
    private List<String> categories;
    private String date;
    private String displayDuration;
    private String duration;
    private int elementPosition;
    private List<Date> endTimeElementList;
    private String endTimeStr;
    private boolean favorite;
    private boolean mandatoryDrill;
    private String scheduleTimeId;
    private int sectionElementsCount;
    private String startTimeStr;
    private String title;
    private String venueId;
    private String venueName;
    private String voyageDay;

    public String getStartTimeStr() {
        return this.startTimeStr;
    }

    public void setStartTimeStr(String startTimeStr) {
        this.startTimeStr = startTimeStr;
    }

    public String getEndTimeStr() {
        return this.endTimeStr;
    }

    public void setEndTimeStr(String endTimeStr) {
        this.endTimeStr = endTimeStr;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getArea() {
        return this.area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public String getDuration() {
        return this.duration;
    }

    public void setDuration(String duration) {
        this.duration = duration;
    }

    public String getDisplayDuration() {
        return this.displayDuration;
    }

    public void setDisplayDuration(String displayDuration) {
        this.displayDuration = displayDuration;
    }

    public String getAgeGroup() {
        return this.ageGroup;
    }

    public void setAgeGroup(String ageGroup) {
        this.ageGroup = ageGroup;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.SCHEDULE_INFO_ELEMENT.ordinal();
    }

    public boolean isFavorite() {
        return this.favorite;
    }

    public void setFavorite(boolean favorite) {
        this.favorite = favorite;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Date getStartDate() {
        return DateUtils.parseLocalDateTime(this.date, this.startTimeStr);
    }

    public Date getEndDate() {
        if (!TextUtils.isEmpty(this.endTimeStr)) {
            Date localDateTime = DateUtils.parseLocalDateTime(this.date, this.endTimeStr);
            return localDateTime.before(getStartDate()) ? DateUtils.addTimeToDate(localDateTime, TimeUnit.DAYS.toMillis(1L)) : localDateTime;
        }
        return DateUtils.addTimeToDate(DateUtils.parseLocalDate(this.date), TimeUnit.DAYS.toMillis(1L));
    }

    public String getVoyageDay() {
        return this.voyageDay;
    }

    public void setVoyageDay(String voyageDay) {
        this.voyageDay = voyageDay;
    }

    public boolean isMandatoryDrill() {
        return this.mandatoryDrill;
    }

    public void setMandatoryDrill(boolean mandatoryDrill) {
        this.mandatoryDrill = mandatoryDrill;
    }

    public String getScheduleTimeId() {
        return this.scheduleTimeId;
    }

    public void setScheduleTimeId(String scheduleTimeTimeId) {
        this.scheduleTimeId = scheduleTimeTimeId;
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

    public String getActivityName() {
        return this.activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public String getVenueName() {
        return this.venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public List<String> getCategories() {
        return this.categories;
    }

    public int getElementPosition() {
        return this.elementPosition;
    }

    public void setElementPosition(int elementPosition) {
        this.elementPosition = elementPosition;
    }

    public int getSectionElementsCount() {
        return this.sectionElementsCount;
    }

    public void setSectionElementsCount(int sectionElementsCount) {
        this.sectionElementsCount = sectionElementsCount;
    }

    public List<Date> getEndTimeElementList() {
        return this.endTimeElementList;
    }

    public void setEndTimeElementList(List<Date> endTimeElementList) {
        this.endTimeElementList = endTimeElementList;
    }

    public boolean isPastActivity() {
        return getEndDate().before(OnBoardDateUtils.getCurrentDate());
    }
}
