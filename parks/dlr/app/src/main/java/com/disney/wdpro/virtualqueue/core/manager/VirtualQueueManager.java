package com.disney.wdpro.virtualqueue.core.manager;

import com.disney.wdpro.virtualqueue.core.VirtualQueueConstants;
import com.disney.wdpro.virtualqueue.core.manager.event.GetLinkedGuestsEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.GetPositionsEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.GetQueuesEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.JoinQueueEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.LeaveQueueEvent;
import com.disney.wdpro.virtualqueue.core.manager.event.UpdateAnonymousPartySizeEvent;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.LeaveQueueData;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.ui.common.AnonymousPartySizeAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H¦@¢\u0006\u0002\u0010\u0004J2\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\nH¦@¢\u0006\u0002\u0010\u000eJ\u000e\u0010\u000f\u001a\u00020\u0010H¦@¢\u0006\u0002\u0010\u0004J$\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H¦@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0019J$\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0014H¦@¢\u0006\u0002\u0010\u0015J\u001e\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u0018H¦@¢\u0006\u0002\u0010\u0019¨\u0006\u001fÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/core/manager/VirtualQueueManager;", "", "getAllQueues", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetQueuesEvent;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getLinkedGuests", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetLinkedGuestsEvent;", VirtualQueueConstants.QUEUE_ID_PARAM, "", "applyPlanningPartyFilter", "", "requestType", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;", "includeTripParty", "(Ljava/lang/String;ZLcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPositions", "Lcom/disney/wdpro/virtualqueue/core/manager/event/GetPositionsEvent;", "joinQueue", "Lcom/disney/wdpro/virtualqueue/core/manager/event/JoinQueueEvent;", "guestIds", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "joinAnonymousQueue", "guestCount", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", LeaveQueueData.KEY, "Lcom/disney/wdpro/virtualqueue/core/manager/event/LeaveQueueEvent;", "updateAnonymousPartySize", "Lcom/disney/wdpro/virtualqueue/core/manager/event/UpdateAnonymousPartySizeEvent;", AnonymousPartySizeAdapter.PARTY_SIZE, "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VirtualQueueManager {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object getLinkedGuests$default(VirtualQueueManager virtualQueueManager, String str, boolean z, GetLinkedGuestsRequestType getLinkedGuestsRequestType, boolean z2, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLinkedGuests");
        }
        if ((i & 4) != 0) {
            getLinkedGuestsRequestType = GetLinkedGuestsRequestType.DEFAULT;
        }
        GetLinkedGuestsRequestType getLinkedGuestsRequestType2 = getLinkedGuestsRequestType;
        if ((i & 8) != 0) {
            z2 = false;
        }
        return virtualQueueManager.getLinkedGuests(str, z, getLinkedGuestsRequestType2, z2, continuation);
    }

    @Nullable
    Object getAllQueues(@NotNull Continuation<? super GetQueuesEvent> continuation);

    @Nullable
    Object getLinkedGuests(@NotNull String str, boolean z, @NotNull GetLinkedGuestsRequestType getLinkedGuestsRequestType, boolean z2, @NotNull Continuation<? super GetLinkedGuestsEvent> continuation);

    @Nullable
    Object getPositions(@NotNull Continuation<? super GetPositionsEvent> continuation);

    @Nullable
    Object joinAnonymousQueue(@NotNull String str, int i, @NotNull Continuation<? super JoinQueueEvent> continuation);

    @Nullable
    Object joinQueue(@NotNull String str, @NotNull List<String> list, @NotNull Continuation<? super JoinQueueEvent> continuation);

    @Nullable
    Object leaveQueue(@NotNull String str, @NotNull List<String> list, @NotNull Continuation<? super LeaveQueueEvent> continuation);

    @Nullable
    Object updateAnonymousPartySize(@NotNull String str, int i, @NotNull Continuation<? super UpdateAnonymousPartySizeEvent> continuation);
}
