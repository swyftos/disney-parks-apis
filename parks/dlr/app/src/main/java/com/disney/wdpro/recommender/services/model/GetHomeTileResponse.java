package com.disney.wdpro.recommender.services.model;

import com.disney.wdpro.sag.bag.adapter.MyBagItemDelegateAdapter;
import com.disney.wdpro.sag.util.ScanAndGoConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes25.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\nHÆ\u0003JJ\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\nHÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006#"}, d2 = {"Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "", "position", "Lcom/disney/wdpro/recommender/services/model/QueuePosition;", "queue", "Lcom/disney/wdpro/recommender/services/model/Queue;", "multipleQueuesOpen", "", "multipleQueuesUpcoming", "multipleQueuesOpeningTime", "", "<init>", "(Lcom/disney/wdpro/recommender/services/model/QueuePosition;Lcom/disney/wdpro/recommender/services/model/Queue;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)V", "getPosition", "()Lcom/disney/wdpro/recommender/services/model/QueuePosition;", "getQueue", "()Lcom/disney/wdpro/recommender/services/model/Queue;", "getMultipleQueuesOpen", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMultipleQueuesUpcoming", "getMultipleQueuesOpeningTime", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "component5", "copy", "(Lcom/disney/wdpro/recommender/services/model/QueuePosition;Lcom/disney/wdpro/recommender/services/model/Queue;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/disney/wdpro/recommender/services/model/GetHomeTileResponse;", "equals", "other", "hashCode", "", "toString", "recommender-services_release"}, k = MyBagItemDelegateAdapter.FIRST_POSITION_ITEM_INDEX, mv = {ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, ScanAndGoConstantsKt.PRICE_ROUNDED_DECIMALS, 0}, xi = 48)
public final /* data */ class GetHomeTileResponse {

    @Nullable
    private final Boolean multipleQueuesOpen;

    @Nullable
    private final String multipleQueuesOpeningTime;

    @Nullable
    private final Boolean multipleQueuesUpcoming;

    @Nullable
    private final QueuePosition position;

    @Nullable
    private final Queue queue;

    public GetHomeTileResponse() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ GetHomeTileResponse copy$default(GetHomeTileResponse getHomeTileResponse, QueuePosition queuePosition, Queue queue, Boolean bool, Boolean bool2, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            queuePosition = getHomeTileResponse.position;
        }
        if ((i & 2) != 0) {
            queue = getHomeTileResponse.queue;
        }
        if ((i & 4) != 0) {
            bool = getHomeTileResponse.multipleQueuesOpen;
        }
        if ((i & 8) != 0) {
            bool2 = getHomeTileResponse.multipleQueuesUpcoming;
        }
        if ((i & 16) != 0) {
            str = getHomeTileResponse.multipleQueuesOpeningTime;
        }
        String str2 = str;
        Boolean bool3 = bool;
        return getHomeTileResponse.copy(queuePosition, queue, bool3, bool2, str2);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final QueuePosition getPosition() {
        return this.position;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Queue getQueue() {
        return this.queue;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getMultipleQueuesOpen() {
        return this.multipleQueuesOpen;
    }

    @Nullable
    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Boolean getMultipleQueuesUpcoming() {
        return this.multipleQueuesUpcoming;
    }

    @Nullable
    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getMultipleQueuesOpeningTime() {
        return this.multipleQueuesOpeningTime;
    }

    @NotNull
    public final GetHomeTileResponse copy(@Nullable QueuePosition position, @Nullable Queue queue, @Nullable Boolean multipleQueuesOpen, @Nullable Boolean multipleQueuesUpcoming, @Nullable String multipleQueuesOpeningTime) {
        return new GetHomeTileResponse(position, queue, multipleQueuesOpen, multipleQueuesUpcoming, multipleQueuesOpeningTime);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetHomeTileResponse)) {
            return false;
        }
        GetHomeTileResponse getHomeTileResponse = (GetHomeTileResponse) other;
        return Intrinsics.areEqual(this.position, getHomeTileResponse.position) && Intrinsics.areEqual(this.queue, getHomeTileResponse.queue) && Intrinsics.areEqual(this.multipleQueuesOpen, getHomeTileResponse.multipleQueuesOpen) && Intrinsics.areEqual(this.multipleQueuesUpcoming, getHomeTileResponse.multipleQueuesUpcoming) && Intrinsics.areEqual(this.multipleQueuesOpeningTime, getHomeTileResponse.multipleQueuesOpeningTime);
    }

    @Nullable
    public final Boolean getMultipleQueuesOpen() {
        return this.multipleQueuesOpen;
    }

    @Nullable
    public final String getMultipleQueuesOpeningTime() {
        return this.multipleQueuesOpeningTime;
    }

    @Nullable
    public final Boolean getMultipleQueuesUpcoming() {
        return this.multipleQueuesUpcoming;
    }

    @Nullable
    public final QueuePosition getPosition() {
        return this.position;
    }

    @Nullable
    public final Queue getQueue() {
        return this.queue;
    }

    public int hashCode() {
        QueuePosition queuePosition = this.position;
        int iHashCode = (queuePosition == null ? 0 : queuePosition.hashCode()) * 31;
        Queue queue = this.queue;
        int iHashCode2 = (iHashCode + (queue == null ? 0 : queue.hashCode())) * 31;
        Boolean bool = this.multipleQueuesOpen;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.multipleQueuesUpcoming;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.multipleQueuesOpeningTime;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "GetHomeTileResponse(position=" + this.position + ", queue=" + this.queue + ", multipleQueuesOpen=" + this.multipleQueuesOpen + ", multipleQueuesUpcoming=" + this.multipleQueuesUpcoming + ", multipleQueuesOpeningTime=" + this.multipleQueuesOpeningTime + ")";
    }

    public GetHomeTileResponse(@Nullable QueuePosition queuePosition, @Nullable Queue queue, @Nullable Boolean bool, @Nullable Boolean bool2, @Nullable String str) {
        this.position = queuePosition;
        this.queue = queue;
        this.multipleQueuesOpen = bool;
        this.multipleQueuesUpcoming = bool2;
        this.multipleQueuesOpeningTime = str;
    }

    public /* synthetic */ GetHomeTileResponse(QueuePosition queuePosition, Queue queue, Boolean bool, Boolean bool2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : queuePosition, (i & 2) != 0 ? null : queue, (i & 4) != 0 ? null : bool, (i & 8) != 0 ? null : bool2, (i & 16) != 0 ? null : str);
    }
}
