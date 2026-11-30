package com.disney.wdpro.commerce_hybrid_ui.dine.models;

import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes31.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0017\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u001f\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/disney/wdpro/commerce_hybrid_ui/dine/models/WaitingRoomIds;", "", "generalFlow", "", "modsFlow", "finderFlow", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "getGeneralFlow", "()Ljava/lang/String;", "getModsFlow", "getFinderFlow", "()Ljava/util/Map;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "commerce-hybrid-ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class WaitingRoomIds {

    @Nullable
    private final Map<String, String> finderFlow;

    @Nullable
    private final String generalFlow;

    @Nullable
    private final String modsFlow;

    public WaitingRoomIds(@Nullable String str, @Nullable String str2, @Nullable Map<String, String> map) {
        this.generalFlow = str;
        this.modsFlow = str2;
        this.finderFlow = map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WaitingRoomIds copy$default(WaitingRoomIds waitingRoomIds, String str, String str2, Map map, int i, Object obj) {
        if ((i & 1) != 0) {
            str = waitingRoomIds.generalFlow;
        }
        if ((i & 2) != 0) {
            str2 = waitingRoomIds.modsFlow;
        }
        if ((i & 4) != 0) {
            map = waitingRoomIds.finderFlow;
        }
        return waitingRoomIds.copy(str, str2, map);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getGeneralFlow() {
        return this.generalFlow;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getModsFlow() {
        return this.modsFlow;
    }

    @Nullable
    public final Map<String, String> component3() {
        return this.finderFlow;
    }

    @NotNull
    public final WaitingRoomIds copy(@Nullable String generalFlow, @Nullable String modsFlow, @Nullable Map<String, String> finderFlow) {
        return new WaitingRoomIds(generalFlow, modsFlow, finderFlow);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WaitingRoomIds)) {
            return false;
        }
        WaitingRoomIds waitingRoomIds = (WaitingRoomIds) other;
        return Intrinsics.areEqual(this.generalFlow, waitingRoomIds.generalFlow) && Intrinsics.areEqual(this.modsFlow, waitingRoomIds.modsFlow) && Intrinsics.areEqual(this.finderFlow, waitingRoomIds.finderFlow);
    }

    @Nullable
    public final Map<String, String> getFinderFlow() {
        return this.finderFlow;
    }

    @Nullable
    public final String getGeneralFlow() {
        return this.generalFlow;
    }

    @Nullable
    public final String getModsFlow() {
        return this.modsFlow;
    }

    public int hashCode() {
        String str = this.generalFlow;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.modsFlow;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Map<String, String> map = this.finderFlow;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "WaitingRoomIds(generalFlow=" + this.generalFlow + ", modsFlow=" + this.modsFlow + ", finderFlow=" + this.finderFlow + ")";
    }
}
