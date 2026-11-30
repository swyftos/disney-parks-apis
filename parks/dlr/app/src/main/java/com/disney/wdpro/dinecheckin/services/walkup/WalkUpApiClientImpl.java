package com.disney.wdpro.dinecheckin.services.walkup;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClientImplKt;
import com.disney.wdpro.dinecheckin.services.checkin.ext.ApiClientExtensionKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInFlowEntryPoint;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.walkup.model.AddWalkUpResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.CancelWalkUpReservationResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WaitTimesResponse;
import com.disney.wdpro.dinecheckin.services.walkup.model.WalkUpReservationsResponse;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.i0;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.y;
import com.google.gson.GsonBuilder;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes33.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\"\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J\"\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J0\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0096@¢\u0006\u0004\b\u001c\u0010\u001dJ\u0018\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001eH\u0096@¢\u0006\u0004\b!\u0010\"R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010#R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006)"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClientImpl;", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpApiClient;", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilder;Lcom/disney/wdpro/analytics/o;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "", "partySize", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WaitTimesResponse;", "getWaitTimes", "(Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CheckInServiceConstantsKt.PROPERTY_SWID, "", "activeOnly", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/WalkUpReservationsResponse;", "getWalkUpReservations", "(Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, "requesterId", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;", "checkInFlowEntryPoint", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/CancelWalkUpReservationResponse;", "cancelWalkUpReservation", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInFlowEntryPoint;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "request", "Lcom/disney/wdpro/dinecheckin/services/walkup/model/AddWalkUpResponse;", "addWalkUpReservation", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/dinecheckin/services/walkup/WalkUpUrlBuilder;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", "Lcom/disney/wdpro/httpclient/h$a;", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class WalkUpApiClientImpl implements WalkUpApiClient {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final y oAuthApiClient;

    @NotNull
    private final WalkUpUrlBuilder urlBuilder;

    @Inject
    public WalkUpApiClientImpl(@NotNull y yVar, @NotNull WalkUpUrlBuilder walkUpUrlBuilder, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(walkUpUrlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.oAuthApiClient = yVar;
        this.urlBuilder = walkUpUrlBuilder;
        this.crashHelper = oVar;
        this.decoder = new h.a(new GsonBuilder());
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient
    @Nullable
    public Object addWalkUpReservation(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super AddWalkUpResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.d(this.urlBuilder.addWalkUpReservation(submitCheckInRequest.getFacilityId(), submitCheckInRequest.getConflictingReservationId()), AddWalkUpResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).t(CheckInServiceConstantsKt.REQUESTER_ID_HEADER_KEY, submitCheckInRequest.getRequesterId()).t(CheckInServiceConstantsKt.FLOW_ENTRY_HEADER_KEY, submitCheckInRequest.getCheckInFlowEntryPoint().getServicesName()).d().m().y(this.decoder).p(CheckInApiClientImplKt.buildSubmitCheckInBody(submitCheckInRequest)).r(i0.class).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient
    @Nullable
    public Object cancelWalkUpReservation(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull CheckInFlowEntryPoint checkInFlowEntryPoint, @NotNull Continuation<? super CancelWalkUpReservationResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.d(this.urlBuilder.cancelWalkUpReservationUrl(str, str2), CancelWalkUpReservationResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).t(CheckInServiceConstantsKt.REQUESTER_ID_HEADER_KEY, str3).t(CheckInServiceConstantsKt.FLOW_ENTRY_HEADER_KEY, checkInFlowEntryPoint.getServicesName()).d().m().y(this.decoder).r(i0.class).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient
    @Nullable
    public Object getWaitTimes(@NotNull String str, @Nullable Integer num, @NotNull Continuation<? super WaitTimesResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.c(this.urlBuilder.getWaitTimesForLocationUrl(str, num), WaitTimesResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).d().m().y(this.decoder).r(i0.class).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }

    @Override // com.disney.wdpro.dinecheckin.services.walkup.WalkUpApiClient
    @Nullable
    public Object getWalkUpReservations(@NotNull String str, @Nullable Boolean bool, @NotNull Continuation<? super WalkUpReservationsResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.c(this.urlBuilder.getWalkUpReservationsUrl(str, bool), WalkUpReservationsResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).d().m().y(this.decoder).r(i0.class).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }
}
