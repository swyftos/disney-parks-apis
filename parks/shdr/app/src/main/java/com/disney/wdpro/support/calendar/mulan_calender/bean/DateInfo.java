package com.disney.wdpro.support.calendar.mulan_calender.bean;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.profile_ui.utils.Constants;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.Calendar;
import java.util.Date;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001:\u0001,B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\u0016\u001a\u00020\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u000e\u0010\u001a\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u0017J\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u001d\u001a\u00020\u001eJ\u0006\u0010\u001f\u001a\u00020\u001eJ\u0011\u0010 \u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u0000H\u0086\u0002J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J'\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\t\u0010+\u001a\u00020\u001eHÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006-"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo;", "Ljava/io/Serializable;", "year", "", "month", "day", "<init>", "(III)V", "getYear", "()I", "setYear", "(I)V", "getMonth", "setMonth", "getDay", "setDay", "type", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo$DateType;", "getType", "()Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo$DateType;", "setType", "(Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo$DateType;)V", "toCalendar", "Ljava/util/Calendar;", "timeInMillis", "", "toDate", "calendar", "fromString", "dateString", "", "format", "compareTo", RtspHeaders.DATE, "component1", "component2", "component3", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "DateType", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class DateInfo implements Serializable {
    private int day;
    private int month;
    private DateType type;
    private int year;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0006\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006¨\u0006\u0007"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/bean/DateInfo$DateType;", "", "<init>", "(Ljava/lang/String;I)V", "PREV", "CURRENT", "NEXT", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public enum DateType {
        PREV,
        CURRENT,
        NEXT;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntriesKt.enumEntries(values());

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }
    }

    public DateInfo() {
        this(0, 0, 0, 7, null);
    }

    public DateInfo(int i, int i2, int i3) {
        this.year = i;
        this.month = i2;
        this.day = i3;
        this.type = DateType.CURRENT;
    }

    public /* synthetic */ DateInfo(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 2025 : i, (i4 & 2) != 0 ? 1 : i2, (i4 & 4) != 0 ? 1 : i3);
    }

    public static /* synthetic */ DateInfo copy$default(DateInfo dateInfo, int i, int i2, int i3, int i4, Object obj) {
        if ((i4 & 1) != 0) {
            i = dateInfo.year;
        }
        if ((i4 & 2) != 0) {
            i2 = dateInfo.month;
        }
        if ((i4 & 4) != 0) {
            i3 = dateInfo.day;
        }
        return dateInfo.copy(i, i2, i3);
    }

    public final int compareTo(DateInfo date) throws ParseException {
        Intrinsics.checkNotNullParameter(date, "date");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        Date date2 = simpleDateFormat.parse(this.year + Constants.STRIP_LINE + this.month + Constants.STRIP_LINE + this.day);
        Date date3 = simpleDateFormat.parse(date.year + Constants.STRIP_LINE + date.month + Constants.STRIP_LINE + date.day);
        if (date2.after(date3)) {
            return 1;
        }
        return date2.before(date3) ? -1 : 0;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getYear() {
        return this.year;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getDay() {
        return this.day;
    }

    public final DateInfo copy(int year, int month, int day) {
        return new DateInfo(year, month, day);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DateInfo)) {
            return false;
        }
        DateInfo dateInfo = (DateInfo) other;
        return this.year == dateInfo.year && this.month == dateInfo.month && this.day == dateInfo.day;
    }

    public final String format() {
        String strValueOf = String.valueOf(this.month);
        String strValueOf2 = String.valueOf(this.day);
        int i = this.month;
        if (i < 10) {
            strValueOf = "0" + i;
        }
        int i2 = this.day;
        if (i2 < 10) {
            strValueOf2 = "0" + i2;
        }
        String str = this.year + Constants.STRIP_LINE + strValueOf + Constants.STRIP_LINE + strValueOf2;
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final DateInfo fromString(String dateString) {
        Intrinsics.checkNotNullParameter(dateString, "dateString");
        try {
            LocalDate localDate = LocalDate.parse(dateString);
            return new DateInfo(localDate.getYear(), localDate.getMonthValue(), localDate.getDayOfMonth());
        } catch (DateTimeParseException unused) {
            return null;
        }
    }

    public final int getDay() {
        return this.day;
    }

    public final int getMonth() {
        return this.month;
    }

    public final DateType getType() {
        return this.type;
    }

    public final int getYear() {
        return this.year;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.year) * 31) + Integer.hashCode(this.month)) * 31) + Integer.hashCode(this.day);
    }

    public final void setDay(int i) {
        this.day = i;
    }

    public final void setMonth(int i) {
        this.month = i;
    }

    public final void setType(DateType dateType) {
        Intrinsics.checkNotNullParameter(dateType, "<set-?>");
        this.type = dateType;
    }

    public final void setYear(int i) {
        this.year = i;
    }

    public final long timeInMillis() {
        return toCalendar().getTimeInMillis();
    }

    public final Calendar toCalendar() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(1, this.year);
        calendar.set(2, this.month - 1);
        calendar.set(5, this.day);
        Intrinsics.checkNotNull(calendar);
        return calendar;
    }

    public final DateInfo toDate(Calendar calendar) {
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        this.year = calendar.get(1);
        this.month = calendar.get(2) + 1;
        this.day = calendar.get(5);
        return this;
    }

    public String toString() {
        return "DateInfo(year=" + this.year + ", month=" + this.month + ", day=" + this.day + ")";
    }
}
