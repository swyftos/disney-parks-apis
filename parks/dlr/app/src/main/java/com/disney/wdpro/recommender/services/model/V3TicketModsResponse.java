package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ2\u0010\u0011\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001b\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\r¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/V3TicketModsResponse;", "", "conflicts", "", "Lcom/disney/wdpro/recommender/services/model/Conflict;", "items", "Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;", "<init>", "([Lcom/disney/wdpro/recommender/services/model/Conflict;[Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;)V", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/Conflict;", "[Lcom/disney/wdpro/recommender/services/model/Conflict;", "getItems", "()[Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;", "[Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;", "component1", "component2", "copy", "([Lcom/disney/wdpro/recommender/services/model/Conflict;[Lcom/disney/wdpro/recommender/services/model/V3TicketModsItem;)Lcom/disney/wdpro/recommender/services/model/V3TicketModsResponse;", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class V3TicketModsResponse {

    @Nullable
    private final Conflict[] conflicts;

    @Nullable
    private final V3TicketModsItem[] items;

    /* JADX WARN: Multi-variable type inference failed */
    public V3TicketModsResponse() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static /* synthetic */ V3TicketModsResponse copy$default(V3TicketModsResponse v3TicketModsResponse, Conflict[] conflictArr, V3TicketModsItem[] v3TicketModsItemArr, int i, Object obj) {
        if ((i & 1) != 0) {
            conflictArr = v3TicketModsResponse.conflicts;
        }
        if ((i & 2) != 0) {
            v3TicketModsItemArr = v3TicketModsResponse.items;
        }
        return v3TicketModsResponse.copy(conflictArr, v3TicketModsItemArr);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V3TicketModsItem[] getItems() {
        return this.items;
    }

    @NotNull
    public final V3TicketModsResponse copy(@Nullable Conflict[] conflicts, @Nullable V3TicketModsItem[] items) {
        return new V3TicketModsResponse(conflicts, items);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof V3TicketModsResponse)) {
            return false;
        }
        V3TicketModsResponse v3TicketModsResponse = (V3TicketModsResponse) other;
        return Intrinsics.areEqual(this.conflicts, v3TicketModsResponse.conflicts) && Intrinsics.areEqual(this.items, v3TicketModsResponse.items);
    }

    @Nullable
    public final Conflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public final V3TicketModsItem[] getItems() {
        return this.items;
    }

    public int hashCode() {
        Conflict[] conflictArr = this.conflicts;
        int iHashCode = (conflictArr == null ? 0 : Arrays.hashCode(conflictArr)) * 31;
        V3TicketModsItem[] v3TicketModsItemArr = this.items;
        return iHashCode + (v3TicketModsItemArr != null ? Arrays.hashCode(v3TicketModsItemArr) : 0);
    }

    @NotNull
    public String toString() {
        return "V3TicketModsResponse(conflicts=" + Arrays.toString(this.conflicts) + ", items=" + Arrays.toString(this.items) + ")";
    }

    public V3TicketModsResponse(@Nullable Conflict[] conflictArr, @Nullable V3TicketModsItem[] v3TicketModsItemArr) {
        this.conflicts = conflictArr;
        this.items = v3TicketModsItemArr;
    }

    public /* synthetic */ V3TicketModsResponse(Conflict[] conflictArr, V3TicketModsItem[] v3TicketModsItemArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : conflictArr, (i & 2) != 0 ? null : v3TicketModsItemArr);
    }
}
