package com.disney.cruise.disneycruise.model;

import android.text.TextUtils;
import com.disney.wdpro.commons.utils.CollectionsUtils;
import com.go.disney.disneycruise.onboard.util.OnBoardDateUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
public class ItineraryItem implements Serializable {
    public String arriveByTime;
    public List<String> categories;
    private List<BookableCta> ctas;
    private String date;
    private transient int dayActivityCount;
    private transient int dayActivityPosition;
    public String displayDuration;
    public String duration;
    private String endDate;
    private transient Date endDateTime;
    public String endTime;

    @SerializedName("participants")
    public List<Guest> guests;
    private boolean hasAttire;
    public String id;
    public int incrementalId;
    public String locationName;
    public String mealPeriodType;
    public String meetingLocation;
    public String name;
    private long[] reminderTimes;
    public String scheduleId;
    private transient Date startDate;
    public String startTime;
    public Integer tableNumber;
    public transient int type;
    public String venueId;

    public ItineraryItem() {
        this(3);
    }

    public ItineraryItem(int type) {
        this.type = type;
    }

    public boolean isDiningReservation() {
        return !CollectionsUtils.isNullOrEmpty(getCategories()) && getCategories().contains("dining-reservation");
    }

    public boolean isBookable() {
        return 1 == this.type;
    }

    public String getArrivalTime() {
        return "";
    }

    public boolean isMainDining() {
        return 2 == this.type;
    }

    public boolean isBreakfast() {
        return 4 == this.type;
    }

    public int getDayActivityPosition() {
        return this.dayActivityPosition;
    }

    public void setDayActivityPosition(int dayActivityPosition) {
        this.dayActivityPosition = dayActivityPosition;
    }

    public int getDayActivityCount() {
        return this.dayActivityCount;
    }

    public void setDayActivityCount(int dayActivityCount) {
        this.dayActivityCount = dayActivityCount;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getScheduleId() {
        return this.scheduleId;
    }

    public void setScheduleId(String scheduleId) {
        this.scheduleId = scheduleId;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDate() {
        return this.date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getEndDate() {
        return this.endDate;
    }

    public void setEndDate(String endDate) {
        this.endDate = endDate;
    }

    public Date getStartTimeDateObj() {
        return DateUtils.parseLocalTime(this.startTime);
    }

    public String getStartTime() {
        return this.startTime;
    }

    public void setStartTime(String startTime) {
        this.startTime = startTime;
    }

    public Date getEndTimeDateObj() {
        return DateUtils.parseLocalTime(this.endTime);
    }

    public String getEndTime() {
        return this.endTime;
    }

    public void setEndTime(String endTime) {
        this.endTime = endTime;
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

    public String getMeetingLocation() {
        return this.meetingLocation;
    }

    public String getArriveByTime() {
        return this.arriveByTime;
    }

    public String getMealPeriodType() {
        return this.mealPeriodType;
    }

    public String getVenueId() {
        return this.venueId;
    }

    public void setVenueId(String venueId) {
        this.venueId = venueId;
    }

    public String getLocationName() {
        return this.locationName;
    }

    public void setLocationName(String locationName) {
        this.locationName = locationName;
    }

    public List<Guest> getGuests() {
        return this.guests;
    }

    public Integer getTableNumber() {
        return this.tableNumber;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getCategories() {
        return this.categories;
    }

    public void setCategories(List<String> categories) {
        this.categories = categories;
    }

    public boolean isHasAttire() {
        return this.hasAttire;
    }

    public void setHasAttire(boolean hasAttire) {
        this.hasAttire = hasAttire;
    }

    public Date getStartDate() {
        if (this.startDate == null) {
            this.startDate = DateUtils.parseLocalDateTime(getDate(), getStartTime());
        }
        return this.startDate;
    }

    public Date getEndDateTime() {
        if (this.endDateTime == null) {
            this.endDateTime = DateUtils.parseLocalDateTime(getDate(), getEndTime());
        }
        return this.endDateTime;
    }

    public Date getArriveByTimeAsDate() {
        return DateUtils.parseLocalTime(getArriveByTime());
    }

    public long[] getReminderTimes() {
        return this.reminderTimes;
    }

    public long getLowestReminder() {
        long[] jArr = this.reminderTimes;
        long j = jArr[0];
        for (long j2 : jArr) {
            if (j2 < j) {
                j = j2;
            }
        }
        return j;
    }

    public void setReminderTimes(long[] reminderTimes) {
        this.reminderTimes = reminderTimes;
    }

    public List<BookableCta> getCtas() {
        return this.ctas;
    }

    public void setCtas(List<BookableCta> ctas) {
        this.ctas = ctas;
    }

    public void calculateEndDate() {
        String date = getDate();
        Date startTimeDateObj = getStartTimeDateObj();
        Date endTimeDateObj = getEndTimeDateObj();
        if (!TextUtils.isEmpty(date) && startTimeDateObj != null && endTimeDateObj != null && endTimeDateObj.getTime() < startTimeDateObj.getTime()) {
            setEndDate(DateUtils.addTimeToLocalDate(date, TimeUnit.DAYS.toMillis(1L)));
        } else {
            setEndDate(date);
        }
    }

    public boolean isPastActivity() {
        return DateUtils.parseLocalDateTime(getEndDate(), getEndTime()).before(OnBoardDateUtils.getCurrentDate());
    }
}
