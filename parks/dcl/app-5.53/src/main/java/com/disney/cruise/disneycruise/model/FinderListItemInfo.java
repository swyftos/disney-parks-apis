package com.disney.cruise.disneycruise.model;

import com.go.disney.disneycruise.util.DateUtils;
import com.google.common.base.Strings;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderListItemInfo implements Serializable {
    private String activityId;
    private String activityName;
    private String campaignId;
    private String mealPeriodType;
    private String scheduleDate;
    private String startTime;
    private String tabName;
    private String venueArea;
    private String venueId;
    private String venueName;

    public FinderListItemInfo(ScheduleElement scheduleElement, String tabName) {
        this(scheduleElement.getActivityId(), scheduleElement.getVenueId(), scheduleElement.getDate(), scheduleElement.getArea(), scheduleElement.getVenueName(), scheduleElement.getActivityName(), DateUtils.format12HourTime(scheduleElement.getStartDate()), tabName, "", "");
    }

    public FinderListItemInfo(FinderVenueInfo finderVenueInfo, String tabName) {
        this("", finderVenueInfo.getVenueId(), finderVenueInfo.getDate(), finderVenueInfo.getArea(), finderVenueInfo.getName(), "", "", tabName, finderVenueInfo.getCategory(), "");
    }

    @Deprecated
    public FinderListItemInfo(String venueId, String scheduleDate, String tabName) {
        this("", venueId, scheduleDate, "", "", "", "", tabName, "", "");
    }

    public FinderListItemInfo(String venueId, String scheduleDate, String tabName, String campaignId) {
        this("", venueId, scheduleDate, "", "", "", "", tabName, "", campaignId);
    }

    public FinderListItemInfo(String activityId, String scheduleDate, String venueId, String tabName, String campaignId) {
        this(activityId, venueId, scheduleDate, "", "", "", "", tabName, "", campaignId);
    }

    private FinderListItemInfo(String activityId, String venueId, String scheduleDate, String venueArea, String venueName, String activityName, String startTime, String tabName, String mealPeriodType, String campaignId) {
        this.activityId = activityId;
        this.venueId = venueId;
        this.scheduleDate = scheduleDate;
        this.venueArea = venueArea;
        this.venueName = venueName;
        this.activityName = activityName;
        this.tabName = tabName;
        this.startTime = startTime;
        this.mealPeriodType = mealPeriodType;
        this.campaignId = campaignId;
    }

    public String getActivityId() {
        return this.activityId;
    }

    public String getVenueId() {
        return this.venueId;
    }

    public String getScheduleDate() {
        return this.scheduleDate;
    }

    public String getVenueArea() {
        return this.venueArea;
    }

    public void setVenueArea(String venueArea) {
        this.venueArea = venueArea;
    }

    public String getVenueName() {
        return this.venueName;
    }

    public void setVenueName(String venueName) {
        this.venueName = venueName;
    }

    public String getActivityName() {
        return this.activityName;
    }

    public void setActivityName(String activityName) {
        this.activityName = activityName;
    }

    public String getTabName() {
        return this.tabName;
    }

    public String getStartTime() {
        return this.startTime;
    }

    public String getCampaignId() {
        return this.campaignId;
    }

    public boolean isActivity() {
        return !Strings.isNullOrEmpty(this.activityId);
    }
}
