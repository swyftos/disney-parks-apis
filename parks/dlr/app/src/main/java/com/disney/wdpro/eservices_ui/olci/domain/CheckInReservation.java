package com.disney.wdpro.eservices_ui.olci.domain;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/domain/CheckInReservation;", "", "facilityName", "", "reservationDate", "travelParty", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFacilityName", "()Ljava/lang/String;", "getReservationDate", "getTravelParty", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CheckInReservation {
    public static final int $stable = 0;

    @NotNull
    private final String facilityName;

    @NotNull
    private final String reservationDate;

    @NotNull
    private final String travelParty;

    public CheckInReservation(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        Intrinsics.checkNotNullParameter(str, "facilityName");
        Intrinsics.checkNotNullParameter(str2, "reservationDate");
        Intrinsics.checkNotNullParameter(str3, "travelParty");
        this.facilityName = str;
        this.reservationDate = str2;
        this.travelParty = str3;
    }

    public static /* synthetic */ CheckInReservation copy$default(CheckInReservation checkInReservation, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = checkInReservation.facilityName;
        }
        if ((i & 2) != 0) {
            str2 = checkInReservation.reservationDate;
        }
        if ((i & 4) != 0) {
            str3 = checkInReservation.travelParty;
        }
        return checkInReservation.copy(str, str2, str3);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReservationDate() {
        return this.reservationDate;
    }

    @NotNull
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTravelParty() {
        return this.travelParty;
    }

    @NotNull
    public final CheckInReservation copy(@NotNull String facilityName, @NotNull String reservationDate, @NotNull String travelParty) {
        Intrinsics.checkNotNullParameter(facilityName, "facilityName");
        Intrinsics.checkNotNullParameter(reservationDate, "reservationDate");
        Intrinsics.checkNotNullParameter(travelParty, "travelParty");
        return new CheckInReservation(facilityName, reservationDate, travelParty);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckInReservation)) {
            return false;
        }
        CheckInReservation checkInReservation = (CheckInReservation) other;
        return Intrinsics.areEqual(this.facilityName, checkInReservation.facilityName) && Intrinsics.areEqual(this.reservationDate, checkInReservation.reservationDate) && Intrinsics.areEqual(this.travelParty, checkInReservation.travelParty);
    }

    @NotNull
    public final String getFacilityName() {
        return this.facilityName;
    }

    @NotNull
    public final String getReservationDate() {
        return this.reservationDate;
    }

    @NotNull
    public final String getTravelParty() {
        return this.travelParty;
    }

    public int hashCode() {
        return (((this.facilityName.hashCode() * 31) + this.reservationDate.hashCode()) * 31) + this.travelParty.hashCode();
    }

    @NotNull
    public String toString() {
        return "CheckInReservation(facilityName=" + this.facilityName + ", reservationDate=" + this.reservationDate + ", travelParty=" + this.travelParty + ")";
    }
}
