package com.disney.wdpro.virtualqueue.service;

import android.content.SharedPreferences;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.authentication.AuthenticationManager;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.disney.wdpro.virtualqueue.couchbase.dto.model.LeaveQueueData;
import com.disney.wdpro.virtualqueue.regions.VirtualQueueRegions;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsRequestType;
import com.disney.wdpro.virtualqueue.service.model.GetLinkedGuestsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetPositionsResponse;
import com.disney.wdpro.virtualqueue.service.model.GetQueuesResponse;
import com.disney.wdpro.virtualqueue.service.model.JoinQueueErrorResponse;
import com.disney.wdpro.virtualqueue.service.model.LeaveQueueResponse;
import com.disney.wdpro.virtualqueue.service.model.UpdateAnonymousPartySizeResponse;
import com.disney.wdpro.virtualqueue.service.model.VirtualQueueEnvironment;
import com.disney.wdpro.virtualqueue.themer.VQUrlType;
import com.disney.wdpro.virtualqueue.themer.VirtualQueueThemer;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes30.dex */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001BA\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u0015\u001a\u000e\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012R\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u0019\u001a\u00020\u00162\u0012\u0010\u0015\u001a\u000e\u0012\u0006\b\u0001\u0012\u00020\u00130\u0012R\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J5\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001cH\u0016¢\u0006\u0004\b#\u0010$J\u0015\u0010&\u001a\b\u0012\u0004\u0012\u00020%0!H\u0016¢\u0006\u0004\b&\u0010'J\u0015\u0010)\u001a\b\u0012\u0004\u0012\u00020(0!H\u0016¢\u0006\u0004\b)\u0010'J+\u0010,\u001a\b\u0012\u0004\u0012\u00020%0!2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*H\u0016¢\u0006\u0004\b,\u0010-J%\u00100\u001a\b\u0012\u0004\u0012\u00020%0!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J+\u00103\u001a\b\u0012\u0004\u0012\u0002020!2\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u001a0*H\u0016¢\u0006\u0004\b3\u0010-J%\u00105\u001a\b\u0012\u0004\u0012\u0002040!2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b5\u00101J\u0011\u00106\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b6\u00107J\u0011\u00108\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u001aH\u0007¢\u0006\u0004\b9\u0010:R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010;R\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010<R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0007\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010>R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010?R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010@R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010A¨\u0006B"}, d2 = {"Lcom/disney/wdpro/virtualqueue/service/VirtualQueueServiceApiImpl;", "Lcom/disney/wdpro/virtualqueue/service/VirtualQueueServiceApi;", "Lcom/disney/wdpro/httpclient/x;", "oAuthApiClient", "Lcom/disney/wdpro/virtualqueue/service/model/VirtualQueueEnvironment;", "environment", "Landroid/content/SharedPreferences;", "sharedPreferences", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "vqRegions", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "vqThemer", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "authenticationManager", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/virtualqueue/service/model/VirtualQueueEnvironment;Landroid/content/SharedPreferences;Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;)V", "Lcom/disney/wdpro/httpclient/l$d;", "", "Lcom/disney/wdpro/httpclient/l;", "requestBuilder", "", "addVQHeaders", "(Lcom/disney/wdpro/httpclient/l$d;)V", "addSwidHeader", "", com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM, "", "applyPlanningPartyFilter", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;", "requestType", "includeTripParty", "Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsResponse;", "getLinkedGuests", "(Ljava/lang/String;ZLcom/disney/wdpro/virtualqueue/service/model/GetLinkedGuestsRequestType;Z)Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/virtualqueue/service/model/GetPositionsResponse;", "getPositions", "()Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/virtualqueue/service/model/GetQueuesResponse;", "getQueues", "", "guestIds", "joinQueue", "(Ljava/lang/String;Ljava/util/List;)Lcom/disney/wdpro/httpclient/e0;", "", "anonymousPartySize", "joinAnonymousQueue", "(Ljava/lang/String;I)Lcom/disney/wdpro/httpclient/e0;", "Lcom/disney/wdpro/virtualqueue/service/model/LeaveQueueResponse;", LeaveQueueData.KEY, "Lcom/disney/wdpro/virtualqueue/service/model/UpdateAnonymousPartySizeResponse;", "updateAnonymousPartySize", "noCache", "()Lcom/disney/wdpro/virtualqueue/service/VirtualQueueServiceApi;", "preload", "getApiBase", "()Ljava/lang/String;", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/virtualqueue/service/model/VirtualQueueEnvironment;", "Landroid/content/SharedPreferences;", "Lcom/disney/wdpro/virtualqueue/regions/VirtualQueueRegions;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/virtualqueue/themer/VirtualQueueThemer;", "Lcom/disney/wdpro/httpclient/authentication/AuthenticationManager;", "virtual-queue-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class VirtualQueueServiceApiImpl implements VirtualQueueServiceApi {
    public static final int $stable = 8;

    @NotNull
    private final AuthenticationManager authenticationManager;

    @NotNull
    private VirtualQueueEnvironment environment;

    @NotNull
    private x oAuthApiClient;

    @NotNull
    private final n parkAppConfiguration;

    @NotNull
    private SharedPreferences sharedPreferences;

    @NotNull
    private final VirtualQueueRegions vqRegions;

    @NotNull
    private final VirtualQueueThemer vqThemer;

    @Inject
    public VirtualQueueServiceApiImpl(@NotNull x xVar, @NotNull VirtualQueueEnvironment virtualQueueEnvironment, @NotNull SharedPreferences sharedPreferences, @NotNull VirtualQueueRegions virtualQueueRegions, @NotNull n nVar, @NotNull VirtualQueueThemer virtualQueueThemer, @NotNull AuthenticationManager authenticationManager) {
        Intrinsics.checkNotNullParameter(xVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(virtualQueueEnvironment, "environment");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(virtualQueueRegions, "vqRegions");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(virtualQueueThemer, "vqThemer");
        Intrinsics.checkNotNullParameter(authenticationManager, "authenticationManager");
        this.oAuthApiClient = xVar;
        this.environment = virtualQueueEnvironment;
        this.sharedPreferences = sharedPreferences;
        this.vqRegions = virtualQueueRegions;
        this.parkAppConfiguration = nVar;
        this.vqThemer = virtualQueueThemer;
        this.authenticationManager = authenticationManager;
    }

    private final void addSwidHeader(l.d<? extends Object> requestBuilder) {
        String userSwid = this.authenticationManager.getUserSwid();
        if (userSwid == null) {
            userSwid = "";
        }
        requestBuilder.t(VirtualQueueConstants.Header.VQ_SWID_KEY, userSwid);
    }

    private final void addVQHeaders(l.d<? extends Object> requestBuilder) {
        requestBuilder.t(VirtualQueueConstants.Header.VQ_GEOLOCATION_KEY, CollectionsKt.joinToString$default(this.vqRegions.getRegions(), com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.COMMA, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null));
        requestBuilder.t(VirtualQueueConstants.Header.VQ_GUEST_APP_VERSION_KEY, this.parkAppConfiguration.f());
        String activeNetworkConnection = this.vqThemer.getActiveNetworkConnection();
        if (activeNetworkConnection != null) {
            requestBuilder.t(VirtualQueueConstants.Header.VQ_GUEST_ACTIVE_NETWORK_KEY, activeNetworkConnection);
        }
        String string = this.sharedPreferences.getString(com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.VQ_HIDDEN_QUEUE_SECRET, "");
        if (string == null || StringsKt.isBlank(string)) {
            return;
        }
        requestBuilder.t(VirtualQueueConstants.Header.VQ_HIDDEN_QUEUE_SECRET_KEY, string);
    }

    @NotNull
    public final String getApiBase() {
        String url$default = VirtualQueueThemer.getUrl$default(this.vqThemer, VQUrlType.CommonApiBaseUrl, null, 2, null);
        return !StringsKt.isBlank(url$default) ? url$default : this.environment.getVirtualQueueServiceUrl();
    }

    @Override // com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi
    @NotNull
    public e0<GetLinkedGuestsResponse> getLinkedGuests(@NotNull String queueId, boolean applyPlanningPartyFilter, @NotNull GetLinkedGuestsRequestType requestType, boolean includeTripParty) throws IOException {
        Intrinsics.checkNotNullParameter(queueId, com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        h.a aVar = new h.a();
        Map mapMutableMapOf = MapsKt.mutableMapOf(new Pair[]{TuplesKt.to(com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM, queueId), TuplesKt.to("applyPlanningPartyFilter", Boolean.valueOf(applyPlanningPartyFilter))});
        if (requestType != GetLinkedGuestsRequestType.DEFAULT) {
            mapMutableMapOf.put("requestType", requestType.toString());
        }
        if (includeTripParty) {
            mapMutableMapOf.put("includeTripParty", Boolean.TRUE);
        }
        l.d<? extends Object> dVarM = x.a.d(this.oAuthApiClient.d(getApiBase(), GetLinkedGuestsResponse.class), (List) null, 1, (Object) null).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(VirtualQueueConstants.Path.PATH_GET_LINKED_GUESTS).p(mapMutableMapOf).o().y(aVar).d().m();
        Intrinsics.checkNotNull(dVarM);
        addVQHeaders(dVarM);
        e0<GetLinkedGuestsResponse> e0VarI = dVarM.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Override // com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi
    @NotNull
    public e0<GetPositionsResponse> getPositions() throws IOException {
        l.d<? extends Object> dVarM = x.a.d(this.oAuthApiClient.d(getApiBase(), GetPositionsResponse.class), (List) null, 1, (Object) null).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(VirtualQueueConstants.Path.PATH_GET_POSITIONS).o().y(new h.a()).d().m();
        Intrinsics.checkNotNull(dVarM);
        addVQHeaders(dVarM);
        e0<GetPositionsResponse> e0VarI = dVarM.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Override // com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi
    @NotNull
    public e0<GetQueuesResponse> getQueues() throws IOException {
        l.d<? extends Object> dVarM = x.a.d(this.oAuthApiClient.c(getApiBase(), GetQueuesResponse.class), (List) null, 1, (Object) null).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(VirtualQueueConstants.Path.PATH_GET_QUEUES).y(new h.a()).o().d().m();
        Intrinsics.checkNotNull(dVarM);
        addVQHeaders(dVarM);
        e0<GetQueuesResponse> e0VarI = dVarM.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Override // com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi
    @NotNull
    public e0<GetPositionsResponse> joinAnonymousQueue(@NotNull String queueId, int anonymousPartySize) throws IOException {
        Intrinsics.checkNotNullParameter(queueId, com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM);
        l.d<? extends Object> dVarM = x.a.d(this.oAuthApiClient.d(getApiBase(), GetPositionsResponse.class), (List) null, 1, (Object) null).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(VirtualQueueConstants.Path.PATH_JOIN_QUEUE).p(MapsKt.mapOf(new Pair[]{TuplesKt.to(com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM, queueId), TuplesKt.to("anonymousPartySize", Integer.valueOf(anonymousPartySize))})).o().y(new h.a()).r(JoinQueueErrorResponse.class).d().m();
        Intrinsics.checkNotNull(dVarM);
        addVQHeaders(dVarM);
        addSwidHeader(dVarM);
        e0<GetPositionsResponse> e0VarI = dVarM.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Override // com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi
    @NotNull
    public e0<GetPositionsResponse> joinQueue(@NotNull String queueId, @NotNull List<String> guestIds) throws IOException {
        Intrinsics.checkNotNullParameter(queueId, com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        l.d<? extends Object> dVarM = x.a.d(this.oAuthApiClient.d(getApiBase(), GetPositionsResponse.class), (List) null, 1, (Object) null).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(VirtualQueueConstants.Path.PATH_JOIN_QUEUE).p(MapsKt.mapOf(new Pair[]{TuplesKt.to(com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM, queueId), TuplesKt.to("guestIds", guestIds)})).o().y(new h.a()).r(JoinQueueErrorResponse.class).d().m();
        Intrinsics.checkNotNull(dVarM);
        addVQHeaders(dVarM);
        addSwidHeader(dVarM);
        e0<GetPositionsResponse> e0VarI = dVarM.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Override // com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi
    @NotNull
    public e0<LeaveQueueResponse> leaveQueue(@NotNull String queueId, @NotNull List<String> guestIds) throws IOException {
        Intrinsics.checkNotNullParameter(queueId, com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM);
        Intrinsics.checkNotNullParameter(guestIds, "guestIds");
        l.d<? extends Object> dVarM = x.a.d(this.oAuthApiClient.d(getApiBase(), LeaveQueueResponse.class), (List) null, 1, (Object) null).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(VirtualQueueConstants.Path.PATH_LEAVE_QUEUE).p(MapsKt.mapOf(new Pair[]{TuplesKt.to(com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM, queueId), TuplesKt.to("guestIds", guestIds)})).o().y(new h.a()).d().m();
        Intrinsics.checkNotNull(dVarM);
        addVQHeaders(dVarM);
        e0<LeaveQueueResponse> e0VarI = dVarM.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }

    @Nullable
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public VirtualQueueServiceApi m125noCache() {
        return null;
    }

    @Nullable
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public VirtualQueueServiceApi m126preload() {
        return null;
    }

    @Override // com.disney.wdpro.virtualqueue.service.VirtualQueueServiceApi
    @NotNull
    public e0<UpdateAnonymousPartySizeResponse> updateAnonymousPartySize(@NotNull String queueId, int anonymousPartySize) throws IOException {
        Intrinsics.checkNotNullParameter(queueId, com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM);
        l.d<? extends Object> dVarM = x.a.d(this.oAuthApiClient.d(getApiBase(), UpdateAnonymousPartySizeResponse.class), (List) null, 1, (Object) null).t(VirtualQueueConstants.Header.CACHE_CONTROL_KEY, VirtualQueueConstants.Header.CACHE_CONTROL_NO_CACHE_VALUE).f(VirtualQueueConstants.Path.PATH_UPDATE_ANONYMOUS_PARTY_SIZE).p(MapsKt.mapOf(new Pair[]{TuplesKt.to(com.disney.wdpro.virtualqueue.core.VirtualQueueConstants.QUEUE_ID_PARAM, queueId), TuplesKt.to("anonymousPartySize", Integer.valueOf(anonymousPartySize))})).y(new h.a()).o().d().m();
        Intrinsics.checkNotNull(dVarM);
        addVQHeaders(dVarM);
        e0<UpdateAnonymousPartySizeResponse> e0VarI = dVarM.i();
        Intrinsics.checkNotNullExpressionValue(e0VarI, "execute(...)");
        return e0VarI;
    }
}
