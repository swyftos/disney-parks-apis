package com.disney.wdpro.virtualqueue.service.model;

import java.io.Serializable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001f\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/TripGuestSelectionLimit;", "Ljava/io/Serializable;", "limit", "", "limitByTier", "", "", "<init>", "(ILjava/util/Map;)V", "getLimit", "()I", "getLimitByTier", "()Ljava/util/Map;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TripGuestSelectionLimit implements Serializable {
    public static final int $stable = 8;
    private final int limit;

    @NotNull
    private final Map<String, Integer> limitByTier;

    /* JADX WARN: Illegal instructions before constructor call */
    public TripGuestSelectionLimit() {
        Map map = null;
        this(0, map, 3, map);
    }

    public final int getLimit() {
        return this.limit;
    }

    @NotNull
    public final Map<String, Integer> getLimitByTier() {
        Map<String, Integer> map = this.limitByTier;
        return map == null ? MapsKt.emptyMap() : map;
    }

    public TripGuestSelectionLimit(int i, @NotNull Map<String, Integer> map) {
        Intrinsics.checkNotNullParameter(map, "limitByTier");
        this.limit = i;
        this.limitByTier = map;
    }

    public /* synthetic */ TripGuestSelectionLimit(int i, Map map, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? MapsKt.emptyMap() : map);
    }
}
