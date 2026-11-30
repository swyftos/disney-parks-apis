package com.disney.id.android.network;

import com.disney.hkdlprofile.constants.HKDLProfileConstants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.model.MigrateTokenResponse;
import com.disney.id.android.model.ReportingHeaders;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.gms.vision.barcode.Barcode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Header;
import retrofit2.http.POST;
import retrofit2.http.Query;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\f\b`\u0018\u0000 ,2\u00020\u0001:\u0001,J\\\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\u0002\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\fJr\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010\u000e\u001a\u00020\u00072\b\b\u0001\u0010\u000f\u001a\u00020\u00072\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0002\u0010\u0011J\\\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u0014\u001a\u00020\u00072\b\b\u0001\u0010\u0015\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\fJª\u0001\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u0017\u001a\u00020\u00072\b\b\u0001\u0010\u0018\u001a\u00020\u00072\b\b\u0003\u0010\u0010\u001a\u00020\u00072\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\u001b\u001a\u00020\u00072\b\b\u0001\u0010\u001c\u001a\u00020\u00072\n\b\u0003\u0010\u001d\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0002\u0010\u001fJ^\u0010 \u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\"\u001a\u00020\u00072\b\b\u0001\u0010#\u001a\u00020\u00072\n\b\u0003\u0010$\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0002\u0010\fJj\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010#\u001a\u00020\u00072\b\b\u0001\u0010&\u001a\u00020\u00072\n\b\u0003\u0010'\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\u001e\u001a\u0004\u0018\u00010\u0007H§@¢\u0006\u0002\u0010(Jp\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010*\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u00072\b\b\u0001\u0010+\u001a\u00020\u00072\b\b\u0001\u0010\u0018\u001a\u00020\u0007H§@¢\u0006\u0002\u0010\u0011¨\u0006-À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/network/IdentityProviderService;", "", UXProxyConstants.SemanticAction.REFRESH_TOKEN_KEY, "Lcom/disney/id/android/network/NetworkResponse;", "Lcom/disney/id/android/core/token/TokenResponse;", "Lcom/disney/id/android/network/NetworkErrorResponse;", HKDLProfileConstants.DEEPLINK_PARAM_KEY_TRANSACTION_ID, "", IdentityBridge.CONVERSATION_ID, "reportingBase64", "clientId", "grantType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeToken", "subjectToken", "subjectTokenType", "scope", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "revokeToken", "", "token", "tokenTypeHint", "authorize", "responseType", "redirectUri", "state", UXProxyConstants.InvisibleChallenge.NONCE_KEY, "codeChallenge", "codeChallengeMethod", "authOptions", "uiLocales", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateToken", "Lcom/disney/id/android/model/MigrateTokenResponse;", "idToken", "interactionToken", "deviceGrant", UXProxyConstants.SemanticAction.FINISH_AUTHORIZE, "ssoIdToken", "consentedScopes", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTokenWithAuthCode", "codeVerifier", SensitiveDataObfuscator.SharedKeys.CODE, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public interface IdentityProviderService {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.$$INSTANCE;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/disney/id/android/network/IdentityProviderService$Companion;", "", "<init>", "()V", "TOKEN", "", "REVOKE", "AUTHORIZE", "MIGRATE_TOKEN", "FINISH_AUTHORIZE", "DEFAULT_SCOPE", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final String AUTHORIZE = "authorize";
        private static final String DEFAULT_SCOPE = "openid";
        private static final String FINISH_AUTHORIZE = "finish-authorize";
        private static final String MIGRATE_TOKEN = "migrate-token";
        private static final String REVOKE = "revoke";
        private static final String TOKEN = "token";

        private Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class DefaultImpls {
    }

    static /* synthetic */ Object authorize$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, Continuation continuation, int i, Object obj) {
        if (obj == null) {
            return identityProviderService.authorize((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, str4, str5, str6, (i & 64) != 0 ? "openid" : str7, (i & Barcode.ITF) != 0 ? null : str8, (i & 256) != 0 ? null : str9, str10, str11, (i & Barcode.PDF417) != 0 ? null : str12, (i & Barcode.AZTEC) != 0 ? null : str13, continuation);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: authorize");
    }

    static /* synthetic */ Object exchangeToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: exchangeToken");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & Barcode.ITF) != 0) {
            str8 = null;
        }
        return identityProviderService.exchangeToken(str, str2, str3, str4, str5, str6, str7, str8, continuation);
    }

    static /* synthetic */ Object finishAuthorize$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: finishAuthorize");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        if ((i & 64) != 0) {
            str7 = null;
        }
        return identityProviderService.finishAuthorize(str, str2, str3, str4, str5, str6, str7, continuation);
    }

    static /* synthetic */ Object getTokenWithAuthCode$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getTokenWithAuthCode");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return identityProviderService.getTokenWithAuthCode(str, str2, str3, str4, str5, str6, str7, str8, continuation);
    }

    static /* synthetic */ Object migrateToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: migrateToken");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & 32) != 0) {
            str6 = null;
        }
        return identityProviderService.migrateToken(str, str2, str3, str4, str5, str6, continuation);
    }

    static /* synthetic */ Object refreshToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: refreshToken");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return identityProviderService.refreshToken(str, str2, str3, str4, str5, str6, continuation);
    }

    static /* synthetic */ Object revokeToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: revokeToken");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return identityProviderService.revokeToken(str, str2, str3, str4, str5, str6, continuation);
    }

    @GET("authorize")
    Object authorize(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Query(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID) String str4, @Query("response_type") String str5, @Query("redirect_uri") String str6, @Query("scope") String str7, @Query("state") String str8, @Query(UXProxyConstants.InvisibleChallenge.NONCE_KEY) String str9, @Query("code_challenge") String str10, @Query("code_challenge_method") String str11, @Query("twdc_auth_options") String str12, @Query("ui_locales") String str13, Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation);

    @FormUrlEncoded
    @POST("token")
    Object exchangeToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID) String str4, @Field("grant_type") String str5, @Field("subject_token") String str6, @Field("subject_token_type") String str7, @Field("scope") String str8, Continuation<? super NetworkResponse<TokenResponse, NetworkErrorResponse>> continuation);

    @FormUrlEncoded
    @POST("finish-authorize")
    Object finishAuthorize(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field("interaction_token") String str4, @Field("sso_id_token") String str5, @Field("consented_scopes") String str6, @Field("ui_locales") String str7, Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation);

    @FormUrlEncoded
    @POST("token")
    Object getTokenWithAuthCode(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID) String str4, @Field("code_verifier") String str5, @Field("grant_type") String str6, @Field(SensitiveDataObfuscator.SharedKeys.CODE) String str7, @Field("redirect_uri") String str8, Continuation<? super NetworkResponse<TokenResponse, NetworkErrorResponse>> continuation);

    @FormUrlEncoded
    @POST("migrate-token")
    Object migrateToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field("id_token") String str4, @Field("interaction_token") String str5, @Field("device_grant") String str6, Continuation<? super NetworkResponse<MigrateTokenResponse, NetworkErrorResponse>> continuation);

    @FormUrlEncoded
    @POST("token")
    Object refreshToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID) String str4, @Field("grant_type") String str5, @Field("refresh_token") String str6, Continuation<? super NetworkResponse<TokenResponse, NetworkErrorResponse>> continuation);

    @FormUrlEncoded
    @POST("revoke")
    Object revokeToken(@Header(ReportingHeaders.HEADER_NAME_TRANSACTION_ID) String str, @Header(ReportingHeaders.HEADER_NAME_CONVERSATION_ID) String str2, @Header(ReportingHeaders.HEADER_NAME_ONEID_REPORTING) String str3, @Field(OneIDTrackerEvent.EVENT_PARAM_CLIENT_ID) String str4, @Field("token") String str5, @Field("token_type_hint") String str6, Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation);
}
