package com.disney.wdpro.facility.dto;

import com.disney.wdpro.commons.x;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
public class ScheduleEntryDTO {
    private String date;
    private String endTime;
    private String startTime;
    private String type;

    private Calendar getCalendar(String str, String str2, boolean z, String str3) {
        x xVar = new x(TimeZone.getTimeZone(str3), Locale.US);
        Calendar calendarH = xVar.h();
        Calendar calendarH2 = xVar.h();
        try {
            calendarH.setTime(xVar.q().parse(str));
            if (z) {
                calendarH.add(6, 1);
            }
            calendarH2.setTime(xVar.r().parse(str2));
            calendarH.set(11, calendarH2.get(11));
            calendarH.set(12, calendarH2.get(12));
            return calendarH;
        } catch (ParseException e) {
            throw new RuntimeException(e);
        }
    }

    public String getDate() {
        return this.date;
    }

    public String getEndTime() {
        return this.endTime;
    }

    public long getEndTimeEpoc(String str) {
        String str2 = this.date;
        String str3 = this.endTime;
        return getCalendar(str2, str3, this.startTime.compareTo(str3) > 0, str).getTimeInMillis();
    }

    public String getStartTime() {
        return this.startTime;
    }

    public long getStartTimeEpoc(String str) {
        return getCalendar(this.date, this.startTime, false, str).getTimeInMillis();
    }

    public String getType() {
        return this.type;
    }

    public String toString() {
        return String.format(Locale.US, "{type: %s, date: %s, startTime: %s, endTime: %s}", this.type, this.date, this.startTime, this.endTime);
    }
}
