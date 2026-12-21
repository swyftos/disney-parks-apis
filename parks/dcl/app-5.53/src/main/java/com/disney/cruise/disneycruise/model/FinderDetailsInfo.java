package com.disney.cruise.disneycruise.model;

import android.text.TextUtils;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import java.util.List;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class FinderDetailsInfo {
    private String activityId;
    private List<BookableCta> ctas;
    private String description;
    private Boolean hasMenu;
    private String iconCode;
    private String imageUrl;
    private boolean isBookableEnabled;
    private Boolean roomService;
    private String scheduleTimeId;
    private int schedulesCount;
    private String title;
    private String venueArea;
    private String venueId;
    private List<VenueOperatingHours> venueOperatingHoursList;
    private String venueType;

    private enum VenueType {
        DINING,
        STANDARD
    }

    public FinderDetailsInfo() {
        Boolean bool = Boolean.FALSE;
        this.hasMenu = bool;
        this.roomService = bool;
    }

    public void setScheduleTimeId(String scheduleTimeId) {
        this.scheduleTimeId = scheduleTimeId;
    }

    public String getImageUrl() {
        return this.imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getVenueArea() {
        return this.venueArea;
    }

    public void setVenueArea(String venueArea) {
        this.venueArea = venueArea;
    }

    public String getIconCode() {
        return this.iconCode;
    }

    public void setIconCode(String iconCode) {
        this.iconCode = iconCode;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<VenueOperatingHours> getVenueOperatingHoursList() {
        return this.venueOperatingHoursList;
    }

    public void setVenueOperatingHoursList(List<VenueOperatingHours> scheduleTimeList) {
        this.venueOperatingHoursList = scheduleTimeList;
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

    public boolean isActivity() {
        return !TextUtils.isEmpty(this.activityId);
    }

    public void setVenueType(String venueType) {
        this.venueType = venueType;
    }

    public boolean isDiningVenue() {
        return this.venueType.equals(VenueType.DINING.name());
    }

    public boolean hasSchedules() {
        return this.schedulesCount > 0;
    }

    public void setSchedulesCount(int schedulesCount) {
        this.schedulesCount = schedulesCount;
    }

    public void setHasMenu(Boolean hasMenu) {
        this.hasMenu = hasMenu;
    }

    public Boolean isRoomService() {
        return this.roomService;
    }

    public void setRoomService(Boolean roomService) {
        this.roomService = roomService;
    }

    public List<BookableCta> getCtas() {
        return this.ctas;
    }

    public void setCtas(List<BookableCta> ctas) {
        this.ctas = ctas;
    }

    public boolean hasCta() {
        return !CollectionsUtils.isNullOrEmpty(getCtas());
    }

    public boolean isBookableEnabled() {
        return this.isBookableEnabled;
    }

    public void setBookableEnabled(boolean bookableEnabled) {
        this.isBookableEnabled = bookableEnabled;
    }
}
