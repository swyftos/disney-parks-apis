package com.disney.cruise.disneycruise.model;

import android.text.TextUtils;
import com.go.disney.disneycruise.util.DateUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.Serializable;
import java.util.Date;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes3.dex */
@Instrumented
public class ActivityReminder implements Serializable, Comparable {
    private Plan plan;
    private long reminderTime;

    public ActivityReminder(Plan plan) {
        this.plan = plan;
    }

    public Plan getPlan() {
        return this.plan;
    }

    public long getReminderTime() {
        return this.reminderTime;
    }

    public void setReminderTime(long reminderTime) {
        this.reminderTime = reminderTime;
    }

    public int getId() {
        String strValueOf = String.valueOf(this.reminderTime);
        Plan plan = this.plan;
        if (plan != null && plan.getScheduleTime() != null && this.plan.getScheduleTime().getId() != null) {
            return this.plan.getScheduleTime().getId().concat(strValueOf).hashCode();
        }
        return getLocation().concat(DateUtils.formatLocalDateTime(getFullStartDate())).concat(strValueOf).hashCode();
    }

    public String getName() {
        if (this.plan.isMainDining()) {
            return "Dinner";
        }
        if (this.plan.isOpenSeatingLunch()) {
            return "Open-seating lunch";
        }
        if (this.plan.isOpenSeatingBreakfast()) {
            return "Open-seating breakfast";
        }
        if (this.plan.isDiningReservation()) {
            return "Your Dining Reservation";
        }
        if (this.plan.isBreakfast()) {
            return "Breakfast";
        }
        return this.plan.getName();
    }

    public String getStartTime() {
        return DateUtils.format12HourTime(this.plan.getStartDate());
    }

    public Date getFullStartDate() {
        Plan plan = this.plan;
        return plan != null ? plan.getStartDate() : new Date();
    }

    public boolean isSafetyDrill() {
        Iterator<String> it = this.plan.getAllCategories().iterator();
        while (it.hasNext()) {
            if ("muster-drill".equals(it.next())) {
                return true;
            }
        }
        return false;
    }

    public boolean hasMealPeriodType() {
        Plan plan = this.plan;
        return (plan == null || plan.mealPeriodType == null) ? false : true;
    }

    public String getLocation() {
        if (this.plan.isOpenSeatingBreakfast() || this.plan.isOpenSeatingLunch()) {
            return this.plan.getOpenSeatingLocation();
        }
        String strReplace = !TextUtils.isEmpty(this.plan.getLocation()) ? this.plan.getLocation().replace("\n", " on ") : "";
        String locationArea = !TextUtils.isEmpty(this.plan.getLocationArea()) ? this.plan.getLocationArea() : "";
        String locationName = TextUtils.isEmpty(this.plan.getLocationName()) ? "" : this.plan.getLocationName();
        if (TextUtils.isEmpty(locationArea) || TextUtils.isEmpty(locationName)) {
            return strReplace;
        }
        return locationName + " on " + locationArea;
    }

    public String getAsJson() {
        return GsonInstrumentation.toJson(new Gson(), this);
    }

    public static ActivityReminder getFromJson(String json) {
        return (ActivityReminder) GsonInstrumentation.fromJson(new Gson(), json, new TypeToken<ActivityReminder>() { // from class: com.disney.cruise.disneycruise.model.ActivityReminder.1
        }.getType());
    }

    public boolean equals(Object obj) {
        return ((ActivityReminder) obj).plan.equals(this.plan);
    }

    public int hashCode() {
        return Objects.hash(this.plan, Long.valueOf(this.reminderTime));
    }

    @Override // java.lang.Comparable
    public int compareTo(Object o) {
        return getFullStartDate().compareTo(((ActivityReminder) o).getFullStartDate());
    }
}
