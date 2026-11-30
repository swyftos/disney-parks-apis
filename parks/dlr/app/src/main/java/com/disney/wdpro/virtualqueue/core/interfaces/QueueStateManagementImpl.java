package com.disney.wdpro.virtualqueue.core.interfaces;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.service.model.Queue;
import com.disney.wdpro.virtualqueue.service.model.QueueDayPhase;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\t"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagementImpl;", "Lcom/disney/wdpro/virtualqueue/core/interfaces/QueueStateManagement;", "<init>", "()V", "isQueueInEarlyPartyCreationMode", "", VirtualQueueConstants.QUEUE_PARAM, "Lcom/disney/wdpro/virtualqueue/service/model/Queue;", "isQueueOnPause", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class QueueStateManagementImpl implements QueueStateManagement {
    public static final int $stable = 0;

    @Inject
    public QueueStateManagementImpl() {
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement
    public boolean isQueueInEarlyPartyCreationMode(@NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        return !queue.getIsAcceptingJoins() && queue.getIsAcceptingPartyCreation();
    }

    @Override // com.disney.wdpro.virtualqueue.core.interfaces.QueueStateManagement
    public boolean isQueueOnPause(@NotNull Queue queue) {
        Intrinsics.checkNotNullParameter(queue, VirtualQueueConstants.QUEUE_PARAM);
        return !queue.getIsAcceptingJoins() && queue.getDayPhase() == QueueDayPhase.IN_USE;
    }
}
