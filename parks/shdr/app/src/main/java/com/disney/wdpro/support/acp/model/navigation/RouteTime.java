package com.disney.wdpro.support.acp.model.navigation;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ2\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001cJ\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\t\"\u0004\b\u0010\u0010\u000bR\u0011\u0010\u0011\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0014\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0016\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0013¨\u0006%"}, d2 = {"Lcom/disney/wdpro/support/acp/model/navigation/RouteTime;", "Ljava/io/Serializable;", "_timeBeforeStart", "", "_duration", "_timeAfterEnd", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)V", "get_timeBeforeStart", "()Ljava/lang/Long;", "set_timeBeforeStart", "(Ljava/lang/Long;)V", "Ljava/lang/Long;", "get_duration", "set_duration", "get_timeAfterEnd", "set_timeAfterEnd", "timeBeforeStart", "getTimeBeforeStart", "()J", "duration", "getDuration", "timeAfterEnd", "getTimeAfterEnd", "component1", "component2", "component3", UIProperty.action_type_copy, "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;)Lcom/disney/wdpro/support/acp/model/navigation/RouteTime;", "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class RouteTime implements Serializable {

    @SerializedName("duration")
    private Long _duration;

    @SerializedName("timeAfterEnd")
    private Long _timeAfterEnd;

    @SerializedName("timeBeforeStart")
    private Long _timeBeforeStart;

    public RouteTime() {
        this(null, null, null, 7, null);
    }

    public RouteTime(Long l, Long l2, Long l3) {
        this._timeBeforeStart = l;
        this._duration = l2;
        this._timeAfterEnd = l3;
    }

    public /* synthetic */ RouteTime(Long l, Long l2, Long l3, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : l, (i & 2) != 0 ? null : l2, (i & 4) != 0 ? null : l3);
    }

    public static /* synthetic */ RouteTime copy$default(RouteTime routeTime, Long l, Long l2, Long l3, int i, Object obj) {
        if ((i & 1) != 0) {
            l = routeTime._timeBeforeStart;
        }
        if ((i & 2) != 0) {
            l2 = routeTime._duration;
        }
        if ((i & 4) != 0) {
            l3 = routeTime._timeAfterEnd;
        }
        return routeTime.copy(l, l2, l3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long get_timeBeforeStart() {
        return this._timeBeforeStart;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Long get_duration() {
        return this._duration;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Long get_timeAfterEnd() {
        return this._timeAfterEnd;
    }

    public final RouteTime copy(Long _timeBeforeStart, Long _duration, Long _timeAfterEnd) {
        return new RouteTime(_timeBeforeStart, _duration, _timeAfterEnd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteTime)) {
            return false;
        }
        RouteTime routeTime = (RouteTime) other;
        return Intrinsics.areEqual(this._timeBeforeStart, routeTime._timeBeforeStart) && Intrinsics.areEqual(this._duration, routeTime._duration) && Intrinsics.areEqual(this._timeAfterEnd, routeTime._timeAfterEnd);
    }

    public final long getDuration() {
        Long l = this._duration;
        if (l != null) {
            return l.longValue();
        }
        return 30L;
    }

    public final long getTimeAfterEnd() {
        Long l = this._timeAfterEnd;
        if (l != null) {
            return l.longValue();
        }
        return 5L;
    }

    public final long getTimeBeforeStart() {
        Long l = this._timeBeforeStart;
        if (l != null) {
            return l.longValue();
        }
        return 5L;
    }

    public final Long get_duration() {
        return this._duration;
    }

    public final Long get_timeAfterEnd() {
        return this._timeAfterEnd;
    }

    public final Long get_timeBeforeStart() {
        return this._timeBeforeStart;
    }

    public int hashCode() {
        Long l = this._timeBeforeStart;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this._duration;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this._timeAfterEnd;
        return iHashCode2 + (l3 != null ? l3.hashCode() : 0);
    }

    public final void set_duration(Long l) {
        this._duration = l;
    }

    public final void set_timeAfterEnd(Long l) {
        this._timeAfterEnd = l;
    }

    public final void set_timeBeforeStart(Long l) {
        this._timeBeforeStart = l;
    }

    public String toString() {
        return "RouteTime(_timeBeforeStart=" + this._timeBeforeStart + ", _duration=" + this._duration + ", _timeAfterEnd=" + this._timeAfterEnd + ")";
    }
}
