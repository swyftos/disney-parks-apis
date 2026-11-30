package com.disney.wdpro.ma.das.services.models.response;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.url._UrlKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/services/models/response/PartyResponse;", _UrlKt.FRAGMENT_ENCODE_SET, "bookingGuestId", _UrlKt.FRAGMENT_ENCODE_SET, "parties", _UrlKt.FRAGMENT_ENCODE_SET, "Lcom/disney/wdpro/ma/das/services/models/response/Party;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getBookingGuestId", "()Ljava/lang/String;", "getParties", "()Ljava/util/List;", "component1", "component2", "copy", "equals", _UrlKt.FRAGMENT_ENCODE_SET, "other", "hashCode", _UrlKt.FRAGMENT_ENCODE_SET, "toString", "ma-das-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class PartyResponse {

    @Nullable
    private final String bookingGuestId;

    @Nullable
    private final List<Party> parties;

    public PartyResponse(@Nullable String str, @Nullable List<Party> list) {
        this.bookingGuestId = str;
        this.parties = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PartyResponse copy$default(PartyResponse partyResponse, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = partyResponse.bookingGuestId;
        }
        if ((i & 2) != 0) {
            list = partyResponse.parties;
        }
        return partyResponse.copy(str, list);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @Nullable
    public final List<Party> component2() {
        return this.parties;
    }

    @NotNull
    public final PartyResponse copy(@Nullable String bookingGuestId, @Nullable List<Party> parties) {
        return new PartyResponse(bookingGuestId, parties);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartyResponse)) {
            return false;
        }
        PartyResponse partyResponse = (PartyResponse) other;
        return Intrinsics.areEqual(this.bookingGuestId, partyResponse.bookingGuestId) && Intrinsics.areEqual(this.parties, partyResponse.parties);
    }

    @Nullable
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @Nullable
    public final List<Party> getParties() {
        return this.parties;
    }

    public int hashCode() {
        String str = this.bookingGuestId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<Party> list = this.parties;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PartyResponse(bookingGuestId=" + this.bookingGuestId + ", parties=" + this.parties + ")";
    }
}
