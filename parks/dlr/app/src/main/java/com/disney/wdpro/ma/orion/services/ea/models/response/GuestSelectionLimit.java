package com.disney.wdpro.ma.orion.services.ea.models.response;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes11.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0017\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J2\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0006HÖ\u0001R\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0004\u001a\u0010\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestSelectionLimit;", "", "limit", "", "limitByTier", "", "", "<init>", "(Ljava/lang/Integer;Ljava/util/Map;)V", "getLimit", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getLimitByTier", "()Ljava/util/Map;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/Map;)Lcom/disney/wdpro/ma/orion/services/ea/models/response/GuestSelectionLimit;", "equals", "", "other", "hashCode", "toString", "orion-ea-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class GuestSelectionLimit {

    @Nullable
    private final Integer limit;

    @Nullable
    private final Map<String, Integer> limitByTier;

    public GuestSelectionLimit(@Nullable Integer num, @Nullable Map<String, Integer> map) {
        this.limit = num;
        this.limitByTier = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GuestSelectionLimit copy$default(GuestSelectionLimit guestSelectionLimit, Integer num, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            num = guestSelectionLimit.limit;
        }
        if ((i & 2) != 0) {
            map = guestSelectionLimit.limitByTier;
        }
        return guestSelectionLimit.copy(num, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public final Map<String, Integer> component2() {
        return this.limitByTier;
    }

    @NotNull
    public final GuestSelectionLimit copy(@Nullable Integer limit, @Nullable Map<String, Integer> limitByTier) {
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
        return Intrinsics.areEqual(this.limit, guestSelectionLimit.limit) && Intrinsics.areEqual(this.limitByTier, guestSelectionLimit.limitByTier);
    }

    @Nullable
    public final Integer getLimit() {
        return this.limit;
    }

    @Nullable
    public final Map<String, Integer> getLimitByTier() {
        return this.limitByTier;
    }

    public int hashCode() {
        Integer num = this.limit;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Map<String, Integer> map = this.limitByTier;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GuestSelectionLimit(limit=" + this.limit + ", limitByTier=" + this.limitByTier + ")";
    }
}
