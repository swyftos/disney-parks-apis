package com.disney.wdpro.support.monthview_calendar.model;

import com.google.common.base.Objects;
import java.io.Serializable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Deprecated
public final class CalendarModel implements Serializable {
    private final String contentDescription;
    private final int day;
    private final DayParams dayParams;
    private final boolean isDisplayedDay;
    private final boolean isEnabledDay;
    private final int month;
    private final int year;

    public CalendarModel(int i, int i2, int i3, boolean z, boolean z2, DayParams dayParams, String str) {
        this.year = i;
        this.month = i2;
        this.day = i3;
        this.isDisplayedDay = z;
        this.isEnabledDay = z2;
        this.dayParams = dayParams;
        this.contentDescription = str;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CalendarModel) {
            CalendarModel calendarModel = (CalendarModel) obj;
            if (this.year == calendarModel.year && this.month == calendarModel.month && this.day == calendarModel.day) {
                return true;
            }
        }
        return false;
    }

    public String getContentDescription() {
        return this.contentDescription;
    }

    public int getDay() {
        return this.day;
    }

    public DayParams getDayParams() {
        return this.dayParams;
    }

    public int getMonth() {
        return this.month;
    }

    public int getYear() {
        return this.year;
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.year), Integer.valueOf(this.month), Integer.valueOf(this.day));
    }

    public boolean isDisplayedDay() {
        return this.isDisplayedDay;
    }

    public boolean isEnabledDay() {
        return this.isEnabledDay;
    }
}
