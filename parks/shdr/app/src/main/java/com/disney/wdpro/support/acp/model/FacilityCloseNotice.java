package com.disney.wdpro.support.acp.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\bA\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u007f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003\u0012\u0006\u0010\u0010\u001a\u00020\u0003\u0012\u0006\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0003HÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\u0003HÆ\u0003J\t\u0010<\u001a\u00020\u0003HÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\t\u0010@\u001a\u00020\u0003HÆ\u0003J\t\u0010A\u001a\u00020\u0003HÆ\u0003J\t\u0010B\u001a\u00020\u0003HÆ\u0003J\u009f\u0001\u0010C\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010D\u001a\u00020E2\b\u0010F\u001a\u0004\u0018\u00010GHÖ\u0003J\t\u0010H\u001a\u00020IHÖ\u0001J\t\u0010J\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001a\u0010\f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017R\u001a\u0010\r\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0015\"\u0004\b+\u0010\u0017R\u001a\u0010\u000e\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u0015\"\u0004\b-\u0010\u0017R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017¨\u0006K"}, d2 = {"Lcom/disney/wdpro/support/acp/model/FacilityCloseNotice;", "Ljava/io/Serializable;", "CastClose", "", "EventClose", "OtherCloseReason", "ScheduledClosedDay", "RefurbishmentClose", "PrivateEvent", "SeasonalClose", "WeatherClose", "WaitTimeDown", "WaitTimeRenewal", "WaitTimeComingSoon", "defaultCloseReason", "TempQueueStop", "OnlyForExit", "NoMoreQueueForToday", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCastClose", "()Ljava/lang/String;", "setCastClose", "(Ljava/lang/String;)V", "getEventClose", "setEventClose", "getOtherCloseReason", "setOtherCloseReason", "getScheduledClosedDay", "setScheduledClosedDay", "getRefurbishmentClose", "setRefurbishmentClose", "getPrivateEvent", "setPrivateEvent", "getSeasonalClose", "setSeasonalClose", "getWeatherClose", "setWeatherClose", "getWaitTimeDown", "setWaitTimeDown", "getWaitTimeRenewal", "setWaitTimeRenewal", "getWaitTimeComingSoon", "setWaitTimeComingSoon", "getDefaultCloseReason", "setDefaultCloseReason", "getTempQueueStop", "setTempQueueStop", "getOnlyForExit", "setOnlyForExit", "getNoMoreQueueForToday", "setNoMoreQueueForToday", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class FacilityCloseNotice implements Serializable {
    private String CastClose;
    private String EventClose;
    private String NoMoreQueueForToday;
    private String OnlyForExit;
    private String OtherCloseReason;
    private String PrivateEvent;
    private String RefurbishmentClose;
    private String ScheduledClosedDay;
    private String SeasonalClose;
    private String TempQueueStop;
    private String WaitTimeComingSoon;
    private String WaitTimeDown;
    private String WaitTimeRenewal;
    private String WeatherClose;
    private String defaultCloseReason;

    public FacilityCloseNotice(String CastClose, String EventClose, String OtherCloseReason, String ScheduledClosedDay, String RefurbishmentClose, String PrivateEvent, String SeasonalClose, String WeatherClose, String WaitTimeDown, String WaitTimeRenewal, String WaitTimeComingSoon, String defaultCloseReason, String TempQueueStop, String OnlyForExit, String NoMoreQueueForToday) {
        Intrinsics.checkNotNullParameter(CastClose, "CastClose");
        Intrinsics.checkNotNullParameter(EventClose, "EventClose");
        Intrinsics.checkNotNullParameter(OtherCloseReason, "OtherCloseReason");
        Intrinsics.checkNotNullParameter(ScheduledClosedDay, "ScheduledClosedDay");
        Intrinsics.checkNotNullParameter(RefurbishmentClose, "RefurbishmentClose");
        Intrinsics.checkNotNullParameter(PrivateEvent, "PrivateEvent");
        Intrinsics.checkNotNullParameter(SeasonalClose, "SeasonalClose");
        Intrinsics.checkNotNullParameter(WeatherClose, "WeatherClose");
        Intrinsics.checkNotNullParameter(WaitTimeDown, "WaitTimeDown");
        Intrinsics.checkNotNullParameter(WaitTimeRenewal, "WaitTimeRenewal");
        Intrinsics.checkNotNullParameter(WaitTimeComingSoon, "WaitTimeComingSoon");
        Intrinsics.checkNotNullParameter(defaultCloseReason, "defaultCloseReason");
        Intrinsics.checkNotNullParameter(TempQueueStop, "TempQueueStop");
        Intrinsics.checkNotNullParameter(OnlyForExit, "OnlyForExit");
        Intrinsics.checkNotNullParameter(NoMoreQueueForToday, "NoMoreQueueForToday");
        this.CastClose = CastClose;
        this.EventClose = EventClose;
        this.OtherCloseReason = OtherCloseReason;
        this.ScheduledClosedDay = ScheduledClosedDay;
        this.RefurbishmentClose = RefurbishmentClose;
        this.PrivateEvent = PrivateEvent;
        this.SeasonalClose = SeasonalClose;
        this.WeatherClose = WeatherClose;
        this.WaitTimeDown = WaitTimeDown;
        this.WaitTimeRenewal = WaitTimeRenewal;
        this.WaitTimeComingSoon = WaitTimeComingSoon;
        this.defaultCloseReason = defaultCloseReason;
        this.TempQueueStop = TempQueueStop;
        this.OnlyForExit = OnlyForExit;
        this.NoMoreQueueForToday = NoMoreQueueForToday;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCastClose() {
        return this.CastClose;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getWaitTimeRenewal() {
        return this.WaitTimeRenewal;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getWaitTimeComingSoon() {
        return this.WaitTimeComingSoon;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getDefaultCloseReason() {
        return this.defaultCloseReason;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getTempQueueStop() {
        return this.TempQueueStop;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getOnlyForExit() {
        return this.OnlyForExit;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getNoMoreQueueForToday() {
        return this.NoMoreQueueForToday;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getEventClose() {
        return this.EventClose;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getOtherCloseReason() {
        return this.OtherCloseReason;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getScheduledClosedDay() {
        return this.ScheduledClosedDay;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getRefurbishmentClose() {
        return this.RefurbishmentClose;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getPrivateEvent() {
        return this.PrivateEvent;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getSeasonalClose() {
        return this.SeasonalClose;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getWeatherClose() {
        return this.WeatherClose;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getWaitTimeDown() {
        return this.WaitTimeDown;
    }

    public final FacilityCloseNotice copy(String CastClose, String EventClose, String OtherCloseReason, String ScheduledClosedDay, String RefurbishmentClose, String PrivateEvent, String SeasonalClose, String WeatherClose, String WaitTimeDown, String WaitTimeRenewal, String WaitTimeComingSoon, String defaultCloseReason, String TempQueueStop, String OnlyForExit, String NoMoreQueueForToday) {
        Intrinsics.checkNotNullParameter(CastClose, "CastClose");
        Intrinsics.checkNotNullParameter(EventClose, "EventClose");
        Intrinsics.checkNotNullParameter(OtherCloseReason, "OtherCloseReason");
        Intrinsics.checkNotNullParameter(ScheduledClosedDay, "ScheduledClosedDay");
        Intrinsics.checkNotNullParameter(RefurbishmentClose, "RefurbishmentClose");
        Intrinsics.checkNotNullParameter(PrivateEvent, "PrivateEvent");
        Intrinsics.checkNotNullParameter(SeasonalClose, "SeasonalClose");
        Intrinsics.checkNotNullParameter(WeatherClose, "WeatherClose");
        Intrinsics.checkNotNullParameter(WaitTimeDown, "WaitTimeDown");
        Intrinsics.checkNotNullParameter(WaitTimeRenewal, "WaitTimeRenewal");
        Intrinsics.checkNotNullParameter(WaitTimeComingSoon, "WaitTimeComingSoon");
        Intrinsics.checkNotNullParameter(defaultCloseReason, "defaultCloseReason");
        Intrinsics.checkNotNullParameter(TempQueueStop, "TempQueueStop");
        Intrinsics.checkNotNullParameter(OnlyForExit, "OnlyForExit");
        Intrinsics.checkNotNullParameter(NoMoreQueueForToday, "NoMoreQueueForToday");
        return new FacilityCloseNotice(CastClose, EventClose, OtherCloseReason, ScheduledClosedDay, RefurbishmentClose, PrivateEvent, SeasonalClose, WeatherClose, WaitTimeDown, WaitTimeRenewal, WaitTimeComingSoon, defaultCloseReason, TempQueueStop, OnlyForExit, NoMoreQueueForToday);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityCloseNotice)) {
            return false;
        }
        FacilityCloseNotice facilityCloseNotice = (FacilityCloseNotice) other;
        return Intrinsics.areEqual(this.CastClose, facilityCloseNotice.CastClose) && Intrinsics.areEqual(this.EventClose, facilityCloseNotice.EventClose) && Intrinsics.areEqual(this.OtherCloseReason, facilityCloseNotice.OtherCloseReason) && Intrinsics.areEqual(this.ScheduledClosedDay, facilityCloseNotice.ScheduledClosedDay) && Intrinsics.areEqual(this.RefurbishmentClose, facilityCloseNotice.RefurbishmentClose) && Intrinsics.areEqual(this.PrivateEvent, facilityCloseNotice.PrivateEvent) && Intrinsics.areEqual(this.SeasonalClose, facilityCloseNotice.SeasonalClose) && Intrinsics.areEqual(this.WeatherClose, facilityCloseNotice.WeatherClose) && Intrinsics.areEqual(this.WaitTimeDown, facilityCloseNotice.WaitTimeDown) && Intrinsics.areEqual(this.WaitTimeRenewal, facilityCloseNotice.WaitTimeRenewal) && Intrinsics.areEqual(this.WaitTimeComingSoon, facilityCloseNotice.WaitTimeComingSoon) && Intrinsics.areEqual(this.defaultCloseReason, facilityCloseNotice.defaultCloseReason) && Intrinsics.areEqual(this.TempQueueStop, facilityCloseNotice.TempQueueStop) && Intrinsics.areEqual(this.OnlyForExit, facilityCloseNotice.OnlyForExit) && Intrinsics.areEqual(this.NoMoreQueueForToday, facilityCloseNotice.NoMoreQueueForToday);
    }

    public final String getCastClose() {
        return this.CastClose;
    }

    public final String getDefaultCloseReason() {
        return this.defaultCloseReason;
    }

    public final String getEventClose() {
        return this.EventClose;
    }

    public final String getNoMoreQueueForToday() {
        return this.NoMoreQueueForToday;
    }

    public final String getOnlyForExit() {
        return this.OnlyForExit;
    }

    public final String getOtherCloseReason() {
        return this.OtherCloseReason;
    }

    public final String getPrivateEvent() {
        return this.PrivateEvent;
    }

    public final String getRefurbishmentClose() {
        return this.RefurbishmentClose;
    }

    public final String getScheduledClosedDay() {
        return this.ScheduledClosedDay;
    }

    public final String getSeasonalClose() {
        return this.SeasonalClose;
    }

    public final String getTempQueueStop() {
        return this.TempQueueStop;
    }

    public final String getWaitTimeComingSoon() {
        return this.WaitTimeComingSoon;
    }

    public final String getWaitTimeDown() {
        return this.WaitTimeDown;
    }

    public final String getWaitTimeRenewal() {
        return this.WaitTimeRenewal;
    }

    public final String getWeatherClose() {
        return this.WeatherClose;
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((this.CastClose.hashCode() * 31) + this.EventClose.hashCode()) * 31) + this.OtherCloseReason.hashCode()) * 31) + this.ScheduledClosedDay.hashCode()) * 31) + this.RefurbishmentClose.hashCode()) * 31) + this.PrivateEvent.hashCode()) * 31) + this.SeasonalClose.hashCode()) * 31) + this.WeatherClose.hashCode()) * 31) + this.WaitTimeDown.hashCode()) * 31) + this.WaitTimeRenewal.hashCode()) * 31) + this.WaitTimeComingSoon.hashCode()) * 31) + this.defaultCloseReason.hashCode()) * 31) + this.TempQueueStop.hashCode()) * 31) + this.OnlyForExit.hashCode()) * 31) + this.NoMoreQueueForToday.hashCode();
    }

    public final void setCastClose(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.CastClose = str;
    }

    public final void setDefaultCloseReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.defaultCloseReason = str;
    }

    public final void setEventClose(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.EventClose = str;
    }

    public final void setNoMoreQueueForToday(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.NoMoreQueueForToday = str;
    }

    public final void setOnlyForExit(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.OnlyForExit = str;
    }

    public final void setOtherCloseReason(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.OtherCloseReason = str;
    }

    public final void setPrivateEvent(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.PrivateEvent = str;
    }

    public final void setRefurbishmentClose(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.RefurbishmentClose = str;
    }

    public final void setScheduledClosedDay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.ScheduledClosedDay = str;
    }

    public final void setSeasonalClose(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.SeasonalClose = str;
    }

    public final void setTempQueueStop(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.TempQueueStop = str;
    }

    public final void setWaitTimeComingSoon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.WaitTimeComingSoon = str;
    }

    public final void setWaitTimeDown(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.WaitTimeDown = str;
    }

    public final void setWaitTimeRenewal(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.WaitTimeRenewal = str;
    }

    public final void setWeatherClose(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.WeatherClose = str;
    }

    public String toString() {
        return "FacilityCloseNotice(CastClose=" + this.CastClose + ", EventClose=" + this.EventClose + ", OtherCloseReason=" + this.OtherCloseReason + ", ScheduledClosedDay=" + this.ScheduledClosedDay + ", RefurbishmentClose=" + this.RefurbishmentClose + ", PrivateEvent=" + this.PrivateEvent + ", SeasonalClose=" + this.SeasonalClose + ", WeatherClose=" + this.WeatherClose + ", WaitTimeDown=" + this.WaitTimeDown + ", WaitTimeRenewal=" + this.WaitTimeRenewal + ", WaitTimeComingSoon=" + this.WaitTimeComingSoon + ", defaultCloseReason=" + this.defaultCloseReason + ", TempQueueStop=" + this.TempQueueStop + ", OnlyForExit=" + this.OnlyForExit + ", NoMoreQueueForToday=" + this.NoMoreQueueForToday + ")";
    }
}
