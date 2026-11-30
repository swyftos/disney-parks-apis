package com.disney.cruise.disneycruise.model;

import com.disney.cruise.disneycruise.adapters.ViewType;
import com.disney.wdpro.commons.adapter.RecyclerViewType;
import com.go.disney.disneycruise.athome.vendomatic.ConfigValueConstants;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class FinderVenueInfo implements RecyclerViewType {
    private String area;
    private String category;
    private String date;
    private List<String> filterCategories;
    private String name;
    private List<ScheduleTime> scheduleTimeList;
    private List<Date> showtimeList;
    private String showtimesText;
    private boolean theatre;
    private String thumbnailUrl;
    private String venueId;
    private String venueIdDateHashCode;

    public String getVenueId() {
        return this.venueId;
    }

    public void setVenueId(String venueId) {
        this.venueId = venueId;
    }

    public void setVenueIdDateHashCode(String venueIdDateHashCode) {
        this.venueIdDateHashCode = venueIdDateHashCode;
    }

    public String getThumbnailUrl() {
        return this.thumbnailUrl;
    }

    public void setThumbnailUrl(String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getArea() {
        return this.area;
    }

    public void setArea(String area) {
        this.area = area;
    }

    public List<ScheduleTime> getScheduleTimeList() {
        return this.scheduleTimeList;
    }

    public void setScheduleTimeList(List<ScheduleTime> scheduleTimeList) {
        this.scheduleTimeList = scheduleTimeList;
    }

    public List<Date> getShowtimeList() {
        return this.showtimeList;
    }

    public void setShowtimeList(List<Date> showtimeList) {
        this.showtimeList = showtimeList;
    }

    public static List<Date> showtimeStringListToDateList(String rawList) {
        if (rawList == null) {
            return null;
        }
        String[] strArrSplit = rawList.split(ConfigValueConstants.TERMS_AND_CONDITIONS_USER_DATA_SEPARATOR_REGEX);
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            arrayList.add(DateUtils.parseLocalDateTime(str));
        }
        return arrayList;
    }

    public String getShowtimesText() {
        return this.showtimesText;
    }

    public void setShowtimesText(String showtimesText) {
        this.showtimesText = showtimesText;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public boolean isTheatre() {
        return this.theatre;
    }

    public void setTheatre(boolean theatre) {
        this.theatre = theatre;
    }

    @Override // com.disney.wdpro.commons.adapter.RecyclerViewType
    public int getViewType() {
        return ViewType.VENUE_INFO_ELEMENT.ordinal();
    }

    public boolean isPastVenueDate() {
        return DateUtils.addTimeToDate(DateUtils.parseLocalDate(this.date), TimeUnit.DAYS.toMillis(1L)).before(OnBoardDateUtils.getCurrentDate());
    }

    public String getCategory() {
        return this.category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public List<String> getFilterCategories() {
        return this.filterCategories;
    }

    public void setFilterCategories(List<String> filterCategories) {
        this.filterCategories = filterCategories;
    }
}
