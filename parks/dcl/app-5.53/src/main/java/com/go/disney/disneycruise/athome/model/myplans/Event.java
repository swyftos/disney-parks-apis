package com.go.disney.disneycruise.athome.model.myplans;

import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import com.go.disney.disneycruise.onboard.analytics.OnBoardMetricsAnalyticsConstants;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
public class Event implements Serializable {

    @SerializedName("allDay")
    @Expose
    private Boolean allDay;

    @SerializedName("cancelable")
    @Expose
    private Boolean cancelable;

    @SerializedName("checkNavigatorForTime")
    @Expose
    private boolean checkNavigatorForTime;

    @SerializedName("descriptions")
    @Expose
    private String descriptions;

    @SerializedName("endDateTime")
    @Expose
    private String endDateTime;

    @SerializedName("guests")
    @Expose
    private List<String> guests;

    @SerializedName(AnalyticsConstants.EVENT_ID)
    @Expose
    private String id;

    @SerializedName("links")
    @Expose
    private Links links;

    @SerializedName("locations")
    @Expose
    private List<MyPlanEventLocation> locations;

    @SerializedName(OnBoardMetricsAnalyticsConstants.MEDIA)
    @Expose
    private MyPlanMedia media;

    @SerializedName(AppMeasurementSdk.ConditionalUserProperty.NAME)
    @Expose
    private String name;

    @SerializedName(AnalyticsConstants.PORT_CODE)
    @Expose
    private String portCode;

    @SerializedName("pricePerGuest")
    @Expose
    private List<PricePerGuest> pricePerGuest;

    @SerializedName("refundable")
    @Expose
    private Boolean refundable;

    @SerializedName("specialActivity")
    @Expose
    private Boolean specialActivity;

    @SerializedName(AnalyticsConstants.EVENT_START_DATE_TIME)
    @Expose
    private String startDateTime;

    @SerializedName("subType")
    @Expose
    private String subType;

    @SerializedName("type")
    @Expose
    private String type;

    @SerializedName("webLinks")
    @Expose
    private WebLinks webLinks;

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getType() {
        return this.type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getSubType() {
        return this.subType;
    }

    public void setSubType(String subType) {
        this.subType = subType;
    }

    public String getStartDateTime() {
        return this.startDateTime;
    }

    public void setStartDateTime(String startDateTime) {
        this.startDateTime = startDateTime;
    }

    public String getPortCode() {
        return this.portCode;
    }

    public void setPortCode(String portCode) {
        this.portCode = portCode;
    }

    public MyPlanMedia getMedia() {
        return this.media;
    }

    public void setMedia(MyPlanMedia media) {
        this.media = media;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Links getLinks() {
        return this.links;
    }

    public void setLinks(Links links) {
        this.links = links;
    }

    public WebLinks getWebLinks() {
        return this.webLinks;
    }

    public void setWebLinks(WebLinks webLinks) {
        this.webLinks = webLinks;
    }

    public String getEndDateTime() {
        return this.endDateTime;
    }

    public void setEndDateTime(String endDateTime) {
        this.endDateTime = endDateTime;
    }

    public Boolean getAllDay() {
        return this.allDay;
    }

    public void setAllDay(Boolean allDay) {
        this.allDay = allDay;
    }

    public List<MyPlanEventLocation> getLocations() {
        return this.locations;
    }

    public void setLocations(List<MyPlanEventLocation> locations) {
        this.locations = locations;
    }

    public List<String> getGuests() {
        return this.guests;
    }

    public void setGuests(List<String> guests) {
        this.guests = guests;
    }

    public Boolean getCancelable() {
        return this.cancelable;
    }

    public void setCancelable(Boolean cancelable) {
        this.cancelable = cancelable;
    }

    public Boolean getSpecialActivity() {
        return this.specialActivity;
    }

    public void setSpecialActivity(Boolean specialActivity) {
        this.specialActivity = specialActivity;
    }

    public Boolean getRefundable() {
        return this.refundable;
    }

    public void setRefundable(Boolean refundable) {
        this.refundable = refundable;
    }

    public List<PricePerGuest> getPricePerGuest() {
        return this.pricePerGuest;
    }

    public void setPricePerGuest(List<PricePerGuest> pricePerGuest) {
        this.pricePerGuest = pricePerGuest;
    }

    public String getDescriptions() {
        return this.descriptions;
    }

    public void setDescriptions(String descriptions) {
        this.descriptions = descriptions;
    }

    public boolean isCheckNavigatorForTime() {
        return this.checkNavigatorForTime;
    }

    public void setCheckNavigatorForTime(boolean checkNavigatorForTime) {
        this.checkNavigatorForTime = checkNavigatorForTime;
    }
}
