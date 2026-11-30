package com.disney.wdpro.payments.business;

import com.disney.wdpro.apcommerce.ui.adapters.paymentoptions.c;
import com.disney.wdpro.commons.i18n.a;
import com.disney.wdpro.httpclient.e0;
import com.disney.wdpro.httpclient.f0;
import com.disney.wdpro.httpclient.h;
import com.disney.wdpro.httpclient.l;
import com.disney.wdpro.payments.models.AppConstant;
import com.disney.wdpro.payments.models.CardBalanceDetails;
import com.disney.wdpro.payments.models.CardDetails;
import com.disney.wdpro.payments.models.CardToken;
import com.disney.wdpro.payments.models.CardsToProcess;
import com.disney.wdpro.payments.models.CheckoutPreviewResponse;
import com.disney.wdpro.payments.models.FraudParameter;
import com.disney.wdpro.payments.models.MinuteBlock;
import com.disney.wdpro.payments.models.NicknameFilterRequest;
import com.disney.wdpro.payments.models.NicknameFilterResponse;
import com.disney.wdpro.payments.models.ProcessedCards;
import com.disney.wdpro.payments.models.RemoveEntryResponse;
import com.disney.wdpro.payments.models.RemoveWalletEntryRequest;
import com.disney.wdpro.payments.models.Session;
import com.disney.wdpro.payments.models.TokenizeRequest;
import com.disney.wdpro.payments.models.TokenizedCard;
import com.disney.wdpro.payments.models.WalletRefreshResponse;
import com.disney.wdpro.payments.models.enums.CardTypeEnum;
import com.disney.wdpro.payments.models.enums.SessionFilterEnum;
import com.disney.wdpro.paymentsui.constants.PaymentsConstants;
import com.google.gson.Gson;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.function.Function;
import java.util.stream.Collectors;
import javax.inject.Inject;
import javax.inject.Named;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Instrumented
public class NodePaymentApiClient implements PaymentApiClient {
    private static final String AE_HEADER = "__ae";
    private static final String API_INTERFACE = "mobile-android";
    private static final String CLIENT_HEADER = "X-Disney-PaySheet-Client";
    private static final String CONVERSATION_HEADER = "X-ConversationId";
    private static final String COOKIE_HEADER = "Cookie";
    private static final String FAIL_TO_UNLOCK_HEADER = "X-Disney-PayDebug-Fail-Unlock";
    private static final String HMAC_HEADER = "x-disney-paysheet-h";
    private static final String HMAC_VERSION = "x-disney-paysheet-hv";
    private static final String INTERFACE_HEADER = "X-Disney-PaySheet-Interface";
    private static final String LANGUAGE_HEADER = "Accept-Language";
    private static final int LONG_READ_TIMEOUT = 60000;
    private static final String PURL_HEADER = "X-Disney-Paysheet-Purl";
    private static final String RETRY_HEADER = "x-disney-paysheet-r";
    private static final String SESSION_HEADER = "X-Disney-PaySheet-Session";
    private static final String SET_COOKIE_HEADER = "Set-Cookie";
    private static final int SHORT_READ_TIMEOUT = 15000;
    private static final String TYPE = "type";
    private static final String URL_HEADER = "__purl";
    private static final String VERSION_HEADER = "X-Disney-PaySheet-Client-Version";
    private static final String X_PAYSHEET_AE = "X-Disney-PaySheet-ae";
    private static final String X_PAYSHEET_CLIENT = "X-PaySheet-Client";
    private static final String convId = UUID.randomUUID().toString();
    private final String baseURL;
    private final String baseWalletURL;
    private String clientVersion;
    private final a disneyLocale;
    private final l httpClient;
    private String paymentClient;
    private String sessionId;
    public e0 walletCookieInterceptor;
    private String aeHeader = null;
    private String pUrl = null;

    @Inject
    public NodePaymentApiClient(l lVar, @Named("paymentsBase") String str, @Named("walletBase") String str2, @Named("clientVersion") String str3, a aVar) {
        k40.a.a(str, "baseUrl cannot be null", new Object[0]);
        k40.a.a(str2, "baseWalletURL cannot be null", new Object[0]);
        this.httpClient = lVar;
        this.baseURL = str;
        this.baseWalletURL = str2;
        this.clientVersion = str3;
        this.disneyLocale = aVar;
    }

    private <T> l.d<T> addPreviewHeaders(l.d<T> dVar) {
        dVar.t(CLIENT_HEADER, this.paymentClient);
        dVar.t(INTERFACE_HEADER, API_INTERFACE);
        dVar.t(VERSION_HEADER, this.clientVersion);
        dVar.t(CONVERSATION_HEADER, convId);
        dVar.t(LANGUAGE_HEADER, this.disneyLocale.d());
        return dVar;
    }

    private <T> l.d<T> addRequiredHeaders(l.d<T> dVar) {
        dVar.t(CLIENT_HEADER, this.paymentClient);
        dVar.t(SESSION_HEADER, this.sessionId);
        dVar.t(INTERFACE_HEADER, API_INTERFACE);
        dVar.t(CONVERSATION_HEADER, convId);
        dVar.t(VERSION_HEADER, this.clientVersion);
        dVar.t(LANGUAGE_HEADER, this.disneyLocale.d());
        return dVar;
    }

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

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public NicknameFilterResponse checkNicknameForDirtyWords(String str) throws IOException {
        k40.a.a(str, "Nickname cannot be null", new Object[0]);
        NicknameFilterRequest nicknameFilterRequest = new NicknameFilterRequest(str);
        l.k(l.c.NONE);
        l.d dVarY = this.httpClient.i(this.baseURL, NicknameFilterResponse.class).f(AppConstant.DIRTY_WORD_FILTER_PATH).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).t(VERSION_HEADER, this.clientVersion).t(PURL_HEADER, this.pUrl).o().v(LONG_READ_TIMEOUT).p(nicknameFilterRequest).m().y(new h.a());
        addRequiredHeaders(dVarY);
        return (NicknameFilterResponse) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public MinuteBlock extendSessionTTL(String str, Integer num) throws IOException {
        k40.a.a(str, "Auth Token cannot be null", new Object[0]);
        l.d dVarY = this.httpClient.i(this.baseURL, MinuteBlock.class).f("v1/checkout/" + this.sessionId).f(AppConstant.EXTEND_SESSION_PATH_SUFFIX).t(AppConstant.AUTH_HEADER, AppConstant.BEARER + str).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).o().v(LONG_READ_TIMEOUT).m().p(new MinuteBlock(num)).y(new h.a());
        addRequiredHeaders(dVarY);
        f0 f0VarI = dVarY.i();
        for (String str2 : f0VarI.a(SET_COOKIE_HEADER)) {
            if (str2.contains(AE_HEADER)) {
                this.aeHeader = str2;
            }
        }
        return (MinuteBlock) f0VarI.c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public CardBalanceDetails getCardBalance(List<CardToken> list) throws IOException {
        k40.a.a(list, "Tokens list must not be null", new Object[0]);
        l.d dVarY = this.httpClient.i(this.baseURL, CardBalanceDetails.class).f(AppConstant.GET_BALANCE_PATH).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).o().v(LONG_READ_TIMEOUT).m().p(new CardsToProcess((List) list.stream().map(new Function() { // from class: j40.a
            @Override // java.util.function.Function
            public final Object apply(Object obj) {
                CardToken cardToken = (CardToken) obj;
                return new CardDetails.CardDetailsBuilder().setCardToken(cardToken.getToken()).setType(cardToken.getType()).setSecurityCode(cardToken.getSecurityCode()).build();
            }
        }).collect(Collectors.toCollection(new c())), Boolean.FALSE, null, new FraudParameter[0])).y(new h.a());
        addRequiredHeaders(dVarY);
        return (CardBalanceDetails) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public CheckoutPreviewResponse getCheckoutPreview(String str, String str2) throws IOException {
        k40.a.a(str, "Client Id cannot be null", new Object[0]);
        k40.a.a(str2, "Authorization token cannot be null", new Object[0]);
        this.paymentClient = str;
        l.k(l.c.NONE);
        l.d dVarS = this.httpClient.g(this.baseURL, CheckoutPreviewResponse.class).f("v1/checkout/preview").t(AppConstant.AUTH_HEADER, AppConstant.BEARER + str2).t(VERSION_HEADER, this.clientVersion).o().v(LONG_READ_TIMEOUT).m().y(new h.a()).s();
        addPreviewHeaders(dVarS);
        return (CheckoutPreviewResponse) dVarS.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public Session getSessionByToken(String str, String str2, String str3, String str4, String str5, Boolean bool, SessionFilterEnum... sessionFilterEnumArr) throws IOException {
        k40.a.a(str, "Session token cannot be null", new Object[0]);
        k40.a.a(str3, "Authorization token cannot be null", new Object[0]);
        this.sessionId = str;
        this.paymentClient = str2;
        l.k(l.c.NONE);
        l.d dVarS = this.httpClient.g(this.baseURL, Session.class).f("v1/checkout/" + str).t(HMAC_HEADER, str4).t(HMAC_VERSION, str5).t(RETRY_HEADER, bool.toString()).t(AppConstant.AUTH_HEADER, AppConstant.BEARER + str3).o().v(LONG_READ_TIMEOUT).m().y(new h.a()).s();
        String separatedString = toSeparatedString(sessionFilterEnumArr, ",");
        if (!separatedString.isEmpty()) {
            dVarS.u("filter", separatedString);
        }
        addRequiredHeaders(dVarS);
        f0 f0VarI = dVarS.i();
        for (String str6 : f0VarI.a(SET_COOKIE_HEADER)) {
            if (str6.contains(URL_HEADER)) {
                this.pUrl = str6;
            }
            if (str6.contains(AE_HEADER)) {
                this.aeHeader = str6;
            }
        }
        return (Session) f0VarI.c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public ProcessedCards processPaymentAnonymous(String str, List<CardDetails> list, Boolean bool, Long l, FraudParameter... fraudParameterArr) throws IOException {
        k40.a.a(list, "List of cards cannot be null", new Object[0]);
        l.d dVarY = this.httpClient.i(this.baseURL, ProcessedCards.class).f(AppConstant.PROCESS_CARD_PATH_ANON + this.sessionId).t(CONVERSATION_HEADER, convId).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).o().v(LONG_READ_TIMEOUT).m().p(new CardsToProcess(list, bool, l, fraudParameterArr)).y(new h.a());
        addRequiredHeaders(dVarY);
        return (ProcessedCards) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public ProcessedCards processPaymentLoggedIn(String str, List<CardDetails> list, Boolean bool, Long l, Boolean bool2, FraudParameter... fraudParameterArr) throws IOException {
        k40.a.a(list, "List of cards cannot be null", new Object[0]);
        CardsToProcess cardsToProcess = new CardsToProcess(list, bool, l, fraudParameterArr);
        l.d dVarT = this.httpClient.i(this.baseURL, ProcessedCards.class).f(AppConstant.PROCESS_CARD_PATH_LOGGED_IN + this.sessionId).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl);
        StringBuilder sb = new StringBuilder();
        sb.append(AppConstant.BEARER);
        sb.append(str);
        l.d dVarY = dVarT.t(AppConstant.AUTH_HEADER, sb.toString()).o().v(LONG_READ_TIMEOUT).m().p(cardsToProcess).y(new h.a());
        addRequiredHeaders(dVarY);
        return (ProcessedCards) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public ProcessedCards processPaymentWithOutSession(String str, String str2, List<CardDetails> list, Long l, FraudParameter... fraudParameterArr) throws IOException {
        k40.a.a(list, "List of cards cannot be null", new Object[0]);
        CardsToProcess cardsToProcess = new CardsToProcess(list, Boolean.FALSE, l, fraudParameterArr);
        this.paymentClient = str2;
        l.d dVarY = this.httpClient.i(this.baseURL, ProcessedCards.class).f(AppConstant.SAVE_CARD_TO_WALLET).t(AppConstant.AUTH_HEADER, AppConstant.BEARER + str).t(COOKIE_HEADER, this.pUrl).o().v(LONG_READ_TIMEOUT).m().p(cardsToProcess).y(new h.a());
        addRequiredHeaders(dVarY);
        return (ProcessedCards) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public WalletRefreshResponse refreshWalletCardsList(String str) throws IOException {
        l.k(l.c.NONE);
        l.d dVarY = this.httpClient.g(this.baseURL, WalletRefreshResponse.class).f(AppConstant.REFRESH_CARD_FROM_WALLET).t(AppConstant.AUTH_HEADER, AppConstant.BEARER + str).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).t(PURL_HEADER, this.pUrl).u("type", PaymentsConstants.CC).o().v(LONG_READ_TIMEOUT).m().y(new h.a());
        addRequiredHeaders(dVarY);
        return (WalletRefreshResponse) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public RemoveEntryResponse removeCardFromWallet(String str, String str2) throws IOException {
        k40.a.a(str, "Auth Token cannot be null", new Object[0]);
        k40.a.a(str2, "Card cannot be null", new Object[0]);
        l.d dVarY = this.httpClient.i(this.baseURL, RemoveEntryResponse.class).f(AppConstant.REMOVE_CARD_FROM_WALLET).t(AppConstant.AUTH_HEADER, AppConstant.BEARER + str).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).o().v(LONG_READ_TIMEOUT).m().p(new RemoveWalletEntryRequest(str2)).y(new h.a());
        addRequiredHeaders(dVarY);
        return (RemoveEntryResponse) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public <T> void sendLogs(String str, int i, T t) throws IOException {
        l.k(l.c.NONE);
        if (t.getClass() != String.class) {
            l.d<T> dVarY = this.httpClient.i(this.baseURL, Object.class).f(AppConstant.ERROR_LOG_PATH + str).u(AppConstant.SEVERITY, String.valueOf(i)).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).t(VERSION_HEADER, this.clientVersion).v(SHORT_READ_TIMEOUT).m().p(t).y(new h.a());
            addRequiredHeaders(dVarY);
            dVarY.i();
            return;
        }
        l.d<T> dVarY2 = this.httpClient.i(this.baseURL, Object.class).f(AppConstant.ERROR_LOG_PATH + str).u(AppConstant.SEVERITY, String.valueOf(i)).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).t(VERSION_HEADER, this.clientVersion).v(SHORT_READ_TIMEOUT).m().p(GsonInstrumentation.toJson(new Gson(), t)).y(new h.a());
        addRequiredHeaders(dVarY2);
        dVarY2.i();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public TokenizedCard tokenizeCard(String str, CardTypeEnum cardTypeEnum) throws IOException {
        k40.a.a(str, "Card number cannot be null", new Object[0]);
        l.d dVarY = this.httpClient.i(this.baseURL, TokenizedCard.class).f(AppConstant.TOKENIZE_PATH).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).o().v(LONG_READ_TIMEOUT).m().p(new TokenizeRequest(str, cardTypeEnum)).y(new h.a());
        addRequiredHeaders(dVarY);
        return (TokenizedCard) dVarY.i().c();
    }

    @Override // com.disney.wdpro.payments.business.PaymentApiClient
    public ProcessedCards unlockGiftCard(List<Map<String, Object>> list) throws IOException {
        k40.a.a(list, "List of cards cannot be null", new Object[0]);
        l.d dVarY = this.httpClient.i(this.baseURL, ProcessedCards.class).f(AppConstant.PROCESS_CARD_PATH_LOGGED_IN + this.sessionId).t(COOKIE_HEADER, this.aeHeader + "; " + this.pUrl).o().v(LONG_READ_TIMEOUT).m().p(list).y(new h.a());
        addRequiredHeaders(dVarY);
        return (ProcessedCards) dVarY.i().c();
    }
}
