package com.disney.wdpro.ma.das.services.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u000fJ8\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0015J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001c"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/Party;", _UrlKt.FRAGMENT_ENCODE_SET, "primaryGuest", "Lcom/disney/wdpro/ma/das/services/models/response/Guest;", "linkedGuests", _UrlKt.FRAGMENT_ENCODE_SET, "selectionLimit", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/services/models/response/Guest;Ljava/util/List;Ljava/lang/Integer;)V", "getPrimaryGuest", "()Lcom/disney/wdpro/ma/das/services/models/response/Guest;", "getLinkedGuests", "()Ljava/util/List;", "getSelectionLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Lcom/disney/wdpro/ma/das/services/models/response/Guest;Ljava/util/List;Ljava/lang/Integer;)Lcom/disney/wdpro/ma/das/services/models/response/Party;", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Party {

    @Nullable
    private final List<Guest> linkedGuests;

    @Nullable
    private final Guest primaryGuest;

    @Nullable
    private final Integer selectionLimit;

    public Party(@Nullable Guest guest, @Nullable List<Guest> list, @Nullable Integer num) {
        this.primaryGuest = guest;
        this.linkedGuests = list;
        this.selectionLimit = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Party copy$default(Party party, Guest guest, List list, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            guest = party.primaryGuest;
        }
        if ((i & 2) != 0) {
            list = party.linkedGuests;
        }
        if ((i & 4) != 0) {
            num = party.selectionLimit;
        }
        return party.copy(guest, list, num);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getPrimaryGuest() {
        return this.primaryGuest;
    }

    @Nullable
    public final List<Guest> component2() {
        return this.linkedGuests;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    @NotNull
    public final Party copy(@Nullable Guest primaryGuest, @Nullable List<Guest> linkedGuests, @Nullable Integer selectionLimit) {
        return new Party(primaryGuest, linkedGuests, selectionLimit);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Party)) {
            return false;
        }
        Party party = (Party) other;
        return Intrinsics.areEqual(this.primaryGuest, party.primaryGuest) && Intrinsics.areEqual(this.linkedGuests, party.linkedGuests) && Intrinsics.areEqual(this.selectionLimit, party.selectionLimit);
    }

    @Nullable
    public final List<Guest> getLinkedGuests() {
        return this.linkedGuests;
    }

    @Nullable
    public final Guest getPrimaryGuest() {
        return this.primaryGuest;
    }

    @Nullable
    public final Integer getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        Guest guest = this.primaryGuest;
        int iHashCode = (guest == null ? 0 : guest.hashCode()) * 31;
        List<Guest> list = this.linkedGuests;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.selectionLimit;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Party(primaryGuest=" + this.primaryGuest + ", linkedGuests=" + this.linkedGuests + ", selectionLimit=" + this.selectionLimit + ")";
    }
}
