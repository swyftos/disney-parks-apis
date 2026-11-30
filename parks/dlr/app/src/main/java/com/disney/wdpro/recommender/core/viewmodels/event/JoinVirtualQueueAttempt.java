package com.disney.wdpro.recommender.core.viewmodels.event;

import com.disney.wdpro.recommender.services.model.virtualqueue.GetVirtualQueuesPositionsResponse;
import com.disney.wdpro.recommender.services.model.virtualqueue.JoinQueueErrorResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0007HÆ\u0003J-\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/disney/wdpro/recommender/core/viewmodels/event/JoinVirtualQueueAttempt;", "", "queueId", "", "virtualQueuePositionsResponse", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;", "error", "Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueErrorResponse;", "<init>", "(Ljava/lang/String;Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueErrorResponse;)V", "getQueueId", "()Ljava/lang/String;", "getVirtualQueuePositionsResponse", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/GetVirtualQueuesPositionsResponse;", "getError", "()Lcom/disney/wdpro/recommender/services/model/virtualqueue/JoinQueueErrorResponse;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "recommender-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final /* data */ class JoinVirtualQueueAttempt {
    public static final int $stable = 8;

    @Nullable
    private final JoinQueueErrorResponse error;

    @Nullable
    private final String queueId;

    @Nullable
    private final GetVirtualQueuesPositionsResponse virtualQueuePositionsResponse;

    public JoinVirtualQueueAttempt(@Nullable String str, @Nullable GetVirtualQueuesPositionsResponse getVirtualQueuesPositionsResponse, @Nullable JoinQueueErrorResponse joinQueueErrorResponse) {
        this.queueId = str;
        this.virtualQueuePositionsResponse = getVirtualQueuesPositionsResponse;
        this.error = joinQueueErrorResponse;
    }

    public static /* synthetic */ JoinVirtualQueueAttempt copy$default(JoinVirtualQueueAttempt joinVirtualQueueAttempt, String str, GetVirtualQueuesPositionsResponse getVirtualQueuesPositionsResponse, JoinQueueErrorResponse joinQueueErrorResponse, int i, Object obj) {
        if ((i & 1) != 0) {
            str = joinVirtualQueueAttempt.queueId;
        }
        if ((i & 2) != 0) {
            getVirtualQueuesPositionsResponse = joinVirtualQueueAttempt.virtualQueuePositionsResponse;
        }
        if ((i & 4) != 0) {
            joinQueueErrorResponse = joinVirtualQueueAttempt.error;
        }
        return joinVirtualQueueAttempt.copy(str, getVirtualQueuesPositionsResponse, joinQueueErrorResponse);
    }

    @Nullable
    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    /* JADX INFO: renamed from: component2, reason: from getter */
    public final GetVirtualQueuesPositionsResponse getVirtualQueuePositionsResponse() {
        return this.virtualQueuePositionsResponse;
    }

    @Nullable
    /* JADX INFO: renamed from: component3, reason: from getter */
    public final JoinQueueErrorResponse getError() {
        return this.error;
    }

    @NotNull
    public final JoinVirtualQueueAttempt copy(@Nullable String queueId, @Nullable GetVirtualQueuesPositionsResponse virtualQueuePositionsResponse, @Nullable JoinQueueErrorResponse error) {
        return new JoinVirtualQueueAttempt(queueId, virtualQueuePositionsResponse, error);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof JoinVirtualQueueAttempt)) {
            return false;
        }
        JoinVirtualQueueAttempt joinVirtualQueueAttempt = (JoinVirtualQueueAttempt) other;
        return Intrinsics.areEqual(this.queueId, joinVirtualQueueAttempt.queueId) && Intrinsics.areEqual(this.virtualQueuePositionsResponse, joinVirtualQueueAttempt.virtualQueuePositionsResponse) && Intrinsics.areEqual(this.error, joinVirtualQueueAttempt.error);
    }

    @Nullable
    public final JoinQueueErrorResponse getError() {
        return this.error;
    }

    @Nullable
    public final String getQueueId() {
        return this.queueId;
    }

    @Nullable
    public final GetVirtualQueuesPositionsResponse getVirtualQueuePositionsResponse() {
        return this.virtualQueuePositionsResponse;
    }

    public int hashCode() {
        String str = this.queueId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        GetVirtualQueuesPositionsResponse getVirtualQueuesPositionsResponse = this.virtualQueuePositionsResponse;
        int iHashCode2 = (iHashCode + (getVirtualQueuesPositionsResponse == null ? 0 : getVirtualQueuesPositionsResponse.hashCode())) * 31;
        JoinQueueErrorResponse joinQueueErrorResponse = this.error;
        return iHashCode2 + (joinQueueErrorResponse != null ? joinQueueErrorResponse.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "JoinVirtualQueueAttempt(queueId=" + this.queueId + ", virtualQueuePositionsResponse=" + this.virtualQueuePositionsResponse + ", error=" + this.error + ")";
    }

    public /* synthetic */ JoinVirtualQueueAttempt(String str, GetVirtualQueuesPositionsResponse getVirtualQueuesPositionsResponse, JoinQueueErrorResponse joinQueueErrorResponse, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : getVirtualQueuesPositionsResponse, (i & 4) != 0 ? null : joinQueueErrorResponse);
    }
}
