package com.disney.wdpro.virtualqueue.service.model;

import com.google.common.collect.n1;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fR\u0013\u0010\u0002\u001a\u00020\u00038F¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0019\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058F¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\t\u001a\u00020\n8F¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/model/GetQueuesResponse;", "Ljava/io/Serializable;", "responseStatus", "Lcom/disney/wdpro/virtualqueue/service/model/QueueStatus;", "queues", "", "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "hubs", "Lcom/disney/wdpro/virtualqueue/service/model/Hub;", "showCastAssistanceCode", "", "<init>", "(Lcom/disney/wdpro/virtualqueue/service/model/QueueStatus;Ljava/util/List;Ljava/util/List;Z)V", "getResponseStatus", "()Lcom/disney/wdpro/virtualqueue/service/model/QueueStatus;", "getQueues", "()Ljava/util/List;", "getHubs", "getShowCastAssistanceCode", "()Z", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class GetQueuesResponse implements Serializable {
    public static final int $stable = 8;

    @NotNull
    private final List<Hub> hubs;

    @NotNull
    private final List<Queue> queues;

    @NotNull
    private final QueueStatus responseStatus;
    private final boolean showCastAssistanceCode;

    public GetQueuesResponse() {
        this(null, null, null, false, 15, null);
    }

    @NotNull
    public final List<Hub> getHubs() {
        List<Hub> list = this.hubs;
        if (list != null) {
            return list;
        }
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        return arrayListI;
    }

    @NotNull
    public final List<Queue> getQueues() {
        List<Queue> list = this.queues;
        if (list != null) {
            return list;
        }
        ArrayList arrayListI = n1.i();
        Intrinsics.checkNotNullExpressionValue(arrayListI, "newArrayList(...)");
        return arrayListI;
    }

    @NotNull
    public final QueueStatus getResponseStatus() {
        QueueStatus queueStatus = this.responseStatus;
        return queueStatus == null ? QueueStatus.OK : queueStatus;
    }

    public final boolean getShowCastAssistanceCode() {
        return this.showCastAssistanceCode;
    }

    public GetQueuesResponse(@NotNull QueueStatus queueStatus, @NotNull List<Queue> list, @NotNull List<Hub> list2, boolean z) {
        Intrinsics.checkNotNullParameter(queueStatus, "responseStatus");
        Intrinsics.checkNotNullParameter(list, "queues");
        Intrinsics.checkNotNullParameter(list2, "hubs");
        this.responseStatus = queueStatus;
        this.queues = list;
        this.hubs = list2;
        this.showCastAssistanceCode = z;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ GetQueuesResponse(QueueStatus queueStatus, List list, List list2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        queueStatus = (i & 1) != 0 ? QueueStatus.OK : queueStatus;
        if ((i & 2) != 0) {
            list = n1.i();
            Intrinsics.checkNotNullExpressionValue(list, "newArrayList(...)");
        }
        if ((i & 4) != 0) {
            list2 = n1.i();
            Intrinsics.checkNotNullExpressionValue(list2, "newArrayList(...)");
        }
        this(queueStatus, list, list2, (i & 8) != 0 ? false : z);
    }
}
