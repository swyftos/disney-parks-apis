package com.disney.wdpro.support.calendar.mulan_calender.bean;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.android.exoplayer2.source.rtsp.RtspHeaders;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J2\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/support/calendar/mulan_calender/bean/CalendarDateInfo;", "Ljava/io/Serializable;", RtspHeaders.DATE, "", "hasPlan", "", "description", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)V", "getDate", "()Ljava/lang/String;", "getHasPlan", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getDescription", "component1", "component2", "component3", UIProperty.action_type_copy, "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/support/calendar/mulan_calender/bean/CalendarDateInfo;", "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class CalendarDateInfo implements Serializable {
    private final String date;
    private final String description;
    private final Boolean hasPlan;

    public CalendarDateInfo() {
        this(null, null, null, 7, null);
    }

    public CalendarDateInfo(String str, Boolean bool, String str2) {
        this.date = str;
        this.hasPlan = bool;
        this.description = str2;
    }

    public /* synthetic */ CalendarDateInfo(String str, Boolean bool, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? Boolean.FALSE : bool, (i & 4) != 0 ? "" : str2);
    }

    public static /* synthetic */ CalendarDateInfo copy$default(CalendarDateInfo calendarDateInfo, String str, Boolean bool, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = calendarDateInfo.date;
        }
        if ((i & 2) != 0) {
            bool = calendarDateInfo.hasPlan;
        }
        if ((i & 4) != 0) {
            str2 = calendarDateInfo.description;
        }
        return calendarDateInfo.copy(str, bool, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHasPlan() {
        return this.hasPlan;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public final CalendarDateInfo copy(String date, Boolean hasPlan, String description) {
        return new CalendarDateInfo(date, hasPlan, description);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarDateInfo)) {
            return false;
        }
        CalendarDateInfo calendarDateInfo = (CalendarDateInfo) other;
        return Intrinsics.areEqual(this.date, calendarDateInfo.date) && Intrinsics.areEqual(this.hasPlan, calendarDateInfo.hasPlan) && Intrinsics.areEqual(this.description, calendarDateInfo.description);
    }

    public final String getDate() {
        return this.date;
    }

    public final String getDescription() {
        return this.description;
    }

    public final Boolean getHasPlan() {
        return this.hasPlan;
    }

    public int hashCode() {
        String str = this.date;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.hasPlan;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.description;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "CalendarDateInfo(date=" + this.date + ", hasPlan=" + this.hasPlan + ", description=" + this.description + ")";
    }
}
