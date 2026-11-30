package com.disney.wdpro.opp.dine.data.services.order.model;

import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B-\b\u0007\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityWrapper;", "", "facility", "Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "errorCode", "", "errorThrowable", "", "<init>", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;Ljava/lang/Integer;Ljava/lang/Throwable;)V", "getFacility", "()Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;", "getErrorCode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getErrorThrowable", "()Ljava/lang/Throwable;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/opp/dine/data/services/order/model/Facility;Ljava/lang/Integer;Ljava/lang/Throwable;)Lcom/disney/wdpro/opp/dine/data/services/order/model/FacilityWrapper;", "equals", "", "other", "hashCode", "toString", "", "opp-dine-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class FacilityWrapper {
    public static final int $stable = 8;

    @Nullable
    private final Integer errorCode;

    @Nullable
    private final Throwable errorThrowable;

    @Nullable
    private final Facility facility;

    @JvmOverloads
    public FacilityWrapper() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ FacilityWrapper copy$default(FacilityWrapper facilityWrapper, Facility facility, Integer num, Throwable th, int i, Object obj) {
        if ((i & 1) != 0) {
            facility = facilityWrapper.facility;
        }
        if ((i & 2) != 0) {
            num = facilityWrapper.errorCode;
        }
        if ((i & 4) != 0) {
            th = facilityWrapper.errorThrowable;
        }
        return facilityWrapper.copy(facility, num, th);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Facility getFacility() {
        return this.facility;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Throwable getErrorThrowable() {
        return this.errorThrowable;
    }

    @NotNull
    public final FacilityWrapper copy(@Nullable Facility facility, @Nullable Integer errorCode, @Nullable Throwable errorThrowable) {
        return new FacilityWrapper(facility, errorCode, errorThrowable);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FacilityWrapper)) {
            return false;
        }
        FacilityWrapper facilityWrapper = (FacilityWrapper) other;
        return Intrinsics.areEqual(this.facility, facilityWrapper.facility) && Intrinsics.areEqual(this.errorCode, facilityWrapper.errorCode) && Intrinsics.areEqual(this.errorThrowable, facilityWrapper.errorThrowable);
    }

    @Nullable
    public final Integer getErrorCode() {
        return this.errorCode;
    }

    @Nullable
    public final Throwable getErrorThrowable() {
        return this.errorThrowable;
    }

    @Nullable
    public final Facility getFacility() {
        return this.facility;
    }

    public int hashCode() {
        Facility facility = this.facility;
        int iHashCode = (facility == null ? 0 : facility.hashCode()) * 31;
        Integer num = this.errorCode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Throwable th = this.errorThrowable;
        return iHashCode2 + (th != null ? th.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FacilityWrapper(facility=" + this.facility + ", errorCode=" + this.errorCode + ", errorThrowable=" + this.errorThrowable + ")";
    }

    @JvmOverloads
    public FacilityWrapper(@Nullable Facility facility) {
        this(facility, null, null, 6, null);
    }

    @JvmOverloads
    public FacilityWrapper(@Nullable Facility facility, @Nullable Integer num) {
        this(facility, num, null, 4, null);
    }

    @JvmOverloads
    public FacilityWrapper(@Nullable Facility facility, @Nullable Integer num, @Nullable Throwable th) {
        this.facility = facility;
        this.errorCode = num;
        this.errorThrowable = th;
    }

    public /* synthetic */ FacilityWrapper(Facility facility, Integer num, Throwable th, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : facility, (i & 2) != 0 ? null : num, (i & 4) != 0 ? null : th);
    }
}
