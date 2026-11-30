package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0014\u0010\u0005\u001a\u00020\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeParams;", "", "reservationId", "", "facilityId", "bannerInfo", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getReservationId", "()Ljava/lang/String;", "getFacilityId", "getBannerInfo", "()Z", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SelfEncodeParams {
    private final boolean bannerInfo;

    @NotNull
    private final String facilityId;

    @NotNull
    private final String reservationId;

    public SelfEncodeParams(@NotNull String str, @NotNull String str2, boolean z) {
        Intrinsics.checkNotNullParameter(str, "reservationId");
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        this.reservationId = str;
        this.facilityId = str2;
        this.bannerInfo = z;
    }

    public static /* synthetic */ SelfEncodeParams copy$default(SelfEncodeParams selfEncodeParams, String str, String str2, boolean z, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = selfEncodeParams.getReservationId();
        }
        if ((i & 2) != 0) {
            str2 = selfEncodeParams.getFacilityId();
        }
        if ((i & 4) != 0) {
            z = selfEncodeParams.getBannerInfo();
        }
        return selfEncodeParams.copy(str, str2, z);
    }

    @NotNull
    public final String component1() {
        return getReservationId();
    }

    @NotNull
    public final String component2() {
        return getFacilityId();
    }

    public final boolean component3() {
        return getBannerInfo();
    }

    @NotNull
    public final SelfEncodeParams copy(@NotNull String reservationId, @NotNull String facilityId, boolean bannerInfo) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new SelfEncodeParams(reservationId, facilityId, bannerInfo);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfEncodeParams)) {
            return false;
        }
        SelfEncodeParams selfEncodeParams = (SelfEncodeParams) other;
        return Intrinsics.areEqual(getReservationId(), selfEncodeParams.getReservationId()) && Intrinsics.areEqual(getFacilityId(), selfEncodeParams.getFacilityId()) && getBannerInfo() == selfEncodeParams.getBannerInfo();
    }

    public boolean getBannerInfo() {
        return this.bannerInfo;
    }

    @NotNull
    public String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public String getReservationId() {
        return this.reservationId;
    }

    public int hashCode() {
        return (((getReservationId().hashCode() * 31) + getFacilityId().hashCode()) * 31) + Boolean.hashCode(getBannerInfo());
    }

    @NotNull
    public String toString() {
        return "SelfEncodeParams(reservationId=" + getReservationId() + ", facilityId=" + getFacilityId() + ", bannerInfo=" + getBannerInfo() + ")";
    }
}
