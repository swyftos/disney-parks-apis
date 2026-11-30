package com.disney.wdpro.virtualqueue.service;

import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.midichlorian.CacheContextModifier;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.LeaveQueueData;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetQueuesResponse;
import com.disney.wdpro.virtualqueue.service.model.LeaveQueueResponse;
import com.disney.wdpro.virtualqueue.service.model.UpdateAnonymousPartySizeResponse;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes28.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&¢\u0006\u0004\b\u0004\u0010\u0005J9\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\bH&¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0002H&¢\u0006\u0004\b\u0011\u0010\u0005J+\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H&¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00100\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0012H&¢\u0006\u0004\b\u001b\u0010\u0015J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0016H&¢\u0006\u0004\b\u001d\u0010\u0019¨\u0006\u001eÀ\u0006\u0003"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/VirtualQueueServiceApi;", "Lcom/disney/wdpro/midichlorian/CacheContextModifier;", "Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/virtualqueue/service/model/GetQueuesResponse;", "getQueues", "()Lcom/disney/wdpro/httpclient/f0;", "", com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM, "", "applyPlanningPartyFilter", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;", "requestType", "includeTripParty", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponse;", "getLinkedGuests", "(Ljava/lang/String;ZLcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;Z)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "getPositions", "", "guestIds", "joinQueue", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/f0;", "", "anonymousPartySize", "joinAnonymousQueue", "(Ljava/lang/String;I)Lcom/disney/wdpro/httpclient/f0;", "Lcom/disney/wdpro/virtualqueue/service/model/LeaveQueueResponse;", LeaveQueueData.KEY, "Lcom/disney/wdpro/virtualqueue/service/model/UpdateAnonymousPartySizeResponse;", "updateAnonymousPartySize", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface VirtualQueueServiceApi extends CacheContextModifier<VirtualQueueServiceApi> {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ f0 getLinkedGuests$default(VirtualQueueServiceApi virtualQueueServiceApi, String str, boolean z, GetLinkedGuestsRequestType getLinkedGuestsRequestType, boolean z2, int i, Object obj) throws IOException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getLinkedGuests");
        }
        if ((i & 4) != 0) {
            getLinkedGuestsRequestType = GetLinkedGuestsRequestType.DEFAULT;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return virtualQueueServiceApi.getLinkedGuests(str, z, getLinkedGuestsRequestType, z2);
    }

    @NotNull
    f0<GetLinkedGuestsResponse> getLinkedGuests(@NotNull String queueId, boolean applyPlanningPartyFilter, @NotNull GetLinkedGuestsRequestType requestType, boolean includeTripParty) throws IOException;

    @NotNull
    f0<GetPositionsResponse> getPositions() throws IOException;

    @NotNull
    f0<GetQueuesResponse> getQueues() throws IOException;

    @NotNull
    f0<GetPositionsResponse> joinAnonymousQueue(@NotNull String queueId, int anonymousPartySize) throws IOException;

    @NotNull
    f0<GetPositionsResponse> joinQueue(@NotNull String queueId, @NotNull List<String> guestIds) throws IOException;

    @NotNull
    f0<LeaveQueueResponse> leaveQueue(@NotNull String queueId, @NotNull List<String> guestIds) throws IOException;

    @NotNull
    f0<UpdateAnonymousPartySizeResponse> updateAnonymousPartySize(@NotNull String queueId, int anonymousPartySize) throws IOException;
}
