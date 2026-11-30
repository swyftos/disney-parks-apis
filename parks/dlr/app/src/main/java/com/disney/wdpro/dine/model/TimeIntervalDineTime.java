package com.disney.wdpro.dine.model;

import android.content.Context;
import com.disney.wdpro.commons.x;
import com.disney.wdpro.dine.util.DiningTimesHelper;
import com.disney.wdpro.dine.util.TimeFormatUtility;
import com.google.common.base.s;
import com.google.common.collect.z;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: dlr-dex\classes32.dex */
public class TimeIntervalDineTime implements DineTime, Comparable<TimeIntervalDineTime> {
    private static final long serialVersionUID = 1;
    private Calendar calendarTime;

    public TimeIntervalDineTime(Calendar calendar) {
        this.calendarTime = (Calendar) calendar.clone();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass() || getTimeType() != ((DineTime) obj).getTimeType()) {
            return false;
        }
        TimeIntervalDineTime timeIntervalDineTime = (TimeIntervalDineTime) obj;
        Calendar calendar = this.calendarTime;
        return calendar != null && timeIntervalDineTime.calendarTime != null && calendar.get(11) == timeIntervalDineTime.calendarTime.get(11) && this.calendarTime.get(12) == timeIntervalDineTime.calendarTime.get(12);
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public Calendar getCalendarTime() {
        return this.calendarTime;
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public String getFormattedTime(Context context, x xVar) {
        return TimeFormatUtility.getShortTimeFormatterBasedOnSystemSettings(context, xVar).format(this.calendarTime.getTime());
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public int getHourOfDay() {
        return this.calendarTime.get(11);
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public int getMinutes() {
        return this.calendarTime.get(12);
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public int getTimeType() {
        return 1;
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public String getTimeTypeValue(x xVar) {
        return xVar.z().format(this.calendarTime.getTime());
    }

    public int hashCode() {
        Calendar calendar = this.calendarTime;
        return (calendar != null ? calendar.hashCode() : 0) * 31;
    }

    @Override // com.disney.wdpro.dine.model.DineTime
    public boolean isValidAtTime(Calendar calendar) {
        return DiningTimesHelper.isCalendarHourAfterReference(this.calendarTime, calendar) || DiningTimesHelper.isCalendarMinuteAfterReference(this.calendarTime, calendar);
    }

    @Override // java.lang.Comparable
    public int compareTo(TimeIntervalDineTime timeIntervalDineTime) {
        return z.k().f(this.calendarTime, timeIntervalDineTime.getCalendarTime()).j();
    }

    public TimeIntervalDineTime(x xVar, String str, DateFormat dateFormat) throws ParseException {
        s.s(str);
        s.s(dateFormat);
        Date date = dateFormat.parse(str);
        Calendar calendarI = xVar.i();
        this.calendarTime = calendarI;
        calendarI.setTimeInMillis(date.getTime());
        DiningTimesHelper.toHourMinuteCalendar(this.calendarTime);
    }

    public TimeIntervalDineTime(String str, x xVar) throws ParseException {
        this(xVar, str, xVar.z());
    }
}
