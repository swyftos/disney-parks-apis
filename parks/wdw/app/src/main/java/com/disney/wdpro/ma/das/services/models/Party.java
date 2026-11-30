package com.disney.wdpro.ma.das.services.models;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/Party;", _UrlKt.FRAGMENT_ENCODE_SET, "primaryGuest", "Lcom/disney/wdpro/ma/das/services/models/Guest;", "linkedGuests", _UrlKt.FRAGMENT_ENCODE_SET, "selectionLimit", _UrlKt.FRAGMENT_ENCODE_SET, "<init>", "(Lcom/disney/wdpro/ma/das/services/models/Guest;Ljava/util/List;I)V", "getPrimaryGuest", "()Lcom/disney/wdpro/ma/das/services/models/Guest;", "getLinkedGuests", "()Ljava/util/List;", "getSelectionLimit", "()I", "component1", "component2", "component3", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", "toString", _UrlKt.FRAGMENT_ENCODE_SET, "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class Party {

    @NotNull
    private final List<Guest> linkedGuests;

    @NotNull
    private final Guest primaryGuest;
    private final int selectionLimit;

    public Party(@NotNull Guest guest, @NotNull List<Guest> list, int i) {
        Intrinsics.checkNotNullParameter(guest, "primaryGuest");
        Intrinsics.checkNotNullParameter(list, "linkedGuests");
        this.primaryGuest = guest;
        this.linkedGuests = list;
        this.selectionLimit = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Party copy$default(Party party, Guest guest, List list, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            guest = party.primaryGuest;
        }
        if ((i2 & 2) != 0) {
            list = party.linkedGuests;
        }
        if ((i2 & 4) != 0) {
            i = party.selectionLimit;
        }
        return party.copy(guest, list, i);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Guest getPrimaryGuest() {
        return this.primaryGuest;
    }

    @NotNull
    public final List<Guest> component2() {
        return this.linkedGuests;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    @NotNull
    public final Party copy(@NotNull Guest primaryGuest, @NotNull List<Guest> linkedGuests, int selectionLimit) {
        Intrinsics.checkNotNullParameter(primaryGuest, "primaryGuest");
        Intrinsics.checkNotNullParameter(linkedGuests, "linkedGuests");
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
        return Intrinsics.areEqual(this.primaryGuest, party.primaryGuest) && Intrinsics.areEqual(this.linkedGuests, party.linkedGuests) && this.selectionLimit == party.selectionLimit;
    }

    @NotNull
    public final List<Guest> getLinkedGuests() {
        return this.linkedGuests;
    }

    @NotNull
    public final Guest getPrimaryGuest() {
        return this.primaryGuest;
    }

    public final int getSelectionLimit() {
        return this.selectionLimit;
    }

    public int hashCode() {
        return (((this.primaryGuest.hashCode() * 31) + this.linkedGuests.hashCode()) * 31) + Integer.hashCode(this.selectionLimit);
    }

    @NotNull
    public String toString() {
        return "Party(primaryGuest=" + this.primaryGuest + ", linkedGuests=" + this.linkedGuests + ", selectionLimit=" + this.selectionLimit + ")";
    }
}
