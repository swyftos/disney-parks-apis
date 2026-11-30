package com.disney.wdpro.recommender.services.model.virtualqueue;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0016\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0016\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0015J\u0016\u0010 \u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0018J\u0016\u0010!\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u001bJb\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u001b\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001c\u001a\u0004\b\u001a\u0010\u001b¨\u0006+"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;", "", "responseStatus", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;", "queues", "", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/V3VirtualQueue;", "guests", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest;", "positions", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/VirtualQueuePosition;", "conflicts", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict;", "<init>", "(Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/V3VirtualQueue;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/VirtualQueuePosition;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict;)V", "getResponseStatus", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;", "getQueues", "()[Lcom/disney/wdpro/recommender/services/model/virtualqueue/V3VirtualQueue;", "[Lcom/disney/wdpro/recommender/services/model/virtualqueue/V3VirtualQueue;", "getGuests", "()[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest;", "[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest;", "getPositions", "()[Lcom/disney/wdpro/recommender/services/model/virtualqueue/VirtualQueuePosition;", "[Lcom/disney/wdpro/recommender/services/model/virtualqueue/VirtualQueuePosition;", "getConflicts", "()[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict;", "[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueResponseStatus;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/V3VirtualQueue;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PartyGuest;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/VirtualQueuePosition;[Lcom/disney/wdpro/recommender/services/model/virtualqueue/PositionsConflict;)Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;", "equals", "", "other", "hashCode", "", "toString", "", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetVirtualQueuesPositionsResponse {

    @Nullable
    private final PositionsConflict[] conflicts;

    @Nullable
    private final PartyGuest[] guests;

    @Nullable
    private final VirtualQueuePosition[] positions;

    @Nullable
    private final V3VirtualQueue[] queues;

    @Nullable
    private final JoinQueueResponseStatus responseStatus;

    public GetVirtualQueuesPositionsResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ GetVirtualQueuesPositionsResponse copy$default(GetVirtualQueuesPositionsResponse getVirtualQueuesPositionsResponse, JoinQueueResponseStatus joinQueueResponseStatus, V3VirtualQueue[] v3VirtualQueueArr, PartyGuest[] partyGuestArr, VirtualQueuePosition[] virtualQueuePositionArr, PositionsConflict[] positionsConflictArr, int i, Object obj) {
        if ((i & 1) != 0) {
            joinQueueResponseStatus = getVirtualQueuesPositionsResponse.responseStatus;
        }
        if ((i & 2) != 0) {
            v3VirtualQueueArr = getVirtualQueuesPositionsResponse.queues;
        }
        if ((i & 4) != 0) {
            partyGuestArr = getVirtualQueuesPositionsResponse.guests;
        }
        if ((i & 8) != 0) {
            virtualQueuePositionArr = getVirtualQueuesPositionsResponse.positions;
        }
        if ((i & 16) != 0) {
            positionsConflictArr = getVirtualQueuesPositionsResponse.conflicts;
        }
        PositionsConflict[] positionsConflictArr2 = positionsConflictArr;
        PartyGuest[] partyGuestArr2 = partyGuestArr;
        return getVirtualQueuesPositionsResponse.copy(joinQueueResponseStatus, v3VirtualQueueArr, partyGuestArr2, virtualQueuePositionArr, positionsConflictArr2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final JoinQueueResponseStatus getResponseStatus() {
        return this.responseStatus;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final V3VirtualQueue[] getQueues() {
        return this.queues;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final PartyGuest[] getGuests() {
        return this.guests;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final VirtualQueuePosition[] getPositions() {
        return this.positions;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final PositionsConflict[] getConflicts() {
        return this.conflicts;
    }

    @NotNull
    public final GetVirtualQueuesPositionsResponse copy(@Nullable JoinQueueResponseStatus responseStatus, @Nullable V3VirtualQueue[] queues, @Nullable PartyGuest[] guests, @Nullable VirtualQueuePosition[] positions, @Nullable PositionsConflict[] conflicts) {
        return new GetVirtualQueuesPositionsResponse(responseStatus, queues, guests, positions, conflicts);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetVirtualQueuesPositionsResponse)) {
            return false;
        }
        GetVirtualQueuesPositionsResponse getVirtualQueuesPositionsResponse = (GetVirtualQueuesPositionsResponse) other;
        return this.responseStatus == getVirtualQueuesPositionsResponse.responseStatus && Intrinsics.areEqual(this.queues, getVirtualQueuesPositionsResponse.queues) && Intrinsics.areEqual(this.guests, getVirtualQueuesPositionsResponse.guests) && Intrinsics.areEqual(this.positions, getVirtualQueuesPositionsResponse.positions) && Intrinsics.areEqual(this.conflicts, getVirtualQueuesPositionsResponse.conflicts);
    }

    @Nullable
    public final PositionsConflict[] getConflicts() {
        return this.conflicts;
    }

    @Nullable
    public final PartyGuest[] getGuests() {
        return this.guests;
    }

    @Nullable
    public final VirtualQueuePosition[] getPositions() {
        return this.positions;
    }

    @Nullable
    public final V3VirtualQueue[] getQueues() {
        return this.queues;
    }

    @Nullable
    public final JoinQueueResponseStatus getResponseStatus() {
        return this.responseStatus;
    }

    public int hashCode() {
        JoinQueueResponseStatus joinQueueResponseStatus = this.responseStatus;
        int iHashCode = (joinQueueResponseStatus == null ? 0 : joinQueueResponseStatus.hashCode()) * 31;
        V3VirtualQueue[] v3VirtualQueueArr = this.queues;
        int iHashCode2 = (iHashCode + (v3VirtualQueueArr == null ? 0 : Arrays.hashCode(v3VirtualQueueArr))) * 31;
        PartyGuest[] partyGuestArr = this.guests;
        int iHashCode3 = (iHashCode2 + (partyGuestArr == null ? 0 : Arrays.hashCode(partyGuestArr))) * 31;
        VirtualQueuePosition[] virtualQueuePositionArr = this.positions;
        int iHashCode4 = (iHashCode3 + (virtualQueuePositionArr == null ? 0 : Arrays.hashCode(virtualQueuePositionArr))) * 31;
        PositionsConflict[] positionsConflictArr = this.conflicts;
        return iHashCode4 + (positionsConflictArr != null ? Arrays.hashCode(positionsConflictArr) : 0);
    }

    @NotNull
    public String toString() {
        return "GetVirtualQueuesPositionsResponse(responseStatus=" + this.responseStatus + ", queues=" + Arrays.toString(this.queues) + ", guests=" + Arrays.toString(this.guests) + ", positions=" + Arrays.toString(this.positions) + ", conflicts=" + Arrays.toString(this.conflicts) + ")";
    }

    public GetVirtualQueuesPositionsResponse(@Nullable JoinQueueResponseStatus joinQueueResponseStatus, @Nullable V3VirtualQueue[] v3VirtualQueueArr, @Nullable PartyGuest[] partyGuestArr, @Nullable VirtualQueuePosition[] virtualQueuePositionArr, @Nullable PositionsConflict[] positionsConflictArr) {
        this.responseStatus = joinQueueResponseStatus;
        this.queues = v3VirtualQueueArr;
        this.guests = partyGuestArr;
        this.positions = virtualQueuePositionArr;
        this.conflicts = positionsConflictArr;
    }

    public /* synthetic */ GetVirtualQueuesPositionsResponse(JoinQueueResponseStatus joinQueueResponseStatus, V3VirtualQueue[] v3VirtualQueueArr, PartyGuest[] partyGuestArr, VirtualQueuePosition[] virtualQueuePositionArr, PositionsConflict[] positionsConflictArr, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : joinQueueResponseStatus, (i & 2) != 0 ? null : v3VirtualQueueArr, (i & 4) != 0 ? null : partyGuestArr, (i & 8) != 0 ? null : virtualQueuePositionArr, (i & 16) != 0 ? null : positionsConflictArr);
    }
}
