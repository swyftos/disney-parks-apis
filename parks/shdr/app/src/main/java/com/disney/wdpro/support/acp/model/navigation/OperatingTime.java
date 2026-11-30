package com.disney.wdpro.support.acp.model.navigation;

import com.disney.wdpro.facilityui.analytics.FinderAnalyticsConstants;
import com.mobile.auth.gatewayauth.Constant;
import com.sensorsdata.sf.ui.view.UIProperty;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/support/acp/model/navigation/OperatingTime;", "Ljava/io/Serializable;", Constant.START_TIME, "Ljava/util/Date;", "endTime", "<init>", "(Ljava/util/Date;Ljava/util/Date;)V", "getStartTime", "()Ljava/util/Date;", "getEndTime", "component1", "component2", UIProperty.action_type_copy, "equals", "", FinderAnalyticsConstants.NAVIGATION_OTHER_TO_FINDER_DETAIL, "", "hashCode", "", "toString", "", "disney-support-lib_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final /* data */ class OperatingTime implements Serializable {
    private final Date endTime;
    private final Date startTime;

    /* JADX WARN: Multi-variable type inference failed */
    public OperatingTime() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public OperatingTime(Date date, Date date2) {
        this.startTime = date;
        this.endTime = date2;
    }

    public /* synthetic */ OperatingTime(Date date, Date date2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : date, (i & 2) != 0 ? null : date2);
    }

    public static /* synthetic */ OperatingTime copy$default(OperatingTime operatingTime, Date date, Date date2, int i, Object obj) {
        if ((i & 1) != 0) {
            date = operatingTime.startTime;
        }
        if ((i & 2) != 0) {
            date2 = operatingTime.endTime;
        }
        return operatingTime.copy(date, date2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Date getStartTime() {
        return this.startTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Date getEndTime() {
        return this.endTime;
    }

    public final OperatingTime copy(Date startTime, Date endTime) {
        return new OperatingTime(startTime, endTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OperatingTime)) {
            return false;
        }
        OperatingTime operatingTime = (OperatingTime) other;
        return Intrinsics.areEqual(this.startTime, operatingTime.startTime) && Intrinsics.areEqual(this.endTime, operatingTime.endTime);
    }

    public final Date getEndTime() {
        return this.endTime;
    }

    public final Date getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        Date date = this.startTime;
        int iHashCode = (date == null ? 0 : date.hashCode()) * 31;
        Date date2 = this.endTime;
        return iHashCode + (date2 != null ? date2.hashCode() : 0);
    }

    public String toString() {
        return "OperatingTime(startTime=" + this.startTime + ", endTime=" + this.endTime + ")";
    }
}
