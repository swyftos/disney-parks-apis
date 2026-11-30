package com.disney.id.android.network;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridge;
import com.disney.id.android.core.token.TokenResponse;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aR\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\u000b\u001a\u0082\u0001\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0002\u0010\u0013\u001aj\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0006H\u0080@¢\u0006\u0002\u0010\u0018\u001aR\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u0006H\u0080@¢\u0006\u0002\u0010\u000b¨\u0006\u001c"}, d2 = {"revokeRefreshToken", "Lcom/disney/id/android/network/NetworkResponse;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/network/NetworkErrorResponse;", "Lcom/disney/id/android/network/IdentityProviderService;", "transactionId", C4Constants.LogDomain.DEFAULT, IdentityBridge.CONVERSATION_ID, "reportingBase64", "clientId", "token", "(Lcom/disney/id/android/network/IdentityProviderService;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authorizeToken", "responseType", "redirectUri", "codeChallenge", "codeChallengeMethod", "authOptions", "uiLocales", "(Lcom/disney/id/android/network/IdentityProviderService;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "finishAuthorizeToken", "interactionToken", "ssoIdToken", "consentedScopes", "(Lcom/disney/id/android/network/IdentityProviderService;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "exchangeSSOToken", "Lcom/disney/id/android/core/token/TokenResponse;", "ssoToken", "IdentitySDK_release"}, k = 2, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class IdentityProviderServiceKt {
    @Nullable
    public static final Object authorizeToken(@NotNull IdentityProviderService identityProviderService, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, @NotNull String str8, @Nullable String str9, @Nullable String str10, @NotNull Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation) {
        return IdentityProviderService.authorize$default(identityProviderService, str, str2, str3, str4, str5, str6, null, null, null, str7, str8, str9, str10, continuation, 448, null);
    }

    public static /* synthetic */ Object authorizeToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            str9 = null;
        }
        if ((i & 512) != 0) {
            str10 = null;
        }
        return authorizeToken(identityProviderService, str, str2, str3, str4, str5, str6, str7, str8, str9, str10, continuation);
    }

    @Nullable
    public static final Object exchangeSSOToken(@NotNull IdentityProviderService identityProviderService, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @NotNull Continuation<? super NetworkResponse<TokenResponse, NetworkErrorResponse>> continuation) {
        return identityProviderService.exchangeToken(str, str2, str3, str4, "urn:ietf:params:oauth:grant-type:token-exchange", str5, "urn:ietf:params:oauth:token-type:id_token", "api:identity:user.write", continuation);
    }

    public static /* synthetic */ Object exchangeSSOToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return exchangeSSOToken(identityProviderService, str, str2, str3, str4, str5, continuation);
    }

    @Nullable
    public static final Object finishAuthorizeToken(@NotNull IdentityProviderService identityProviderService, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @Nullable String str6, @Nullable String str7, @NotNull Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation) {
        return identityProviderService.finishAuthorize(str, str2, str3, str4, str5, str6, str7, continuation);
    }

    public static /* synthetic */ Object finishAuthorizeToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, String str6, String str7, Continuation continuation, int i, Object obj) {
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
        return finishAuthorizeToken(identityProviderService, str, str2, str3, str4, str5, str6, str7, continuation);
    }

    @Nullable
    public static final Object revokeRefreshToken(@NotNull IdentityProviderService identityProviderService, @Nullable String str, @Nullable String str2, @Nullable String str3, @NotNull String str4, @NotNull String str5, @NotNull Continuation<? super NetworkResponse<Unit, NetworkErrorResponse>> continuation) {
        return identityProviderService.revokeToken(str, str2, str3, str4, str5, "refresh_token", continuation);
    }

    public static /* synthetic */ Object revokeRefreshToken$default(IdentityProviderService identityProviderService, String str, String str2, String str3, String str4, String str5, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            str3 = null;
        }
        return revokeRefreshToken(identityProviderService, str, str2, str3, str4, str5, continuation);
    }
}
