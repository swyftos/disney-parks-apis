package com.disney.id.android.uxproxy;

import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.guest.Guest;
import com.disney.id.android.core.guest.Profile;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.model.DSLResponse;
import com.disney.id.android.model.DSLResponseType;
import com.disney.id.android.model.DSLScreenData;
import com.disney.id.android.network.ConnectivityMonitor;
import com.disney.id.android.network.DSLService;
import com.disney.id.android.network.NetworkErrorResponse;
import com.disney.id.android.network.NetworkResponse;
import com.disney.id.android.network.NetworkResponseKt;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.telemetry.TelemetryUtilsKt;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Iterator;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u0000 U2\u00020\u0001:\u0001UB\u0007¢\u0006\u0004\b\u0002\u0010\u0003Jt\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u0002092\u0006\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020A0?2\b\u0010B\u001a\u0004\u0018\u00010@2\b\u0010C\u001a\u0004\u0018\u00010@2\b\u0010D\u001a\u0004\u0018\u00010@2\b\u0010E\u001a\u0004\u0018\u00010@2\b\u0010F\u001a\u0004\u0018\u00010@H\u0096@¢\u0006\u0002\u0010GJ$\u0010H\u001a\u0002052\u0012\u0010I\u001a\u000e\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020L0J2\u0006\u0010M\u001a\u000209H\u0002J\u001a\u0010N\u001a\u0004\u0018\u00010O2\u0006\u0010P\u001a\u00020K2\u0006\u0010M\u001a\u000209H\u0002J\n\u0010Q\u001a\u0004\u0018\u00010@H\u0002J\u0014\u0010R\u001a\u0004\u0018\u00010@2\b\u0010D\u001a\u0004\u0018\u00010@H\u0002J\u001e\u0010S\u001a\u0004\u0018\u00010@2\u0012\u0010T\u001a\u000e\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020@0?H\u0002R\u001e\u0010\u0004\u001a\u00020\u00058\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0010\u001a\u00020\u00118\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001e\u0010\u0016\u001a\u00020\u00178\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001e\u0010\u001c\u001a\u00020\u001d8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\"\u001a\u00020#8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\u001e\u0010(\u001a\u00020)8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001e\u0010.\u001a\u00020/8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006V"}, d2 = {"Lcom/disney/id/android/uxproxy/IdentityDSLProvider;", "Lcom/disney/id/android/uxproxy/DSLProvider;", "<init>", "()V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "dslService", "Lcom/disney/id/android/network/DSLService;", "getDslService$IdentitySDK_release", "()Lcom/disney/id/android/network/DSLService;", "setDslService$IdentitySDK_release", "(Lcom/disney/id/android/network/DSLService;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "siteConfigHolder", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "getSiteConfigHolder$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "setSiteConfigHolder$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigHolder;)V", "gson", "Lcom/google/gson/Gson;", "getGson$IdentitySDK_release", "()Lcom/google/gson/Gson;", "setGson$IdentitySDK_release", "(Lcom/google/gson/Gson;)V", "connectivityMonitor", "Lcom/disney/id/android/network/ConnectivityMonitor;", "getConnectivityMonitor$IdentitySDK_release", "()Lcom/disney/id/android/network/ConnectivityMonitor;", "setConnectivityMonitor$IdentitySDK_release", "(Lcom/disney/id/android/network/ConnectivityMonitor;)V", "postFlow", "Lcom/disney/id/android/uxproxy/ServiceDSLResult;", UXProxyConstants.Telemetry.FLOW_KEY, "Lcom/disney/id/android/uxproxy/LaunchDSLFlow;", "passedInTelemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", UXProxyConstants.Telemetry.DEPTH_KEY, "", "dataBag", "", "", "", "interactionId", UXProxyConstants.Telemetry.REFERRER_KEY, "ssoIdToken", "securityChallenge", "recaptchaToken", "(Lcom/disney/id/android/uxproxy/LaunchDSLFlow;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/configuration/IdentityOptions;ILjava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDSLResponse", "dslResponse", "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/model/DSLResponse;", "Lcom/disney/id/android/network/NetworkErrorResponse;", "eventKey", "parseScreenData", "Lcom/disney/id/android/model/DSLScreenData;", "response", "getCountryCode", "resolveAuthorizationHeader", UXProxyConstants.Telemetry.SERVER_REQUEST_ID_KEY, "headers", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityDSLProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityDSLProvider.kt\ncom/disney/id/android/uxproxy/IdentityDSLProvider\n+ 2 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt\n+ 3 Coroutines.kt\ncom/disney/id/android/core/utilities/CoroutinesKt\n+ 4 NetworkResponse.kt\ncom/disney/id/android/network/NetworkResponseKt$withNetworkRetry$2\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,273:1\n220#2,9:274\n15#3,3:283\n18#3,6:287\n225#4:286\n295#5,2:293\n*S KotlinDebug\n*F\n+ 1 IdentityDSLProvider.kt\ncom/disney/id/android/uxproxy/IdentityDSLProvider\n*L\n143#1:274,9\n143#1:283,3\n143#1:287,6\n143#1:286\n268#1:293,2\n*E\n"})
public final class IdentityDSLProvider implements DSLProvider {
    public static final String TAG = "IdentityDSLProvider";

    @Inject
    public ConnectivityMonitor connectivityMonitor;

    @Inject
    public DSLService dslService;

    @Inject
    public Gson gson;

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public Session session;

    @Inject
    public SiteConfigHolder siteConfigHolder;

    @Inject
    public Stumper stumper;

    @Inject
    public Telemetry telemetry;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;
    private static final DSLResponseType RESPONSE_TYPE_SCREEN = DSLResponseType.SCREEN;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0080T¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/disney/id/android/uxproxy/IdentityDSLProvider$Companion;", "", "<init>", "()V", "TAG", "", "RESPONSE_TYPE_SCREEN", "Lcom/disney/id/android/model/DSLResponseType;", "getRESPONSE_TYPE_SCREEN$IdentitySDK_release", "()Lcom/disney/id/android/model/DSLResponseType;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DSLResponseType getRESPONSE_TYPE_SCREEN$IdentitySDK_release() {
            return IdentityDSLProvider.RESPONSE_TYPE_SCREEN;
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.IdentityDSLProvider$postFlow$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.IdentityDSLProvider", f = "IdentityDSLProvider.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {144, 287, 144}, m = "postFlow", n = {UXProxyConstants.Telemetry.FLOW_KEY, "passedInTelemetryEventKey", "identityOptions", "dataBag", "interactionId", UXProxyConstants.Telemetry.REFERRER_KEY, "ssoIdToken", "securityChallenge", "recaptchaToken", "serviceTelemetryEventKey", "authorizationHeader", "clientCapabilitiesBase64", "requestBody", "connectivityMonitor$iv", UXProxyConstants.Telemetry.DEPTH_KEY, "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", "$i$a$-withNetworkRetry$default-IdentityDSLProvider$postFlow$dslResponse$1", UXProxyConstants.Telemetry.FLOW_KEY, "passedInTelemetryEventKey", "identityOptions", "dataBag", "interactionId", UXProxyConstants.Telemetry.REFERRER_KEY, "ssoIdToken", "securityChallenge", "recaptchaToken", "serviceTelemetryEventKey", "authorizationHeader", "clientCapabilitiesBase64", "requestBody", "connectivityMonitor$iv", "result$iv$iv", UXProxyConstants.Telemetry.DEPTH_KEY, "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "attempt$iv$iv", "$i$a$-repeat-CoroutinesKt$withRetry$2$iv$iv", UXProxyConstants.Telemetry.FLOW_KEY, "passedInTelemetryEventKey", "identityOptions", "dataBag", "interactionId", UXProxyConstants.Telemetry.REFERRER_KEY, "ssoIdToken", "securityChallenge", "recaptchaToken", "serviceTelemetryEventKey", "authorizationHeader", "clientCapabilitiesBase64", "requestBody", "connectivityMonitor$iv", UXProxyConstants.Telemetry.DEPTH_KEY, "times$iv", "delay$iv", "$i$f$withNetworkRetry", "times$iv$iv", "delay$iv$iv", "$i$f$withRetry", "$i$a$-withNetworkRetry$default-IdentityDSLProvider$postFlow$dslResponse$1"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "I$11", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "L$15", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$9", "I$10", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "L$13", "I$0", "I$1", "I$2", "I$3", "I$4", "I$5", "I$6", "I$7"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$10;
        int I$11;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        int I$6;
        int I$7;
        int I$8;
        int I$9;
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
        Object L$12;
        Object L$13;
        Object L$14;
        Object L$15;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        Object L$9;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityDSLProvider.this.postFlow(null, null, null, 0, null, null, null, null, null, null, this);
        }
    }

    public IdentityDSLProvider() {
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    private final String getCountryCode() {
        String region;
        Guest guest = getSession$IdentitySDK_release().guest();
        Profile profile = guest != null ? guest.getProfile() : null;
        if (profile != null && (region = profile.getRegion()) != null) {
            return region;
        }
        String countryCodeDetected = profile != null ? profile.getCountryCodeDetected() : null;
        return countryCodeDetected == null ? getSiteConfigHolder$IdentitySDK_release().getDetectedCountry() : countryCodeDetected;
    }

    private final DSLScreenData parseScreenData(DSLResponse response, TelemetryEventKey eventKey) {
        if (response.getResponseType() == RESPONSE_TYPE_SCREEN && response.getData() != null) {
            try {
                Gson gson$IdentitySDK_release = getGson$IdentitySDK_release();
                JsonObject data = response.getData();
                return (DSLScreenData) (gson$IdentitySDK_release == null ? gson$IdentitySDK_release.fromJson(data, DSLScreenData.class) : GsonInstrumentation.fromJson(gson$IdentitySDK_release, data, DSLScreenData.class));
            } catch (JsonSyntaxException e) {
                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to parse DSLScreenData: " + e.getMessage(), LogCategory.DSL, null, 8, null);
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "error(parseScreenData:" + e.getMessage() + ")", null, null, 48, null);
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final ServiceDSLResult processDSLResponse(NetworkResponse<DSLResponse, NetworkErrorResponse> dslResponse, TelemetryEventKey eventKey) throws NoWhenBranchMatchedException {
        if (dslResponse instanceof NetworkResponse.Success) {
            NetworkResponse.Success success = (NetworkResponse.Success) dslResponse;
            DSLResponse dSLResponse = (DSLResponse) success.getBody();
            DSLScreenData screenData = parseScreenData(dSLResponse, eventKey);
            String strServerRequestId = serverRequestId(success.getHeaders());
            if (strServerRequestId != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), eventKey, null, null, TelemetryUtilsKt.telemetryInfoOf(TuplesKt.to(UXProxyConstants.Telemetry.SERVER_REQUEST_ID_KEY, strServerRequestId)), null, null, 54, null);
            }
            return new ServiceDSLResult(dSLResponse, screenData, null, 4, null);
        }
        if (!(dslResponse instanceof NetworkResponse.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), eventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, null, null, null, 56, null);
        NetworkResponse.Failure failure = (NetworkResponse.Failure) dslResponse;
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "DSL postFlow failed with error: " + failure.getError(), LogCategory.DSL, null, 8, null);
        return new ServiceDSLResult(null, null, NetworkResponseKt.parseNetworkFailure(failure, eventKey, getTelemetry$IdentitySDK_release()), 2, null);
    }

    private final String resolveAuthorizationHeader(String ssoIdToken) {
        Token token;
        if (ssoIdToken != null) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Authorization: Using SSO ID token", LogCategory.DSL, null, 8, null);
            return "BEARER " + ssoIdToken;
        }
        Guest guest = getSession$IdentitySDK_release().guest();
        String idToken = (guest == null || (token = guest.getToken()) == null) ? null : token.getIdToken();
        if (idToken == null) {
            return null;
        }
        Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Authorization: Using OP ID token", LogCategory.DSL, null, 8, null);
        return "BEARER " + idToken;
    }

    private final String serverRequestId(Map<String, String> headers) {
        Object next;
        if (headers.isEmpty()) {
            return null;
        }
        for (String str : UXProxyConstants.Telemetry.INSTANCE.getCORRELATION_HEADER_CANDIDATES()) {
            Iterator<T> it = headers.entrySet().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!StringsKt.equals((String) ((Map.Entry) next).getKey(), str, true));
            Map.Entry entry = (Map.Entry) next;
            String str2 = entry != null ? (String) entry.getValue() : null;
            if (str2 != null && str2.length() != 0) {
                return str2;
            }
        }
        return null;
    }

    public final ConnectivityMonitor getConnectivityMonitor$IdentitySDK_release() {
        ConnectivityMonitor connectivityMonitor = this.connectivityMonitor;
        if (connectivityMonitor != null) {
            return connectivityMonitor;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectivityMonitor");
        return null;
    }

    public final DSLService getDslService$IdentitySDK_release() {
        DSLService dSLService = this.dslService;
        if (dSLService != null) {
            return dSLService;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dslService");
        return null;
    }

    public final Gson getGson$IdentitySDK_release() {
        Gson gson = this.gson;
        if (gson != null) {
            return gson;
        }
        Intrinsics.throwUninitializedPropertyAccessException("gson");
        return null;
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final Session getSession$IdentitySDK_release() {
        Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    public final SiteConfigHolder getSiteConfigHolder$IdentitySDK_release() {
        SiteConfigHolder siteConfigHolder = this.siteConfigHolder;
        if (siteConfigHolder != null) {
            return siteConfigHolder;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigHolder");
        return null;
    }

    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0247  */
    /* JADX WARN: Code duplicated, block: B:28:0x0273  */
    /* JADX WARN: Code duplicated, block: B:29:0x0276  */
    /* JADX WARN: Code duplicated, block: B:33:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:36:0x032d  */
    /* JADX WARN: Code duplicated, block: B:38:0x0340  */
    /* JADX WARN: Code duplicated, block: B:40:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:41:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x03cd -> B:17:0x0108). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // com.disney.id.android.uxproxy.DSLProvider
    public java.lang.Object postFlow(com.disney.id.android.uxproxy.LaunchDSLFlow r38, com.disney.id.android.telemetry.TelemetryEventKey r39, com.disney.id.android.core.configuration.IdentityOptions r40, int r41, java.util.Map<java.lang.String, ? extends java.lang.Object> r42, java.lang.String r43, java.lang.String r44, java.lang.String r45, java.lang.String r46, java.lang.String r47, kotlin.coroutines.Continuation<? super com.disney.id.android.uxproxy.ServiceDSLResult> r48) {
        /*
            Method dump skipped, instruction units count: 1285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.disney.id.android.uxproxy.IdentityDSLProvider.postFlow(com.disney.id.android.uxproxy.LaunchDSLFlow, com.disney.id.android.telemetry.TelemetryEventKey, com.disney.id.android.core.configuration.IdentityOptions, int, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setConnectivityMonitor$IdentitySDK_release(ConnectivityMonitor connectivityMonitor) {
        Intrinsics.checkNotNullParameter(connectivityMonitor, "<set-?>");
        this.connectivityMonitor = connectivityMonitor;
    }

    public final void setDslService$IdentitySDK_release(DSLService dSLService) {
        Intrinsics.checkNotNullParameter(dSLService, "<set-?>");
        this.dslService = dSLService;
    }

    public final void setGson$IdentitySDK_release(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "<set-?>");
        this.gson = gson;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setSession$IdentitySDK_release(Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final void setSiteConfigHolder$IdentitySDK_release(SiteConfigHolder siteConfigHolder) {
        Intrinsics.checkNotNullParameter(siteConfigHolder, "<set-?>");
        this.siteConfigHolder = siteConfigHolder;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }
}
