package com.disney.wdpro.eservices_ui.olci.data.dto.checkin;

import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Deprecated(message = "Do not use")
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PreArrivalDepartureInfo;", "", "arrivalTime", "", "departureTime", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getArrivalTime", "()Ljava/lang/String;", "setArrivalTime", "(Ljava/lang/String;)V", "getDepartureTime", "setDepartureTime", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class PreArrivalDepartureInfo {
    public static final int $stable = 8;

    @Nullable
    private String arrivalTime;

    @Nullable
    private String departureTime;

    public PreArrivalDepartureInfo(@Nullable String str, @Nullable String str2) {
        this.arrivalTime = str;
        this.departureTime = str2;
    }

    public static /* synthetic */ PreArrivalDepartureInfo copy$default(PreArrivalDepartureInfo preArrivalDepartureInfo, String str, String str2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = preArrivalDepartureInfo.getArrivalTime();
        }
        if ((i & 2) != 0) {
            str2 = preArrivalDepartureInfo.getDepartureTime();
        }
        return preArrivalDepartureInfo.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return getArrivalTime();
    }

    @Nullable
    public final String component2() {
        return getDepartureTime();
    }

    @NotNull
    public final PreArrivalDepartureInfo copy(@Nullable String arrivalTime, @Nullable String departureTime) {
        return new PreArrivalDepartureInfo(arrivalTime, departureTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PreArrivalDepartureInfo)) {
            return false;
        }
        PreArrivalDepartureInfo preArrivalDepartureInfo = (PreArrivalDepartureInfo) other;
        return Intrinsics.areEqual(getArrivalTime(), preArrivalDepartureInfo.getArrivalTime()) && Intrinsics.areEqual(getDepartureTime(), preArrivalDepartureInfo.getDepartureTime());
    }

    @Nullable
    public String getArrivalTime() {
        return this.arrivalTime;
    }

    @Nullable
    public String getDepartureTime() {
        return this.departureTime;
    }

    public int hashCode() {
        return ((getArrivalTime() == null ? 0 : getArrivalTime().hashCode()) * 31) + (getDepartureTime() != null ? getDepartureTime().hashCode() : 0);
    }

    public void setArrivalTime(@Nullable String str) {
        this.arrivalTime = str;
    }

    public void setDepartureTime(@Nullable String str) {
        this.departureTime = str;
    }

    @NotNull
    public String toString() {
        return "PreArrivalDepartureInfo(arrivalTime=" + getArrivalTime() + ", departureTime=" + getDepartureTime() + ")";
    }
}
