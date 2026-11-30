package com.disney.wdpro.ma.detail.services.models;

import com.disney.wdpro.ma.detail.cms.dynamicdata.MADetailCMSLabelInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ya0.o0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0011\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003J-\u0010\u000e\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/detail/services/models/GuestResponse;", "", "guests", "", "Lcom/disney/wdpro/ma/detail/services/models/Guest;", "conflicts", "Lcom/disney/wdpro/ma/detail/services/models/Conflict;", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "getGuests", "()Ljava/util/List;", "getConflicts", "component1", "component2", "copy", "equals", "", MADetailCMSLabelInfo.OTHER, "hashCode", "", "toString", "", "ma-detail-services_release"}, k = 1, mv = {2, 2, o0.UNKNOWN_PREFIX_VALUE}, xi = 48)
public final /* data */ class GuestResponse {

    @Nullable
    private final List<Conflict> conflicts;

    @Nullable
    private final List<Guest> guests;

    public GuestResponse(@Nullable List<Guest> list, @Nullable List<Conflict> list2) {
        this.guests = list;
        this.conflicts = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestResponse copy$default(GuestResponse guestResponse, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            list = guestResponse.guests;
        }
        if ((i & 2) != 0) {
            list2 = guestResponse.conflicts;
        }
        return guestResponse.copy(list, list2);
    }

    @Nullable
    public final List<Guest> component1() {
        return this.guests;
    }

    @Nullable
    public final List<Conflict> component2() {
        return this.conflicts;
    }

    @NotNull
    public final GuestResponse copy(@Nullable List<Guest> guests, @Nullable List<Conflict> conflicts) {
        return new GuestResponse(guests, conflicts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestResponse)) {
            return false;
        }
        GuestResponse guestResponse = (GuestResponse) other;
        return Intrinsics.areEqual(this.guests, guestResponse.guests) && Intrinsics.areEqual(this.conflicts, guestResponse.conflicts);
    }

    @Nullable
    public final List<Conflict> getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public final List<Guest> getGuests() {
        return this.guests;
    }

    public int hashCode() {
        List<Guest> list = this.guests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Conflict> list2 = this.conflicts;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestResponse(guests=" + this.guests + ", conflicts=" + this.conflicts + ")";
    }
}
