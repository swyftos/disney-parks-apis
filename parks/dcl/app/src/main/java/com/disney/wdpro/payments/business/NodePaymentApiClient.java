package com.disney.wdpro.payments.business;

import com.couchbase.lite.internal.core.C4Replicator;
import com.couchbase.lite.internal.replicator.AbstractCBLWebSocket;
import com.disney.wdpro.httpclient.Decoder;
import com.disney.wdpro.httpclient.HttpApiClient;
import com.disney.wdpro.httpclient.Response;
import com.disney.wdpro.payments.models.CardBalanceDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.CardsToProcess;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.TokenizeRequest;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.SessionFilterEnum;
import com.disney.wdpro.payments.util.Validator;
import com.go.disney.disneycruise.athome.utils.AnalyticsConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: classes4.dex */
public class NodePaymentApiClient implements PaymentApiClient {
    private static final String convId = UUID.randomUUID().toString();
    private final String baseURL;
    private final String baseWalletURL;
    private String clientVersion;
    private final HttpApiClient httpClient;
    private String paymentClient;
    private String sessionId;
    private String aeHeader = null;
    private String pUrl = null;

    private static <T> String toSeparatedString(T[] tArr, String str) {
        if (tArr == null || tArr.length == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (T t : tArr) {
            sb.append(str);
            sb.append(t.toString());
        }
        return sb.substring(str.length());
    }

    @Inject
    public NodePaymentApiClient(HttpApiClient httpApiClient, @Named("paymentsBase") String str, @Named("walletBase") String str2, @Named("clientVersion") String str3) {
        Validator.enforceNotNull(str, "baseUrl cannot be null", new Object[0]);
        Validator.enforceNotNull(str2, "baseWalletURL cannot be null", new Object[0]);
        this.httpClient = httpApiClient;
        this.baseURL = str;
        this.baseWalletURL = str2;
        this.clientVersion = str3;
    }

    private <T> HttpApiClient.RequestBuilder<T> addRequiredHeaders(HttpApiClient.RequestBuilder<T> requestBuilder) {
        requestBuilder.withHeader("X-Disney-PaySheet-Client", this.paymentClient);
        requestBuilder.withHeader("X-Disney-PaySheet-Session", this.sessionId);
        requestBuilder.withHeader("X-Disney-PaySheet-Interface", "mobile-android");
        requestBuilder.withHeader("X-ConversationId", convId);
        requestBuilder.withHeader("X-Disney-PaySheet-Client-Version", this.clientVersion);
        return requestBuilder;
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public Session getSessionByToken(String str, String str2, String str3, String str4, String str5, Boolean bool, SessionFilterEnum... sessionFilterEnumArr) throws IOException {
        Validator.enforceNotNull(str, "Session token cannot be null", new Object[0]);
        Validator.enforceNotNull(str3, "Authorization token cannot be null", new Object[0]);
        this.sessionId = str;
        this.paymentClient = str2;
        HttpApiClient.setLogLevel(HttpApiClient.LogLevel.NONE);
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.httpClient.get(this.baseURL, Session.class).appendEncodedPath("v1/checkout/" + str).withHeader("x-disney-paysheet-h", str4).withHeader("x-disney-paysheet-hv", str5).withHeader("x-disney-paysheet-r", bool.toString()).withHeader(AbstractCBLWebSocket.HEADER_AUTH, "BEARER " + str3).withAkamaiTrafficProtectionHeader().withReadTimeout(60000).setJsonContentType().withResponseDecoder(new Decoder.GsonDecoder());
        String separatedString = toSeparatedString(sessionFilterEnumArr, AnalyticsConstants.ANALYTICS_DELIMITER);
        if (!separatedString.isEmpty()) {
            requestBuilderWithResponseDecoder.withParam(C4Replicator.REPLICATOR_OPTION_FILTER, separatedString);
        }
        addRequiredHeaders(requestBuilderWithResponseDecoder);
        Response responseExecute = requestBuilderWithResponseDecoder.execute();
        this.aeHeader = responseExecute.getHeader("X-Disney-PaySheet-ae").get(0);
        for (String str6 : responseExecute.getHeader("Set-Cookie")) {
            if (str6.contains("__purl")) {
                this.pUrl = str6;
            }
        }
        return (Session) responseExecute.getPayload();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public TokenizedCard tokenizeCard(String str, CardTypeEnum cardTypeEnum, String str2) throws IOException {
        Validator.enforceNotNull(str, "Card number cannot be null", new Object[0]);
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.httpClient.post(this.baseURL, TokenizedCard.class).appendEncodedPath("v1/card/token").withHeader("X-Disney-PaySheet-ae", this.aeHeader).withHeader("x-disney-paysheet-gr", str2).withHeader("Cookie", this.pUrl).withAkamaiTrafficProtectionHeader().withReadTimeout(60000).setJsonContentType().withBody(new TokenizeRequest(str, cardTypeEnum)).withResponseDecoder(new Decoder.GsonDecoder());
        addRequiredHeaders(requestBuilderWithResponseDecoder);
        return (TokenizedCard) requestBuilderWithResponseDecoder.execute().getPayload();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public CardBalanceDetails getCardBalance(List<CardToken> list, String str) throws IOException {
        Validator.enforceNotNull(list, "Tokens list must not be null", new Object[0]);
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.httpClient.post(this.baseURL, CardBalanceDetails.class).appendEncodedPath("v1/card/balance").withHeader("X-Disney-PaySheet-ae", this.aeHeader).withHeader("Cookie", this.pUrl).withHeader("x-disney-paysheet-gr", str).withAkamaiTrafficProtectionHeader().withReadTimeout(60000).setJsonContentType().withBody(new CardsToProcess((List) list.stream().map(new Function() { // from class: com.disney.wdpro.payments.business.NodePaymentApiClient$$ExternalSyntheticLambda0
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                CardToken cardToken = (CardToken) obj;
                return new CardDetails.CardDetailsBuilder().setCardToken(cardToken.getToken()).setType(cardToken.getType()).setSecurityCode(cardToken.getSecurityCode()).build();
            }
        }).collect(Collectors.toCollection(new Supplier() { // from class: com.disney.wdpro.payments.business.NodePaymentApiClient$$ExternalSyntheticLambda1
            @Override // java.util.function.Supplier
            public final Object get() {
                return new ArrayList();
            }
        })), Boolean.FALSE, null, new FraudParameter[0])).withResponseDecoder(new Decoder.GsonDecoder());
        addRequiredHeaders(requestBuilderWithResponseDecoder);
        return (CardBalanceDetails) requestBuilderWithResponseDecoder.execute().getPayload();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public ProcessedCards processPaymentWithOutSession(String str, String str2, List<CardDetails> list, String str3, Long l, FraudParameter... fraudParameterArr) throws IOException {
        Validator.enforceNotNull(list, "List of cards cannot be null", new Object[0]);
        CardsToProcess cardsToProcess = new CardsToProcess(list, Boolean.FALSE, l, fraudParameterArr);
        this.paymentClient = str2;
        return (ProcessedCards) this.httpClient.post(this.baseURL, ProcessedCards.class).appendEncodedPath("v1/trusted/process/").withHeader(AbstractCBLWebSocket.HEADER_AUTH, "BEARER " + str).withHeader("Cookie", this.pUrl).withHeader("X-Disney-PaySheet-Client", str2).withHeader("X-Disney-PaySheet-Interface", "mobile-android").withHeader("X-Disney-PaySheet-Client-Version", this.clientVersion).withHeader("x-disney-paysheet-gr", str3).withAkamaiTrafficProtectionHeader().withReadTimeout(60000).setJsonContentType().withBody(cardsToProcess).withResponseDecoder(new Decoder.GsonDecoder()).execute().getPayload();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public ProcessedCards unlockGiftCard(List<Map<String, Object>> list) throws IOException {
        Validator.enforceNotNull(list, "List of cards cannot be null", new Object[0]);
        HttpApiClient.RequestBuilder requestBuilderWithResponseDecoder = this.httpClient.post(this.baseURL, ProcessedCards.class).appendEncodedPath("v1/guest/process/" + this.sessionId).withHeader("X-Disney-PaySheet-ae", this.aeHeader).withHeader("Cookie", this.pUrl).withAkamaiTrafficProtectionHeader().withReadTimeout(60000).setJsonContentType().withBody(list).withResponseDecoder(new Decoder.GsonDecoder());
        addRequiredHeaders(requestBuilderWithResponseDecoder);
        return (ProcessedCards) requestBuilderWithResponseDecoder.execute().getPayload();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public <T> void sendLogs(String str, int i, T t) throws IOException {
        HttpApiClient.setLogLevel(HttpApiClient.LogLevel.NONE);
        if (t.getClass() == String.class) {
            HttpApiClient.RequestBuilder<T> requestBuilderWithResponseDecoder = this.httpClient.post(this.baseURL, Object.class).appendEncodedPath("v1/log/" + str).withParam("severity", String.valueOf(i)).withHeader("X-Disney-PaySheet-ae", this.aeHeader).withHeader("Cookie", this.pUrl).withHeader("X-Disney-PaySheet-Client-Version", this.clientVersion).withReadTimeout(15000).setJsonContentType().withBody("\"" + t + "\"").withResponseDecoder(new Decoder.GsonDecoder());
            addRequiredHeaders(requestBuilderWithResponseDecoder);
            requestBuilderWithResponseDecoder.execute();
            return;
        }
        HttpApiClient.RequestBuilder<T> requestBuilderWithResponseDecoder2 = this.httpClient.post(this.baseURL, Object.class).appendEncodedPath("v1/log/" + str).withParam("severity", String.valueOf(i)).withHeader("X-Disney-PaySheet-ae", this.aeHeader).withHeader("Cookie", this.pUrl).withHeader("X-Disney-PaySheet-Client-Version", this.clientVersion).withReadTimeout(15000).setJsonContentType().withBody(t).withResponseDecoder(new Decoder.GsonDecoder());
        addRequiredHeaders(requestBuilderWithResponseDecoder2);
        requestBuilderWithResponseDecoder2.execute();
    }
}
