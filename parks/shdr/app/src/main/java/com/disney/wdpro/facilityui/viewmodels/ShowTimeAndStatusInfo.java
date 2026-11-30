package com.disney.wdpro.facilityui.viewmodels;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.disney.wdpro.facilityui.business.FacilityStatusRule;
import com.disney.wdpro.facilityui.event.SchedulesEvent;
import com.disney.wdpro.facilityui.event.WaitTimesEvent;
import com.disney.wdpro.facilityui.model.FinderItem;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\bHÆ\u0003J\t\u0010\u001e\u001a\u00020\nHÆ\u0003J\t\u0010\u001f\u001a\u00020\fHÆ\u0003JE\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006)"}, d2 = {"Lcom/disney/wdpro/facilityui/viewmodels/ShowTimeAndStatusInfo;", "Ljava/io/Serializable;", "showTimes", "", "statusString", "facilityStatusRule", "Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "finderItem", "Lcom/disney/wdpro/facilityui/model/FinderItem;", "waitTimes", "Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "schedules", "Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "<init>", "(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;Lcom/disney/wdpro/facilityui/model/FinderItem;Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;Lcom/disney/wdpro/facilityui/event/SchedulesEvent;)V", "getShowTimes", "()Ljava/lang/CharSequence;", "getStatusString", "getFacilityStatusRule", "()Lcom/disney/wdpro/facilityui/business/FacilityStatusRule;", "getFinderItem", "()Lcom/disney/wdpro/facilityui/model/FinderItem;", "getWaitTimes", "()Lcom/disney/wdpro/facilityui/event/WaitTimesEvent;", "getSchedules", "()Lcom/disney/wdpro/facilityui/event/SchedulesEvent;", "component1", "component2", "component3", "component4", "component5", "component6", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "facility-ui_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShowTimeAndStatusInfo implements Serializable {
    private final FacilityStatusRule facilityStatusRule;
    private final FinderItem finderItem;
    private final SchedulesEvent schedules;
    private final CharSequence showTimes;
    private final CharSequence statusString;
    private final WaitTimesEvent waitTimes;

    public ShowTimeAndStatusInfo(CharSequence showTimes, CharSequence statusString, FacilityStatusRule facilityStatusRule, FinderItem finderItem, WaitTimesEvent waitTimes, SchedulesEvent schedules) {
        Intrinsics.checkNotNullParameter(showTimes, "showTimes");
        Intrinsics.checkNotNullParameter(statusString, "statusString");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(waitTimes, "waitTimes");
        Intrinsics.checkNotNullParameter(schedules, "schedules");
        this.showTimes = showTimes;
        this.statusString = statusString;
        this.facilityStatusRule = facilityStatusRule;
        this.finderItem = finderItem;
        this.waitTimes = waitTimes;
        this.schedules = schedules;
    }

    public static /* synthetic */ ShowTimeAndStatusInfo copy$default(ShowTimeAndStatusInfo showTimeAndStatusInfo, CharSequence charSequence, CharSequence charSequence2, FacilityStatusRule facilityStatusRule, FinderItem finderItem, WaitTimesEvent waitTimesEvent, SchedulesEvent schedulesEvent, int i, Object obj) {
        if ((i & 1) != 0) {
            charSequence = showTimeAndStatusInfo.showTimes;
        }
        if ((i & 2) != 0) {
            charSequence2 = showTimeAndStatusInfo.statusString;
        }
        if ((i & 4) != 0) {
            facilityStatusRule = showTimeAndStatusInfo.facilityStatusRule;
        }
        if ((i & 8) != 0) {
            finderItem = showTimeAndStatusInfo.finderItem;
        }
        if ((i & 16) != 0) {
            waitTimesEvent = showTimeAndStatusInfo.waitTimes;
        }
        if ((i & 32) != 0) {
            schedulesEvent = showTimeAndStatusInfo.schedules;
        }
        WaitTimesEvent waitTimesEvent2 = waitTimesEvent;
        SchedulesEvent schedulesEvent2 = schedulesEvent;
        return showTimeAndStatusInfo.copy(charSequence, charSequence2, facilityStatusRule, finderItem, waitTimesEvent2, schedulesEvent2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final CharSequence getShowTimes() {
        return this.showTimes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final CharSequence getStatusString() {
        return this.statusString;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final FacilityStatusRule getFacilityStatusRule() {
        return this.facilityStatusRule;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final WaitTimesEvent getWaitTimes() {
        return this.waitTimes;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final SchedulesEvent getSchedules() {
        return this.schedules;
    }

    public final ShowTimeAndStatusInfo copy(CharSequence showTimes, CharSequence statusString, FacilityStatusRule facilityStatusRule, FinderItem finderItem, WaitTimesEvent waitTimes, SchedulesEvent schedules) {
        Intrinsics.checkNotNullParameter(showTimes, "showTimes");
        Intrinsics.checkNotNullParameter(statusString, "statusString");
        Intrinsics.checkNotNullParameter(facilityStatusRule, "facilityStatusRule");
        Intrinsics.checkNotNullParameter(finderItem, "finderItem");
        Intrinsics.checkNotNullParameter(waitTimes, "waitTimes");
        Intrinsics.checkNotNullParameter(schedules, "schedules");
        return new ShowTimeAndStatusInfo(showTimes, statusString, facilityStatusRule, finderItem, waitTimes, schedules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowTimeAndStatusInfo)) {
            return false;
        }
        ShowTimeAndStatusInfo showTimeAndStatusInfo = (ShowTimeAndStatusInfo) other;
        return Intrinsics.areEqual(this.showTimes, showTimeAndStatusInfo.showTimes) && Intrinsics.areEqual(this.statusString, showTimeAndStatusInfo.statusString) && Intrinsics.areEqual(this.facilityStatusRule, showTimeAndStatusInfo.facilityStatusRule) && Intrinsics.areEqual(this.finderItem, showTimeAndStatusInfo.finderItem) && Intrinsics.areEqual(this.waitTimes, showTimeAndStatusInfo.waitTimes) && Intrinsics.areEqual(this.schedules, showTimeAndStatusInfo.schedules);
    }

    public final FacilityStatusRule getFacilityStatusRule() {
        return this.facilityStatusRule;
    }

    public final FinderItem getFinderItem() {
        return this.finderItem;
    }

    public final SchedulesEvent getSchedules() {
        return this.schedules;
    }

    public final CharSequence getShowTimes() {
        return this.showTimes;
    }

    public final CharSequence getStatusString() {
        return this.statusString;
    }

    public final WaitTimesEvent getWaitTimes() {
        return this.waitTimes;
    }

    public int hashCode() {
        return (((((((((this.showTimes.hashCode() * 31) + this.statusString.hashCode()) * 31) + this.facilityStatusRule.hashCode()) * 31) + this.finderItem.hashCode()) * 31) + this.waitTimes.hashCode()) * 31) + this.schedules.hashCode();
    }

    public String toString() {
        CharSequence charSequence = this.showTimes;
        CharSequence charSequence2 = this.statusString;
        return "ShowTimeAndStatusInfo(showTimes=" + ((Object) charSequence) + ", statusString=" + ((Object) charSequence2) + ", facilityStatusRule=" + this.facilityStatusRule + ", finderItem=" + this.finderItem + ", waitTimes=" + this.waitTimes + ", schedules=" + this.schedules + ")";
    }
}
