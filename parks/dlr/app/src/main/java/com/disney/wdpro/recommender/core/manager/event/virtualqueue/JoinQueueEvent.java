package com.disney.wdpro.recommender.core.manager.event.virtualqueue;

import com.disney.wdpro.recommender.services.model.virtualqueue.GetVirtualQueuesPositionsResponse;
import com.disney.wdpro.recommender.services.model.virtualqueue.JoinQueueErrorResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0010\u001a\u00020\u0011R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/recommender/core/manager/event/virtualqueue/JoinQueueEvent;", "", "<init>", "()V", "successResponse", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;", "getSuccessResponse", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;", "setSuccessResponse", "(Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;)V", "errorResponse", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueErrorResponse;", "getErrorResponse", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueErrorResponse;", "setErrorResponse", "(Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueErrorResponse;)V", "isSuccess", "", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class JoinQueueEvent {
    public static final int $stable = 8;

    @Nullable
    private JoinQueueErrorResponse errorResponse;

    @Nullable
    private GetVirtualQueuesPositionsResponse successResponse;

    @Nullable
    public final JoinQueueErrorResponse getErrorResponse() {
        return this.errorResponse;
    }

    @Nullable
    public final GetVirtualQueuesPositionsResponse getSuccessResponse() {
        return this.successResponse;
    }

    public final boolean isSuccess() {
        return this.successResponse != null;
    }

    public final void setErrorResponse(@Nullable JoinQueueErrorResponse joinQueueErrorResponse) {
        this.errorResponse = joinQueueErrorResponse;
    }

    public final void setSuccessResponse(@Nullable GetVirtualQueuesPositionsResponse getVirtualQueuesPositionsResponse) {
        this.successResponse = getVirtualQueuesPositionsResponse;
    }
}
