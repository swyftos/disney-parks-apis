package com.disney.wdpro.facility.dto;

import com.disney.wdpro.commons.x;
import java.text.ParseException;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
public class ScheduleEntryDTO {
    private String date;
    private String endTime;
    private String startTime;
    private String type;

    private Calendar getCalendar(String str, String str2, boolean z, String str3) {
        x xVar = new x(TimeZone.getTimeZone(str3), Locale.US);
        Calendar calendarI = xVar.i();
        Calendar calendarI2 = xVar.i();
        try {
            calendarI.setTime(xVar.y().parse(str));
            if (z) {
                calendarI.add(6, 1);
            }
            calendarI2.setTime(xVar.z().parse(str2));
            calendarI.set(11, calendarI2.get(11));
            calendarI.set(12, calendarI2.get(12));
            return calendarI;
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
