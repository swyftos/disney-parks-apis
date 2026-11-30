package com.disney.wdpro.myplanrevamp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.support.calendar.mulan_calender.bean.CalendarDateInfo;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0013J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0003JZ\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nHÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u0007HÖ\u0001J\t\u0010%\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006&"}, d2 = {"Lcom/disney/wdpro/myplanrevamp/model/CalendarData;", "Ljava/io/Serializable;", "today", "", "beginDate", "endDate", "dateRange", "", "timeZoneId", "dateList", "", "Lcom/disney/wdpro/support/calendar/mulan_calender/bean/CalendarDateInfo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)V", "getToday", "()Ljava/lang/String;", "getBeginDate", "getEndDate", "getDateRange", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTimeZoneId", "getDateList", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/myplanrevamp/model/CalendarData;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "toString", "shdr-myplan-revamp-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CalendarData implements Serializable {
    private final String beginDate;
    private final List<CalendarDateInfo> dateList;
    private final Integer dateRange;
    private final String endDate;
    private final String timeZoneId;
    private final String today;

    public CalendarData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public CalendarData(String str, String str2, String str3, Integer num, String str4, List<CalendarDateInfo> dateList) {
        Intrinsics.checkNotNullParameter(dateList, "dateList");
        this.today = str;
        this.beginDate = str2;
        this.endDate = str3;
        this.dateRange = num;
        this.timeZoneId = str4;
        this.dateList = dateList;
    }

    public /* synthetic */ CalendarData(String str, String str2, String str3, Integer num, String str4, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? 45 : num, (i & 16) != 0 ? "" : str4, (i & 32) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CalendarData copy$default(CalendarData calendarData, String str, String str2, String str3, Integer num, String str4, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calendarData.today;
        }
        if ((i & 2) != 0) {
            str2 = calendarData.beginDate;
        }
        if ((i & 4) != 0) {
            str3 = calendarData.endDate;
        }
        if ((i & 8) != 0) {
            num = calendarData.dateRange;
        }
        if ((i & 16) != 0) {
            str4 = calendarData.timeZoneId;
        }
        if ((i & 32) != 0) {
            list = calendarData.dateList;
        }
        String str5 = str4;
        List list2 = list;
        return calendarData.copy(str, str2, str3, num, str5, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getToday() {
        return this.today;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getBeginDate() {
        return this.beginDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getDateRange() {
        return this.dateRange;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getTimeZoneId() {
        return this.timeZoneId;
    }

    public final List<CalendarDateInfo> component6() {
        return this.dateList;
    }

    public final CalendarData copy(String today, String beginDate, String endDate, Integer dateRange, String timeZoneId, List<CalendarDateInfo> dateList) {
        Intrinsics.checkNotNullParameter(dateList, "dateList");
        return new CalendarData(today, beginDate, endDate, dateRange, timeZoneId, dateList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarData)) {
            return false;
        }
        CalendarData calendarData = (CalendarData) other;
        return Intrinsics.areEqual(this.today, calendarData.today) && Intrinsics.areEqual(this.beginDate, calendarData.beginDate) && Intrinsics.areEqual(this.endDate, calendarData.endDate) && Intrinsics.areEqual(this.dateRange, calendarData.dateRange) && Intrinsics.areEqual(this.timeZoneId, calendarData.timeZoneId) && Intrinsics.areEqual(this.dateList, calendarData.dateList);
    }

    public final String getBeginDate() {
        return this.beginDate;
    }

    public final List<CalendarDateInfo> getDateList() {
        return this.dateList;
    }

    public final Integer getDateRange() {
        return this.dateRange;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getTimeZoneId() {
        return this.timeZoneId;
    }

    public final String getToday() {
        return this.today;
    }

    public int hashCode() {
        String str = this.today;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.beginDate;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.endDate;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.dateRange;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.timeZoneId;
        return ((iHashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.dateList.hashCode();
    }

    public String toString() {
        return "CalendarData(today=" + this.today + ", beginDate=" + this.beginDate + ", endDate=" + this.endDate + ", dateRange=" + this.dateRange + ", timeZoneId=" + this.timeZoneId + ", dateList=" + this.dateList + ")";
    }
}
