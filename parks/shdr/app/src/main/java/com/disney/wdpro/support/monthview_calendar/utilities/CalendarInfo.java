package com.disney.wdpro.support.monthview_calendar.utilities;

import android.text.format.DateFormat;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import java.util.Calendar;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Deprecated
public class CalendarInfo {
    private final Calendar calendar;

    public CalendarInfo(Calendar calendar) {
        Preconditions.checkNotNull(calendar, "calendar ==null");
        boolean z = false;
        Preconditions.checkArgument(calendar.get(2) >= 0 && calendar.get(2) <= 11, "invalid month");
        Preconditions.checkArgument(calendar.get(1) > Calendar.getInstance().getActualMinimum(1) && calendar.get(1) < Calendar.getInstance().getActualMaximum(1), "invalid year");
        if (calendar.get(5) >= 1 && calendar.get(5) <= 31) {
            z = true;
        }
        Preconditions.checkArgument(z, "invalid date");
        this.calendar = calendar;
    }

    public boolean equals(Object obj) {
        Calendar calendar;
        if (obj instanceof CalendarInfo) {
            calendar = ((CalendarInfo) obj).calendar;
        } else {
            if (!(obj instanceof Calendar)) {
                return false;
            }
            calendar = (Calendar) obj;
        }
        return toString().equals(DateFormat.format("yyyy-MM-dd", calendar));
    }

    public Calendar getCalendar() {
        return this.calendar;
    }

    public int hashCode() {
        return Objects.hashCode(DateFormat.format("yyyy-MM-dd", this.calendar).toString());
    }

    public String toString() {
        return DateFormat.format("yyyy-MM-dd", this.calendar).toString();
    }
}
