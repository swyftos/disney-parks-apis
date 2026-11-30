package com.disney.id.android.uxproxy;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.biometrics.IdentityBiometricSupport;
import com.disney.id.android.core.configuration.IdentityOptions;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.oidc.FinishAuthRequestResult;
import com.disney.id.android.core.oidc.OIDCHandler;
import com.disney.id.android.core.oidc.OIDCPartialResult;
import com.disney.id.android.core.oidc.OIDCResult;
import com.disney.id.android.core.oidc.PendingOIDCCompletion;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.recaptcha.RecaptchaResult;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.utilities.SensitiveDataObfuscator;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.InternalSDKErrorKt;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.model.RegisterMarketingInput;
import com.disney.id.android.network.NetworkErrorResponse;
import com.disney.id.android.session.RevokeInfo;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000ô\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 b2\u00020\u0001:\u0003bcdBi\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015\u0012\u000e\b\u0002\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%H\u0080@¢\u0006\u0004\b&\u0010'J\u0016\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00020*H\u0082@¢\u0006\u0002\u0010+J\u0016\u0010,\u001a\u00020#2\u0006\u0010)\u001a\u00020-H\u0082@¢\u0006\u0002\u0010.J\u0016\u0010/\u001a\u00020#2\u0006\u0010)\u001a\u000200H\u0082@¢\u0006\u0002\u00101J\u0018\u00102\u001a\u00020#2\b\u00103\u001a\u0004\u0018\u000104H\u0082@¢\u0006\u0002\u00105J\u001e\u00106\u001a\u0010\u0012\u0004\u0012\u00020\u001e\u0012\u0006\u0012\u0004\u0018\u00010\u001e072\u0006\u00108\u001a\u000209H\u0002J9\u0010:\u001a\u00020\u001e2\u0006\u0010;\u001a\u00020\u001e2\n\b\u0002\u00108\u001a\u0004\u0018\u00010\u001e2\n\b\u0002\u0010<\u001a\u0004\u0018\u00010=2\n\b\u0002\u0010>\u001a\u0004\u0018\u00010?H\u0002¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020#H\u0082@¢\u0006\u0002\u0010BJ\u0016\u0010C\u001a\u00020#2\u0006\u0010)\u001a\u00020DH\u0082@¢\u0006\u0002\u0010EJ\u0016\u0010F\u001a\u00020#2\u0006\u0010)\u001a\u00020GH\u0082@¢\u0006\u0002\u0010HJ\u0016\u0010I\u001a\u00020#2\u0006\u0010)\u001a\u00020JH\u0082@¢\u0006\u0002\u0010KJ\u0016\u0010L\u001a\u00020#2\u0006\u0010)\u001a\u00020MH\u0082@¢\u0006\u0002\u0010NJ\b\u0010O\u001a\u00020#H\u0002J\u0016\u0010P\u001a\u00020Q2\u0006\u0010$\u001a\u00020RH\u0082@¢\u0006\u0002\u0010SJ\u0016\u0010T\u001a\u00020U2\u0006\u0010$\u001a\u00020RH\u0082@¢\u0006\u0002\u0010SJ\u0016\u0010V\u001a\u00020#2\u0006\u0010)\u001a\u00020WH\u0082@¢\u0006\u0002\u0010XJ\u0018\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u001e2\u0006\u0010\\\u001a\u00020\u001eH\u0002J\u0010\u0010]\u001a\u00020Z2\u0006\u0010[\u001a\u00020\u001eH\u0002J\u0010\u0010^\u001a\u00020Z2\u0006\u0010_\u001a\u00020\u001eH\u0002J\u0010\u0010`\u001a\u0004\u0018\u00010\u001e*\u0004\u0018\u00010aH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e@BX\u0080\u000e¢\u0006\b\n\u0000\u001a\u0004\b \u0010!¨\u0006e"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler;", C4Constants.LogDomain.DEFAULT, "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "oidcHandler", "Lcom/disney/id/android/core/oidc/OIDCHandler;", "session", "Lcom/disney/id/android/session/Session;", "identityOptions", "Lcom/disney/id/android/core/configuration/IdentityOptions;", "siteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "recaptchaProvider", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "sessionProviderHolder", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "invisibleChallengeSolver", "Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver;", "isFlowClosed", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "<init>", "(Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lcom/disney/id/android/core/oidc/OIDCHandler;Lcom/disney/id/android/session/Session;Lcom/disney/id/android/core/configuration/IdentityOptions;Lcom/disney/id/android/core/scalp/SiteConfigController;Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;Lcom/disney/id/android/core/session/SessionProviderHolder;Lcom/disney/id/android/uxproxy/InvisibleChallengeSolver;Lkotlin/jvm/functions/Function0;)V", "pendingOIDCCompletion", "Lcom/disney/id/android/core/oidc/PendingOIDCCompletion;", "value", C4Constants.LogDomain.DEFAULT, "ssoIdToken", "getSsoIdToken$IdentitySDK_release", "()Ljava/lang/String;", "execute", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult;", "action", "Lcom/disney/id/android/uxproxy/SemanticAction;", "execute$IdentitySDK_release", "(Lcom/disney/id/android/uxproxy/SemanticAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleExchangeCredentialsForToken", "payload", "Lcom/disney/id/android/uxproxy/ExchangeCredentialsPayload;", "(Lcom/disney/id/android/uxproxy/ExchangeCredentialsPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRegister", "Lcom/disney/id/android/uxproxy/RegisterPayload;", "(Lcom/disney/id/android/uxproxy/RegisterPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleExecuteInvisibleChallenge", "Lcom/disney/id/android/uxproxy/InvisibleChallengePayload;", "(Lcom/disney/id/android/uxproxy/InvisibleChallengePayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePowChallenge", "envelope", "Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;", "(Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "powFailureTelemetry", "Lkotlin/Pair;", UXProxyConstants.Telemetry.REASON_KEY, "Lcom/disney/id/android/uxproxy/InvisibleChallengeResult$Reason;", "powTelemetryInfo", "outcome", "entries", C4Constants.LogDomain.DEFAULT, "attempts", C4Constants.LogDomain.DEFAULT, "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Long;)Ljava/lang/String;", "handleFinishAuthorize", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRedeemAuthenticatedOtp", "Lcom/disney/id/android/uxproxy/RedeemAuthenticatedOtpPayload;", "(Lcom/disney/id/android/uxproxy/RedeemAuthenticatedOtpPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRedeemUnauthenticatedOtp", "Lcom/disney/id/android/uxproxy/RedeemUnauthenticatedOtpPayload;", "(Lcom/disney/id/android/uxproxy/RedeemUnauthenticatedOtpPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleRedeemSmsOtpForVerifyMobile", "Lcom/disney/id/android/uxproxy/RedeemSmsOtpForVerifyMobilePayload;", "(Lcom/disney/id/android/uxproxy/RedeemSmsOtpForVerifyMobilePayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handlePerformRecaptchaChallenge", "Lcom/disney/id/android/uxproxy/PerformRecaptchaChallengePayload;", "(Lcom/disney/id/android/uxproxy/PerformRecaptchaChallengePayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recaptchaTokenFailureResult", "resolveRecaptcha", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution;", "Lcom/google/android/recaptcha/RecaptchaAction;", "(Lcom/google/android/recaptcha/RecaptchaAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getRecaptchaToken", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult;", "handleUpdatePassword", "Lcom/disney/id/android/uxproxy/UpdatePasswordPayload;", "(Lcom/disney/id/android/uxproxy/UpdatePasswordPayload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleLoginPersistenceFailure", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Failure;", LightboxActivity.ACTION_NAME_EXTRA, "infoCode", "closedFlowFailure", "missingRequiredStateFailure", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "responseBodyError", "Lcom/disney/id/android/error/InternalSDKError;", "Companion", "RecaptchaResolution", "SemanticActionResult", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nSemanticActionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticActionHandler.kt\ncom/disney/id/android/uxproxy/SemanticActionHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1167:1\n1#2:1168\n*E\n"})
public final class SemanticActionHandler {

    @NotNull
    private static final String FLOW_CLOSED_SUFFIX = " — flow closed by done()";

    @NotNull
    private static final String INFO_FAILED_TO_PERSIST_AUTHENTICATED_OTP_DATA = "error(failedToPersistAuthenticatedOTPData)";

    @NotNull
    private static final String INFO_FAILED_TO_PERSIST_SESSION_DATA = "error(failedToPersistSessionData)";

    @NotNull
    private static final String INFO_RECAPTCHA_DISABLED = "recaptcha(disabled)";

    @NotNull
    private static final String INFO_RECAPTCHA_DISABLED_NO_SESSION_PROVIDER = "recaptcha(disabledNoSessionProvider)";

    @NotNull
    private static final String INFO_RECAPTCHA_MISSING_ACTION_NAME = "error(missingRecaptchaActionName)";

    @NotNull
    private static final String INFO_RECAPTCHA_UNAVAILABLE_FOR_CHALLENGE = "error(recaptchaUnavailableForChallenge)";

    @NotNull
    private static final String POW_OUTCOME_CANCELLED = "cancelled";

    @NotNull
    private static final String POW_OUTCOME_FAILED = "failed";

    @NotNull
    private static final String POW_OUTCOME_SUCCESS = "success";

    @NotNull
    private static final String POW_OUTCOME_TIMED_OUT = "timedOut";

    @NotNull
    private static final String POW_REASON_INVALID_CHALLENGE = "invalidChallenge";

    @NotNull
    private static final String POW_REASON_NOT_SUPPORTED = "algorithmNotSupported";

    @NotNull
    private static final String TAG = "SemanticActionHandler";

    @NotNull
    private final IdentityOptions identityOptions;

    @NotNull
    private final InvisibleChallengeSolver invisibleChallengeSolver;

    @NotNull
    private final Function0<Boolean> isFlowClosed;

    @NotNull
    private final OIDCHandler oidcHandler;

    @Nullable
    private PendingOIDCCompletion pendingOIDCCompletion;

    @NotNull
    private final RecaptchaProvider recaptchaProvider;

    @NotNull
    private final Session session;

    @NotNull
    private final SessionProviderHolder sessionProviderHolder;

    @NotNull
    private final SiteConfigController siteConfigController;

    @Nullable
    private String ssoIdToken;

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final Telemetry telemetry;

    @NotNull
    private final TelemetryEventKey telemetryEventKey;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0000¢\u0006\u0002\b\u001bJ(\u0010\u001c\u001a\u0004\u0018\u00010\u001d2\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0002J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010!\u001a\u00020\"H\u0002J\u0016\u0010#\u001a\u0004\u0018\u00010\u0005*\u00020\u001a2\u0006\u0010$\u001a\u00020\u0005H\u0002J\u001b\u0010%\u001a\u0004\u0018\u00010&*\u00020\u001a2\u0006\u0010$\u001a\u00020\u0005H\u0002¢\u0006\u0002\u0010'J<\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00182\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "INFO_RECAPTCHA_DISABLED", "INFO_RECAPTCHA_DISABLED_NO_SESSION_PROVIDER", "INFO_RECAPTCHA_MISSING_ACTION_NAME", "INFO_RECAPTCHA_UNAVAILABLE_FOR_CHALLENGE", "INFO_FAILED_TO_PERSIST_SESSION_DATA", "INFO_FAILED_TO_PERSIST_AUTHENTICATED_OTP_DATA", "FLOW_CLOSED_SUFFIX", "POW_OUTCOME_SUCCESS", "POW_OUTCOME_FAILED", "POW_OUTCOME_CANCELLED", "POW_OUTCOME_TIMED_OUT", "POW_REASON_NOT_SUPPORTED", "POW_REASON_INVALID_CHALLENGE", "parse", "Lcom/disney/id/android/uxproxy/SemanticAction;", "dslAction", "Lcom/disney/id/android/uxproxy/DSLSemanticAction;", "userData", C4Constants.LogDomain.DEFAULT, "rawParams", "Lcom/google/gson/JsonObject;", "parse$IdentitySDK_release", "parseInvisibleChallengePayload", "Lcom/disney/id/android/uxproxy/InvisibleChallengePayload;", UXProxyConstants.FlowControl.PARAMS_KEY, "parsePowChallengeEnvelope", "Lcom/disney/id/android/uxproxy/PowChallengeEnvelope;", "challengeElement", "Lcom/google/gson/JsonElement;", "stringOrNull", "key", "intOrNull", C4Constants.LogDomain.DEFAULT, "(Lcom/google/gson/JsonObject;Ljava/lang/String;)Ljava/lang/Integer;", "mergeUserData", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @SourceDebugExtension({"SMAP\nSemanticActionHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SemanticActionHandler.kt\ncom/disney/id/android/uxproxy/SemanticActionHandler$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n*L\n1#1,1167:1\n808#2,11:1168\n808#2,11:1179\n1617#2,9:1190\n1869#2:1199\n1870#2:1201\n1626#2:1202\n1252#2,4:1212\n1563#2:1217\n1634#2,3:1218\n1252#2,4:1223\n1#3:1200\n1#3:1216\n488#4,7:1203\n463#4:1210\n413#4:1211\n463#4:1221\n413#4:1222\n*S KotlinDebug\n*F\n+ 1 SemanticActionHandler.kt\ncom/disney/id/android/uxproxy/SemanticActionHandler$Companion\n*L\n152#1:1168,11\n154#1:1179,11\n154#1:1190,9\n154#1:1199\n154#1:1201\n154#1:1202\n300#1:1212,4\n335#1:1217\n335#1:1218,3\n355#1:1223,4\n154#1:1200\n299#1:1203,7\n300#1:1210\n300#1:1211\n355#1:1221\n355#1:1222\n*E\n"})
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final Integer intOrNull(JsonObject jsonObject, String str) {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isNumber()) {
                    jsonElement = null;
                }
                if (jsonElement != null) {
                    return Integer.valueOf(jsonElement.getAsInt());
                }
            }
            return null;
        }

        private final Map<String, Object> mergeUserData(Map<String, ? extends Object> params, Map<String, ? extends Object> userData) {
            Object obj;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(params.size()));
            Iterator<T> it = params.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof String) {
                    String str = (String) value;
                    if (StringsKt.startsWith$default(str, UXProxyConstants.SemanticAction.PLACEHOLDER_PREFIX, false, 2, (Object) null) && StringsKt.endsWith$default(str, UXProxyConstants.SemanticAction.PLACEHOLDER_SUFFIX, false, 2, (Object) null) && (obj = userData.get(StringsKt.dropLast(StringsKt.drop(str, 2), 2))) != null) {
                        value = obj;
                    }
                }
                linkedHashMap.put(key, value);
            }
            return linkedHashMap;
        }

        public static /* synthetic */ SemanticAction parse$IdentitySDK_release$default(Companion companion, DSLSemanticAction dSLSemanticAction, Map map, JsonObject jsonObject, int i, Object obj) {
            if ((i & 4) != 0) {
                jsonObject = null;
            }
            return companion.parse$IdentitySDK_release(dSLSemanticAction, map, jsonObject);
        }

        private final InvisibleChallengePayload parseInvisibleChallengePayload(Map<String, ? extends Object> params, JsonObject rawParams) {
            PowChallengeEnvelope powChallengeEnvelope;
            JsonElement jsonElement = rawParams != null ? rawParams.get(UXProxyConstants.InvisibleChallenge.CHALLENGE_KEY) : null;
            if (jsonElement == null || jsonElement.isJsonNull()) {
                powChallengeEnvelope = null;
            } else {
                PowChallengeEnvelope powChallengeEnvelope2 = parsePowChallengeEnvelope(jsonElement);
                if (powChallengeEnvelope2 == null) {
                    return null;
                }
                powChallengeEnvelope = powChallengeEnvelope2;
            }
            List listListOf = CollectionsKt.listOf(new String[]{UXProxyConstants.InvisibleChallenge.CHALLENGE_TOKEN_KEY, UXProxyConstants.InvisibleChallenge.CHALLENGE_TYPE_KEY, UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, UXProxyConstants.InvisibleChallenge.CHALLENGE_KEY});
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
                if (!listListOf.contains(entry.getKey())) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry2.getKey(), entry2.getValue().toString());
            }
            Object obj = params.get(UXProxyConstants.InvisibleChallenge.CHALLENGE_TOKEN_KEY);
            String str = obj instanceof String ? (String) obj : null;
            Object obj2 = params.get(UXProxyConstants.InvisibleChallenge.CHALLENGE_TYPE_KEY);
            String str2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = params.get(UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY);
            return new InvisibleChallengePayload(str, str2, obj3 instanceof String ? (String) obj3 : null, powChallengeEnvelope, linkedHashMap2.isEmpty() ? null : linkedHashMap2);
        }

        /* JADX WARN: Code duplicated, block: B:42:0x007a  */
        private final PowChallengeEnvelope parsePowChallengeEnvelope(JsonElement challengeElement) {
            JsonObject asJsonObject;
            JsonElement jsonElement;
            JsonObject asJsonObject2;
            String strStringOrNull;
            JsonElement jsonElement2;
            JsonArray<JsonElement> asJsonArray;
            JsonObject asJsonObject3;
            if (!challengeElement.isJsonObject()) {
                challengeElement = null;
            }
            if (challengeElement != null && (asJsonObject = challengeElement.getAsJsonObject()) != null && (jsonElement = asJsonObject.get(UXProxyConstants.InvisibleChallenge.DETAILS_KEY)) != null) {
                if (!jsonElement.isJsonObject()) {
                    jsonElement = null;
                }
                if (jsonElement != null && (asJsonObject2 = jsonElement.getAsJsonObject()) != null && (strStringOrNull = stringOrNull(asJsonObject, UXProxyConstants.InvisibleChallenge.SIGNATURE_KEY)) != null && (jsonElement2 = asJsonObject2.get(UXProxyConstants.InvisibleChallenge.PROOF_OF_WORK_KEY)) != null) {
                    if (!jsonElement2.isJsonArray()) {
                        jsonElement2 = null;
                    }
                    if (jsonElement2 != null && (asJsonArray = jsonElement2.getAsJsonArray()) != null) {
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(asJsonArray, 10));
                        for (JsonElement jsonElement3 : asJsonArray) {
                            if (jsonElement3 == null) {
                                asJsonObject3 = null;
                            } else {
                                if (!jsonElement3.isJsonObject()) {
                                    jsonElement3 = null;
                                }
                                if (jsonElement3 != null) {
                                    asJsonObject3 = jsonElement3.getAsJsonObject();
                                } else {
                                    asJsonObject3 = null;
                                }
                            }
                            arrayList.add(new ProofOfWorkChallenge(asJsonObject3 != null ? SemanticActionHandler.INSTANCE.stringOrNull(asJsonObject3, UXProxyConstants.InvisibleChallenge.ALGORITHM_KEY) : null, asJsonObject3 != null ? SemanticActionHandler.INSTANCE.intOrNull(asJsonObject3, UXProxyConstants.InvisibleChallenge.DIFFICULTY_KEY) : null, asJsonObject3 != null ? SemanticActionHandler.INSTANCE.stringOrNull(asJsonObject3, UXProxyConstants.InvisibleChallenge.CHALLENGE_KEY) : null));
                        }
                        return new PowChallengeEnvelope(asJsonObject2, strStringOrNull, arrayList);
                    }
                }
            }
            return null;
        }

        private final String stringOrNull(JsonObject jsonObject, String str) {
            JsonElement jsonElement = jsonObject.get(str);
            if (jsonElement != null) {
                if (!jsonElement.isJsonPrimitive() || !jsonElement.getAsJsonPrimitive().isString()) {
                    jsonElement = null;
                }
                if (jsonElement != null) {
                    return jsonElement.getAsString();
                }
            }
            return null;
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Nullable
        public final SemanticAction parse$IdentitySDK_release(@NotNull DSLSemanticAction dslAction, @NotNull Map<String, ? extends Object> userData, @Nullable JsonObject rawParams) {
            ArrayList arrayList;
            RegisterMarketingInput registerMarketingInput;
            PhoneInput phoneInput;
            Intrinsics.checkNotNullParameter(dslAction, "dslAction");
            Intrinsics.checkNotNullParameter(userData, "userData");
            SemanticActionValidator semanticActionValidator = SemanticActionValidator.INSTANCE;
            Map<String, Boolean> map = null;
            ArrayList arrayList2 = null;
            if (semanticActionValidator.validateVersion$IdentitySDK_release(dslAction) != null) {
                return null;
            }
            Map<String, Object> params = dslAction.getParams();
            if (params == null) {
                params = MapsKt.emptyMap();
            }
            Map<String, Object> mapMergeUserData = mergeUserData(params, userData);
            String type = dslAction.getType();
            int iHashCode = type.hashCode();
            String str = C4Constants.LogDomain.DEFAULT;
            switch (iHashCode) {
                case -2114476488:
                    if (type.equals(UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP)) {
                        Object obj = mapMergeUserData.get("otpCode");
                        String str2 = obj instanceof String ? (String) obj : null;
                        Object obj2 = mapMergeUserData.get("deliveryMethod");
                        String str3 = obj2 instanceof String ? (String) obj2 : null;
                        Object obj3 = mapMergeUserData.get(UXProxyConstants.Telemetry.REASON_KEY);
                        String str4 = obj3 instanceof String ? (String) obj3 : null;
                        if (str2 == null || str3 == null || str4 == null) {
                            return null;
                        }
                        return new SemanticAction.RedeemAuthenticatedOtp(new RedeemAuthenticatedOtpPayload(str2, str3, str4));
                    }
                    break;
                case -1801820503:
                    if (type.equals(UXProxyConstants.SemanticAction.EXCHANGE_CREDENTIALS_FOR_TOKEN)) {
                        Object obj4 = mapMergeUserData.get(IdentityBiometricSupport.LOGIN_VALUE);
                        String str5 = obj4 instanceof String ? (String) obj4 : null;
                        Object obj5 = mapMergeUserData.get("password");
                        String str6 = obj5 instanceof String ? (String) obj5 : null;
                        if (!semanticActionValidator.validateEmailAndPassword$IdentitySDK_release(str5, str6, dslAction.getType())) {
                            return null;
                        }
                        Object obj6 = mapMergeUserData.get("rememberMe");
                        Boolean bool = obj6 instanceof Boolean ? (Boolean) obj6 : null;
                        if (mapMergeUserData.containsKey("metadata")) {
                            Object obj7 = mapMergeUserData.get("metadata");
                            Map<String, Boolean> mapValidateMetadataMap$IdentitySDK_release = semanticActionValidator.validateMetadataMap$IdentitySDK_release(obj7);
                            if (obj7 != null && mapValidateMetadataMap$IdentitySDK_release == null) {
                                return null;
                            }
                            map = mapValidateMetadataMap$IdentitySDK_release;
                        }
                        if (str5 == null) {
                            str5 = C4Constants.LogDomain.DEFAULT;
                        }
                        if (str6 != null) {
                            str = str6;
                        }
                        return new SemanticAction.ExchangeCredentialsForToken(new ExchangeCredentialsPayload(str5, str, bool, map));
                    }
                    break;
                case -690213213:
                    if (type.equals("register")) {
                        Object obj8 = mapMergeUserData.get(SensitiveDataObfuscator.SharedKeys.EMAIL);
                        String str7 = obj8 instanceof String ? (String) obj8 : null;
                        Object obj9 = mapMergeUserData.get("password");
                        String str8 = obj9 instanceof String ? (String) obj9 : null;
                        if (!semanticActionValidator.validateRegisterParams$IdentitySDK_release(str7, str8, dslAction.getType())) {
                            return null;
                        }
                        Object obj10 = mapMergeUserData.get("legalAssertions");
                        List list = obj10 instanceof List ? (List) obj10 : null;
                        if (list != null) {
                            arrayList = new ArrayList();
                            for (Object obj11 : list) {
                                if (obj11 instanceof String) {
                                    arrayList.add(obj11);
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        Object obj12 = mapMergeUserData.get("marketing");
                        List list2 = obj12 instanceof List ? (List) obj12 : null;
                        if (list2 != null) {
                            ArrayList<Map> arrayList3 = new ArrayList();
                            for (Object obj13 : list2) {
                                if (obj13 instanceof Map) {
                                    arrayList3.add(obj13);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList();
                            for (Map map2 : arrayList3) {
                                Object obj14 = map2.get(SensitiveDataObfuscator.SharedKeys.CODE);
                                String str9 = obj14 instanceof String ? (String) obj14 : null;
                                Object obj15 = map2.get("textID");
                                String str10 = obj15 instanceof String ? (String) obj15 : null;
                                Object obj16 = map2.get("subscribed");
                                Boolean bool2 = obj16 instanceof Boolean ? (Boolean) obj16 : null;
                                SemanticActionValidator semanticActionValidator2 = SemanticActionValidator.INSTANCE;
                                if (semanticActionValidator2.validateMarketingCode$IdentitySDK_release(str9) && semanticActionValidator2.validateMarketingTextID$IdentitySDK_release(str10) && semanticActionValidator2.validateMarketingSubscribed$IdentitySDK_release(bool2)) {
                                    if (str9 == null) {
                                        str9 = C4Constants.LogDomain.DEFAULT;
                                    }
                                    if (str10 == null) {
                                        str10 = C4Constants.LogDomain.DEFAULT;
                                    }
                                    registerMarketingInput = new RegisterMarketingInput(str9, str10, bool2 != null ? bool2.booleanValue() : false);
                                } else {
                                    registerMarketingInput = null;
                                }
                                if (registerMarketingInput != null) {
                                    arrayList4.add(registerMarketingInput);
                                }
                            }
                            arrayList2 = arrayList4;
                        }
                        if (str7 == null) {
                            str7 = C4Constants.LogDomain.DEFAULT;
                        }
                        if (str8 != null) {
                            str = str8;
                        }
                        return new SemanticAction.Register(new RegisterPayload(str7, str, arrayList, arrayList2));
                    }
                    break;
                case -633636739:
                    if (type.equals(UXProxyConstants.SemanticAction.PERFORM_RECAPTCHA_CHALLENGE)) {
                        Object obj17 = mapMergeUserData.get(LightboxActivity.ACTION_NAME_EXTRA);
                        return new SemanticAction.PerformRecaptchaChallenge(new PerformRecaptchaChallengePayload(obj17 instanceof String ? (String) obj17 : null));
                    }
                    break;
                case 92672150:
                    if (type.equals(UXProxyConstants.SemanticAction.FINISH_AUTHORIZE)) {
                        return SemanticAction.FinishAuthorize.INSTANCE;
                    }
                    break;
                case 842780555:
                    if (type.equals(UXProxyConstants.SemanticAction.EXECUTE_INVISIBLE_CHALLENGE)) {
                        InvisibleChallengePayload invisibleChallengePayload = parseInvisibleChallengePayload(mapMergeUserData, rawParams);
                        if (invisibleChallengePayload != null) {
                            return new SemanticAction.ExecuteInvisibleChallenge(invisibleChallengePayload);
                        }
                        Stumper.Companion.e$default(Stumper.INSTANCE, SemanticActionHandler.TAG, UXProxyConstants.SemanticAction.MISSING_PARAMETERS_PREFIX + dslAction.getType(), null, null, 12, null);
                        return null;
                    }
                    break;
                case 866575313:
                    if (type.equals(UXProxyConstants.SemanticAction.REDEEM_UNAUTHENTICATED_OTP)) {
                        Object obj18 = mapMergeUserData.get(SensitiveDataObfuscator.SharedKeys.EMAIL);
                        String str11 = obj18 instanceof String ? (String) obj18 : null;
                        Object obj19 = mapMergeUserData.get("mobileE164");
                        String str12 = obj19 instanceof String ? (String) obj19 : null;
                        Object obj20 = mapMergeUserData.get("phone");
                        Map map3 = obj20 instanceof Map ? (Map) obj20 : null;
                        if (map3 != null) {
                            Object obj21 = map3.get("internationalPrefix");
                            Number number = obj21 instanceof Number ? (Number) obj21 : null;
                            Integer numValueOf = number != null ? Integer.valueOf(number.intValue()) : null;
                            Object obj22 = map3.get("number");
                            String str13 = obj22 instanceof String ? (String) obj22 : null;
                            Object obj23 = map3.get("countryCode");
                            String str14 = obj23 instanceof String ? (String) obj23 : null;
                            if (numValueOf == null || str13 == null || str14 == null) {
                                return null;
                            }
                            phoneInput = new PhoneInput(numValueOf.intValue(), str13, str14);
                        } else {
                            phoneInput = null;
                        }
                        if (str11 == null && phoneInput == null && str12 == null) {
                            return null;
                        }
                        Object obj24 = mapMergeUserData.get("otpCode");
                        String str15 = obj24 instanceof String ? (String) obj24 : null;
                        Object obj25 = mapMergeUserData.get("deliveryMethod");
                        String str16 = obj25 instanceof String ? (String) obj25 : null;
                        Object obj26 = mapMergeUserData.get(UXProxyConstants.Telemetry.REASON_KEY);
                        String str17 = obj26 instanceof String ? (String) obj26 : null;
                        if (str15 == null || str16 == null || str17 == null) {
                            return null;
                        }
                        return new SemanticAction.RedeemUnauthenticatedOtp(new RedeemUnauthenticatedOtpPayload(str11, phoneInput, str12, str15, str16, str17));
                    }
                    break;
                case 1846973494:
                    if (type.equals(UXProxyConstants.SemanticAction.REDEEM_SMS_OTP_FOR_VERIFY_MOBILE)) {
                        Object obj27 = mapMergeUserData.get("mobileNumber");
                        String str18 = obj27 instanceof String ? (String) obj27 : null;
                        Object obj28 = mapMergeUserData.get("countryCode");
                        String str19 = obj28 instanceof String ? (String) obj28 : null;
                        Object obj29 = mapMergeUserData.get("otpCode");
                        String str20 = obj29 instanceof String ? (String) obj29 : null;
                        if (str18 == null || str19 == null || str20 == null) {
                            return null;
                        }
                        Object obj30 = mapMergeUserData.get("internationalPrefix");
                        Integer numValueOf2 = obj30 instanceof Number ? Integer.valueOf(((Number) obj30).intValue()) : obj30 instanceof String ? StringsKt.toIntOrNull((String) obj30) : null;
                        if (numValueOf2 == null) {
                            return null;
                        }
                        return new SemanticAction.RedeemSmsOtpForVerifyMobile(new RedeemSmsOtpForVerifyMobilePayload(str18, str19, numValueOf2.intValue(), str20));
                    }
                    break;
                case 2087157380:
                    if (type.equals(UXProxyConstants.SemanticAction.UPDATE_PASSWORD)) {
                        Object obj31 = mapMergeUserData.get("newPassword");
                        String str21 = obj31 instanceof String ? (String) obj31 : null;
                        if (str21 == null) {
                            return null;
                        }
                        return new SemanticAction.UpdatePassword(new UpdatePasswordPayload(str21));
                    }
                    break;
            }
            semanticActionValidator.validateActionType$IdentitySDK_release(dslAction.getType());
            return null;
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Proceed", "Fail", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution$Fail;", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution$Proceed;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    private static abstract class RecaptchaResolution {

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution$Fail;", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution;", "failure", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Failure;", "<init>", "(Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Failure;)V", "getFailure", "()Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Failure;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", C4Constants.LogDomain.DEFAULT, "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Fail extends RecaptchaResolution {
            public static final int $stable = 0;

            @NotNull
            private final SemanticActionResult.Failure failure;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Fail(@NotNull SemanticActionResult.Failure failure) {
                super(null);
                Intrinsics.checkNotNullParameter(failure, "failure");
                this.failure = failure;
            }

            public static /* synthetic */ Fail copy$default(Fail fail, SemanticActionResult.Failure failure, int i, Object obj) {
                if ((i & 1) != 0) {
                    failure = fail.failure;
                }
                return fail.copy(failure);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final SemanticActionResult.Failure getFailure() {
                return this.failure;
            }

            @NotNull
            public final Fail copy(@NotNull SemanticActionResult.Failure failure) {
                Intrinsics.checkNotNullParameter(failure, "failure");
                return new Fail(failure);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Fail) && Intrinsics.areEqual(this.failure, ((Fail) other).failure);
            }

            @NotNull
            public final SemanticActionResult.Failure getFailure() {
                return this.failure;
            }

            public int hashCode() {
                return this.failure.hashCode();
            }

            @NotNull
            public String toString() {
                return "Fail(failure=" + this.failure + ")";
            }
        }

        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000b\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0015\u0010\t\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution$Proceed;", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$RecaptchaResolution;", "recaptchaToken", C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/lang/String;)V", "getRecaptchaToken", "()Ljava/lang/String;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Proceed extends RecaptchaResolution {
            public static final int $stable = 0;

            @Nullable
            private final String recaptchaToken;

            /* JADX WARN: Illegal instructions before constructor call */
            public Proceed() {
                String str = null;
                this(str, 1, str);
            }

            public static /* synthetic */ Proceed copy$default(Proceed proceed, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = proceed.recaptchaToken;
                }
                return proceed.copy(str);
            }

            @Nullable
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final String getRecaptchaToken() {
                return this.recaptchaToken;
            }

            @NotNull
            public final Proceed copy(@Nullable String recaptchaToken) {
                return new Proceed(recaptchaToken);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Proceed) && Intrinsics.areEqual(this.recaptchaToken, ((Proceed) other).recaptchaToken);
            }

            @Nullable
            public final String getRecaptchaToken() {
                return this.recaptchaToken;
            }

            public int hashCode() {
                String str = this.recaptchaToken;
                if (str == null) {
                    return 0;
                }
                return str.hashCode();
            }

            @NotNull
            public String toString() {
                return "Proceed(recaptchaToken=" + this.recaptchaToken + ")";
            }

            public Proceed(@Nullable String str) {
                super(null);
                this.recaptchaToken = str;
            }

            public /* synthetic */ Proceed(String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this((i & 1) != 0 ? null : str);
            }
        }

        public /* synthetic */ RecaptchaResolution(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private RecaptchaResolution() {
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b1\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "Success", "Failure", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Failure;", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Success;", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static abstract class SemanticActionResult {
        public static final int $stable = 0;

        @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J+\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Failure;", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult;", "error", "Lcom/disney/id/android/error/InternalSDKError;", "responseErrorCode", C4Constants.LogDomain.DEFAULT, "developerMessage", "<init>", "(Lcom/disney/id/android/error/InternalSDKError;Ljava/lang/String;Ljava/lang/String;)V", "getError", "()Lcom/disney/id/android/error/InternalSDKError;", "getResponseErrorCode", "()Ljava/lang/String;", "getDeveloperMessage", "component1", "component2", "component3", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Failure extends SemanticActionResult {
            public static final int $stable = 0;

            @Nullable
            private final String developerMessage;

            @NotNull
            private final InternalSDKError error;

            @Nullable
            private final String responseErrorCode;

            public /* synthetic */ Failure(InternalSDKError internalSDKError, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(internalSDKError, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : str2);
            }

            public static /* synthetic */ Failure copy$default(Failure failure, InternalSDKError internalSDKError, String str, String str2, int i, Object obj) {
                if ((i & 1) != 0) {
                    internalSDKError = failure.error;
                }
                if ((i & 2) != 0) {
                    str = failure.responseErrorCode;
                }
                if ((i & 4) != 0) {
                    str2 = failure.developerMessage;
                }
                return failure.copy(internalSDKError, str, str2);
            }

            @NotNull
            /* JADX INFO: renamed from: component1, reason: from getter */
            public final InternalSDKError getError() {
                return this.error;
            }

            @Nullable
            /* JADX INFO: renamed from: component2, reason: from getter */
            public final String getResponseErrorCode() {
                return this.responseErrorCode;
            }

            @Nullable
            /* JADX INFO: renamed from: component3, reason: from getter */
            public final String getDeveloperMessage() {
                return this.developerMessage;
            }

            @NotNull
            public final Failure copy(@NotNull InternalSDKError error, @Nullable String responseErrorCode, @Nullable String developerMessage) {
                Intrinsics.checkNotNullParameter(error, "error");
                return new Failure(error, responseErrorCode, developerMessage);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof Failure)) {
                    return false;
                }
                Failure failure = (Failure) other;
                return Intrinsics.areEqual(this.error, failure.error) && Intrinsics.areEqual(this.responseErrorCode, failure.responseErrorCode) && Intrinsics.areEqual(this.developerMessage, failure.developerMessage);
            }

            @Nullable
            public final String getDeveloperMessage() {
                return this.developerMessage;
            }

            @NotNull
            public final InternalSDKError getError() {
                return this.error;
            }

            @Nullable
            public final String getResponseErrorCode() {
                return this.responseErrorCode;
            }

            public int hashCode() {
                int iHashCode = this.error.hashCode() * 31;
                String str = this.responseErrorCode;
                int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
                String str2 = this.developerMessage;
                return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
            }

            @NotNull
            public String toString() {
                return "Failure(error=" + this.error + ", responseErrorCode=" + this.responseErrorCode + ", developerMessage=" + this.developerMessage + ")";
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Failure(@NotNull InternalSDKError internalSDKError, @Nullable String str, @Nullable String str2) {
                super(null);
                Intrinsics.checkNotNullParameter(internalSDKError, "error");
                this.error = internalSDKError;
                this.responseErrorCode = str;
                this.developerMessage = str2;
            }
        }

        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u001f\u0010\n\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0004HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult$Success;", "Lcom/disney/id/android/uxproxy/SemanticActionHandler$SemanticActionResult;", "data", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "<init>", "(Ljava/util/Map;)V", "getData", "()Ljava/util/Map;", "component1", "copy", "equals", C4Constants.LogDomain.DEFAULT, "other", C4Constants.LogDomain.DEFAULT, "hashCode", C4Constants.LogDomain.DEFAULT, "toString", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
        public static final /* data */ class Success extends SemanticActionResult {
            public static final int $stable = 8;

            @NotNull
            private final Map<String, String> data;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Success(@NotNull Map<String, String> map) {
                super(null);
                Intrinsics.checkNotNullParameter(map, "data");
                this.data = map;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static /* synthetic */ Success copy$default(Success success, Map map, int i, Object obj) {
                if ((i & 1) != 0) {
                    map = success.data;
                }
                return success.copy(map);
            }

            @NotNull
            public final Map<String, String> component1() {
                return this.data;
            }

            @NotNull
            public final Success copy(@NotNull Map<String, String> data) {
                Intrinsics.checkNotNullParameter(data, "data");
                return new Success(data);
            }

            public boolean equals(@Nullable Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof Success) && Intrinsics.areEqual(this.data, ((Success) other).data);
            }

            @NotNull
            public final Map<String, String> getData() {
                return this.data;
            }

            public int hashCode() {
                return this.data.hashCode();
            }

            @NotNull
            public String toString() {
                return "Success(data=" + this.data + ")";
            }
        }

        public /* synthetic */ SemanticActionResult(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private SemanticActionResult() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InvisibleChallengeResult.Reason.values().length];
            try {
                iArr[InvisibleChallengeResult.Reason.TIMED_OUT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[InvisibleChallengeResult.Reason.ALGORITHM_NOT_SUPPORTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[InvisibleChallengeResult.Reason.INVALID_CHALLENGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handleExchangeCredentialsForToken$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0, 0, 1, 1, 1}, l = {391, 396}, m = "handleExchangeCredentialsForToken", n = {"payload", "metadata", "payload", "metadata", "recaptcha"}, s = {"L$0", "L$1", "L$0", "L$1", "L$2"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handleExchangeCredentialsForToken(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handleFinishAuthorize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0, 1, 1, 1, 2, 2, 2, 2}, l = {646, 678, 716}, m = "handleFinishAuthorize", n = {"pending", "pending", "finishResult", "authCode", "pending", "finishResult", "authCode", "tokenResult"}, s = {"L$0", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
    static final class C01731 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;
        /* synthetic */ Object result;

        C01731(Continuation<? super C01731> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handleFinishAuthorize(this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handlePerformRecaptchaChallenge$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0, 0}, l = {928}, m = "handlePerformRecaptchaChallenge", n = {"payload", LightboxActivity.ACTION_NAME_EXTRA}, s = {"L$0", "L$1"})
    static final class C01741 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01741(Continuation<? super C01741> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handlePerformRecaptchaChallenge(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handlePowChallenge$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0, 0, 0}, l = {553}, m = "handlePowChallenge", n = {"envelope", "powEventKey", "entries"}, s = {"L$0", "L$1", "I$0"})
    static final class C01751 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01751(Continuation<? super C01751> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handlePowChallenge(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handleRedeemAuthenticatedOtp$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0, 1, 1}, l = {735, 770}, m = "handleRedeemAuthenticatedOtp", n = {"payload", "payload", "oidcResult"}, s = {"L$0", "L$0", "L$1"})
    static final class C01761 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01761(Continuation<? super C01761> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handleRedeemAuthenticatedOtp(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handleRedeemSmsOtpForVerifyMobile$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0}, l = {856}, m = "handleRedeemSmsOtpForVerifyMobile", n = {"payload"}, s = {"L$0"})
    static final class C01771 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01771(Continuation<? super C01771> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handleRedeemSmsOtpForVerifyMobile(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handleRedeemUnauthenticatedOtp$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0}, l = {789}, m = "handleRedeemUnauthenticatedOtp", n = {"payload"}, s = {"L$0"})
    static final class C01781 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01781(Continuation<? super C01781> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handleRedeemUnauthenticatedOtp(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handleRegister$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0, 1, 1}, l = {458, 463}, m = "handleRegister", n = {"payload", "payload", "recaptcha"}, s = {"L$0", "L$0", "L$1"})
    static final class C01791 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        C01791(Continuation<? super C01791> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handleRegister(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$handleUpdatePassword$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0}, l = {1048}, m = "handleUpdatePassword", n = {"payload"}, s = {"L$0"})
    static final class C01801 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01801(Continuation<? super C01801> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.handleUpdatePassword(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.uxproxy.SemanticActionHandler$resolveRecaptcha$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.uxproxy.SemanticActionHandler", f = "SemanticActionHandler.kt", i = {0}, l = {985}, m = "resolveRecaptcha", n = {"action"}, s = {"L$0"})
    static final class C01811 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C01811(Continuation<? super C01811> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SemanticActionHandler.this.resolveRecaptcha(null, this);
        }
    }

    public SemanticActionHandler(@NotNull Stumper stumper, @NotNull Telemetry telemetry, @NotNull TelemetryEventKey telemetryEventKey, @NotNull OIDCHandler oIDCHandler, @NotNull Session session, @NotNull IdentityOptions identityOptions, @NotNull SiteConfigController siteConfigController, @NotNull RecaptchaProvider recaptchaProvider, @NotNull SessionProviderHolder sessionProviderHolder, @NotNull InvisibleChallengeSolver invisibleChallengeSolver, @NotNull Function0<Boolean> function0) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(telemetryEventKey, "telemetryEventKey");
        Intrinsics.checkNotNullParameter(oIDCHandler, "oidcHandler");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(identityOptions, "identityOptions");
        Intrinsics.checkNotNullParameter(siteConfigController, "siteConfigController");
        Intrinsics.checkNotNullParameter(recaptchaProvider, "recaptchaProvider");
        Intrinsics.checkNotNullParameter(sessionProviderHolder, "sessionProviderHolder");
        Intrinsics.checkNotNullParameter(invisibleChallengeSolver, "invisibleChallengeSolver");
        Intrinsics.checkNotNullParameter(function0, "isFlowClosed");
        this.stumper = stumper;
        this.telemetry = telemetry;
        this.telemetryEventKey = telemetryEventKey;
        this.oidcHandler = oIDCHandler;
        this.session = session;
        this.identityOptions = identityOptions;
        this.siteConfigController = siteConfigController;
        this.recaptchaProvider = recaptchaProvider;
        this.sessionProviderHolder = sessionProviderHolder;
        this.invisibleChallengeSolver = invisibleChallengeSolver;
        this.isFlowClosed = function0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean _init_$lambda$0() {
        return false;
    }

    private final SemanticActionResult.Failure closedFlowFailure(String actionName) {
        String str = actionName + FLOW_CLOSED_SUFFIX;
        Stumper.w$default(this.stumper, TAG, str + ", not completing the login", null, null, 12, null);
        return new SemanticActionResult.Failure(new InternalSDKError.SdkError(str), null, str, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object getRecaptchaToken(RecaptchaAction recaptchaAction, Continuation<? super RecaptchaResult> continuation) {
        String strRecaptchaSiteKey = this.siteConfigController.recaptchaSiteKey();
        if (!this.siteConfigController.isRecaptchaEnabled()) {
            Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, null, null, INFO_RECAPTCHA_DISABLED, null, null, 54, null);
            return RecaptchaResult.NotRequired.INSTANCE;
        }
        if (this.sessionProviderHolder.get() != null) {
            return (strRecaptchaSiteKey == null || strRecaptchaSiteKey.length() == 0) ? new RecaptchaResult.Failure(new InternalSDKError.Invalid("Recaptcha Enabled without site key")) : RecaptchaProvider.execute$default(this.recaptchaProvider, strRecaptchaSiteKey, recaptchaAction, 0L, this.telemetryEventKey, continuation, 4, null);
        }
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, null, null, INFO_RECAPTCHA_DISABLED_NO_SESSION_PROVIDER, null, null, 54, null);
        return RecaptchaResult.NotRequired.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:38:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:40:0x016c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0172  */
    /* JADX WARN: Code duplicated, block: B:44:0x0179  */
    /* JADX WARN: Code duplicated, block: B:46:0x019a  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:38:0x00eb, please report this as an issue */
    public final Object handleExchangeCredentialsForToken(ExchangeCredentialsPayload exchangeCredentialsPayload, Continuation<? super SemanticActionResult> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        Map<String, Boolean> map;
        Object obj;
        ExchangeCredentialsPayload exchangeCredentialsPayload2;
        ExchangeCredentialsPayload exchangeCredentialsPayload3;
        OIDCPartialResult oIDCPartialResult;
        PendingOIDCCompletion pendingCompletion;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i = anonymousClass1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj2 = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj2);
            Stumper.d$default(this.stumper, TAG, "Executing exchangeCredentialsForToken (steps 1-3: authorize → login → migrateToken)", null, null, 12, null);
            Map mapCreateMapBuilder = MapsKt.createMapBuilder();
            Map<String, Boolean> metadata = exchangeCredentialsPayload.getMetadata();
            if (metadata == null) {
                metadata = MapsKt.emptyMap();
            }
            mapCreateMapBuilder.putAll(metadata);
            Boolean rememberMe = exchangeCredentialsPayload.getRememberMe();
            if (rememberMe != null) {
                mapCreateMapBuilder.put("rememberMe", Boxing.boxBoolean(rememberMe.booleanValue()));
            }
            Map<String, Boolean> mapBuild = MapsKt.build(mapCreateMapBuilder);
            if (mapBuild.isEmpty()) {
                mapBuild = null;
            }
            Map<String, Boolean> map2 = mapBuild;
            RecaptchaAction recaptchaAction = RecaptchaAction.LOGIN;
            anonymousClass2.L$0 = exchangeCredentialsPayload;
            anonymousClass2.L$1 = map2;
            anonymousClass2.label = 1;
            Object objResolveRecaptcha = resolveRecaptcha(recaptchaAction, anonymousClass2);
            if (objResolveRecaptcha != coroutine_suspended) {
                map = map2;
                obj = objResolveRecaptcha;
                exchangeCredentialsPayload2 = exchangeCredentialsPayload;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            Map<String, Boolean> map3 = (Map) anonymousClass2.L$1;
            ExchangeCredentialsPayload exchangeCredentialsPayload4 = (ExchangeCredentialsPayload) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj2);
            map = map3;
            obj = obj2;
            exchangeCredentialsPayload2 = exchangeCredentialsPayload4;
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            exchangeCredentialsPayload3 = (ExchangeCredentialsPayload) anonymousClass2.L$0;
            ResultKt.throwOnFailure(obj2);
        }
        oIDCPartialResult = (OIDCPartialResult) obj2;
        if (oIDCPartialResult.getError() != null) {
            pendingCompletion = oIDCPartialResult.getPendingCompletion();
            if (pendingCompletion == null) {
                return missingRequiredStateFailure("exchangeCredentialsForToken:pendingCompletion");
            }
            this.ssoIdToken = pendingCompletion.getSsoIdToken();
            this.session.setSSOIdToken(pendingCompletion.getSsoIdToken());
            if (this.session.persistSSOTokenForBiometrics(exchangeCredentialsPayload3.getLoginValue(), pendingCompletion.getSsoIdToken(), this.telemetryEventKey)) {
                Stumper.d$default(this.stumper, TAG, "exchangeCredentialsForToken - persisted SSO token to secure storage for biometric re-auth", null, null, 12, null);
            } else {
                Stumper.e$default(this.stumper, TAG, "exchangeCredentialsForToken - FAILED to persist SSO token to secure storage", null, null, 12, null);
                Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(failedToPersistSSOTokenToSecureStorage)", null, null, 48, null);
            }
            this.pendingOIDCCompletion = pendingCompletion;
            Stumper.d$default(this.stumper, TAG, "Successfully completed OIDC steps 1-3, awaiting finishAuthorize from Mr. F", null, null, 12, null);
            return new SemanticActionResult.Success(MapsKt.emptyMap());
        }
        Stumper.e$default(this.stumper, TAG, "Failed to exchange credentials (steps 1-3): " + oIDCPartialResult.getError().getCode(), null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Failed to exchange credentials: " + oIDCPartialResult.getError().getCode() + ")", null, null, 48, null);
        return new SemanticActionResult.Failure(oIDCPartialResult.getError(), responseBodyError(oIDCPartialResult.getError()), "exchangeCredentialsForToken failed: " + oIDCPartialResult.getError().getCode());
        RecaptchaResolution recaptchaResolution = (RecaptchaResolution) obj;
        if (!(recaptchaResolution instanceof RecaptchaResolution.Proceed)) {
            if (recaptchaResolution instanceof RecaptchaResolution.Fail) {
                return ((RecaptchaResolution.Fail) recaptchaResolution).getFailure();
            }
            throw new NoWhenBranchMatchedException();
        }
        RecaptchaResolution.Proceed proceed = (RecaptchaResolution.Proceed) recaptchaResolution;
        OIDCHandler oIDCHandler = this.oidcHandler;
        String loginValue = exchangeCredentialsPayload2.getLoginValue();
        String password = exchangeCredentialsPayload2.getPassword();
        TelemetryEventKey telemetryEventKey = this.telemetryEventKey;
        String recaptchaToken = proceed.getRecaptchaToken();
        anonymousClass2.L$0 = exchangeCredentialsPayload2;
        anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(map);
        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(proceed);
        anonymousClass2.label = 2;
        Object objLoginPartial = oIDCHandler.loginPartial(loginValue, password, telemetryEventKey, recaptchaToken, map, anonymousClass2);
        if (objLoginPartial != coroutine_suspended) {
            exchangeCredentialsPayload3 = exchangeCredentialsPayload2;
            obj2 = objLoginPartial;
            oIDCPartialResult = (OIDCPartialResult) obj2;
            if (oIDCPartialResult.getError() != null) {
                pendingCompletion = oIDCPartialResult.getPendingCompletion();
                if (pendingCompletion == null) {
                    return missingRequiredStateFailure("exchangeCredentialsForToken:pendingCompletion");
                }
                this.ssoIdToken = pendingCompletion.getSsoIdToken();
                this.session.setSSOIdToken(pendingCompletion.getSsoIdToken());
                if (this.session.persistSSOTokenForBiometrics(exchangeCredentialsPayload3.getLoginValue(), pendingCompletion.getSsoIdToken(), this.telemetryEventKey)) {
                    Stumper.d$default(this.stumper, TAG, "exchangeCredentialsForToken - persisted SSO token to secure storage for biometric re-auth", null, null, 12, null);
                } else {
                    Stumper.e$default(this.stumper, TAG, "exchangeCredentialsForToken - FAILED to persist SSO token to secure storage", null, null, 12, null);
                    Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(failedToPersistSSOTokenToSecureStorage)", null, null, 48, null);
                }
                this.pendingOIDCCompletion = pendingCompletion;
                Stumper.d$default(this.stumper, TAG, "Successfully completed OIDC steps 1-3, awaiting finishAuthorize from Mr. F", null, null, 12, null);
                return new SemanticActionResult.Success(MapsKt.emptyMap());
            }
            Stumper.e$default(this.stumper, TAG, "Failed to exchange credentials (steps 1-3): " + oIDCPartialResult.getError().getCode(), null, null, 12, null);
            Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Failed to exchange credentials: " + oIDCPartialResult.getError().getCode() + ")", null, null, 48, null);
            return new SemanticActionResult.Failure(oIDCPartialResult.getError(), responseBodyError(oIDCPartialResult.getError()), "exchangeCredentialsForToken failed: " + oIDCPartialResult.getError().getCode());
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object handleExecuteInvisibleChallenge(InvisibleChallengePayload invisibleChallengePayload, Continuation<? super SemanticActionResult> continuation) {
        Stumper.d$default(this.stumper, TAG, "Executing executeInvisibleChallenge", null, null, 12, null);
        return handlePowChallenge(invisibleChallengePayload.getChallenge(), continuation);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:69:0x025c  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object handleFinishAuthorize(Continuation<? super SemanticActionResult> continuation) {
        C01731 c01731;
        PendingOIDCCompletion pendingOIDCCompletion;
        String authCode;
        FinishAuthRequestResult finishAuthRequestResult;
        OIDCResult oIDCResult;
        InternalSDKError error;
        OIDCResult oIDCResult2;
        if (continuation instanceof C01731) {
            c01731 = (C01731) continuation;
            int i = c01731.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01731.label = i - Integer.MIN_VALUE;
            } else {
                c01731 = new C01731(continuation);
            }
        } else {
            c01731 = new C01731(continuation);
        }
        Object obj = c01731.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01731.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            Stumper.d$default(this.stumper, TAG, "Executing finishAuthorize (steps 4-5: finishAuthRequest → tokenExchange)", null, null, 12, null);
            PendingOIDCCompletion pendingOIDCCompletion2 = this.pendingOIDCCompletion;
            if (pendingOIDCCompletion2 == null) {
                Stumper.e$default(this.stumper, TAG, "finishAuthorize called without prior PendingOIDCCompletion — no auth action preceded this", null, null, 12, null);
                Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(noPendingOIDCCompletion)", null, null, 48, null);
                return new SemanticActionResult.Failure(new InternalSDKError.SdkError("finishAuthorize called without prior authentication (no pending OIDC state)"), null, "finishAuthorize called without prior authentication (no pending OIDC state)", 2, null);
            }
            OIDCHandler oIDCHandler = this.oidcHandler;
            TelemetryEventKey telemetryEventKey = this.telemetryEventKey;
            c01731.L$0 = pendingOIDCCompletion2;
            c01731.label = 1;
            Object objPerformFinishAuthRequest = oIDCHandler.performFinishAuthRequest(pendingOIDCCompletion2, telemetryEventKey, c01731);
            if (objPerformFinishAuthRequest != coroutine_suspended) {
                pendingOIDCCompletion = pendingOIDCCompletion2;
                obj = objPerformFinishAuthRequest;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            PendingOIDCCompletion pendingOIDCCompletion3 = (PendingOIDCCompletion) c01731.L$0;
            ResultKt.throwOnFailure(obj);
            pendingOIDCCompletion = pendingOIDCCompletion3;
        } else {
            if (i2 == 2) {
                authCode = (String) c01731.L$2;
                finishAuthRequestResult = (FinishAuthRequestResult) c01731.L$1;
                pendingOIDCCompletion = (PendingOIDCCompletion) c01731.L$0;
                ResultKt.throwOnFailure(obj);
                oIDCResult = (OIDCResult) obj;
                if (oIDCResult.getError() != null && oIDCResult.getToken() != null) {
                    Stumper.d$default(this.stumper, TAG, "finishAuthorize - Step 5 complete: obtained token", null, null, 12, null);
                    this.pendingOIDCCompletion = null;
                    if (((Boolean) this.isFlowClosed.invoke()).booleanValue()) {
                        Session session = this.session;
                        Token token = oIDCResult.getToken();
                        session.revokeRefreshToken(token != null ? token.getRefreshToken$IdentitySDK_release() : null, this.telemetryEventKey, RevokeInfo.ABANDONED_LOGIN);
                        return closedFlowFailure(UXProxyConstants.SemanticAction.FINISH_AUTHORIZE);
                    }
                    Session session2 = this.session;
                    TelemetryEventKey telemetryEventKey2 = this.telemetryEventKey;
                    c01731.L$0 = SpillingKt.nullOutSpilledVariable(pendingOIDCCompletion);
                    c01731.L$1 = SpillingKt.nullOutSpilledVariable(finishAuthRequestResult);
                    c01731.L$2 = SpillingKt.nullOutSpilledVariable(authCode);
                    c01731.L$3 = oIDCResult;
                    c01731.label = 3;
                    Object objStoreSimplifiedLogin = session2.storeSimplifiedLogin(oIDCResult, telemetryEventKey2, c01731);
                    if (objStoreSimplifiedLogin != coroutine_suspended) {
                        oIDCResult2 = oIDCResult;
                        obj = objStoreSimplifiedLogin;
                    }
                    return coroutine_suspended;
                }
                error = oIDCResult.getError();
                if (error == null) {
                    error = new InternalSDKError.SdkError("tokenExchange returned no token");
                }
                Stumper.e$default(this.stumper, TAG, "finishAuthorize - /token failed: " + error.getCode(), null, null, 12, null);
                Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(tokenExchangeFailed:" + error.getCode() + ")", null, null, 48, null);
                this.pendingOIDCCompletion = null;
                return new SemanticActionResult.Failure(error, responseBodyError(error), "tokenExchange failed: " + error.getCode());
            }
            if (i2 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oIDCResult2 = (OIDCResult) c01731.L$3;
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            Stumper.d$default(this.stumper, TAG, "finishAuthorize completed successfully — auth flow is done", null, null, 12, null);
            return new SemanticActionResult.Success(MapsKt.emptyMap());
        }
        Session session3 = this.session;
        Token token2 = oIDCResult2.getToken();
        session3.revokeRefreshToken(token2 != null ? token2.getRefreshToken$IdentitySDK_release() : null, this.telemetryEventKey, RevokeInfo.ABANDONED_LOGIN);
        return handleLoginPersistenceFailure(UXProxyConstants.SemanticAction.FINISH_AUTHORIZE, INFO_FAILED_TO_PERSIST_SESSION_DATA);
        FinishAuthRequestResult finishAuthRequestResult2 = (FinishAuthRequestResult) obj;
        if (finishAuthRequestResult2.getError() != null) {
            Stumper.e$default(this.stumper, TAG, "finishAuthorize - finishAuthRequest failed: " + finishAuthRequestResult2.getError().getCode(), null, null, 12, null);
            Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(finishAuthRequestFailed:" + finishAuthRequestResult2.getError().getCode() + ")", null, null, 48, null);
            this.pendingOIDCCompletion = null;
            return new SemanticActionResult.Failure(finishAuthRequestResult2.getError(), responseBodyError(finishAuthRequestResult2.getError()), "finishAuthRequest failed: " + finishAuthRequestResult2.getError().getCode());
        }
        authCode = finishAuthRequestResult2.getAuthCode();
        if (authCode == null) {
            this.pendingOIDCCompletion = null;
            return missingRequiredStateFailure("finishAuthorize:authCode");
        }
        Stumper.d$default(this.stumper, TAG, "finishAuthorize - Step 4 complete: obtained authCode", null, null, 12, null);
        if (((Boolean) this.isFlowClosed.invoke()).booleanValue()) {
            this.pendingOIDCCompletion = null;
            return closedFlowFailure(UXProxyConstants.SemanticAction.FINISH_AUTHORIZE);
        }
        OIDCHandler oIDCHandler2 = this.oidcHandler;
        TelemetryEventKey telemetryEventKey3 = this.telemetryEventKey;
        c01731.L$0 = SpillingKt.nullOutSpilledVariable(pendingOIDCCompletion);
        c01731.L$1 = SpillingKt.nullOutSpilledVariable(finishAuthRequestResult2);
        c01731.L$2 = SpillingKt.nullOutSpilledVariable(authCode);
        c01731.label = 2;
        Object objPerformTokenExchange = oIDCHandler2.performTokenExchange(authCode, pendingOIDCCompletion, telemetryEventKey3, c01731);
        if (objPerformTokenExchange != coroutine_suspended) {
            finishAuthRequestResult = finishAuthRequestResult2;
            obj = objPerformTokenExchange;
            oIDCResult = (OIDCResult) obj;
            if (oIDCResult.getError() != null) {
            }
            error = oIDCResult.getError();
            if (error == null) {
                error = new InternalSDKError.SdkError("tokenExchange returned no token");
            }
            Stumper.e$default(this.stumper, TAG, "finishAuthorize - /token failed: " + error.getCode(), null, null, 12, null);
            Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(tokenExchangeFailed:" + error.getCode() + ")", null, null, 48, null);
            this.pendingOIDCCompletion = null;
            return new SemanticActionResult.Failure(error, responseBodyError(error), "tokenExchange failed: " + error.getCode());
        }
        return coroutine_suspended;
    }

    private final SemanticActionResult.Failure handleLoginPersistenceFailure(String actionName, String infoCode) {
        Stumper.e$default(this.stumper, TAG, actionName + " — authentication succeeded but login persistence failed (guest fetch, storage write, or session change)", null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_GUEST_HANDLER_ERROR, infoCode, null, null, 48, null);
        return new SemanticActionResult.Failure(new InternalSDKError.SdkError(actionName + ": login persistence failed after successful authentication"), null, actionName + ": storeSimplifiedLogin failed", 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object handlePerformRecaptchaChallenge(PerformRecaptchaChallengePayload performRecaptchaChallengePayload, Continuation<? super SemanticActionResult> continuation) throws NoWhenBranchMatchedException {
        C01741 c01741;
        if (continuation instanceof C01741) {
            c01741 = (C01741) continuation;
            int i = c01741.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01741.label = i - Integer.MIN_VALUE;
            } else {
                c01741 = new C01741(continuation);
            }
        } else {
            c01741 = new C01741(continuation);
        }
        Object recaptchaToken = c01741.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01741.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(recaptchaToken);
            Stumper.d$default(this.stumper, TAG, "Executing performRecaptchaChallenge", null, null, 12, null);
            String actionName = performRecaptchaChallengePayload.getActionName();
            if (actionName == null || StringsKt.isBlank(actionName)) {
                Stumper.e$default(this.stumper, TAG, "performRecaptchaChallenge missing actionName", null, null, 12, null);
                Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, INFO_RECAPTCHA_MISSING_ACTION_NAME, null, null, 48, null);
                return new SemanticActionResult.Failure(new InternalSDKError.Invalid("Missing actionName for performRecaptchaChallenge"), UXProxyConstants.SemanticAction.GENERIC_ERROR_CODE, null, 4, null);
            }
            RecaptchaAction recaptchaActionCustom = RecaptchaAction.Companion.custom(actionName);
            c01741.L$0 = SpillingKt.nullOutSpilledVariable(performRecaptchaChallengePayload);
            c01741.L$1 = SpillingKt.nullOutSpilledVariable(actionName);
            c01741.label = 1;
            recaptchaToken = getRecaptchaToken(recaptchaActionCustom, c01741);
            if (recaptchaToken == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(recaptchaToken);
        }
        RecaptchaResult recaptchaResult = (RecaptchaResult) recaptchaToken;
        if (recaptchaResult instanceof RecaptchaResult.Success) {
            Stumper.d$default(this.stumper, TAG, "performRecaptchaChallenge obtained token", null, null, 12, null);
            return new SemanticActionResult.Success(MapsKt.mapOf(TuplesKt.to(UXProxyConstants.RecaptchaChallenge.RECAPTCHA_TOKEN_RESPONSE_KEY, ((RecaptchaResult.Success) recaptchaResult).getRecaptchaToken())));
        }
        if (recaptchaResult instanceof RecaptchaResult.NotRequired) {
            Stumper.e$default(this.stumper, TAG, "performRecaptchaChallenge dispatched but reCAPTCHA is unavailable", null, null, 12, null);
            Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_RECAPTCHA_ERROR, INFO_RECAPTCHA_UNAVAILABLE_FOR_CHALLENGE, null, null, 48, null);
            return recaptchaTokenFailureResult();
        }
        if (!(recaptchaResult instanceof RecaptchaResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        RecaptchaResult.Failure failure = (RecaptchaResult.Failure) recaptchaResult;
        Stumper.w$default(this.stumper, TAG, "performRecaptchaChallenge failed to generate a token: " + failure.getError(), null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_RECAPTCHA_ERROR, "error(" + InternalSDKErrorKt.telemetryName(failure.getError()) + ")", null, null, 48, null);
        return recaptchaTokenFailureResult();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:31:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:33:0x012b  */
    /* JADX WARN: Code duplicated, block: B:35:0x0130  */
    /* JADX WARN: Code duplicated, block: B:37:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:35:0x0130, please report this as an issue */
    public final Object handlePowChallenge(PowChallengeEnvelope powChallengeEnvelope, Continuation<? super SemanticActionResult> continuation) throws NoWhenBranchMatchedException {
        C01751 c01751;
        TelemetryEventKey telemetryEventKeyStartEvent$default;
        int i;
        InvisibleChallengeResult invisibleChallengeResult;
        TelemetryEventKey telemetryEventKey;
        if (continuation instanceof C01751) {
            c01751 = (C01751) continuation;
            int i2 = c01751.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01751.label = i2 - Integer.MIN_VALUE;
            } else {
                c01751 = new C01751(continuation);
            }
        } else {
            c01751 = new C01751(continuation);
        }
        C01751 c01752 = c01751;
        Object objSolve$default = c01752.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c01752.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objSolve$default);
            if (powChallengeEnvelope == null) {
                Stumper.e$default(this.stumper, TAG, "Missing challenge payload for proof-of-work", null, null, 12, null);
                Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, "error(missingPowChallenge)", null, null, 48, null);
                return new SemanticActionResult.Failure(new InternalSDKError.Invalid("Missing challenge payload for proof-of-work challenge"), null, "Missing challenge payload for proof-of-work challenge", 2, null);
            }
            Stumper.d$default(this.stumper, TAG, "Executing proof-of-work challenge (entries: " + powChallengeEnvelope.getProofOfWork().size() + ")", null, null, 12, null);
            telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, this.telemetryEventKey.getConversationId(), EventAction.EVENT_POW_EXECUTE, null, null, null, false, null, null, 252, null);
            int size = powChallengeEnvelope.getProofOfWork().size();
            try {
                InvisibleChallengeSolver invisibleChallengeSolver = this.invisibleChallengeSolver;
                c01752.L$0 = SpillingKt.nullOutSpilledVariable(powChallengeEnvelope);
                c01752.L$1 = telemetryEventKeyStartEvent$default;
                c01752.I$0 = size;
                c01752.label = 1;
                objSolve$default = InvisibleChallengeSolver.solve$default(invisibleChallengeSolver, powChallengeEnvelope, 0L, c01752, 2, null);
                if (objSolve$default == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = size;
                invisibleChallengeResult = (InvisibleChallengeResult) objSolve$default;
                if (invisibleChallengeResult instanceof InvisibleChallengeResult.Solved) {
                    InvisibleChallengeResult.Solved solved = (InvisibleChallengeResult.Solved) invisibleChallengeResult;
                    Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, powTelemetryInfo$default(this, "success", null, Boxing.boxInt(i), Boxing.boxLong(solved.getAttempts()), 2, null), false, null, 54, null);
                    return new SemanticActionResult.Success(MapsKt.mapOf(TuplesKt.to(UXProxyConstants.InvisibleChallenge.SOLVED_CHALLENGE_RESPONSE_KEY, solved.getEncodedResponse())));
                }
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                if (invisibleChallengeResult instanceof InvisibleChallengeResult.Failed) {
                    throw new NoWhenBranchMatchedException();
                }
                InvisibleChallengeResult.Failed failed = (InvisibleChallengeResult.Failed) invisibleChallengeResult;
                Pair<String, String> pairPowFailureTelemetry = powFailureTelemetry(failed.getReason());
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, powTelemetryInfo((String) pairPowFailureTelemetry.component1(), (String) pairPowFailureTelemetry.component2(), Boxing.boxInt(i), Boxing.boxLong(failed.getAttempts())), false, null, 48, null);
                return new SemanticActionResult.Failure(new InternalSDKError.SdkError("Proof-of-work challenge could not be solved: " + failed.getReason()), null, "Proof-of-work challenge could not be solved: " + failed.getReason(), 2, null);
            } catch (CancellationException e) {
                e = e;
                i = size;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            i = c01752.I$0;
            TelemetryEventKey telemetryEventKey2 = (TelemetryEventKey) c01752.L$1;
            try {
                ResultKt.throwOnFailure(objSolve$default);
                telemetryEventKeyStartEvent$default = telemetryEventKey2;
                try {
                    invisibleChallengeResult = (InvisibleChallengeResult) objSolve$default;
                    if (invisibleChallengeResult instanceof InvisibleChallengeResult.Solved) {
                        InvisibleChallengeResult.Solved solved2 = (InvisibleChallengeResult.Solved) invisibleChallengeResult;
                        Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, powTelemetryInfo$default(this, "success", null, Boxing.boxInt(i), Boxing.boxLong(solved2.getAttempts()), 2, null), false, null, 54, null);
                        return new SemanticActionResult.Success(MapsKt.mapOf(TuplesKt.to(UXProxyConstants.InvisibleChallenge.SOLVED_CHALLENGE_RESPONSE_KEY, solved2.getEncodedResponse())));
                    }
                    telemetryEventKey = telemetryEventKeyStartEvent$default;
                    if (invisibleChallengeResult instanceof InvisibleChallengeResult.Failed) {
                        throw new NoWhenBranchMatchedException();
                    }
                    InvisibleChallengeResult.Failed failed2 = (InvisibleChallengeResult.Failed) invisibleChallengeResult;
                    Pair<String, String> pairPowFailureTelemetry2 = powFailureTelemetry(failed2.getReason());
                    Telemetry.finishEvent$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UXPROXY, powTelemetryInfo((String) pairPowFailureTelemetry2.component1(), (String) pairPowFailureTelemetry2.component2(), Boxing.boxInt(i), Boxing.boxLong(failed2.getAttempts())), false, null, 48, null);
                    return new SemanticActionResult.Failure(new InternalSDKError.SdkError("Proof-of-work challenge could not be solved: " + failed2.getReason()), null, "Proof-of-work challenge could not be solved: " + failed2.getReason(), 2, null);
                } catch (CancellationException e2) {
                    e = e2;
                }
            } catch (CancellationException e3) {
                e = e3;
                telemetryEventKeyStartEvent$default = telemetryEventKey2;
            }
        }
        Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, powTelemetryInfo$default(this, POW_OUTCOME_CANCELLED, null, Boxing.boxInt(i), null, 10, null), false, null, 54, null);
        throw e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x016b  */
    /* JADX WARN: Code duplicated, block: B:44:0x0173  */
    /* JADX WARN: Code duplicated, block: B:47:0x0183  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object handleRedeemAuthenticatedOtp(RedeemAuthenticatedOtpPayload redeemAuthenticatedOtpPayload, Continuation<? super SemanticActionResult> continuation) {
        C01761 c01761;
        RedeemAuthenticatedOtpPayload redeemAuthenticatedOtpPayload2;
        OIDCResult oIDCResult;
        if (continuation instanceof C01761) {
            c01761 = (C01761) continuation;
            int i = c01761.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01761.label = i - Integer.MIN_VALUE;
            } else {
                c01761 = new C01761(continuation);
            }
        } else {
            c01761 = new C01761(continuation);
        }
        C01761 c01762 = c01761;
        Object objRedeemAuthenticatedOtp = c01762.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01762.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRedeemAuthenticatedOtp);
            Stumper.d$default(this.stumper, TAG, "Executing redeemAuthenticatedOtp", null, null, 12, null);
            if (((Boolean) this.isFlowClosed.invoke()).booleanValue()) {
                return closedFlowFailure(UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP);
            }
            OIDCHandler oIDCHandler = this.oidcHandler;
            String otpCode = redeemAuthenticatedOtpPayload.getOtpCode();
            String deliveryMethod = redeemAuthenticatedOtpPayload.getDeliveryMethod();
            String reason = redeemAuthenticatedOtpPayload.getReason();
            IdentityOptions identityOptions = this.identityOptions;
            TelemetryEventKey telemetryEventKey = this.telemetryEventKey;
            c01762.L$0 = SpillingKt.nullOutSpilledVariable(redeemAuthenticatedOtpPayload);
            c01762.label = 1;
            objRedeemAuthenticatedOtp = oIDCHandler.redeemAuthenticatedOtp(otpCode, deliveryMethod, reason, identityOptions, telemetryEventKey, c01762);
            if (objRedeemAuthenticatedOtp != coroutine_suspended) {
                redeemAuthenticatedOtpPayload2 = redeemAuthenticatedOtpPayload;
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            redeemAuthenticatedOtpPayload2 = (RedeemAuthenticatedOtpPayload) c01762.L$0;
            ResultKt.throwOnFailure(objRedeemAuthenticatedOtp);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            oIDCResult = (OIDCResult) c01762.L$1;
            ResultKt.throwOnFailure(objRedeemAuthenticatedOtp);
        }
        if (((Boolean) objRedeemAuthenticatedOtp).booleanValue()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(UXProxyConstants.DataBag.AUTH_HAS_AAL2, UXProxyConstants.FlowControl.TRUE_VALUE);
            Stumper.d$default(this.stumper, TAG, "Successfully redeemed authenticated OTP with AAL2", null, null, 12, null);
            return new SemanticActionResult.Success(linkedHashMap);
        }
        Session session = this.session;
        Token token = oIDCResult.getToken();
        session.revokeRefreshToken(token != null ? token.getRefreshToken$IdentitySDK_release() : null, this.telemetryEventKey, RevokeInfo.ABANDONED_LOGIN);
        return handleLoginPersistenceFailure(UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP, INFO_FAILED_TO_PERSIST_AUTHENTICATED_OTP_DATA);
        OIDCResult oIDCResult2 = (OIDCResult) objRedeemAuthenticatedOtp;
        if (oIDCResult2.getError() != null) {
            Stumper.e$default(this.stumper, TAG, "Failed to redeem authenticated OTP: " + oIDCResult2.getError().getCode(), null, null, 12, null);
            TelemetryEventKey telemetryEventKey2 = this.telemetryEventKey;
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Failed to redeem authenticated OTP: " + oIDCResult2.getError().getCode() + ")", null, null, 48, null);
            return new SemanticActionResult.Failure(oIDCResult2.getError(), responseBodyError(oIDCResult2.getError()), "redeemAuthenticatedOtp failed: " + oIDCResult2.getError().getCode());
        }
        if (((Boolean) this.isFlowClosed.invoke()).booleanValue()) {
            Session session2 = this.session;
            Token token2 = oIDCResult2.getToken();
            session2.revokeRefreshToken(token2 != null ? token2.getRefreshToken$IdentitySDK_release() : null, this.telemetryEventKey, RevokeInfo.ABANDONED_LOGIN);
            return closedFlowFailure(UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP);
        }
        Session session3 = this.session;
        TelemetryEventKey telemetryEventKey3 = this.telemetryEventKey;
        c01762.L$0 = SpillingKt.nullOutSpilledVariable(redeemAuthenticatedOtpPayload2);
        c01762.L$1 = oIDCResult2;
        c01762.label = 2;
        Object objStoreSimplifiedLogin = session3.storeSimplifiedLogin(oIDCResult2, telemetryEventKey3, c01762);
        if (objStoreSimplifiedLogin != coroutine_suspended) {
            oIDCResult = oIDCResult2;
            objRedeemAuthenticatedOtp = objStoreSimplifiedLogin;
            if (((Boolean) objRedeemAuthenticatedOtp).booleanValue()) {
                Session session4 = this.session;
                Token token3 = oIDCResult.getToken();
                session4.revokeRefreshToken(token3 != null ? token3.getRefreshToken$IdentitySDK_release() : null, this.telemetryEventKey, RevokeInfo.ABANDONED_LOGIN);
                return handleLoginPersistenceFailure(UXProxyConstants.SemanticAction.REDEEM_AUTHENTICATED_OTP, INFO_FAILED_TO_PERSIST_AUTHENTICATED_OTP_DATA);
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put(UXProxyConstants.DataBag.AUTH_HAS_AAL2, UXProxyConstants.FlowControl.TRUE_VALUE);
            Stumper.d$default(this.stumper, TAG, "Successfully redeemed authenticated OTP with AAL2", null, null, 12, null);
            return new SemanticActionResult.Success(linkedHashMap2);
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object handleRedeemSmsOtpForVerifyMobile(RedeemSmsOtpForVerifyMobilePayload redeemSmsOtpForVerifyMobilePayload, Continuation<? super SemanticActionResult> continuation) {
        C01771 c01771;
        if (continuation instanceof C01771) {
            c01771 = (C01771) continuation;
            int i = c01771.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01771.label = i - Integer.MIN_VALUE;
            } else {
                c01771 = new C01771(continuation);
            }
        } else {
            c01771 = new C01771(continuation);
        }
        C01771 c01772 = c01771;
        Object objRedeemSmsOtpForVerifyMobile = c01772.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01772.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRedeemSmsOtpForVerifyMobile);
            Stumper.d$default(this.stumper, TAG, "Executing redeemSmsOtpForVerifyMobile", null, null, 12, null);
            OIDCHandler oIDCHandler = this.oidcHandler;
            String mobileNumber = redeemSmsOtpForVerifyMobilePayload.getMobileNumber();
            String countryCode = redeemSmsOtpForVerifyMobilePayload.getCountryCode();
            int internationalPrefix = redeemSmsOtpForVerifyMobilePayload.getInternationalPrefix();
            String otpCode = redeemSmsOtpForVerifyMobilePayload.getOtpCode();
            IdentityOptions identityOptions = this.identityOptions;
            TelemetryEventKey telemetryEventKey = this.telemetryEventKey;
            c01772.L$0 = SpillingKt.nullOutSpilledVariable(redeemSmsOtpForVerifyMobilePayload);
            c01772.label = 1;
            objRedeemSmsOtpForVerifyMobile = oIDCHandler.redeemSmsOtpForVerifyMobile(mobileNumber, countryCode, internationalPrefix, otpCode, identityOptions, telemetryEventKey, c01772);
            if (objRedeemSmsOtpForVerifyMobile == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objRedeemSmsOtpForVerifyMobile);
        }
        OIDCResult oIDCResult = (OIDCResult) objRedeemSmsOtpForVerifyMobile;
        if (oIDCResult.getError() == null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(UXProxyConstants.DataBag.AUTH_HAS_AAL2, UXProxyConstants.FlowControl.TRUE_VALUE);
            Stumper.d$default(this.stumper, TAG, "Successfully redeemed SMS OTP for verify mobile with AAL2", null, null, 12, null);
            return new SemanticActionResult.Success(linkedHashMap);
        }
        Stumper.e$default(this.stumper, TAG, "Failed to redeem SMS OTP for verify mobile: " + oIDCResult.getError().getCode(), null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Failed to redeem SMS OTP for verify mobile: " + oIDCResult.getError().getCode() + ")", null, null, 48, null);
        return new SemanticActionResult.Failure(oIDCResult.getError(), responseBodyError(oIDCResult.getError()), "redeemSmsOtpForVerifyMobile failed: " + oIDCResult.getError().getCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object handleRedeemUnauthenticatedOtp(RedeemUnauthenticatedOtpPayload redeemUnauthenticatedOtpPayload, Continuation<? super SemanticActionResult> continuation) {
        C01781 c01781;
        RedeemUnauthenticatedOtpPayload redeemUnauthenticatedOtpPayload2;
        if (continuation instanceof C01781) {
            c01781 = (C01781) continuation;
            int i = c01781.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01781.label = i - Integer.MIN_VALUE;
            } else {
                c01781 = new C01781(continuation);
            }
        } else {
            c01781 = new C01781(continuation);
        }
        C01781 c01782 = c01781;
        Object objRedeemUnauthenticatedOtpPartial = c01782.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01782.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objRedeemUnauthenticatedOtpPartial);
            Stumper.d$default(this.stumper, TAG, "Executing redeemUnauthenticatedOtp (redeemOTP → authorize → migrateToken)", null, null, 12, null);
            OIDCHandler oIDCHandler = this.oidcHandler;
            String email = redeemUnauthenticatedOtpPayload.getEmail();
            PhoneInput phone = redeemUnauthenticatedOtpPayload.getPhone();
            String mobileE164 = redeemUnauthenticatedOtpPayload.getMobileE164();
            String otpCode = redeemUnauthenticatedOtpPayload.getOtpCode();
            String deliveryMethod = redeemUnauthenticatedOtpPayload.getDeliveryMethod();
            String reason = redeemUnauthenticatedOtpPayload.getReason();
            IdentityOptions identityOptions = this.identityOptions;
            TelemetryEventKey telemetryEventKey = this.telemetryEventKey;
            redeemUnauthenticatedOtpPayload2 = redeemUnauthenticatedOtpPayload;
            c01782.L$0 = redeemUnauthenticatedOtpPayload2;
            c01782.label = 1;
            objRedeemUnauthenticatedOtpPartial = oIDCHandler.redeemUnauthenticatedOtpPartial(email, phone, mobileE164, otpCode, deliveryMethod, reason, identityOptions, telemetryEventKey, c01782);
            if (objRedeemUnauthenticatedOtpPartial == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            RedeemUnauthenticatedOtpPayload redeemUnauthenticatedOtpPayload3 = (RedeemUnauthenticatedOtpPayload) c01782.L$0;
            ResultKt.throwOnFailure(objRedeemUnauthenticatedOtpPartial);
            redeemUnauthenticatedOtpPayload2 = redeemUnauthenticatedOtpPayload3;
        }
        OIDCPartialResult oIDCPartialResult = (OIDCPartialResult) objRedeemUnauthenticatedOtpPartial;
        if (oIDCPartialResult.getError() == null) {
            PendingOIDCCompletion pendingCompletion = oIDCPartialResult.getPendingCompletion();
            if (pendingCompletion == null) {
                return missingRequiredStateFailure("redeemUnauthenticatedOtp:pendingCompletion");
            }
            this.ssoIdToken = pendingCompletion.getSsoIdToken();
            this.session.setSSOIdToken(pendingCompletion.getSsoIdToken());
            String loginValue = redeemUnauthenticatedOtpPayload2.getLoginValue();
            if (loginValue == null || loginValue.length() == 0) {
                Stumper.w$default(this.stumper, TAG, "redeemUnauthenticatedOtp - no loginValue available, skipping biometric SSO token persistence", null, null, 12, null);
            } else if (this.session.persistSSOTokenForBiometrics(loginValue, pendingCompletion.getSsoIdToken(), this.telemetryEventKey)) {
                Stumper.d$default(this.stumper, TAG, "redeemUnauthenticatedOtp - persisted SSO token to secure storage for biometric re-auth", null, null, 12, null);
            } else {
                Stumper.e$default(this.stumper, TAG, "redeemUnauthenticatedOtp - FAILED to persist SSO token to secure storage", null, null, 12, null);
                Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(failedToPersistSSOTokenToSecureStorage)", null, null, 48, null);
            }
            this.pendingOIDCCompletion = pendingCompletion;
            Stumper.d$default(this.stumper, TAG, "Successfully completed unauthenticated OTP partial flow, awaiting finishAuthorize from Mr. F", null, null, 12, null);
            return new SemanticActionResult.Success(MapsKt.emptyMap());
        }
        Stumper.e$default(this.stumper, TAG, "Failed to redeem unauthenticated OTP: " + oIDCPartialResult.getError().getCode(), null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Failed to redeem unauthenticated OTP: " + oIDCPartialResult.getError().getCode() + ")", null, null, 48, null);
        return new SemanticActionResult.Failure(oIDCPartialResult.getError(), responseBodyError(oIDCPartialResult.getError()), "redeemUnauthenticatedOtp failed: " + oIDCPartialResult.getError().getCode());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:29:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:31:0x0104  */
    /* JADX WARN: Code duplicated, block: B:33:0x010a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0112  */
    /* JADX WARN: Code duplicated, block: B:37:0x0133  */
    /* JADX WARN: Code duplicated, block: B:38:0x0143  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00b3, please report this as an issue */
    public final Object handleRegister(RegisterPayload registerPayload, Continuation<? super SemanticActionResult> continuation) throws NoWhenBranchMatchedException {
        C01791 c01791;
        RegisterPayload registerPayload2;
        RegisterPayload registerPayload3;
        OIDCPartialResult oIDCPartialResult;
        PendingOIDCCompletion pendingCompletion;
        if (continuation instanceof C01791) {
            c01791 = (C01791) continuation;
            int i = c01791.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01791.label = i - Integer.MIN_VALUE;
            } else {
                c01791 = new C01791(continuation);
            }
        } else {
            c01791 = new C01791(continuation);
        }
        C01791 c01792 = c01791;
        Object objResolveRecaptcha = c01792.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01792.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objResolveRecaptcha);
            Stumper.d$default(this.stumper, TAG, "Executing register (steps 1-3: authorize → register → migrateToken)", null, null, 12, null);
            RecaptchaAction recaptchaAction = RecaptchaAction.SIGNUP;
            registerPayload2 = registerPayload;
            c01792.L$0 = registerPayload2;
            c01792.label = 1;
            objResolveRecaptcha = resolveRecaptcha(recaptchaAction, c01792);
            if (objResolveRecaptcha != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            registerPayload2 = (RegisterPayload) c01792.L$0;
            ResultKt.throwOnFailure(objResolveRecaptcha);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            registerPayload3 = (RegisterPayload) c01792.L$0;
            ResultKt.throwOnFailure(objResolveRecaptcha);
        }
        oIDCPartialResult = (OIDCPartialResult) objResolveRecaptcha;
        if (oIDCPartialResult.getError() != null) {
            pendingCompletion = oIDCPartialResult.getPendingCompletion();
            if (pendingCompletion == null) {
                return missingRequiredStateFailure("register:pendingCompletion");
            }
            this.ssoIdToken = pendingCompletion.getSsoIdToken();
            this.session.setSSOIdToken(pendingCompletion.getSsoIdToken());
            if (this.session.persistSSOTokenForBiometrics(registerPayload3.getEmail(), pendingCompletion.getSsoIdToken(), this.telemetryEventKey)) {
                Stumper.d$default(this.stumper, TAG, "register - persisted SSO token to secure storage for biometric re-auth", null, null, 12, null);
            } else {
                Stumper.e$default(this.stumper, TAG, "register - FAILED to persist SSO token to secure storage", null, null, 12, null);
                Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(failedToPersistSSOTokenToSecureStorage)", null, null, 48, null);
            }
            this.pendingOIDCCompletion = pendingCompletion;
            Stumper.d$default(this.stumper, TAG, "Successfully completed register steps 1-3, awaiting finishAuthorize from Mr. F", null, null, 12, null);
            return new SemanticActionResult.Success(MapsKt.emptyMap());
        }
        Stumper.e$default(this.stumper, TAG, "Failed to register (steps 1-3): " + oIDCPartialResult.getError().getCode(), null, null, 12, null);
        return new SemanticActionResult.Failure(oIDCPartialResult.getError(), responseBodyError(oIDCPartialResult.getError()), "register failed: " + oIDCPartialResult.getError().getCode());
        RegisterPayload registerPayload4 = registerPayload2;
        RecaptchaResolution recaptchaResolution = (RecaptchaResolution) objResolveRecaptcha;
        if (!(recaptchaResolution instanceof RecaptchaResolution.Proceed)) {
            if (recaptchaResolution instanceof RecaptchaResolution.Fail) {
                return ((RecaptchaResolution.Fail) recaptchaResolution).getFailure();
            }
            throw new NoWhenBranchMatchedException();
        }
        RecaptchaResolution.Proceed proceed = (RecaptchaResolution.Proceed) recaptchaResolution;
        OIDCHandler oIDCHandler = this.oidcHandler;
        String email = registerPayload4.getEmail();
        String password = registerPayload4.getPassword();
        TelemetryEventKey telemetryEventKey = this.telemetryEventKey;
        List<String> legalAssertions = registerPayload4.getLegalAssertions();
        List<RegisterMarketingInput> marketing = registerPayload4.getMarketing();
        String recaptchaToken = proceed.getRecaptchaToken();
        c01792.L$0 = registerPayload4;
        c01792.L$1 = SpillingKt.nullOutSpilledVariable(proceed);
        c01792.label = 2;
        Object objRegisterPartial = oIDCHandler.registerPartial(email, password, telemetryEventKey, legalAssertions, marketing, recaptchaToken, c01792);
        if (objRegisterPartial != coroutine_suspended) {
            registerPayload3 = registerPayload4;
            objResolveRecaptcha = objRegisterPartial;
            oIDCPartialResult = (OIDCPartialResult) objResolveRecaptcha;
            if (oIDCPartialResult.getError() != null) {
                pendingCompletion = oIDCPartialResult.getPendingCompletion();
                if (pendingCompletion == null) {
                    return missingRequiredStateFailure("register:pendingCompletion");
                }
                this.ssoIdToken = pendingCompletion.getSsoIdToken();
                this.session.setSSOIdToken(pendingCompletion.getSsoIdToken());
                if (this.session.persistSSOTokenForBiometrics(registerPayload3.getEmail(), pendingCompletion.getSsoIdToken(), this.telemetryEventKey)) {
                    Stumper.d$default(this.stumper, TAG, "register - persisted SSO token to secure storage for biometric re-auth", null, null, 12, null);
                } else {
                    Stumper.e$default(this.stumper, TAG, "register - FAILED to persist SSO token to secure storage", null, null, 12, null);
                    Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(failedToPersistSSOTokenToSecureStorage)", null, null, 48, null);
                }
                this.pendingOIDCCompletion = pendingCompletion;
                Stumper.d$default(this.stumper, TAG, "Successfully completed register steps 1-3, awaiting finishAuthorize from Mr. F", null, null, 12, null);
                return new SemanticActionResult.Success(MapsKt.emptyMap());
            }
            Stumper.e$default(this.stumper, TAG, "Failed to register (steps 1-3): " + oIDCPartialResult.getError().getCode(), null, null, 12, null);
            return new SemanticActionResult.Failure(oIDCPartialResult.getError(), responseBodyError(oIDCPartialResult.getError()), "register failed: " + oIDCPartialResult.getError().getCode());
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object handleUpdatePassword(UpdatePasswordPayload updatePasswordPayload, Continuation<? super SemanticActionResult> continuation) {
        C01801 c01801;
        if (continuation instanceof C01801) {
            c01801 = (C01801) continuation;
            int i = c01801.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01801.label = i - Integer.MIN_VALUE;
            } else {
                c01801 = new C01801(continuation);
            }
        } else {
            c01801 = new C01801(continuation);
        }
        C01801 c01802 = c01801;
        Object objUpdatePassword = c01802.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01802.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objUpdatePassword);
            Stumper.d$default(this.stumper, TAG, "Executing updatePassword", null, null, 12, null);
            OIDCHandler oIDCHandler = this.oidcHandler;
            String newPassword = updatePasswordPayload.getNewPassword();
            String str = this.ssoIdToken;
            IdentityOptions identityOptions = this.identityOptions;
            TelemetryEventKey telemetryEventKey = this.telemetryEventKey;
            c01802.L$0 = SpillingKt.nullOutSpilledVariable(updatePasswordPayload);
            c01802.label = 1;
            objUpdatePassword = oIDCHandler.updatePassword(newPassword, str, identityOptions, telemetryEventKey, c01802);
            if (objUpdatePassword == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objUpdatePassword);
        }
        OIDCResult oIDCResult = (OIDCResult) objUpdatePassword;
        if (oIDCResult.getError() == null) {
            Stumper.d$default(this.stumper, TAG, "Successfully updated password", null, null, 12, null);
            return new SemanticActionResult.Success(MapsKt.mapOf(TuplesKt.to(UXProxyConstants.DataBag.PASSWORD_UPDATED, UXProxyConstants.FlowControl.TRUE_VALUE)));
        }
        Stumper.e$default(this.stumper, TAG, "Failed to update password: " + oIDCResult.getError().getCode(), null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(Failed to update password: " + oIDCResult.getError().getCode() + ")", null, null, 48, null);
        return new SemanticActionResult.Failure(oIDCResult.getError(), responseBodyError(oIDCResult.getError()), "updatePassword failed: " + oIDCResult.getError().getCode());
    }

    private final SemanticActionResult.Failure missingRequiredStateFailure(String context) {
        Stumper.e$default(this.stumper, TAG, context + " — missing required state", null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(" + context + ":missingRequiredState)", null, null, 48, null);
        return new SemanticActionResult.Failure(new InternalSDKError.SdkError(context), null, context + " — missing required state", 2, null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final Pair<String, String> powFailureTelemetry(InvisibleChallengeResult.Reason reason) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[reason.ordinal()];
        if (i == 1) {
            return TuplesKt.to(POW_OUTCOME_TIMED_OUT, (Object) null);
        }
        if (i == 2) {
            return TuplesKt.to(POW_OUTCOME_FAILED, POW_REASON_NOT_SUPPORTED);
        }
        if (i == 3) {
            return TuplesKt.to(POW_OUTCOME_FAILED, POW_REASON_INVALID_CHALLENGE);
        }
        throw new NoWhenBranchMatchedException();
    }

    private final String powTelemetryInfo(String outcome, String reason, Integer entries, Long attempts) {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        listCreateListBuilder.add("outcome(" + outcome + ")");
        if (reason != null) {
            listCreateListBuilder.add("reason(" + reason + ")");
        }
        if (entries != null) {
            listCreateListBuilder.add("entries(" + entries.intValue() + ")");
        }
        if (attempts != null) {
            listCreateListBuilder.add("attempts(" + attempts.longValue() + ")");
        }
        return CollectionsKt.joinToString$default(CollectionsKt.build(listCreateListBuilder), ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null);
    }

    static /* synthetic */ String powTelemetryInfo$default(SemanticActionHandler semanticActionHandler, String str, String str2, Integer num, Long l, int i, Object obj) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            l = null;
        }
        return semanticActionHandler.powTelemetryInfo(str, str2, num, l);
    }

    private final SemanticActionResult recaptchaTokenFailureResult() {
        return new SemanticActionResult.Success(MapsKt.mapOf(TuplesKt.to(UXProxyConstants.RecaptchaChallenge.RECAPTCHA_TOKEN_FAILURE_RESPONSE_KEY, UXProxyConstants.FlowControl.TRUE_VALUE)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object resolveRecaptcha(RecaptchaAction recaptchaAction, Continuation<? super RecaptchaResolution> continuation) throws NoWhenBranchMatchedException {
        C01811 c01811;
        if (continuation instanceof C01811) {
            c01811 = (C01811) continuation;
            int i = c01811.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01811.label = i - Integer.MIN_VALUE;
            } else {
                c01811 = new C01811(continuation);
            }
        } else {
            c01811 = new C01811(continuation);
        }
        Object recaptchaToken = c01811.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01811.label;
        int i3 = 1;
        if (i2 == 0) {
            ResultKt.throwOnFailure(recaptchaToken);
            c01811.L$0 = SpillingKt.nullOutSpilledVariable(recaptchaAction);
            c01811.label = 1;
            recaptchaToken = getRecaptchaToken(recaptchaAction, c01811);
            if (recaptchaToken == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(recaptchaToken);
        }
        RecaptchaResult recaptchaResult = (RecaptchaResult) recaptchaToken;
        if (recaptchaResult instanceof RecaptchaResult.Success) {
            return new RecaptchaResolution.Proceed(((RecaptchaResult.Success) recaptchaResult).getRecaptchaToken());
        }
        if (recaptchaResult instanceof RecaptchaResult.NotRequired) {
            Stumper.d$default(this.stumper, TAG, "ReCAPTCHA disabled", null, null, 12, null);
            String str = null;
            return new RecaptchaResolution.Proceed(str, i3, str);
        }
        if (!(recaptchaResult instanceof RecaptchaResult.Failure)) {
            throw new NoWhenBranchMatchedException();
        }
        RecaptchaResult.Failure failure = (RecaptchaResult.Failure) recaptchaResult;
        Stumper.w$default(this.stumper, TAG, "ReCAPTCHA Failure: " + failure.getError(), null, null, 12, null);
        Telemetry.appendCodes$default(this.telemetry, this.telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_RECAPTCHA_ERROR, "error(" + InternalSDKErrorKt.telemetryName(failure.getError()) + ")", null, null, 48, null);
        return new RecaptchaResolution.Fail(new SemanticActionResult.Failure(failure.getError(), UXProxyConstants.SemanticAction.RECAPTCHA_ERROR, null, 4, null));
    }

    private final String responseBodyError(InternalSDKError internalSDKError) {
        if (internalSDKError instanceof InternalSDKError.ResponseError) {
            return ((InternalSDKError.ResponseError) internalSDKError).getCode();
        }
        if (internalSDKError instanceof InternalSDKError.Request) {
            Object data = ((InternalSDKError.Request) internalSDKError).getData();
            NetworkErrorResponse networkErrorResponse = data instanceof NetworkErrorResponse ? (NetworkErrorResponse) data : null;
            if (networkErrorResponse != null) {
                return networkErrorResponse.getError();
            }
        }
        return null;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Nullable
    public final Object execute$IdentitySDK_release(@NotNull SemanticAction semanticAction, @NotNull Continuation<? super SemanticActionResult> continuation) throws NoWhenBranchMatchedException {
        if (semanticAction instanceof SemanticAction.ExchangeCredentialsForToken) {
            return handleExchangeCredentialsForToken(((SemanticAction.ExchangeCredentialsForToken) semanticAction).getPayload(), continuation);
        }
        if (semanticAction instanceof SemanticAction.ExecuteInvisibleChallenge) {
            return handleExecuteInvisibleChallenge(((SemanticAction.ExecuteInvisibleChallenge) semanticAction).getPayload(), continuation);
        }
        if (semanticAction instanceof SemanticAction.FinishAuthorize) {
            return handleFinishAuthorize(continuation);
        }
        if (semanticAction instanceof SemanticAction.PerformRecaptchaChallenge) {
            return handlePerformRecaptchaChallenge(((SemanticAction.PerformRecaptchaChallenge) semanticAction).getPayload(), continuation);
        }
        if (semanticAction instanceof SemanticAction.Register) {
            return handleRegister(((SemanticAction.Register) semanticAction).getPayload(), continuation);
        }
        if (semanticAction instanceof SemanticAction.RedeemAuthenticatedOtp) {
            return handleRedeemAuthenticatedOtp(((SemanticAction.RedeemAuthenticatedOtp) semanticAction).getPayload(), continuation);
        }
        if (semanticAction instanceof SemanticAction.RedeemUnauthenticatedOtp) {
            return handleRedeemUnauthenticatedOtp(((SemanticAction.RedeemUnauthenticatedOtp) semanticAction).getPayload(), continuation);
        }
        if (semanticAction instanceof SemanticAction.RedeemSmsOtpForVerifyMobile) {
            return handleRedeemSmsOtpForVerifyMobile(((SemanticAction.RedeemSmsOtpForVerifyMobile) semanticAction).getPayload(), continuation);
        }
        if (semanticAction instanceof SemanticAction.UpdatePassword) {
            return handleUpdatePassword(((SemanticAction.UpdatePassword) semanticAction).getPayload(), continuation);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    /* JADX INFO: renamed from: getSsoIdToken$IdentitySDK_release, reason: from getter */
    public final String getSsoIdToken() {
        return this.ssoIdToken;
    }

    public /* synthetic */ SemanticActionHandler(Stumper stumper, Telemetry telemetry, TelemetryEventKey telemetryEventKey, OIDCHandler oIDCHandler, Session session, IdentityOptions identityOptions, SiteConfigController siteConfigController, RecaptchaProvider recaptchaProvider, SessionProviderHolder sessionProviderHolder, InvisibleChallengeSolver invisibleChallengeSolver, Function0 function0, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(stumper, telemetry, telemetryEventKey, oIDCHandler, session, identityOptions, siteConfigController, recaptchaProvider, sessionProviderHolder, (i & 512) != 0 ? new InvisibleChallengeSolver() : invisibleChallengeSolver, (i & 1024) != 0 ? new Function0() { // from class: com.disney.id.android.uxproxy.c
            public final Object invoke() {
                return Boolean.valueOf(SemanticActionHandler._init_$lambda$0());
            }
        } : function0);
    }
}
