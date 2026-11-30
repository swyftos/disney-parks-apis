package com.disney.wdpro.eservices_ui.olci.data.service;

import com.disney.wdpro.eservices_ui.commons.business.DTREnvironment;
import com.disney.wdpro.eservices_ui.commons.business.ResortCardsApiClientImpl;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionDetailsResponse;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionRequest;
import com.disney.wdpro.eservices_ui.olci.data.dto.checkin.PaymentSessionResponse;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.y;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.z;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes34.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ)\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J'\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClientImpl;", "Lcom/disney/wdpro/eservices_ui/olci/data/service/PaymentSessionApiClient;", "Lcom/disney/wdpro/httpclient/y;", ResortCardsApiClientImpl.PARAM_CLIENT, "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "environment", "<init>", "(Lcom/disney/wdpro/httpclient/y;Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;)V", "", "sessionToken", "getPath", "(Ljava/lang/String;)Ljava/lang/String;", "swid", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;", "sessionRequest", "Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionResponse;", "establishPaymentSession", "(Ljava/lang/String;Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionRequest;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/eservices_ui/olci/data/dto/checkin/PaymentSessionDetailsResponse;", "retrievePaymentSessionDetails", "(Ljava/lang/String;Ljava/lang/String;)Lkotlinx/coroutines/w0;", "Lcom/disney/wdpro/httpclient/y;", "Lcom/disney/wdpro/eservices_ui/commons/business/DTREnvironment;", "Companion", "resort-olci_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class PaymentSessionApiClientImpl implements PaymentSessionApiClient {

    @NotNull
    private static final String API_PATH = "api/v1/dtr/payment/session-token";

    @NotNull
    private static final String HEADER_APP_CLIENT_ID = "x-disney-app-client-id";

    @NotNull
    private static final String HEADER_APP_CLIENT_ID_VALUE = "wdw-android";

    @NotNull
    private static final String HEADER_REQUEST_TIMESTAMP = "x-request-timestamp";

    @NotNull
    private static final String HEADER_UI = "x-disney-ui";

    @NotNull
    private static final String HEADER_UI_VALUE = "app";

    @NotNull
    private static final String KEY_HEADER_SWID = "swid";

    @NotNull
    private static final String SESSION_DETAILS_API_PATH = "api/v1/dtr/payment/session-details/%s";

    @NotNull
    private final y client;

    @NotNull
    private final DTREnvironment environment;
    public static final int $stable = 8;

    @Inject
    public PaymentSessionApiClientImpl(@NotNull y yVar, @NotNull DTREnvironment dTREnvironment) {
        Intrinsics.checkNotNullParameter(yVar, ResortCardsApiClientImpl.PARAM_CLIENT);
        Intrinsics.checkNotNullParameter(dTREnvironment, "environment");
        this.client = yVar;
        this.environment = dTREnvironment;
    }

    private final String getPath(String sessionToken) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(SESSION_DETAILS_API_PATH, Arrays.copyOf(new Object[]{sessionToken}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient
    @NotNull
    public w0<PaymentSessionResponse> establishPaymentSession(@Nullable String swid, @Nullable PaymentSessionRequest sessionRequest) {
        h.a aVar = new h.a();
        Gson gsonCreate = new j.b().b().serializeNulls().create();
        return z.a(y.a.d(this.client.d(this.environment.getDTRDetailsApiUrl(), PaymentSessionResponse.class), (List) null, 1, (Object) null).f(API_PATH).t("x-disney-ui", HEADER_UI_VALUE).t(HEADER_APP_CLIENT_ID, HEADER_APP_CLIENT_ID_VALUE).t("swid", swid).t(HEADER_REQUEST_TIMESTAMP, String.valueOf(System.currentTimeMillis())).m().o().p(gsonCreate == null ? gsonCreate.toJson(sessionRequest) : GsonInstrumentation.toJson(gsonCreate, sessionRequest)).d().y(aVar).i().c());
    }

    @Override // com.disney.wdpro.eservices_ui.olci.data.service.PaymentSessionApiClient
    @NotNull
    public w0<PaymentSessionDetailsResponse> retrievePaymentSessionDetails(@Nullable String swid, @NotNull String sessionToken) throws IOException {
        Intrinsics.checkNotNullParameter(sessionToken, "sessionToken");
        return z.a(y.a.d(this.client.c(this.environment.getDTRDetailsApiUrl(), PaymentSessionDetailsResponse.class), (List) null, 1, (Object) null).f(getPath(sessionToken)).t("x-disney-ui", HEADER_UI_VALUE).t("swid", swid).t(HEADER_APP_CLIENT_ID, HEADER_APP_CLIENT_ID_VALUE).m().o().d().y(new h.a()).i().c());
    }
}
