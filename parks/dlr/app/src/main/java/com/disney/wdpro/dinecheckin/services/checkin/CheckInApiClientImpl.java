package com.disney.wdpro.dinecheckin.services.checkin;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.dinecheckin.CheckInConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.ext.ApiClientExtensionKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInServiceConstantsKt;
import com.disney.wdpro.dinecheckin.services.checkin.model.CheckInStatusResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.DineServerError;
import com.disney.wdpro.dinecheckin.services.checkin.model.LocationSettingsResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SearchDiningReservationResponse;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInRequest;
import com.disney.wdpro.dinecheckin.services.checkin.model.SubmitCheckInResponse;
import com.disney.wdpro.dinecheckin.services.common.adapters.NullableTypAdapterFactory;
import com.disney.wdpro.httpclient.h;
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
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ*\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u000f\u0010\u0010J.\u0010\u0015\u001a\u00020\u00142\b\u0010\f\u001a\u0004\u0018\u00010\n2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J \u0010\u0018\u001a\u00020\u00172\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0096@¢\u0006\u0004\b\u0018\u0010\u0019J\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001aH\u0096@¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010 R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010!R\u0014\u0010#\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010%\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010$¨\u0006&"}, d2 = {"Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClientImpl;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInApiClient;", "Lcom/disney/wdpro/httpclient/y;", "oAuthApiClient", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilder;", "urlBuilder", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilder;Lcom/disney/wdpro/analytics/o;)V", "", CheckInConstantsKt.DEEP_LINK_PARAMETER_CONFIRMATION_NUMBER, CheckInConstantsKt.DEEP_LINK_PARAMETER_FACILITY_ID, "reservationDateTime", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/CheckInStatusResponse;", "getCheckInStatus", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_WAIT_TIME_SETTINGS, CheckInServiceConstantsKt.QUERY_PARAM_INCLUDE_CHECK_FOR_AFFILIATION, "Lcom/disney/wdpro/dinecheckin/services/checkin/model/LocationSettingsResponse;", "getLocationSettings", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SearchDiningReservationResponse;", "searchDiningReservation", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;", "submitCheckInRequest", "Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInResponse;", "submitCheckIn", "(Lcom/disney/wdpro/dinecheckin/services/checkin/model/SubmitCheckInRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/dinecheckin/services/checkin/CheckInUrlBuilder;", "Lcom/disney/wdpro/analytics/o;", "Lcom/disney/wdpro/httpclient/h$a;", "decoder", "Lcom/disney/wdpro/httpclient/h$a;", "nullableDecoder", "dinecheckin_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class CheckInApiClientImpl implements CheckInApiClient {
    public static final int $stable = 8;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final h.a decoder;

    @NotNull
    private final h.a nullableDecoder;

    @NotNull
    private final y oAuthApiClient;

    @NotNull
    private final CheckInUrlBuilder urlBuilder;

    @Inject
    public CheckInApiClientImpl(@NotNull y yVar, @NotNull CheckInUrlBuilder checkInUrlBuilder, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(yVar, "oAuthApiClient");
        Intrinsics.checkNotNullParameter(checkInUrlBuilder, "urlBuilder");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.oAuthApiClient = yVar;
        this.urlBuilder = checkInUrlBuilder;
        this.crashHelper = oVar;
        this.decoder = new h.a(new GsonBuilder());
        this.nullableDecoder = new h.a(new GsonBuilder().registerTypeAdapterFactory(new NullableTypAdapterFactory()));
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient
    @Nullable
    public Object getCheckInStatus(@NotNull String str, @NotNull String str2, @Nullable String str3, @NotNull Continuation<? super CheckInStatusResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.c(this.urlBuilder.getCheckInStatusUrl(str2, str, str3), CheckInStatusResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).d().y(this.decoder).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient
    @Nullable
    public Object getLocationSettings(@Nullable String str, @Nullable Boolean bool, @Nullable Boolean bool2, @NotNull Continuation<? super LocationSettingsResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.c(this.urlBuilder.getLocationSettingsUrl(str, bool, bool2), LocationSettingsResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).d().y(this.nullableDecoder).r(DineServerError.class).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient
    @Nullable
    public Object searchDiningReservation(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super SearchDiningReservationResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.d(this.urlBuilder.getSearchDiningReservationUrl(str2), SearchDiningReservationResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).d().m().y(this.decoder).p(CheckInApiClientImplKt.buildReservationNumberBody(str)).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }

    @Override // com.disney.wdpro.dinecheckin.services.checkin.CheckInApiClient
    @Nullable
    public Object submitCheckIn(@NotNull SubmitCheckInRequest submitCheckInRequest, @NotNull Continuation<? super SubmitCheckInResponse> continuation) {
        l.d dVarD = y.a.d(this.oAuthApiClient.d(this.urlBuilder.submitCheckInReservationUrl(submitCheckInRequest.getFacilityId(), submitCheckInRequest.getConfirmationNumber()), SubmitCheckInResponse.class), (List) null, 1, (Object) null);
        String currentSessionId = this.crashHelper.getCurrentSessionId();
        Intrinsics.checkNotNullExpressionValue(currentSessionId, "getCurrentSessionId(...)");
        Object objC = ApiClientExtensionKt.withNewRelicHeader(dVarD, currentSessionId).t(CheckInServiceConstantsKt.REQUESTER_ID_HEADER_KEY, submitCheckInRequest.getRequesterId()).t(CheckInServiceConstantsKt.FLOW_ENTRY_HEADER_KEY, submitCheckInRequest.getCheckInFlowEntryPoint().getServicesName()).d().m().y(this.decoder).p(CheckInApiClientImplKt.buildSubmitCheckInBody(submitCheckInRequest)).i().c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return objC;
    }
}
