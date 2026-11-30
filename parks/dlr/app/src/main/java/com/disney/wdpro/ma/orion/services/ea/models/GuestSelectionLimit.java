package com.disney.wdpro.ma.orion.services.ea.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u0015\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0015"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/GuestSelectionLimit;", "", "limit", "", "limitByTier", "", "", "<init>", "(ILjava/util/Map;)V", "getLimit", "()I", "getLimitByTier", "()Ljava/util/Map;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestSelectionLimit {
    private final int limit;

    @NotNull
    private final Map<String, Integer> limitByTier;

    public GuestSelectionLimit(int i, @NotNull Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "limitByTier");
        this.limit = i;
        this.limitByTier = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestSelectionLimit copy$default(GuestSelectionLimit guestSelectionLimit, int i, Map map, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = guestSelectionLimit.limit;
        }
        if ((i2 & 2) != 0) {
            map = guestSelectionLimit.limitByTier;
        }
        return guestSelectionLimit.copy(i, map);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getLimit() {
        return this.limit;
    }

    @NotNull
    public final Map<String, Integer> component2() {
        return this.limitByTier;
    }

    @NotNull
    public final GuestSelectionLimit copy(int limit, @NotNull Map<String, Integer> limitByTier) {
        Intrinsics.checkNotNullParameter(limitByTier, "limitByTier");
        return new GuestSelectionLimit(limit, limitByTier);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GuestSelectionLimit)) {
            return false;
        }
        GuestSelectionLimit guestSelectionLimit = (GuestSelectionLimit) other;
        return this.limit == guestSelectionLimit.limit && Intrinsics.areEqual(this.limitByTier, guestSelectionLimit.limitByTier);
    }

    public final int getLimit() {
        return this.limit;
    }

    @NotNull
    public final Map<String, Integer> getLimitByTier() {
        return this.limitByTier;
    }

    public int hashCode() {
        return (Integer.hashCode(this.limit) * 31) + this.limitByTier.hashCode();
    }

    @NotNull
    public String toString() {
        return "GuestSelectionLimit(limit=" + this.limit + ", limitByTier=" + this.limitByTier + ")";
    }
}
