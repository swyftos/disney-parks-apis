package com.disney.wdpro.eservices_ui.resort.self_encode.domain.entities;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003HÆ\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\b0\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\nHÆ\u0003JC\u0010\u0017\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00032\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\nHÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/TrackRequest;", "", "reservationReferences", "", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/ReservationReferences;", "mediaIdentifiers", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/MediaIdentifier;", "guestIdentifiers", "Lcom/disney/wdpro/eservices_ui/resort/self_encode/domain/entities/GuestIdentifier;", "facilityId", "", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;I)V", "getReservationReferences", "()Ljava/util/List;", "getMediaIdentifiers", "getGuestIdentifiers", "getFacilityId", "()I", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "", "resort-ui_keyRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class TrackRequest {
    private final int facilityId;

    @NotNull
    private final List<GuestIdentifier> guestIdentifiers;

    @NotNull
    private final List<MediaIdentifier> mediaIdentifiers;

    @NotNull
    private final List<ReservationReferences> reservationReferences;

    public TrackRequest(@NotNull List<ReservationReferences> list, @NotNull List<MediaIdentifier> list2, @NotNull List<GuestIdentifier> list3, int i) {
        Intrinsics.checkNotNullParameter(list, "reservationReferences");
        Intrinsics.checkNotNullParameter(list2, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(list3, "guestIdentifiers");
        this.reservationReferences = list;
        this.mediaIdentifiers = list2;
        this.guestIdentifiers = list3;
        this.facilityId = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TrackRequest copy$default(TrackRequest trackRequest, List list, List list2, List list3, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            list = trackRequest.reservationReferences;
        }
        if ((i2 & 2) != 0) {
            list2 = trackRequest.mediaIdentifiers;
        }
        if ((i2 & 4) != 0) {
            list3 = trackRequest.guestIdentifiers;
        }
        if ((i2 & 8) != 0) {
            i = trackRequest.facilityId;
        }
        return trackRequest.copy(list, list2, list3, i);
    }

    @NotNull
    public final List<ReservationReferences> component1() {
        return this.reservationReferences;
    }

    @NotNull
    public final List<MediaIdentifier> component2() {
        return this.mediaIdentifiers;
    }

    @NotNull
    public final List<GuestIdentifier> component3() {
        return this.guestIdentifiers;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final TrackRequest copy(@NotNull List<ReservationReferences> reservationReferences, @NotNull List<MediaIdentifier> mediaIdentifiers, @NotNull List<GuestIdentifier> guestIdentifiers, int facilityId) {
        Intrinsics.checkNotNullParameter(reservationReferences, "reservationReferences");
        Intrinsics.checkNotNullParameter(mediaIdentifiers, "mediaIdentifiers");
        Intrinsics.checkNotNullParameter(guestIdentifiers, "guestIdentifiers");
        return new TrackRequest(reservationReferences, mediaIdentifiers, guestIdentifiers, facilityId);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackRequest)) {
            return false;
        }
        TrackRequest trackRequest = (TrackRequest) other;
        return Intrinsics.areEqual(this.reservationReferences, trackRequest.reservationReferences) && Intrinsics.areEqual(this.mediaIdentifiers, trackRequest.mediaIdentifiers) && Intrinsics.areEqual(this.guestIdentifiers, trackRequest.guestIdentifiers) && this.facilityId == trackRequest.facilityId;
    }

    public final int getFacilityId() {
        return this.facilityId;
    }

    @NotNull
    public final List<GuestIdentifier> getGuestIdentifiers() {
        return this.guestIdentifiers;
    }

    @NotNull
    public final List<MediaIdentifier> getMediaIdentifiers() {
        return this.mediaIdentifiers;
    }

    @NotNull
    public final List<ReservationReferences> getReservationReferences() {
        return this.reservationReferences;
    }

    public int hashCode() {
        return (((((this.reservationReferences.hashCode() * 31) + this.mediaIdentifiers.hashCode()) * 31) + this.guestIdentifiers.hashCode()) * 31) + Integer.hashCode(this.facilityId);
    }

    @NotNull
    public String toString() {
        return "TrackRequest(reservationReferences=" + this.reservationReferences + ", mediaIdentifiers=" + this.mediaIdentifiers + ", guestIdentifiers=" + this.guestIdentifiers + ", facilityId=" + this.facilityId + ")";
    }
}
