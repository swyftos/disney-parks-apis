package com.go.disney.disneycruise.onboard.data.content.model;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.athome.utils.WebConstants;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.annotations.SerializedName;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class VoyageCalendarDay {

    @SerializedName("allAboard")
    private String allAboardTimeStr;

    @SerializedName("allAshore")
    private String allAshoreTimeStr;

    @SerializedName(WebConstants.DATE)
    private String dateStr;

    @SerializedName("day")
    private String day;
    private boolean debarkationDay;

    @SerializedName("destinationInfo")
    private List<String> destinationInfoTopicList;
    private boolean embarkationDay;

    @SerializedName("eveningAttire")
    private String eveningAttire;

    @SerializedName(AnalyticsConstants.EVENT_ID)
    private String id;
    private boolean portDay;

    @SerializedName("port")
    private String portId;

    @SerializedName("portTips")
    private List<String> portTipsTopicList;
    private int primaryKey;
    private boolean seaDay;

    @SerializedName("spotlight")
    private List<SpotlightTopic> spotlightTopics;

    @SerializedName("weather")
    private Weather weather;

    public int getPrimaryKey() {
        return this.primaryKey;
    }

    public void setPrimaryKey(int primaryKey) {
        this.primaryKey = primaryKey;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDay() {
        return this.day;
    }

    public void setDay(String day) {
        this.day = day;
    }

    public String getDateStr() {
        return this.dateStr;
    }

    public void setDateStr(String dateStr) {
        this.dateStr = dateStr;
    }

    public Date getDate() {
        return DateUtils.parseLocalDate(this.dateStr);
    }

    public String getPortId() {
        return this.portId;
    }

    public void setPortId(String portId) {
        this.portId = portId;
    }

    public String getEveningAttire() {
        return this.eveningAttire;
    }

    public void setEveningAttire(String eveningAttire) {
        this.eveningAttire = eveningAttire;
    }

    public String getAllAshoreTimeStr() {
        return this.allAshoreTimeStr;
    }

    public void setAllAshoreTimeStr(String allAshoreTimeStr) {
        this.allAshoreTimeStr = allAshoreTimeStr;
    }

    public Date getAllAshoreTime() {
        return DateUtils.parseLocalTime(this.allAshoreTimeStr);
    }

    public String getAllAboardTimeStr() {
        return this.allAboardTimeStr;
    }

    public void setAllAboardTimeStr(String allAboardTimeStr) {
        this.allAboardTimeStr = allAboardTimeStr;
    }

    public Date getAllAboardTime() {
        return DateUtils.parseLocalTime(this.allAboardTimeStr);
    }

    public boolean isEmbarkationDay() {
        return this.embarkationDay;
    }

    public void setEmbarkationDay(boolean embarkationDay) {
        this.embarkationDay = embarkationDay;
    }

    public boolean isDebarkationDay() {
        return this.debarkationDay;
    }

    public void setDebarkationDay(boolean debarkationDay) {
        this.debarkationDay = debarkationDay;
    }

    public boolean isPortDay() {
        return this.portDay;
    }

    public void setPortDay(boolean portDay) {
        this.portDay = portDay;
    }

    public boolean isSeaDay() {
        return this.seaDay;
    }

    public void setSeaDay(boolean seaDay) {
        this.seaDay = seaDay;
    }

    public Weather getWeather() {
        return this.weather;
    }

    public void setWeather(Weather weather) {
        this.weather = weather;
    }

    public List<String> getDestinationInfoTopicList() {
        return this.destinationInfoTopicList;
    }

    public void setDestinationInfoTopicList(List<String> destinationInfoTopicList) {
        this.destinationInfoTopicList = destinationInfoTopicList;
    }

    public List<SpotlightTopic> getSpotlightTopics() {
        return this.spotlightTopics;
    }

    public void setSpotlightTopics(List<SpotlightTopic> spotlightTopics) {
        this.spotlightTopics = spotlightTopics;
    }

    public List<String> getPortTipsTopicList() {
        return this.portTipsTopicList;
    }

    public void setPortTipsTopicList(List<String> portTipsTopicList) {
        this.portTipsTopicList = portTipsTopicList;
    }
}
