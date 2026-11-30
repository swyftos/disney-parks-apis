package com.disney.wdpro.eservices_ui.olci.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInArrivalTimeData;", "", "arrivalTime", "", "showArrivalTime", "", "<init>", "(Ljava/lang/String;Z)V", "getArrivalTime", "()Ljava/lang/String;", "getShowArrivalTime", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInArrivalTimeData {
    public static final int $stable = 0;

    @NotNull
    private final String arrivalTime;
    private final boolean showArrivalTime;

    public CheckInArrivalTimeData(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "arrivalTime");
        this.arrivalTime = str;
        this.showArrivalTime = z;
    }

    public static /* synthetic */ CheckInArrivalTimeData copy$default(CheckInArrivalTimeData checkInArrivalTimeData, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkInArrivalTimeData.arrivalTime;
        }
        if ((i & 2) != 0) {
            z = checkInArrivalTimeData.showArrivalTime;
        }
        return checkInArrivalTimeData.copy(str, z);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getArrivalTime() {
        return this.arrivalTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final boolean getShowArrivalTime() {
        return this.showArrivalTime;
    }

    @NotNull
    public final CheckInArrivalTimeData copy(@NotNull String arrivalTime, boolean showArrivalTime) {
        Intrinsics.checkNotNullParameter(arrivalTime, "arrivalTime");
        return new CheckInArrivalTimeData(arrivalTime, showArrivalTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInArrivalTimeData)) {
            return false;
        }
        CheckInArrivalTimeData checkInArrivalTimeData = (CheckInArrivalTimeData) other;
        return Intrinsics.areEqual(this.arrivalTime, checkInArrivalTimeData.arrivalTime) && this.showArrivalTime == checkInArrivalTimeData.showArrivalTime;
    }

    @NotNull
    public final String getArrivalTime() {
        return this.arrivalTime;
    }

    public final boolean getShowArrivalTime() {
        return this.showArrivalTime;
    }

    public int hashCode() {
        return (this.arrivalTime.hashCode() * 31) + Boolean.hashCode(this.showArrivalTime);
    }

    @NotNull
    public String toString() {
        return "CheckInArrivalTimeData(arrivalTime=" + this.arrivalTime + ", showArrivalTime=" + this.showArrivalTime + ")";
    }

    public /* synthetic */ CheckInArrivalTimeData(String str, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z);
    }
}
