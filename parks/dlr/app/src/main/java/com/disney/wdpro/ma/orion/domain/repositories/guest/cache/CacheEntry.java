package com.disney.wdpro.ma.orion.domain.repositories.guest.cache;

import com.disney.wdpro.ma.orion.domain.repositories.guest.model.OrionGuests;
import java.time.LocalDateTime;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0080\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, d2 = {"Lcom/disney/wdpro/ma/orion/domain/repositories/guest/cache/CacheEntry;", "", "lastUpdated", "Ljava/time/LocalDateTime;", "guests", "Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "<init>", "(Ljava/time/LocalDateTime;Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;)V", "getLastUpdated", "()Ljava/time/LocalDateTime;", "getGuests", "()Lcom/disney/wdpro/ma/orion/domain/repositories/guest/model/OrionGuests;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "orion-domain_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class CacheEntry {

    @NotNull
    private final OrionGuests guests;

    @NotNull
    private final LocalDateTime lastUpdated;

    public CacheEntry(@NotNull LocalDateTime localDateTime, @NotNull OrionGuests orionGuests) {
        Intrinsics.checkNotNullParameter(localDateTime, "lastUpdated");
        Intrinsics.checkNotNullParameter(orionGuests, "guests");
        this.lastUpdated = localDateTime;
        this.guests = orionGuests;
    }

    public static /* synthetic */ CacheEntry copy$default(CacheEntry cacheEntry, LocalDateTime localDateTime, OrionGuests orionGuests, int i, Object obj) {
        if ((i & 1) != 0) {
            localDateTime = cacheEntry.lastUpdated;
        }
        if ((i & 2) != 0) {
            orionGuests = cacheEntry.guests;
        }
        return cacheEntry.copy(localDateTime, orionGuests);
    }

    @NotNull
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final LocalDateTime getLastUpdated() {
        return this.lastUpdated;
    }

    @NotNull
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final OrionGuests getGuests() {
        return this.guests;
    }

    @NotNull
    public final CacheEntry copy(@NotNull LocalDateTime lastUpdated, @NotNull OrionGuests guests) {
        Intrinsics.checkNotNullParameter(lastUpdated, "lastUpdated");
        Intrinsics.checkNotNullParameter(guests, "guests");
        return new CacheEntry(lastUpdated, guests);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CacheEntry)) {
            return false;
        }
        CacheEntry cacheEntry = (CacheEntry) other;
        return Intrinsics.areEqual(this.lastUpdated, cacheEntry.lastUpdated) && Intrinsics.areEqual(this.guests, cacheEntry.guests);
    }

    @NotNull
    public final OrionGuests getGuests() {
        return this.guests;
    }

    @NotNull
    public final LocalDateTime getLastUpdated() {
        return this.lastUpdated;
    }

    public int hashCode() {
        return (this.lastUpdated.hashCode() * 31) + this.guests.hashCode();
    }

    @NotNull
    public String toString() {
        return "CacheEntry(lastUpdated=" + this.lastUpdated + ", guests=" + this.guests + ")";
    }
}
