package com.disney.wdpro.tangram.config.model;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.google.gson.annotations.SerializedName;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000e\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÂ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0007\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0011\u0010\n\u001a\u00020\u00038F¢\u0006\u0006\u001a\u0004\b\u000b\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/tangram/config/model/ShowStatus;", "", "_startTime", "Ljava/time/LocalDateTime;", "_endTime", "<init>", "(Ljava/time/LocalDateTime;Ljava/time/LocalDateTime;)V", Constant.START_TIME, "getStartTime", "()Ljava/time/LocalDateTime;", "endTime", "getEndTime", "withinRange", "", "localDateTime", "component1", "component2", UIProperty.action_type_copy, "equals", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "hashCode", "", "toString", "", "tangram_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class ShowStatus {

    @SerializedName("endTime")
    private final LocalDateTime _endTime;

    @SerializedName(Constant.START_TIME)
    private final LocalDateTime _startTime;

    /* JADX WARN: Multi-variable type inference failed */
    public ShowStatus() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public ShowStatus(LocalDateTime localDateTime, LocalDateTime localDateTime2) {
        this._startTime = localDateTime;
        this._endTime = localDateTime2;
    }

    public /* synthetic */ ShowStatus(LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : localDateTime, (i & 2) != 0 ? null : localDateTime2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final LocalDateTime get_startTime() {
        return this._startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final LocalDateTime get_endTime() {
        return this._endTime;
    }

    public static /* synthetic */ ShowStatus copy$default(ShowStatus showStatus, LocalDateTime localDateTime, LocalDateTime localDateTime2, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = showStatus._startTime;
        }
        if ((i & 2) != 0) {
            localDateTime2 = showStatus._endTime;
        }
        return showStatus.copy(localDateTime, localDateTime2);
    }

    public final ShowStatus copy(LocalDateTime _startTime, LocalDateTime _endTime) {
        return new ShowStatus(_startTime, _endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowStatus)) {
            return false;
        }
        ShowStatus showStatus = (ShowStatus) other;
        return Intrinsics.areEqual(this._startTime, showStatus._startTime) && Intrinsics.areEqual(this._endTime, showStatus._endTime);
    }

    public final LocalDateTime getEndTime() {
        LocalDateTime localDateTime = this._endTime;
        if (localDateTime != null) {
            return localDateTime;
        }
        LocalDateTime MAX = LocalDateTime.MAX;
        Intrinsics.checkNotNullExpressionValue(MAX, "MAX");
        return MAX;
    }

    public final LocalDateTime getStartTime() {
        LocalDateTime localDateTime = this._startTime;
        if (localDateTime != null) {
            return localDateTime;
        }
        LocalDateTime MIN = LocalDateTime.MIN;
        Intrinsics.checkNotNullExpressionValue(MIN, "MIN");
        return MIN;
    }

    public int hashCode() {
        LocalDateTime localDateTime = this._startTime;
        int iHashCode = (localDateTime == null ? 0 : localDateTime.hashCode()) * 31;
        LocalDateTime localDateTime2 = this._endTime;
        return iHashCode + (localDateTime2 != null ? localDateTime2.hashCode() : 0);
    }

    public String toString() {
        return "ShowStatus(_startTime=" + this._startTime + ", _endTime=" + this._endTime + ")";
    }

    public final boolean withinRange(LocalDateTime localDateTime) {
        Intrinsics.checkNotNullParameter(localDateTime, "localDateTime");
        return localDateTime.isBefore(getEndTime()) && localDateTime.isAfter(getStartTime());
    }
}
