package com.disney.wdpro.ma.das.domain.model;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/das/domain/model/DasParties;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "bookingGuestId", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "parties", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lcom/disney/wdpro/ma/das/domain/model/DasPrimaryParty;", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "getBookingGuestId", "()Ljava/lang/String;", "getParties", "()Ljava/util/List;", "component1", "component2", "copy", "equals", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "other", "hashCode", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "toString", "ma-das-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class DasParties {

    @NotNull
    private final String bookingGuestId;

    @NotNull
    private final List<DasPrimaryParty> parties;

    public DasParties(@NotNull String str, @NotNull List<DasPrimaryParty> list) {
        Intrinsics.checkNotNullParameter(str, "bookingGuestId");
        Intrinsics.checkNotNullParameter(list, "parties");
        this.bookingGuestId = str;
        this.parties = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DasParties copy$default(DasParties dasParties, String str, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = dasParties.bookingGuestId;
        }
        if ((i & 2) != 0) {
            list = dasParties.parties;
        }
        return dasParties.copy(str, list);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    public final List<DasPrimaryParty> component2() {
        return this.parties;
    }

    @NotNull
    public final DasParties copy(@NotNull String bookingGuestId, @NotNull List<DasPrimaryParty> parties) {
        Intrinsics.checkNotNullParameter(bookingGuestId, "bookingGuestId");
        Intrinsics.checkNotNullParameter(parties, "parties");
        return new DasParties(bookingGuestId, parties);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DasParties)) {
            return false;
        }
        DasParties dasParties = (DasParties) other;
        return Intrinsics.areEqual(this.bookingGuestId, dasParties.bookingGuestId) && Intrinsics.areEqual(this.parties, dasParties.parties);
    }

    @NotNull
    public final String getBookingGuestId() {
        return this.bookingGuestId;
    }

    @NotNull
    public final List<DasPrimaryParty> getParties() {
        return this.parties;
    }

    public int hashCode() {
        return (this.bookingGuestId.hashCode() * 31) + this.parties.hashCode();
    }

    @NotNull
    public String toString() {
        return "DasParties(bookingGuestId=" + this.bookingGuestId + ", parties=" + this.parties + ")";
    }
}
