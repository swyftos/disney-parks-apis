package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import com.disney.wdpro.service.model.resort.ResortItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/SelfEncodeInput;", "", "reservationId", "", "facilityId", "resortItem", "Lcom/disney/wdpro/service/model/resort/ResortItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/service/model/resort/ResortItem;)V", "getReservationId", "()Ljava/lang/String;", "getFacilityId", "getResortItem", "()Lcom/disney/wdpro/service/model/resort/ResortItem;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class SelfEncodeInput {

    @NotNull
    private final String facilityId;

    @NotNull
    private final String reservationId;

    @Nullable
    private final ResortItem resortItem;

    public SelfEncodeInput(@NotNull String str, @NotNull String str2, @Nullable ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(str, "reservationId");
        Intrinsics.checkNotNullParameter(str2, "facilityId");
        this.reservationId = str;
        this.facilityId = str2;
        this.resortItem = resortItem;
    }

    public static /* synthetic */ SelfEncodeInput copy$default(SelfEncodeInput selfEncodeInput, String str, String str2, ResortItem resortItem, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = selfEncodeInput.getReservationId();
        }
        if ((i & 2) != 0) {
            str2 = selfEncodeInput.getFacilityId();
        }
        if ((i & 4) != 0) {
            resortItem = selfEncodeInput.getResortItem();
        }
        return selfEncodeInput.copy(str, str2, resortItem);
    }

    @NotNull
    public final String component1() {
        return getReservationId();
    }

    @NotNull
    public final String component2() {
        return getFacilityId();
    }

    @Nullable
    public final ResortItem component3() {
        return getResortItem();
    }

    @NotNull
    public final SelfEncodeInput copy(@NotNull String reservationId, @NotNull String facilityId, @Nullable ResortItem resortItem) {
        Intrinsics.checkNotNullParameter(reservationId, "reservationId");
        Intrinsics.checkNotNullParameter(facilityId, "facilityId");
        return new SelfEncodeInput(reservationId, facilityId, resortItem);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelfEncodeInput)) {
            return false;
        }
        SelfEncodeInput selfEncodeInput = (SelfEncodeInput) other;
        return Intrinsics.areEqual(getReservationId(), selfEncodeInput.getReservationId()) && Intrinsics.areEqual(getFacilityId(), selfEncodeInput.getFacilityId()) && Intrinsics.areEqual(getResortItem(), selfEncodeInput.getResortItem());
    }

    @NotNull
    public String getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public String getReservationId() {
        return this.reservationId;
    }

    @Nullable
    public ResortItem getResortItem() {
        return this.resortItem;
    }

    public int hashCode() {
        return (((getReservationId().hashCode() * 31) + getFacilityId().hashCode()) * 31) + (getResortItem() == null ? 0 : getResortItem().hashCode());
    }

    @NotNull
    public String toString() {
        return "SelfEncodeInput(reservationId=" + getReservationId() + ", facilityId=" + getFacilityId() + ", resortItem=" + getResortItem() + ")";
    }
}
