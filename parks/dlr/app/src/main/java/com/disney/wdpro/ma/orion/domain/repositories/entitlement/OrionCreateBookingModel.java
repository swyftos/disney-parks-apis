package com.disney.wdpro.ma.orion.domain.repositories.entitlement;

import java.time.LocalTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/entitlement/OrionCreateBookingModel;", "", "startTime", "Ljava/time/LocalTime;", "endTime", "bookingId", "", "<init>", "(Ljava/time/LocalTime;Ljava/time/LocalTime;Ljava/lang/String;)V", "getStartTime", "()Ljava/time/LocalTime;", "getEndTime", "getBookingId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class OrionCreateBookingModel {

    @NotNull
    private final String bookingId;

    @NotNull
    private final LocalTime endTime;

    @NotNull
    private final LocalTime startTime;

    public OrionCreateBookingModel(@NotNull LocalTime localTime, @NotNull LocalTime localTime2, @NotNull String str) {
        Intrinsics.checkNotNullParameter(localTime, "startTime");
        Intrinsics.checkNotNullParameter(localTime2, "endTime");
        Intrinsics.checkNotNullParameter(str, "bookingId");
        this.startTime = localTime;
        this.endTime = localTime2;
        this.bookingId = str;
    }

    public static /* synthetic */ OrionCreateBookingModel copy$default(OrionCreateBookingModel orionCreateBookingModel, LocalTime localTime, LocalTime localTime2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            localTime = orionCreateBookingModel.startTime;
        }
        if ((i & 2) != 0) {
            localTime2 = orionCreateBookingModel.endTime;
        }
        if ((i & 4) != 0) {
            str = orionCreateBookingModel.bookingId;
        }
        return orionCreateBookingModel.copy(localTime, localTime2, str);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBookingId() {
        return this.bookingId;
    }

    @NotNull
    public final OrionCreateBookingModel copy(@NotNull LocalTime startTime, @NotNull LocalTime endTime, @NotNull String bookingId) {
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(bookingId, "bookingId");
        return new OrionCreateBookingModel(startTime, endTime, bookingId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OrionCreateBookingModel)) {
            return false;
        }
        OrionCreateBookingModel orionCreateBookingModel = (OrionCreateBookingModel) other;
        return Intrinsics.areEqual(this.startTime, orionCreateBookingModel.startTime) && Intrinsics.areEqual(this.endTime, orionCreateBookingModel.endTime) && Intrinsics.areEqual(this.bookingId, orionCreateBookingModel.bookingId);
    }

    @NotNull
    public final String getBookingId() {
        return this.bookingId;
    }

    @NotNull
    public final LocalTime getEndTime() {
        return this.endTime;
    }

    @NotNull
    public final LocalTime getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((this.startTime.hashCode() * 31) + this.endTime.hashCode()) * 31) + this.bookingId.hashCode();
    }

    @NotNull
    public String toString() {
        return "OrionCreateBookingModel(startTime=" + this.startTime + ", endTime=" + this.endTime + ", bookingId=" + this.bookingId + ")";
    }
}
