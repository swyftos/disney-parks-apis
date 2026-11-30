package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.configuration.IdentityConfigHeaderOverride;
import com.disney.id.android.model.DSLResponse;
import com.disney.id.android.model.ReportingHeaders;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.Header;
import retrofit2.http.Headers;
import retrofit2.http.POST;
import retrofit2.http.Path;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015J \u0001\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00072\b\b\u0001\u0010\u0010\u001a\u00020\u00072\b\b\u0001\u0010\u0011\u001a\u00020\u00072\b\b\u0003\u0010\u0012\u001a\u00020\u0013H§@¢\u0006\u0002\u0010\u0014¨\u0006\u0016À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/network/DSLService;", C4Constants.LogDomain.DEFAULT, "postFlow", "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/model/DSLResponse;", "Lcom/disney/id/android/network/NetworkErrorResponse;", "transactionId", C4Constants.LogDomain.DEFAULT, IdentityBridge.CONVERSATION_ID, "reportingBase64", "clientCapabilities", "authorization", "securityChallenge", "recaptchaToken", "clientId", "preferredLanguage", "countryCode", UXProxyConstants.Telemetry.FLOW_KEY, "body", "Lcom/disney/id/android/network/PostFlowRequestBody;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/network/PostFlowRequestBody;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface DSLService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/disney/id/android/network/DSLService$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "CLIENT_ID_HEADER", C4Constants.LogDomain.DEFAULT, "CONTENT_TYPE_HEADER", "COUNTRY_CODE_HEADER", "FLOW", "FLOW_PATH", "LANGUAGE_HEADER", "SECURITY_CHALLENGE_HEADER", "RECAPTCHA_TOKEN_HEADER", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();

        @NotNull
        private static final String CLIENT_ID_HEADER = "x-disney-identity-client-id";

        @NotNull
        private static final String CONTENT_TYPE_HEADER = "Content-Type: application/json";

        @NotNull
        private static final String COUNTRY_CODE_HEADER = "x-disney-identity-country-code";

        @NotNull
        private static final String FLOW = "flow";

        @NotNull
        private static final String FLOW_PATH = "/flows/v1/{flow}";

        @NotNull
        private static final String LANGUAGE_HEADER = "x-disney-identity-language-preference";

        @NotNull
        private static final String RECAPTCHA_TOKEN_HEADER = "g-recaptcha-token";

        @NotNull
        private static final String SECURITY_CHALLENGE_HEADER = "X-Disney-Identity-Security-Challenge";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object postFlow$default(DSLService dSLService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, PostFlowRequestBody postFlowRequestBody, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            return dSLService.postFlow((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) != 0 ? null : str7, str8, str9, str10, str11, (i & 2048) != 0 ? new PostFlowRequestBody(null, null, null, null, 15, null) : postFlowRequestBody, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: postFlow");
    }

    @Headers({"Content-Type: application/json"})
    @POST("/flows/v1/{flow}")
    @Nullable
    Object postFlow(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) @Nullable String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) @Nullable String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) @Nullable String str3, @Header(ReportingHeaders.HEADER_NAME_CLIENT_CAPABILITIES) @Nullable String str4, @Header("Authorization") @Nullable String str5, @Header("X-Disney-Identity-Security-Challenge") @Nullable String str6, @Header("g-recaptcha-token") @Nullable String str7, @Header("x-disney-identity-client-id") @NotNull String str8, @Header("x-disney-identity-language-preference") @NotNull String str9, @Header(IdentityConfigHeaderOverride.COUNTRY_CODE) @NotNull String str10, @Path(UXProxyConstants.Telemetry.FLOW_KEY) @NotNull String str11, @Body @NotNull PostFlowRequestBody postFlowRequestBody, @NotNull Continuation<? super NetworkResponse<DSLResponse, NetworkErrorResponse>> continuation);
}
