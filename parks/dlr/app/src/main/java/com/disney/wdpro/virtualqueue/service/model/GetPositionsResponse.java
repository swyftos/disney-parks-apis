package com.disney.wdpro.virtualqueue.service.model;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.google.common.collect.n1;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001BK\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0018\u001a\u00020\u0019R\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0019\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R\u0013\u0010\u000b\u001a\u00020\f8F¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "Ljava/io/Serializable;", "responseStatus", "Lcom/disney/wdpro/virtualqueue/service/model/PositionsResponseStatus;", "queues", "", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "guests", "Lcom/disney/wdpro/virtualqueue/service/model/LinkedGuest;", "positions", "Lcom/disney/wdpro/virtualqueue/service/model/Position;", "showCastAssistanceCode", "", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/PositionsResponseStatus;Ljava/util/List;Ljava/util/List;Ljava/util/List;Z)V", "getResponseStatus", "()Lcom/disney/wdpro/virtualqueue/service/model/PositionsResponseStatus;", "getGuests", "()Ljava/util/List;", "getQueues", "getPositions", "getShowCastAssistanceCode", "()Z", "getQueueById", VirtualQueueConstants.QUEUE_ID_PARAM, "", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetPositionsResponse implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<LinkedGuest> guests;

    @NotNull
    private final List<Position> positions;

    @NotNull
    private final List<Queue> queues;

    @NotNull
    private final PositionsResponseStatus responseStatus;
    private final boolean showCastAssistanceCode;

    public GetPositionsResponse() {
        this(null, null, null, null, false, 31, null);
    }

    @NotNull
    public final List<LinkedGuest> getGuests() {
        List<LinkedGuest> list = this.guests;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final List<Position> getPositions() {
        List<Position> list = this.positions;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @Nullable
    public final Queue getQueueById(@NotNull String queueId) {
        Intrinsics.checkNotNullParameter(queueId, VirtualQueueConstants.QUEUE_ID_PARAM);
        for (Queue queue : getQueues()) {
            if (Intrinsics.areEqual(queue.getQueueId(), queueId)) {
                return queue;
            }
        }
        return null;
    }

    @NotNull
    public final List<Queue> getQueues() {
        List<Queue> list = this.queues;
        return list == null ? CollectionsKt.emptyList() : list;
    }

    @NotNull
    public final PositionsResponseStatus getResponseStatus() {
        PositionsResponseStatus positionsResponseStatus = this.responseStatus;
        return positionsResponseStatus == null ? PositionsResponseStatus.INVALID_GUEST : positionsResponseStatus;
    }

    public final boolean getShowCastAssistanceCode() {
        return this.showCastAssistanceCode;
    }

    public GetPositionsResponse(@NotNull PositionsResponseStatus positionsResponseStatus, @NotNull List<Queue> list, @NotNull List<LinkedGuest> list2, @NotNull List<Position> list3, boolean z) {
        Intrinsics.checkNotNullParameter(positionsResponseStatus, "responseStatus");
        Intrinsics.checkNotNullParameter(list, "queues");
        Intrinsics.checkNotNullParameter(list2, "guests");
        Intrinsics.checkNotNullParameter(list3, "positions");
        this.responseStatus = positionsResponseStatus;
        this.guests = list2;
        this.queues = list;
        this.positions = list3;
        this.showCastAssistanceCode = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GetPositionsResponse(PositionsResponseStatus positionsResponseStatus, List list, List list2, List list3, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        positionsResponseStatus = (i & 1) != 0 ? PositionsResponseStatus.OK : positionsResponseStatus;
        if ((i & 2) != 0) {
            list = n1.i();
            Intrinsics.checkNotNullExpressionValue(list, "newArrayList(...)");
        }
        if ((i & 4) != 0) {
            list2 = n1.i();
            Intrinsics.checkNotNullExpressionValue(list2, "newArrayList(...)");
        }
        if ((i & 8) != 0) {
            list3 = n1.i();
            Intrinsics.checkNotNullExpressionValue(list3, "newArrayList(...)");
        }
        boolean z2 = (i & 16) != 0 ? false : z;
        this(positionsResponseStatus, list, list2, list3, z2);
    }
}
