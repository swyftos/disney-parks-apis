package com.disney.id.android.core.oidc;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.model.RegisterMarketingInput;
import com.disney.id.android.model.RegisterMetadataInput;
import com.disney.id.android.model.RegisterProfileInput;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.CircularEventTrackingQueue;
import com.disney.id.android.uxproxy.PhoneInput;
import com.disney.id.android.uxproxy.UXProxyConstants;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b`\u0018\u00002\u00020\u0001JH\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\rJr\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\f2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0017H¦@¢\u0006\u0002\u0010\u0018J>\u0010\u0019\u001a\u00020\u00032\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010\u001fJ\\\u0010 \u001a\u00020\u00032\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010$JF\u0010%\u001a\u00020\u00032\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010+J:\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020\u00052\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010/JJ\u00100\u001a\u0002012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bH¦@¢\u0006\u0002\u0010\rJR\u00102\u001a\u0002012\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\b2\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00112\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00112\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005H¦@¢\u0006\u0002\u00103J\\\u00104\u001a\u0002012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010!\u001a\u0004\u0018\u00010\"2\b\u0010#\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u00052\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010$J\"\u00105\u001a\u0002062\u0006\u00107\u001a\u0002082\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u00109J*\u0010:\u001a\u00020\u00032\u0006\u0010;\u001a\u00020\u00052\u0006\u00107\u001a\u0002082\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bH¦@¢\u0006\u0002\u0010<¨\u0006=À\u0006\u0003"}, d2 = {"Lcom/disney/id/android/core/oidc/OIDCHandler;", C4Constants.LogDomain.DEFAULT, BridgeResult.LOGIN, "Lcom/disney/id/android/core/oidc/OIDCResult;", IdentityBiometricSupport.LOGIN_VALUE, C4Constants.LogDomain.DEFAULT, "password", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "recaptchaToken", "metadata", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "register", SensitiveDataObfuscator.SharedKeys.EMAIL, "legalAssertions", C4Constants.LogDomain.DEFAULT, "marketing", "Lcom/disney/id/android/model/RegisterMarketingInput;", "profile", "Lcom/disney/id/android/model/RegisterProfileInput;", "autogenerateUsername", "Lcom/disney/id/android/model/RegisterMetadataInput;", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lcom/disney/id/android/model/RegisterProfileInput;ZLcom/disney/id/android/model/RegisterMetadataInput;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP, "otpCode", "deliveryMethod", UXProxyConstants.Telemetry.REASON_KEY, "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_UNAUTHENTICATED_OTP, "phone", "Lcom/disney/id/android/uxproxy/PhoneInput;", "mobileE164", "(Ljava/lang/String;Lcom/disney/id/android/uxproxy/PhoneInput;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.REDEEM_SMS_OTP_FOR_VERIFY_MOBILE, "mobileNumber", "countryCode", "internationalPrefix", C4Constants.LogDomain.DEFAULT, "passcode", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", UXProxyConstants.SemanticAction.UPDATE_PASSWORD, "newPassword", "ssoIdToken", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "loginPartial", "Lcom/disney/id/android/core/oidc/OIDCPartialResult;", "registerPartial", "(Ljava/lang/String;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "redeemUnauthenticatedOtpPartial", "performFinishAuthRequest", "Lcom/disney/id/android/core/oidc/FinishAuthRequestResult;", "pending", "Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;", "(Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "performTokenExchange", "authCode", "(Ljava/lang/String;Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public interface OIDCHandler {

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class DefaultImpls {
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object login$default(OIDCHandler oIDCHandler, String str, String str2, TelemetryEventKey telemetryEventKey, String str3, Map map, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: login");
        }
        if ((i & 16) != 0) {
            map = null;
        }
        return oIDCHandler.login(str, str2, telemetryEventKey, str3, map, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Object loginPartial$default(OIDCHandler oIDCHandler, String str, String str2, TelemetryEventKey telemetryEventKey, String str3, Map map, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loginPartial");
        }
        if ((i & 8) != 0) {
            str3 = null;
        }
        if ((i & 16) != 0) {
            map = null;
        }
        return oIDCHandler.loginPartial(str, str2, telemetryEventKey, str3, map, continuation);
    }

    static /* synthetic */ Object performFinishAuthRequest$default(OIDCHandler oIDCHandler, PendingOIDCCompletion pendingOIDCCompletion, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performFinishAuthRequest");
        }
        if ((i & 2) != 0) {
            telemetryEventKey = null;
        }
        return oIDCHandler.performFinishAuthRequest(pendingOIDCCompletion, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object performTokenExchange$default(OIDCHandler oIDCHandler, String str, PendingOIDCCompletion pendingOIDCCompletion, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: performTokenExchange");
        }
        if ((i & 4) != 0) {
            telemetryEventKey = null;
        }
        return oIDCHandler.performTokenExchange(str, pendingOIDCCompletion, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object redeemAuthenticatedOtp$default(OIDCHandler oIDCHandler, String str, String str2, String str3, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeemAuthenticatedOtp");
        }
        if ((i & 8) != 0) {
            identityOptions = null;
        }
        if ((i & 16) != 0) {
            telemetryEventKey = null;
        }
        return oIDCHandler.redeemAuthenticatedOtp(str, str2, str3, identityOptions, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object redeemSmsOtpForVerifyMobile$default(OIDCHandler oIDCHandler, String str, String str2, int i, String str3, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeemSmsOtpForVerifyMobile");
        }
        if ((i2 & 16) != 0) {
            identityOptions = null;
        }
        if ((i2 & 32) != 0) {
            telemetryEventKey = null;
        }
        return oIDCHandler.redeemSmsOtpForVerifyMobile(str, str2, i, str3, identityOptions, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object redeemUnauthenticatedOtp$default(OIDCHandler oIDCHandler, String str, PhoneInput phoneInput, String str2, String str3, String str4, String str5, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeemUnauthenticatedOtp");
        }
        if ((i & 64) != 0) {
            identityOptions = null;
        }
        if ((i & 128) != 0) {
            telemetryEventKey = null;
        }
        return oIDCHandler.redeemUnauthenticatedOtp(str, phoneInput, str2, str3, str4, str5, identityOptions, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object redeemUnauthenticatedOtpPartial$default(OIDCHandler oIDCHandler, String str, PhoneInput phoneInput, String str2, String str3, String str4, String str5, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: redeemUnauthenticatedOtpPartial");
        }
        if ((i & 64) != 0) {
            identityOptions = null;
        }
        if ((i & 128) != 0) {
            telemetryEventKey = null;
        }
        return oIDCHandler.redeemUnauthenticatedOtpPartial(str, phoneInput, str2, str3, str4, str5, identityOptions, telemetryEventKey, continuation);
    }

    static /* synthetic */ Object register$default(OIDCHandler oIDCHandler, String str, String str2, TelemetryEventKey telemetryEventKey, List list, List list2, String str3, RegisterProfileInput registerProfileInput, boolean z, RegisterMetadataInput registerMetadataInput, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: register");
        }
        if ((i & 64) != 0) {
            registerProfileInput = null;
        }
        if ((i & 128) != 0) {
            z = false;
        }
        if ((i & CircularEventTrackingQueue.MAXIMUM_NUMBER_OF_REQUESTS) != 0) {
            registerMetadataInput = null;
        }
        return oIDCHandler.register(str, str2, telemetryEventKey, list, list2, str3, registerProfileInput, z, registerMetadataInput, continuation);
    }

    static /* synthetic */ Object registerPartial$default(OIDCHandler oIDCHandler, String str, String str2, TelemetryEventKey telemetryEventKey, List list, List list2, String str3, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: registerPartial");
        }
        if ((i & 32) != 0) {
            str3 = null;
        }
        return oIDCHandler.registerPartial(str, str2, telemetryEventKey, list, list2, str3, continuation);
    }

    static /* synthetic */ Object updatePassword$default(OIDCHandler oIDCHandler, String str, String str2, IdentityOptions identityOptions, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updatePassword");
        }
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            identityOptions = null;
        }
        if ((i & 8) != 0) {
            telemetryEventKey = null;
        }
        return oIDCHandler.updatePassword(str, str2, identityOptions, telemetryEventKey, continuation);
    }

    @Nullable
    Object login(@NotNull String str, @NotNull String str2, @NotNull TelemetryEventKey telemetryEventKey, @Nullable String str3, @Nullable Map<String, Boolean> map, @NotNull Continuation<? super OIDCResult> continuation);

    @Nullable
    Object loginPartial(@NotNull String str, @NotNull String str2, @NotNull TelemetryEventKey telemetryEventKey, @Nullable String str3, @Nullable Map<String, Boolean> map, @NotNull Continuation<? super OIDCPartialResult> continuation);

    @Nullable
    Object performFinishAuthRequest(@NotNull PendingOIDCCompletion pendingOIDCCompletion, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super FinishAuthRequestResult> continuation);

    @Nullable
    Object performTokenExchange(@NotNull String str, @NotNull PendingOIDCCompletion pendingOIDCCompletion, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super OIDCResult> continuation);

    @Nullable
    Object redeemAuthenticatedOtp(@NotNull String str, @NotNull String str2, @NotNull String str3, @Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super OIDCResult> continuation);

    @Nullable
    Object redeemSmsOtpForVerifyMobile(@NotNull String str, @NotNull String str2, int i, @NotNull String str3, @Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super OIDCResult> continuation);

    @Nullable
    Object redeemUnauthenticatedOtp(@Nullable String str, @Nullable PhoneInput phoneInput, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super OIDCResult> continuation);

    @Nullable
    Object redeemUnauthenticatedOtpPartial(@Nullable String str, @Nullable PhoneInput phoneInput, @Nullable String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super OIDCPartialResult> continuation);

    @Nullable
    Object register(@NotNull String str, @NotNull String str2, @NotNull TelemetryEventKey telemetryEventKey, @Nullable List<String> list, @Nullable List<RegisterMarketingInput> list2, @Nullable String str3, @Nullable RegisterProfileInput registerProfileInput, boolean z, @Nullable RegisterMetadataInput registerMetadataInput, @NotNull Continuation<? super OIDCResult> continuation);

    @Nullable
    Object registerPartial(@NotNull String str, @NotNull String str2, @NotNull TelemetryEventKey telemetryEventKey, @Nullable List<String> list, @Nullable List<RegisterMarketingInput> list2, @Nullable String str3, @NotNull Continuation<? super OIDCPartialResult> continuation);

    @Nullable
    Object updatePassword(@NotNull String str, @Nullable String str2, @Nullable IdentityOptions identityOptions, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super OIDCResult> continuation);
}
