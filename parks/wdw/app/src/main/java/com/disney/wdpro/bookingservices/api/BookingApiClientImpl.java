package com.disney.wdpro.bookingservices.api;

import com.disney.wdpro.analytics.o;
import com.disney.wdpro.bookingservices.checkout.CheckoutConstants;
import com.disney.wdpro.bookingservices.checkout.models.ContractResponse;
import com.disney.wdpro.bookingservices.dto.factory.ExpressCheckoutRequestDtoFactory;
import com.disney.wdpro.bookingservices.dto.response.CreateOrderResponseDto;
import com.disney.wdpro.bookingservices.dto.response.ExpressCheckoutResponseDto;
import com.disney.wdpro.bookingservices.model.CheckoutBody;
import com.disney.wdpro.bookingservices.model.CommerceCheckoutEnvironment;
import com.disney.wdpro.bookingservices.model.exception.ModelFactoryException;
import com.disney.wdpro.bookingservices.model.factory.CreateOrderModelFactory;
import com.disney.wdpro.bookingservices.model.factory.ExpressCheckoutModelFactory;
import com.disney.wdpro.bookingservices.model.request.ExpressCheckoutRequest;
import com.disney.wdpro.bookingservices.model.response.CreateOrderModel;
import com.disney.wdpro.bookingservices.model.response.ExpressCheckoutModel;
import com.disney.wdpro.bookingservices.utils.ResponseUtils;
import com.disney.wdpro.bookingservices.utils.ServiceDateFormatter;
import com.disney.wdpro.commons.n;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.h0;
import com.disney.wdpro.httpclient.j;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.httpclient.x;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.Arrays;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes34.dex */
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\u0018\u0000 =2\u00020\u0001:\u0001=BY\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JC\u0010#\u001a\u00020\"2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u001c\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u001a2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b#\u0010$J1\u0010)\u001a\u00020(2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b)\u0010*J1\u0010,\u001a\u00020+2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u001c\u001a\u00020\u001a2\u0006\u0010'\u001a\u00020\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0016¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\"2\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0001H\u0016¢\u0006\u0004\b0\u00101J\u000f\u00102\u001a\u00020\u0001H\u0016¢\u0006\u0004\b2\u00101R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u00103R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u00104R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u00105R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u00106R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u00107R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u00108R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u00109R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010:R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010;R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010<¨\u0006>"}, d2 = {"Lcom/disney/wdpro/bookingservices/api/BookingApiClientImpl;", "Lcom/disney/wdpro/bookingservices/api/BookingApiClient;", "Lcom/disney/wdpro/httpclient/x;", "httpApiClient", "Lcom/disney/wdpro/commons/n;", "parkAppConfiguration", "Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;", "commerceCheckoutEnvironment", "Lcom/disney/wdpro/bookingservices/dto/factory/ExpressCheckoutRequestDtoFactory;", "expressCheckoutRequestDtoFactory", "Lcom/disney/wdpro/bookingservices/model/factory/ExpressCheckoutModelFactory;", "expressCheckoutModelFactory", "Lcom/disney/wdpro/httpclient/h;", "decoder", "Lcom/disney/wdpro/bookingservices/utils/ServiceDateFormatter;", "dateFormatter", "Lcom/disney/wdpro/bookingservices/model/factory/CreateOrderModelFactory;", "createOrderModelFactory", "Lcom/google/gson/Gson;", "gson", "Lcom/disney/wdpro/analytics/o;", "crashHelper", "<init>", "(Lcom/disney/wdpro/httpclient/x;Lcom/disney/wdpro/commons/n;Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;Lcom/disney/wdpro/bookingservices/dto/factory/ExpressCheckoutRequestDtoFactory;Lcom/disney/wdpro/bookingservices/model/factory/ExpressCheckoutModelFactory;Lcom/disney/wdpro/httpclient/h;Lcom/disney/wdpro/bookingservices/utils/ServiceDateFormatter;Lcom/disney/wdpro/bookingservices/model/factory/CreateOrderModelFactory;Lcom/google/gson/Gson;Lcom/disney/wdpro/analytics/o;)V", "Lcom/disney/wdpro/bookingservices/model/CheckoutBody;", "checkoutBody", "", "pathExtension", "sessionId", "Ljava/util/Calendar;", "sellableOnDate", CheckoutConstants.SWID, "", "appWidgetEnabled", "Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "createOrder", "(Lcom/disney/wdpro/bookingservices/model/CheckoutBody;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;Ljava/lang/String;Z)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest;", "request", CheckoutConstants.ANALYTICS_ORDER_ID, "Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel;", "expressCheckout", "(Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;)Lcom/disney/wdpro/bookingservices/model/response/ExpressCheckoutModel;", "Lcom/disney/wdpro/bookingservices/checkout/models/ContractResponse;", "fetchContract", "(Lcom/disney/wdpro/bookingservices/model/request/ExpressCheckoutRequest;Ljava/lang/String;Ljava/lang/String;Ljava/util/Calendar;)Lcom/disney/wdpro/bookingservices/checkout/models/ContractResponse;", "validatePricing", "(Ljava/lang/String;Ljava/lang/String;)Lcom/disney/wdpro/bookingservices/model/response/CreateOrderModel;", "noCache", "()Lcom/disney/wdpro/bookingservices/api/BookingApiClient;", "preload", "Lcom/disney/wdpro/httpclient/x;", "Lcom/disney/wdpro/commons/n;", "Lcom/disney/wdpro/bookingservices/model/CommerceCheckoutEnvironment;", "Lcom/disney/wdpro/bookingservices/dto/factory/ExpressCheckoutRequestDtoFactory;", "Lcom/disney/wdpro/bookingservices/model/factory/ExpressCheckoutModelFactory;", "Lcom/disney/wdpro/httpclient/h;", "Lcom/disney/wdpro/bookingservices/utils/ServiceDateFormatter;", "Lcom/disney/wdpro/bookingservices/model/factory/CreateOrderModelFactory;", "Lcom/google/gson/Gson;", "Lcom/disney/wdpro/analytics/o;", "Companion", "commerce-booking-services_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
public final class BookingApiClientImpl implements BookingApiClient {

    @NotNull
    public static final String APPLICATION_JSON = "application/json";
    public static final int LONG_READ_TIMEOUT = 60000;

    @NotNull
    public static final String X_APP_INTEGRATION = "x-app-integration";

    @NotNull
    private final CommerceCheckoutEnvironment commerceCheckoutEnvironment;

    @NotNull
    private final o crashHelper;

    @NotNull
    private final CreateOrderModelFactory createOrderModelFactory;

    @NotNull
    private final ServiceDateFormatter dateFormatter;

    @NotNull
    private final h decoder;

    @NotNull
    private final ExpressCheckoutModelFactory expressCheckoutModelFactory;

    @NotNull
    private final ExpressCheckoutRequestDtoFactory expressCheckoutRequestDtoFactory;

    @NotNull
    private final Gson gson;

    @NotNull
    private final x httpApiClient;

    @NotNull
    private final n parkAppConfiguration;

    @Inject
    public BookingApiClientImpl(@NotNull x xVar, @NotNull n nVar, @NotNull CommerceCheckoutEnvironment commerceCheckoutEnvironment, @NotNull ExpressCheckoutRequestDtoFactory expressCheckoutRequestDtoFactory, @NotNull ExpressCheckoutModelFactory expressCheckoutModelFactory, @NotNull h hVar, @NotNull ServiceDateFormatter serviceDateFormatter, @NotNull CreateOrderModelFactory createOrderModelFactory, @NotNull Gson gson, @NotNull o oVar) {
        Intrinsics.checkNotNullParameter(xVar, "httpApiClient");
        Intrinsics.checkNotNullParameter(nVar, "parkAppConfiguration");
        Intrinsics.checkNotNullParameter(commerceCheckoutEnvironment, "commerceCheckoutEnvironment");
        Intrinsics.checkNotNullParameter(expressCheckoutRequestDtoFactory, "expressCheckoutRequestDtoFactory");
        Intrinsics.checkNotNullParameter(expressCheckoutModelFactory, "expressCheckoutModelFactory");
        Intrinsics.checkNotNullParameter(hVar, "decoder");
        Intrinsics.checkNotNullParameter(serviceDateFormatter, "dateFormatter");
        Intrinsics.checkNotNullParameter(createOrderModelFactory, "createOrderModelFactory");
        Intrinsics.checkNotNullParameter(gson, "gson");
        Intrinsics.checkNotNullParameter(oVar, "crashHelper");
        this.httpApiClient = xVar;
        this.parkAppConfiguration = nVar;
        this.commerceCheckoutEnvironment = commerceCheckoutEnvironment;
        this.expressCheckoutRequestDtoFactory = expressCheckoutRequestDtoFactory;
        this.expressCheckoutModelFactory = expressCheckoutModelFactory;
        this.decoder = hVar;
        this.dateFormatter = serviceDateFormatter;
        this.createOrderModelFactory = createOrderModelFactory;
        this.gson = gson;
        this.crashHelper = oVar;
    }

    @Override // com.disney.wdpro.bookingservices.api.BookingApiClient
    @NotNull
    public CreateOrderModel createOrder(@NotNull CheckoutBody checkoutBody, @Nullable String pathExtension, @NotNull String sessionId, @Nullable Calendar sellableOnDate, @NotNull String swid, boolean appWidgetEnabled) throws JsonParseException, IOException, ModelFactoryException {
        Intrinsics.checkNotNullParameter(checkoutBody, "checkoutBody");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(swid, CheckoutConstants.SWID);
        JsonElement jsonTree = this.gson.toJsonTree(checkoutBody.getBody());
        jsonTree.getAsJsonObject().addProperty(CheckoutConstants.SWID, swid);
        String ticketSalesCreateOrderUrl = this.commerceCheckoutEnvironment.getTicketSalesCreateOrderUrl();
        e0 e0VarI = null;
        l.d dVarV = x.a.d(this.httpApiClient.d(ticketSalesCreateOrderUrl, CreateOrderResponseDto.class), (List) null, 1, (Object) null).m().q(LONG_READ_TIMEOUT).v(LONG_READ_TIMEOUT);
        Gson gson = this.gson;
        l.d dVarO = dVarV.p(gson == null ? gson.toJson(jsonTree) : GsonInstrumentation.toJson(gson, jsonTree)).r(h0.class).y(this.decoder).o();
        if (pathExtension != null && pathExtension.length() != 0) {
            dVarO.g(pathExtension);
        }
        if (sellableOnDate != null) {
            dVarO.t(CheckoutConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, this.dateFormatter.getZuluDateStringForServiceRequest(sellableOnDate));
        }
        if (appWidgetEnabled) {
            dVarO.t("x-app-integration", "true");
        }
        HashMap map = new HashMap();
        map.put(CheckoutConstants.ANALYTICS_ENDPOINT, ticketSalesCreateOrderUrl);
        map.put(CheckoutConstants.ANALYTICS_FLOW, CheckoutConstants.ANALYTICS_CHECKOUT);
        this.crashHelper.trackTimedActionStart(CheckoutConstants.ANALYTICS_BOOKING_SERVICE_ORDER, map);
        try {
            e0VarI = dVarO.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put(CheckoutConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (conversationIdHeader != null && !conversationIdHeader.isEmpty()) {
            map.put(CheckoutConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(CheckoutConstants.ANALYTICS_BOOKING_SERVICE_ORDER, map);
        if (e != null) {
            throw e;
        }
        CreateOrderModelFactory createOrderModelFactory = this.createOrderModelFactory;
        Intrinsics.checkNotNull(e0VarI);
        Object objC = e0VarI.c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return createOrderModelFactory.getOrderResponseModel((CreateOrderResponseDto) objC);
    }

    @Override // com.disney.wdpro.bookingservices.api.BookingApiClient
    @NotNull
    public ExpressCheckoutModel expressCheckout(@NotNull ExpressCheckoutRequest request, @NotNull String sessionId, @NotNull String orderId, @Nullable Calendar sellableOnDate) throws JsonParseException, IOException, ModelFactoryException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(orderId, CheckoutConstants.ANALYTICS_ORDER_ID);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.commerceCheckoutEnvironment.getTicketSalesExpressCheckoutUrl(), Arrays.copyOf(new Object[]{orderId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        e0 e0VarI = null;
        l.d dVarY = x.a.d(this.httpApiClient.d(str, ExpressCheckoutResponseDto.class), (List) null, 1, (Object) null).m().q(LONG_READ_TIMEOUT).v(LONG_READ_TIMEOUT).p(this.expressCheckoutRequestDtoFactory.getExpressCheckoutRequestDto(request)).w(new j.b(new GsonBuilder().disableHtmlEscaping())).y(this.decoder);
        if (sellableOnDate != null) {
            dVarY.t(CheckoutConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, this.dateFormatter.getZuluDateStringForServiceRequest(sellableOnDate));
        }
        HashMap map = new HashMap();
        map.put(CheckoutConstants.ANALYTICS_ENDPOINT, str);
        map.put(CheckoutConstants.ANALYTICS_FLOW, CheckoutConstants.ANALYTICS_CHECKOUT);
        this.crashHelper.trackTimedActionStart(CheckoutConstants.ANALYTICS_BOOKING_SERVICE_UPDATE_SUBMIT, map);
        try {
            e0VarI = dVarY.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put(CheckoutConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (conversationIdHeader != null && !conversationIdHeader.isEmpty()) {
            map.put(CheckoutConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(CheckoutConstants.ANALYTICS_BOOKING_SERVICE_UPDATE_SUBMIT, map);
        if (e != null) {
            throw e;
        }
        ExpressCheckoutModelFactory expressCheckoutModelFactory = this.expressCheckoutModelFactory;
        Intrinsics.checkNotNull(e0VarI);
        Object objC = e0VarI.c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return expressCheckoutModelFactory.getExpressCheckoutModel((ExpressCheckoutResponseDto) objC);
    }

    @Override // com.disney.wdpro.bookingservices.api.BookingApiClient
    @NotNull
    public ContractResponse fetchContract(@NotNull ExpressCheckoutRequest request, @NotNull String sessionId, @NotNull String orderId, @Nullable Calendar sellableOnDate) throws JsonParseException, IOException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(orderId, CheckoutConstants.ANALYTICS_ORDER_ID);
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.commerceCheckoutEnvironment.getTicketSalesMonthlyContractUrl(), Arrays.copyOf(new Object[]{orderId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        e0 e0VarI = null;
        l.d dVarY = x.a.d(this.httpApiClient.d(str, ContractResponse.class), (List) null, 1, (Object) null).t("Accept", APPLICATION_JSON).m().p(this.expressCheckoutRequestDtoFactory.getExpressCheckoutRequestDto(request)).y(new h.a());
        if (sellableOnDate != null) {
            dVarY.t(CheckoutConstants.TIME_MACHINE_DATE_OVERRIDE_HEADER_KEY, this.dateFormatter.getZuluDateStringForServiceRequest(sellableOnDate));
        }
        HashMap map = new HashMap();
        map.put(CheckoutConstants.ANALYTICS_ENDPOINT, str);
        map.put(CheckoutConstants.ANALYTICS_FLOW, CheckoutConstants.ANALYTICS_CHECKOUT);
        this.crashHelper.trackTimedActionStart(CheckoutConstants.ANALYTICS_CONTRACT_PREVIEW, map);
        try {
            e0VarI = dVarY.i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        int statusCode = ResponseUtils.getStatusCode(e0VarI, e);
        List conversationIdHeader = ResponseUtils.getConversationIdHeader(e0VarI, e);
        map.put(CheckoutConstants.ANALYTICS_STATUS_CODE, Integer.valueOf(statusCode));
        if (conversationIdHeader != null && !conversationIdHeader.isEmpty()) {
            map.put(CheckoutConstants.ANALYTICS_CONVERSATION_ID, conversationIdHeader.get(0));
        }
        this.crashHelper.trackTimedActionUpdate(CheckoutConstants.ANALYTICS_CONTRACT_PREVIEW, map);
        if (e != null) {
            throw e;
        }
        Intrinsics.checkNotNull(e0VarI);
        Object objC = e0VarI.c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return (ContractResponse) objC;
    }

    @Override // com.disney.wdpro.bookingservices.api.BookingApiClient
    @NotNull
    public CreateOrderModel validatePricing(@NotNull String orderId, @NotNull String sessionId) throws IOException {
        Intrinsics.checkNotNullParameter(orderId, CheckoutConstants.ANALYTICS_ORDER_ID);
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(this.commerceCheckoutEnvironment.getBookingServiceValidationUrl(), Arrays.copyOf(new Object[]{orderId}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        e0 e0VarI = null;
        try {
            e0VarI = x.a.d(this.httpApiClient.e(str, CreateOrderResponseDto.class), (List) null, 1, (Object) null).m().q(LONG_READ_TIMEOUT).v(LONG_READ_TIMEOUT).t("x-app-integration", "true").w(new j.b(new GsonBuilder().disableHtmlEscaping())).y(this.decoder).o().i();
            e = null;
        } catch (IOException e) {
            e = e;
        }
        ResponseUtils.getStatusCode(e0VarI, e);
        ResponseUtils.getConversationIdHeader(e0VarI, e);
        if (e != null) {
            throw e;
        }
        CreateOrderModelFactory createOrderModelFactory = this.createOrderModelFactory;
        Intrinsics.checkNotNull(e0VarI);
        Object objC = e0VarI.c();
        Intrinsics.checkNotNullExpressionValue(objC, "getPayload(...)");
        return createOrderModelFactory.getOrderResponseModel((CreateOrderResponseDto) objC);
    }

    @NotNull
    /* JADX INFO: renamed from: noCache, reason: merged with bridge method [inline-methods] */
    public BookingApiClient m34noCache() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }

    @NotNull
    /* JADX INFO: renamed from: preload, reason: merged with bridge method [inline-methods] */
    public BookingApiClient m35preload() {
        throw new UnsupportedOperationException("Should be handled by proxy");
    }
}
