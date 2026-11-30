package com.disney.wdpro.eservices_ui.commons.data.dto;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0097\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/eservices_ui/commons/data/dto/ReservationReference;", "", "reservationReferenceType", "", "reservationReferenceValue", "", "<init>", "(Ljava/lang/String;Ljava/lang/Long;)V", "getReservationReferenceType", "()Ljava/lang/String;", "getReservationReferenceValue", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/disney/wdpro/eservices_ui/commons/data/dto/ReservationReference;", "equals", "", "other", "hashCode", "", "toString", "resort-commons_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public /* data */ class ReservationReference {

    @Nullable
    private final String reservationReferenceType;

    @Nullable
    private final Long reservationReferenceValue;

    public ReservationReference(@Nullable String str, @Nullable Long l) {
        this.reservationReferenceType = str;
        this.reservationReferenceValue = l;
    }

    public static /* synthetic */ ReservationReference copy$default(ReservationReference reservationReference, String str, Long l, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: copy");
        }
        if ((i & 1) != 0) {
            str = reservationReference.getReservationReferenceType();
        }
        if ((i & 2) != 0) {
            l = reservationReference.getReservationReferenceValue();
        }
        return reservationReference.copy(str, l);
    }

    @Nullable
    public final String component1() {
        return getReservationReferenceType();
    }

    @Nullable
    public final Long component2() {
        return getReservationReferenceValue();
    }

    @NotNull
    public final ReservationReference copy(@Nullable String reservationReferenceType, @Nullable Long reservationReferenceValue) {
        return new ReservationReference(reservationReferenceType, reservationReferenceValue);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ReservationReference)) {
            return false;
        }
        ReservationReference reservationReference = (ReservationReference) other;
        return Intrinsics.areEqual(getReservationReferenceType(), reservationReference.getReservationReferenceType()) && Intrinsics.areEqual(getReservationReferenceValue(), reservationReference.getReservationReferenceValue());
    }

    @Nullable
    public String getReservationReferenceType() {
        return this.reservationReferenceType;
    }

    @Nullable
    public Long getReservationReferenceValue() {
        return this.reservationReferenceValue;
    }

    public int hashCode() {
        return ((getReservationReferenceType() == null ? 0 : getReservationReferenceType().hashCode()) * 31) + (getReservationReferenceValue() != null ? getReservationReferenceValue().hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ReservationReference(reservationReferenceType=" + getReservationReferenceType() + ", reservationReferenceValue=" + getReservationReferenceValue() + ")";
    }
}
