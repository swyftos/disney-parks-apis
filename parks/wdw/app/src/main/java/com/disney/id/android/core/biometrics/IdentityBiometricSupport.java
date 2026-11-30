package com.disney.id.android.core.biometrics;

import android.content.Context;
import android.content.Intent;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.IdentityBridgeKt;
import com.disney.id.android.core.configuration.IdentityConfig;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.migration.IdentityMigrationHandler;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.swid.SWID;
import com.disney.id.android.core.token.JWT;
import com.disney.id.android.core.token.Token;
import com.disney.id.android.core.utilities.GsonUtils;
import com.disney.id.android.dependencyinjection.DIDagger;
import com.disney.id.android.dependencyinjection.DIModule;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.model.CheckAuthorizationResponse;
import com.disney.id.android.network.OrchestrationResponse;
import com.disney.id.android.session.CheckAuthorizationResult;
import com.disney.id.android.session.ServiceGuestResult;
import com.disney.id.android.session.Session;
import com.disney.id.android.session.TokenResult;
import com.disney.id.android.storage.LocalStorage;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.tracker.OneIDTrackerEvent;
import com.disney.id.android.ui.BiometricActivity;
import com.disney.id.android.ui.viewmodel.BiometricResultManager;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.newrelic.agent.android.instrumentation.GsonInstrumentation;
import com.newrelic.agent.android.instrumentation.Instrumented;
import java.util.Arrays;
import java.util.Locale;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import s.e;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 w2\u00020\u0001:\u0001wB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010D\u001a\u00020EH\u0016J\u0012\u0010F\u001a\u00020A2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J*\u0010I\u001a\u00020E2\u0006\u0010J\u001a\u00020\u00032\b\u0010K\u001a\u0004\u0018\u00010E2\b\u0010L\u001a\u0004\u0018\u00010HH\u0096@¢\u0006\u0002\u0010MJ\u001a\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020E2\b\u0010L\u001a\u0004\u0018\u00010HH\u0002J*\u0010Q\u001a\u00020A2\u0006\u0010J\u001a\u00020\u00032\b\u0010R\u001a\u0004\u0018\u00010E2\b\u0010G\u001a\u0004\u0018\u00010HH\u0096@¢\u0006\u0002\u0010MJ \u0010S\u001a\u00020T2\u0006\u0010J\u001a\u00020\u00032\b\u0010R\u001a\u0004\u0018\u00010EH\u0082@¢\u0006\u0002\u0010UJ\u0012\u0010V\u001a\u00020A2\b\u0010G\u001a\u0004\u0018\u00010HH\u0016J\u001a\u0010W\u001a\u00020O2\u0006\u0010J\u001a\u00020\u00032\b\u0010R\u001a\u0004\u0018\u00010EH\u0002J\u0012\u0010X\u001a\u00020A2\b\u0010Y\u001a\u0004\u0018\u00010EH\u0016J(\u0010Z\u001a\u00020[2\u0006\u0010J\u001a\u00020\u00032\u0006\u0010\\\u001a\u00020]2\b\u0010G\u001a\u0004\u0018\u00010HH\u0096@¢\u0006\u0002\u0010^J4\u0010_\u001a\u00020O2\u0006\u0010`\u001a\u00020a2\u0006\u0010P\u001a\u00020E2\u0006\u0010G\u001a\u00020H2\b\u0010b\u001a\u0004\u0018\u00010c2\b\u0010d\u001a\u0004\u0018\u00010eH\u0002J\u0014\u0010f\u001a\u0004\u0018\u00010E2\b\u0010g\u001a\u0004\u0018\u00010EH\u0002J\b\u0010h\u001a\u00020AH\u0016J\u0010\u0010i\u001a\u00020O2\u0006\u0010j\u001a\u00020AH\u0016J\b\u0010k\u001a\u00020AH\u0016J\u0010\u0010l\u001a\u00020O2\u0006\u0010j\u001a\u00020AH\u0016J\b\u0010m\u001a\u00020AH\u0016J\u0010\u0010n\u001a\u00020O2\u0006\u0010o\u001a\u00020AH\u0016J0\u0010p\u001a\u00020[2\u0006\u0010q\u001a\u00020r2\u0014\u0010s\u001a\u0010\u0012\u0004\u0012\u00020u\u0018\u00010tj\u0004\u0018\u0001`v2\b\u0010G\u001a\u0004\u0018\u00010HH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0014\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00108\u001a\u0002098\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010C\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006x"}, d2 = {"Lcom/disney/id/android/core/biometrics/IdentityBiometricSupport;", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAppContext", "()Landroid/content/Context;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release$annotations", "()V", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "unsecureStorage", "getUnsecureStorage$IdentitySDK_release$annotations", "getUnsecureStorage$IdentitySDK_release", "setUnsecureStorage$IdentitySDK_release", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "siteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "getSiteConfigController$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigController;", "setSiteConfigController$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigController;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "legacyBiometrics", "Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "getLegacyBiometrics$IdentitySDK_release", "()Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "setLegacyBiometrics$IdentitySDK_release", "(Lcom/disney/id/android/core/biometrics/V4BiometricSupport;)V", "gson", "Lcom/google/gson/Gson;", "biometricBypassCancelled", C4Constants.LogDomain.DEFAULT, "biometricAuthenticated", "credentialsSentToPage", "biometricsOptOutKey", C4Constants.LogDomain.DEFAULT, "isOptedOut", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getBridgeBiometricResponse", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "passedInConversationId", "launchEventKey", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordCredentialsWithheld", C4Constants.LogDomain.DEFAULT, IdentityBiometricSupport.STATE_KEY, "authenticate", "loginId", "promptForOutcome", "Lcom/disney/id/android/core/biometrics/BiometricOutcome;", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasStoredPassword", "launchBiometricActivity", "isBiometricEnabled", "conversationID", "bypassAuthUI", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "route", "Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;", "(Landroid/content/Context;Lcom/disney/id/android/core/biometrics/BiometricSignInRoute;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBridgeResponseAndCompleteTrackingWithError", "response", "Lcom/google/gson/JsonObject;", "errorCategory", "Lcom/disney/id/android/error/TelemetryErrorCategory;", UXProxyConstants.Telemetry.ERROR_CODE_KEY, "Lcom/disney/id/android/error/TelemetryErrorCode;", "maskLoginValue", IdentityBiometricSupport.LOGIN_VALUE, "isBiometricBypassCancelled", "setBiometricBypassCancelled", "cancelled", "isBiometricAuthenticated", "setBiometricAuthenticated", "wereCredentialsSentToPage", "setCredentialsSentToPage", "sent", "handlePpuFlow", "token", "Lcom/disney/id/android/core/token/Token;", "ppuResponseData", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/PpuResponseData;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityBiometricSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityBiometricSupport.kt\ncom/disney/id/android/core/biometrics/IdentityBiometricSupport\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,886:1\n111#2:887\n111#2:889\n111#2:890\n111#2:891\n111#2:892\n111#2:893\n111#2:894\n91#2:895\n91#2:900\n1#3:888\n37#4:896\n36#4,3:897\n*S KotlinDebug\n*F\n+ 1 IdentityBiometricSupport.kt\ncom/disney/id/android/core/biometrics/IdentityBiometricSupport\n*L\n313#1:887\n355#1:889\n364#1:890\n368#1:891\n506#1:892\n507#1:893\n564#1:894\n708#1:895\n854#1:900\n766#1:896\n766#1:897,3\n*E\n"})
public final class IdentityBiometricSupport implements BiometricSupport {

    @NotNull
    public static final String BIOMETRICS_OPT_OUT = "biometricsOptOut";

    @NotNull
    public static final String INFO_BIOMETRIC_CANCELLED = "biometricPrompt(cancelled)";

    @NotNull
    public static final String INFO_BIOMETRIC_PASSED = "biometricPrompt(passed)";

    @NotNull
    public static final String INFO_CREDENTIALS_SENT_TO_PAGE = "biometricCredentials(handedToPage)";

    @NotNull
    public static final String INFO_CREDENTIALS_WITHHELD_PREFIX = "biometricCredentials(withheld:";

    @NotNull
    public static final String INFO_SSO_EXCHANGE_FALLBACK = "ssoExchange(used)";

    @NotNull
    public static final String INFO_SSO_EXCHANGE_SKIPPED = "ssoExchange(skipped:disabled)";

    @NotNull
    public static final String LOGIN_VALUE = "loginValue";

    @NotNull
    public static final String PASSWORD_KEY = "password";

    @NotNull
    private static final String STATE_CANCELLED_BY_USER = "cancelledByUser";

    @NotNull
    private static final String STATE_KEY = "state";

    @NotNull
    private static final String STATE_NOT_INITIALIZED = "notInitialized";

    @NotNull
    private static final String STATE_OPTED_OUT = "optedOut";

    @NotNull
    private static final String STATE_SUCCESS = "success";

    @NotNull
    private static final String TAG = "IdentityBiometricSupport";

    @NotNull
    private final Context appContext;
    private boolean biometricAuthenticated;
    private boolean biometricBypassCancelled;
    private boolean credentialsSentToPage;

    @NotNull
    private final Gson gson;

    @Inject
    public IdentityConfig identityConfig;

    @Inject
    public V4BiometricSupport legacyBiometrics;

    @Inject
    public LocalStorage secureStorage;

    @Inject
    public Session session;

    @Inject
    public SiteConfigController siteConfigController;

    @Inject
    public Stumper stumper;

    @Inject
    public SWID swid;

    @Inject
    public Telemetry telemetry;

    @Inject
    public LocalStorage unsecureStorage;
    public static final int $stable = 8;

    /* JADX INFO: renamed from: com.disney.id.android.core.biometrics.IdentityBiometricSupport$authenticate$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.biometrics.IdentityBiometricSupport", f = "IdentityBiometricSupport.kt", i = {0, 0, 0}, l = {496}, m = "authenticate", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "loginId", "telemetryEventKey"}, s = {"L$0", "L$1", "L$2"})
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
            return IdentityBiometricSupport.this.authenticate(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.biometrics.IdentityBiometricSupport$bypassAuthUI$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.biometrics.IdentityBiometricSupport", f = "IdentityBiometricSupport.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3}, l = {578, 607, 641, 675}, m = "bypassAuthUI", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "route", "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "route", "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, "outcome", "authenticated", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "route", "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, "outcome", "tokenResult", "swid", "authenticated", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "route", "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, "outcome", "tokenResult", "swid", "checkAuthResult", "authenticated"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "I$0"})
    static final class C01001 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        int label;
        /* synthetic */ Object result;

        C01001(Continuation<? super C01001> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityBiometricSupport.this.bypassAuthUI(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.biometrics.IdentityBiometricSupport$getBridgeBiometricResponse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.biometrics.IdentityBiometricSupport", f = "IdentityBiometricSupport.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {C4Constants.HttpError.ENTITY_TOO_LARGE}, m = "getBridgeBiometricResponse", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "passedInConversationId", "launchEventKey", "response", "telemetryEventKey", "jsonResponse", "useLegacyBiometrics", "legacyPassword", "passwordToUse", "credentialsJson", IdentityBiometricSupport.LOGIN_VALUE, "password"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11"})
    static final class C01011 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
        Object L$11;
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

        C01011(Continuation<? super C01011> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityBiometricSupport.this.getBridgeBiometricResponse(null, null, null, this);
        }
    }

    @Inject
    public IdentityBiometricSupport(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        this.appContext = context;
        this.gson = GsonUtils.Companion.createStandardGson$default(GsonUtils.INSTANCE, false, false, false, 7, null);
        DIDagger.INSTANCE.getComponent$IdentitySDK_release().inject(this);
    }

    @Named(DIModule.SECURE_STORAGE)
    public static /* synthetic */ void getSecureStorage$IdentitySDK_release$annotations() {
    }

    @Named(DIModule.UNSECURE_STORAGE)
    public static /* synthetic */ void getUnsecureStorage$IdentitySDK_release$annotations() {
    }

    private final BiometricBypassResult handlePpuFlow(Token token, OrchestrationResponse<CheckAuthorizationResponse> ppuResponseData, TelemetryEventKey telemetryEventKey) {
        if (!getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), token, Token.class, telemetryEventKey)) {
            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Failed to save token for PPU flow", LogCategory.DEFAULT, null, 8, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_WRITE_ERROR, "save(failed)", null, null, 48, null);
            }
            return BiometricBypassResult.PromptStandardUI.INSTANCE;
        }
        if (ppuResponseData != null) {
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "ppuRequired(true)", null, null, 54, null);
            }
            return new BiometricBypassResult.PromptPpu(ppuResponseData);
        }
        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "PPU response data is null", LogCategory.DEFAULT, null, 8, null);
        if (telemetryEventKey != null) {
            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "missing(checkAuthResult.ppuResponse)", null, null, 48, null);
        }
        return BiometricBypassResult.PromptStandardUI.INSTANCE;
    }

    private final void launchBiometricActivity(Context context, String loginId) {
        Intent intent = new Intent(context, (Class<?>) BiometricActivity.class);
        intent.setFlags(268435456);
        intent.putExtra(BiometricActivity.EXTRA_LOGIN_ID, loginId);
        intent.putExtra(BiometricActivity.EXTRA_LANGUAGE, getIdentityConfig$IdentitySDK_release().getLanguage());
        context.startActivity(intent);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b9  */
    private final String maskLoginValue(String loginValue) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (loginValue == null) {
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Login Value was null", null, null, 12, null);
        } else {
            String str = loginValue.length() > 0 ? loginValue : null;
            if (str != null) {
                String str2 = "*";
                if (StringsKt.contains$default(str, "@", false, 2, (Object) null)) {
                    String[] strArr = (String[]) StringsKt.split$default(str, new String[]{"@"}, false, 0, 6, (Object) null).toArray(new String[0]);
                    if (strArr.length == 2 && strArr[0].length() > 0) {
                        String str3 = strArr[0];
                        int length = str3.length();
                        if (length != 1) {
                            str2 = StringsKt.take(str3, length <= 4 ? 1 : 3) + "****";
                        }
                        objectRef.element = str2;
                        objectRef.element = ((String) objectRef.element) + "@" + strArr[1];
                    }
                } else {
                    if (str.length() != 1) {
                        if (str.length() > 4) {
                            str2 = StringsKt.take(str, 3) + "****";
                        } else {
                            str2 = StringsKt.take(str, 1) + "****";
                        }
                    }
                    objectRef.element = str2;
                }
            } else {
                Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "Login Value was null", null, null, 12, null);
            }
        }
        return (String) objectRef.element;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object promptForOutcome(Context context, String str, Continuation<? super BiometricOutcome> continuation) {
        launchBiometricActivity(context, str);
        return BiometricResultManager.INSTANCE.awaitOutcome(continuation);
    }

    private final void recordCredentialsWithheld(String state, TelemetryEventKey launchEventKey) {
        if (state.length() == 0 || Intrinsics.areEqual(state, "success") || launchEventKey == null) {
            return;
        }
        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), launchEventKey, null, null, INFO_CREDENTIALS_WITHHELD_PREFIX + state + ")", null, null, 54, null);
    }

    private final void updateBridgeResponseAndCompleteTrackingWithError(JsonObject response, String state, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode) {
        response.addProperty(STATE_KEY, state);
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "state(%s)", Arrays.copyOf(new Object[]{state}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey, errorCategory, errorCode, str, false, null, 48, null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    @Nullable
    public Object authenticate(@NotNull Context context, @Nullable String str, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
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
        Object objPromptForOutcome = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass1.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objPromptForOutcome);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(context);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
            anonymousClass1.label = 1;
            objPromptForOutcome = promptForOutcome(context, str, anonymousClass1);
            if (objPromptForOutcome == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objPromptForOutcome);
        }
        return Boxing.boxBoolean(objPromptForOutcome instanceof BiometricOutcome.Succeeded);
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    @NotNull
    public String biometricsOptOutKey() {
        return getIdentityConfig$IdentitySDK_release().getClientId() + ".biometricsOptOut";
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0260  */
    /* JADX WARN: Code duplicated, block: B:105:0x0265  */
    /* JADX WARN: Code duplicated, block: B:111:0x02a3  */
    /* JADX WARN: Code duplicated, block: B:116:0x02d2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:117:0x02d4 A[Catch: Exception -> 0x02ea, TRY_ENTER, TryCatch #4 {Exception -> 0x02ea, blocks: (B:112:0x02ab, B:117:0x02d4, B:120:0x02ef), top: B:204:0x02ab }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02f2 A[Catch: Exception -> 0x0349, TRY_ENTER, TRY_LEAVE, TryCatch #6 {Exception -> 0x0349, blocks: (B:114:0x02b3, B:122:0x02f2, B:139:0x0343), top: B:208:0x02b3 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x02fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:130:0x031a  */
    /* JADX WARN: Code duplicated, block: B:135:0x032b  */
    /* JADX WARN: Code duplicated, block: B:145:0x0352  */
    /* JADX WARN: Code duplicated, block: B:148:0x0356  */
    /* JADX WARN: Code duplicated, block: B:155:0x039e  */
    /* JADX WARN: Code duplicated, block: B:158:0x03a8 A[Catch: Exception -> 0x03fa, TryCatch #12 {Exception -> 0x03fa, blocks: (B:156:0x03a0, B:158:0x03a8, B:160:0x03ce, B:163:0x03ff, B:165:0x0402, B:167:0x0408, B:169:0x041b), top: B:220:0x03a0 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x03ce A[Catch: Exception -> 0x03fa, TryCatch #12 {Exception -> 0x03fa, blocks: (B:156:0x03a0, B:158:0x03a8, B:160:0x03ce, B:163:0x03ff, B:165:0x0402, B:167:0x0408, B:169:0x041b), top: B:220:0x03a0 }] */
    /* JADX WARN: Code duplicated, block: B:165:0x0402 A[Catch: Exception -> 0x03fa, TryCatch #12 {Exception -> 0x03fa, blocks: (B:156:0x03a0, B:158:0x03a8, B:160:0x03ce, B:163:0x03ff, B:165:0x0402, B:167:0x0408, B:169:0x041b), top: B:220:0x03a0 }] */
    /* JADX WARN: Code duplicated, block: B:167:0x0408 A[Catch: Exception -> 0x03fa, TryCatch #12 {Exception -> 0x03fa, blocks: (B:156:0x03a0, B:158:0x03a8, B:160:0x03ce, B:163:0x03ff, B:165:0x0402, B:167:0x0408, B:169:0x041b), top: B:220:0x03a0 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x041b A[Catch: Exception -> 0x03fa, TRY_LEAVE, TryCatch #12 {Exception -> 0x03fa, blocks: (B:156:0x03a0, B:158:0x03a8, B:160:0x03ce, B:163:0x03ff, B:165:0x0402, B:167:0x0408, B:169:0x041b), top: B:220:0x03a0 }] */
    /* JADX WARN: Code duplicated, block: B:171:0x0433  */
    /* JADX WARN: Code duplicated, block: B:174:0x0438 A[Catch: Exception -> 0x0064, TryCatch #15 {Exception -> 0x0064, blocks: (B:16:0x005d, B:172:0x0435, B:174:0x0438, B:176:0x0464, B:178:0x0467, B:33:0x00d4, B:40:0x00e7, B:42:0x00f5, B:44:0x00f9, B:46:0x0102, B:50:0x010a, B:51:0x011c, B:53:0x011f, B:45:0x00fe), top: B:224:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:176:0x0464 A[Catch: Exception -> 0x0064, TryCatch #15 {Exception -> 0x0064, blocks: (B:16:0x005d, B:172:0x0435, B:174:0x0438, B:176:0x0464, B:178:0x0467, B:33:0x00d4, B:40:0x00e7, B:42:0x00f5, B:44:0x00f9, B:46:0x0102, B:50:0x010a, B:51:0x011c, B:53:0x011f, B:45:0x00fe), top: B:224:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0467 A[Catch: Exception -> 0x0064, TRY_LEAVE, TryCatch #15 {Exception -> 0x0064, blocks: (B:16:0x005d, B:172:0x0435, B:174:0x0438, B:176:0x0464, B:178:0x0467, B:33:0x00d4, B:40:0x00e7, B:42:0x00f5, B:44:0x00f9, B:46:0x0102, B:50:0x010a, B:51:0x011c, B:53:0x011f, B:45:0x00fe), top: B:224:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x0491 A[Catch: Exception -> 0x0227, TryCatch #14 {Exception -> 0x0227, blocks: (B:84:0x0207, B:86:0x020f, B:89:0x0217, B:91:0x0221, B:188:0x047e, B:190:0x0491, B:191:0x04a6), top: B:223:0x0207 }] */
    /* JADX WARN: Code duplicated, block: B:194:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:199:0x032f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x02b3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x02fc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:218:0x022e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0221 A[Catch: Exception -> 0x0227, TRY_LEAVE, TryCatch #14 {Exception -> 0x0227, blocks: (B:84:0x0207, B:86:0x020f, B:89:0x0217, B:91:0x0221, B:188:0x047e, B:190:0x0491, B:191:0x04a6), top: B:223:0x0207 }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0243 A[Catch: Exception -> 0x025b, TRY_LEAVE, TryCatch #11 {Exception -> 0x025b, blocks: (B:96:0x022e, B:98:0x0243), top: B:218:0x022e }] */
    /* JADX WARN: Instruction removed from duplicated block: B:158:0x03a8, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:160:0x03ce, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:194:0x04ab, please report this as an issue */
    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    @Nullable
    public Object bypassAuthUI(@NotNull Context context, @NotNull BiometricSignInRoute biometricSignInRoute, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super BiometricBypassResult> continuation) {
        C01001 c01001;
        String str;
        Context context2;
        Object objPromptForOutcome;
        TelemetryEventKey telemetryEventKey2;
        BiometricSignInRoute biometricSignInRoute2;
        int i;
        BiometricOutcome biometricOutcome;
        TelemetryEventKey telemetryEventKey3;
        String str2;
        Context context3;
        String str3;
        TokenResult tokenResult;
        String subject;
        TelemetryEventKey telemetryEventKey4;
        Object objCheckAuthorization;
        int i2;
        TokenResult tokenResult2;
        String str4;
        BiometricSignInRoute biometricSignInRoute3;
        Context context4;
        TelemetryEventKey telemetryEventKey5;
        TelemetryEventKey telemetryEventKey6;
        CheckAuthorizationResult checkAuthorizationResult;
        TelemetryEventKey telemetryEventKey7;
        TelemetryEventKey telemetryEventKey8;
        TelemetryEventKey telemetryEventKey9;
        ServiceGuestResult serviceGuestResult;
        BiometricSignInRoute biometricSignInRoute4 = biometricSignInRoute;
        TelemetryEventKey telemetryEventKey10 = telemetryEventKey;
        if (continuation instanceof C01001) {
            c01001 = (C01001) continuation;
            int i3 = c01001.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                c01001.label = i3 - Integer.MIN_VALUE;
            } else {
                c01001 = new C01001(continuation);
            }
        } else {
            c01001 = new C01001(continuation);
        }
        C01001 c01002 = c01001;
        Object objFetchGuest = c01002.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = c01002.label;
        try {
            try {
                if (i4 == 0) {
                    ResultKt.throwOnFailure(objFetchGuest);
                    if (biometricSignInRoute4 == BiometricSignInRoute.SKIP_PROMPT) {
                        return BiometricBypassResult.PromptStandardUI.INSTANCE;
                    }
                    String str5 = (String) getSecureStorage$IdentitySDK_release().getOptional(LOGIN_VALUE, null, String.class, telemetryEventKey10);
                    if (str5 != null) {
                        Gson gson = this.gson;
                        str = (String) (gson == null ? gson.fromJson(str5, String.class) : GsonInstrumentation.fromJson(gson, str5, String.class));
                    } else {
                        str = null;
                    }
                    if (str == null) {
                        if (telemetryEventKey10 != null) {
                            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "missing(loginValue)", null, null, 48, null);
                        }
                        return BiometricBypassResult.PromptStandardUI.INSTANCE;
                    }
                    String strMaskLoginValue = maskLoginValue(str);
                    c01002.L$0 = SpillingKt.nullOutSpilledVariable(context);
                    c01002.L$1 = biometricSignInRoute4;
                    c01002.L$2 = telemetryEventKey10;
                    c01002.L$3 = str;
                    c01002.label = 1;
                    context2 = context;
                    objPromptForOutcome = promptForOutcome(context2, strMaskLoginValue, c01002);
                    if (objPromptForOutcome != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i4 == 1) {
                    String str6 = (String) c01002.L$3;
                    telemetryEventKey10 = (TelemetryEventKey) c01002.L$2;
                    BiometricSignInRoute biometricSignInRoute5 = (BiometricSignInRoute) c01002.L$1;
                    context2 = (Context) c01002.L$0;
                    ResultKt.throwOnFailure(objFetchGuest);
                    str = str6;
                    biometricSignInRoute4 = biometricSignInRoute5;
                    objPromptForOutcome = objFetchGuest;
                } else if (i4 != 2) {
                    if (i4 == 3) {
                        int i5 = c01002.I$0;
                        String str7 = (String) c01002.L$6;
                        TokenResult tokenResult3 = (TokenResult) c01002.L$5;
                        BiometricOutcome biometricOutcome2 = (BiometricOutcome) c01002.L$4;
                        String str8 = (String) c01002.L$3;
                        telemetryEventKey6 = (TelemetryEventKey) c01002.L$2;
                        biometricSignInRoute3 = (BiometricSignInRoute) c01002.L$1;
                        context4 = (Context) c01002.L$0;
                        try {
                            ResultKt.throwOnFailure(objFetchGuest);
                            i2 = i5;
                            tokenResult2 = tokenResult3;
                            str2 = str8;
                            str4 = str7;
                            biometricOutcome = biometricOutcome2;
                            objCheckAuthorization = objFetchGuest;
                            telemetryEventKey5 = telemetryEventKey6;
                            try {
                                checkAuthorizationResult = (CheckAuthorizationResult) objCheckAuthorization;
                                if (checkAuthorizationResult.getError() != null) {
                                    try {
                                        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Check authorization failed", LogCategory.DEFAULT, null, 8, null);
                                        if (Intrinsics.areEqual(checkAuthorizationResult.getError(), InternalSDKError.NoConnectivity.INSTANCE)) {
                                            if (telemetryEventKey5 != null) {
                                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_CONNECTION, "checkAuthorization(failed)", null, null, 48, null);
                                            }
                                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                        }
                                        if (checkAuthorizationResult.getErrorCategory() != TelemetryErrorCategory.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT) {
                                            telemetryEventKey7 = telemetryEventKey5;
                                            if (telemetryEventKey7 != null) {
                                                try {
                                                    telemetryEventKey5 = telemetryEventKey7;
                                                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "checkAuthorization(failed)", null, null, 48, null);
                                                    telemetryEventKey6 = telemetryEventKey5;
                                                } catch (Exception e) {
                                                    e = e;
                                                    telemetryEventKey6 = telemetryEventKey7;
                                                }
                                            } else {
                                                telemetryEventKey6 = telemetryEventKey7;
                                            }
                                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                        }
                                        if (telemetryEventKey5 != null) {
                                            try {
                                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "checkAuthorization(failed)", null, null, 48, null);
                                            } catch (Exception e2) {
                                                e = e2;
                                                telemetryEventKey5 = telemetryEventKey5;
                                                telemetryEventKey10 = telemetryEventKey5;
                                                if (telemetryEventKey10 != null) {
                                                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                                                }
                                                getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                                                return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                            }
                                        }
                                        try {
                                            return handlePpuFlow(tokenResult2.getToken(), checkAuthorizationResult.getPpuResponse(), telemetryEventKey5);
                                        } catch (Exception e3) {
                                            e = e3;
                                            telemetryEventKey10 = telemetryEventKey5;
                                            if (telemetryEventKey10 != null) {
                                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                                            }
                                            getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        telemetryEventKey6 = telemetryEventKey5;
                                    }
                                    telemetryEventKey10 = telemetryEventKey6;
                                } else {
                                    telemetryEventKey8 = telemetryEventKey5;
                                    try {
                                        Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                                        String accessToken = tokenResult2.getToken().getAccessToken();
                                        c01002.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                                        c01002.L$1 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute3);
                                        c01002.L$2 = telemetryEventKey8;
                                        c01002.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                        c01002.L$4 = SpillingKt.nullOutSpilledVariable(biometricOutcome);
                                        c01002.L$5 = tokenResult2;
                                        c01002.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                        c01002.L$7 = SpillingKt.nullOutSpilledVariable(checkAuthorizationResult);
                                        c01002.I$0 = i2;
                                        c01002.label = 4;
                                        try {
                                            objFetchGuest = session$IdentitySDK_release.fetchGuest(str4, accessToken, telemetryEventKey8, null, c01002);
                                            if (objFetchGuest != coroutine_suspended) {
                                                telemetryEventKey9 = telemetryEventKey8;
                                            }
                                            return coroutine_suspended;
                                        } catch (Exception e5) {
                                            e = e5;
                                            telemetryEventKey5 = telemetryEventKey8;
                                            telemetryEventKey10 = telemetryEventKey5;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        telemetryEventKey5 = telemetryEventKey8;
                                    }
                                }
                            } catch (Exception e7) {
                                e = e7;
                            }
                        } catch (Exception e8) {
                            e = e8;
                        }
                        if (telemetryEventKey10 != null) {
                            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                        }
                        getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                        return BiometricBypassResult.PromptStandardUI.INSTANCE;
                    }
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tokenResult2 = (TokenResult) c01002.L$5;
                    TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) c01002.L$2;
                    ResultKt.throwOnFailure(objFetchGuest);
                    telemetryEventKey9 = telemetryEventKey11;
                    try {
                        serviceGuestResult = (ServiceGuestResult) objFetchGuest;
                        if (serviceGuestResult.getError() == null) {
                            if (serviceGuestResult.getGuest() == null) {
                                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Refresh guest failed missing guest", LogCategory.DEFAULT, null, 8, null);
                                if (telemetryEventKey9 != null) {
                                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_GUEST, null, null, null, 56, null);
                                }
                                return BiometricBypassResult.PromptStandardUI.INSTANCE;
                            }
                            TelemetryEventKey telemetryEventKey12 = telemetryEventKey9;
                            getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), tokenResult2.getToken(), Token.class, telemetryEventKey12);
                            getSession$IdentitySDK_release().storeGuest(serviceGuestResult.getGuest(), telemetryEventKey12);
                            return getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey12) ? BiometricBypassResult.Authenticated.INSTANCE : BiometricBypassResult.PromptStandardUI.INSTANCE;
                        }
                        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Refresh guest failed with " + serviceGuestResult.getError(), LogCategory.DEFAULT, null, 8, null);
                        if (telemetryEventKey9 != null) {
                            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(guestResult.error is " + serviceGuestResult.getError() + ")", null, null, 48, null);
                        }
                        return BiometricBypassResult.PromptStandardUI.INSTANCE;
                    } catch (Exception e9) {
                        e = e9;
                        telemetryEventKey10 = telemetryEventKey9;
                    }
                } else {
                    i = c01002.I$0;
                    biometricOutcome = (BiometricOutcome) c01002.L$4;
                    str2 = (String) c01002.L$3;
                    telemetryEventKey3 = (TelemetryEventKey) c01002.L$2;
                    BiometricSignInRoute biometricSignInRoute6 = (BiometricSignInRoute) c01002.L$1;
                    Context context5 = (Context) c01002.L$0;
                    try {
                        ResultKt.throwOnFailure(objFetchGuest);
                        telemetryEventKey3 = telemetryEventKey3;
                        biometricSignInRoute2 = biometricSignInRoute6;
                        context3 = context5;
                        try {
                            tokenResult = (TokenResult) objFetchGuest;
                            if (tokenResult.getToken() != null && tokenResult.getError() == null) {
                                JWT accessJWT$IdentitySDK_release = tokenResult.getToken().getAccessJWT$IdentitySDK_release();
                                subject = accessJWT$IdentitySDK_release != null ? accessJWT$IdentitySDK_release.getSubject() : null;
                                if (subject == null) {
                                    try {
                                        Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "No swid found in token", LogCategory.DEFAULT, null, 8, null);
                                        if (telemetryEventKey3 != null) {
                                            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "error(missing swid in access token)", null, null, 48, null);
                                        }
                                        return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                    } catch (Exception e10) {
                                        e = e10;
                                        telemetryEventKey3 = telemetryEventKey3;
                                        telemetryEventKey10 = telemetryEventKey3;
                                        if (telemetryEventKey10 != null) {
                                            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                                        }
                                        getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                                        return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                    }
                                }
                                telemetryEventKey4 = telemetryEventKey3;
                                try {
                                    Session session$IdentitySDK_release2 = getSession$IdentitySDK_release();
                                    String accessToken2 = tokenResult.getToken().getAccessToken();
                                    c01002.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                                    c01002.L$1 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute2);
                                    c01002.L$2 = telemetryEventKey4;
                                    c01002.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                    c01002.L$4 = SpillingKt.nullOutSpilledVariable(biometricOutcome);
                                    c01002.L$5 = tokenResult;
                                    c01002.L$6 = subject;
                                    c01002.I$0 = i;
                                    c01002.label = 3;
                                    try {
                                        objCheckAuthorization = session$IdentitySDK_release2.checkAuthorization(telemetryEventKey4, null, subject, accessToken2, c01002);
                                        if (objCheckAuthorization != coroutine_suspended) {
                                            i2 = i;
                                            tokenResult2 = tokenResult;
                                            str4 = subject;
                                            biometricSignInRoute3 = biometricSignInRoute2;
                                            context4 = context3;
                                            telemetryEventKey5 = telemetryEventKey4;
                                            checkAuthorizationResult = (CheckAuthorizationResult) objCheckAuthorization;
                                            if (checkAuthorizationResult.getError() != null) {
                                                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Check authorization failed", LogCategory.DEFAULT, null, 8, null);
                                                if (Intrinsics.areEqual(checkAuthorizationResult.getError(), InternalSDKError.NoConnectivity.INSTANCE)) {
                                                    if (telemetryEventKey5 != null) {
                                                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_CONNECTION, "checkAuthorization(failed)", null, null, 48, null);
                                                    }
                                                    return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                                }
                                                if (checkAuthorizationResult.getErrorCategory() != TelemetryErrorCategory.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT) {
                                                    if (telemetryEventKey5 != null) {
                                                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "checkAuthorization(failed)", null, null, 48, null);
                                                    }
                                                    return handlePpuFlow(tokenResult2.getToken(), checkAuthorizationResult.getPpuResponse(), telemetryEventKey5);
                                                }
                                                telemetryEventKey7 = telemetryEventKey5;
                                                if (telemetryEventKey7 != null) {
                                                    telemetryEventKey5 = telemetryEventKey7;
                                                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "checkAuthorization(failed)", null, null, 48, null);
                                                    telemetryEventKey6 = telemetryEventKey5;
                                                } else {
                                                    telemetryEventKey6 = telemetryEventKey7;
                                                }
                                                return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                                telemetryEventKey10 = telemetryEventKey6;
                                            } else {
                                                telemetryEventKey8 = telemetryEventKey5;
                                                Session session$IdentitySDK_release3 = getSession$IdentitySDK_release();
                                                String accessToken3 = tokenResult2.getToken().getAccessToken();
                                                c01002.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                                                c01002.L$1 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute3);
                                                c01002.L$2 = telemetryEventKey8;
                                                c01002.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                                c01002.L$4 = SpillingKt.nullOutSpilledVariable(biometricOutcome);
                                                c01002.L$5 = tokenResult2;
                                                c01002.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                                c01002.L$7 = SpillingKt.nullOutSpilledVariable(checkAuthorizationResult);
                                                c01002.I$0 = i2;
                                                c01002.label = 4;
                                                objFetchGuest = session$IdentitySDK_release3.fetchGuest(str4, accessToken3, telemetryEventKey8, null, c01002);
                                                if (objFetchGuest != coroutine_suspended) {
                                                    telemetryEventKey9 = telemetryEventKey8;
                                                    serviceGuestResult = (ServiceGuestResult) objFetchGuest;
                                                    if (serviceGuestResult.getError() == null) {
                                                        if (serviceGuestResult.getGuest() == null) {
                                                            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Refresh guest failed missing guest", LogCategory.DEFAULT, null, 8, null);
                                                            if (telemetryEventKey9 != null) {
                                                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_GUEST, null, null, null, 56, null);
                                                            }
                                                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                                        }
                                                        TelemetryEventKey telemetryEventKey13 = telemetryEventKey9;
                                                        getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), tokenResult2.getToken(), Token.class, telemetryEventKey13);
                                                        getSession$IdentitySDK_release().storeGuest(serviceGuestResult.getGuest(), telemetryEventKey13);
                                                        if (getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey13)) {
                                                        }
                                                    }
                                                    Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Refresh guest failed with " + serviceGuestResult.getError(), LogCategory.DEFAULT, null, 8, null);
                                                    if (telemetryEventKey9 != null) {
                                                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(guestResult.error is " + serviceGuestResult.getError() + ")", null, null, 48, null);
                                                    }
                                                    return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                                }
                                            }
                                            if (telemetryEventKey10 != null) {
                                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                                            }
                                            getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                        }
                                        return coroutine_suspended;
                                    } catch (Exception e11) {
                                        e = e11;
                                        telemetryEventKey3 = telemetryEventKey4;
                                        telemetryEventKey10 = telemetryEventKey3;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    telemetryEventKey3 = telemetryEventKey4;
                                }
                            }
                            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Token exchange failed", LogCategory.DEFAULT, null, 8, null);
                            if (telemetryEventKey3 != null) {
                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "nativeTokenExchange(failed)", null, null, 48, null);
                            }
                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                        } catch (Exception e13) {
                            e = e13;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        telemetryEventKey10 = telemetryEventKey3;
                        if (telemetryEventKey10 != null) {
                            Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                        }
                        getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                        return BiometricBypassResult.PromptStandardUI.INSTANCE;
                    }
                }
                BiometricOutcome biometricOutcome3 = (BiometricOutcome) objPromptForOutcome;
                boolean z = biometricOutcome3 instanceof BiometricOutcome.Succeeded;
                setBiometricAuthenticated(z);
                if (!z) {
                    setBiometricBypassCancelled(true);
                    if (telemetryEventKey2 != null) {
                        if (biometricOutcome3 instanceof BiometricOutcome.Failed) {
                            str3 = "biometricPrompt(failed:" + ((BiometricOutcome.Failed) biometricOutcome3).getReason() + ")";
                        } else {
                            str3 = INFO_BIOMETRIC_CANCELLED;
                        }
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, str3, null, null, 54, null);
                    }
                    return BiometricBypassResult.PromptStandardUI.INSTANCE;
                }
                if (telemetryEventKey2 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, INFO_BIOMETRIC_PASSED, null, null, 54, null);
                }
                if (biometricSignInRoute4 == BiometricSignInRoute.PAGE_SIGN_IN) {
                    if (telemetryEventKey2 != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, INFO_SSO_EXCHANGE_SKIPPED, null, null, 54, null);
                    }
                    return BiometricBypassResult.PageSignIn.INSTANCE;
                }
                if (telemetryEventKey2 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, INFO_SSO_EXCHANGE_FALLBACK, null, null, 54, null);
                }
                Session session$IdentitySDK_release4 = getSession$IdentitySDK_release();
                c01002.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                c01002.L$1 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute4);
                c01002.L$2 = telemetryEventKey2;
                c01002.L$3 = SpillingKt.nullOutSpilledVariable(str);
                c01002.L$4 = SpillingKt.nullOutSpilledVariable(biometricOutcome3);
                c01002.I$0 = z ? 1 : 0;
                c01002.label = 2;
                Object objExchangeSSOToken = session$IdentitySDK_release4.exchangeSSOToken(str, telemetryEventKey2, null, c01002);
                if (objExchangeSSOToken != coroutine_suspended) {
                    biometricSignInRoute2 = biometricSignInRoute4;
                    i = z ? 1 : 0;
                    biometricOutcome = biometricOutcome3;
                    telemetryEventKey3 = telemetryEventKey2;
                    str2 = str;
                    context3 = context2;
                    objFetchGuest = objExchangeSSOToken;
                    tokenResult = (TokenResult) objFetchGuest;
                    if (tokenResult.getToken() != null) {
                        JWT accessJWT$IdentitySDK_release2 = tokenResult.getToken().getAccessJWT$IdentitySDK_release();
                        subject = accessJWT$IdentitySDK_release2 != null ? accessJWT$IdentitySDK_release2.getSubject() : null;
                        if (subject == null) {
                            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "No swid found in token", LogCategory.DEFAULT, null, 8, null);
                            if (telemetryEventKey3 != null) {
                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, "error(missing swid in access token)", null, null, 48, null);
                            }
                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                        }
                        telemetryEventKey4 = telemetryEventKey3;
                        Session session$IdentitySDK_release5 = getSession$IdentitySDK_release();
                        String accessToken4 = tokenResult.getToken().getAccessToken();
                        c01002.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                        c01002.L$1 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute2);
                        c01002.L$2 = telemetryEventKey4;
                        c01002.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                        c01002.L$4 = SpillingKt.nullOutSpilledVariable(biometricOutcome);
                        c01002.L$5 = tokenResult;
                        c01002.L$6 = subject;
                        c01002.I$0 = i;
                        c01002.label = 3;
                        objCheckAuthorization = session$IdentitySDK_release5.checkAuthorization(telemetryEventKey4, null, subject, accessToken4, c01002);
                        if (objCheckAuthorization != coroutine_suspended) {
                            i2 = i;
                            tokenResult2 = tokenResult;
                            str4 = subject;
                            biometricSignInRoute3 = biometricSignInRoute2;
                            context4 = context3;
                            telemetryEventKey5 = telemetryEventKey4;
                            checkAuthorizationResult = (CheckAuthorizationResult) objCheckAuthorization;
                            if (checkAuthorizationResult.getError() != null) {
                                Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Check authorization failed", LogCategory.DEFAULT, null, 8, null);
                                if (Intrinsics.areEqual(checkAuthorizationResult.getError(), InternalSDKError.NoConnectivity.INSTANCE)) {
                                    if (telemetryEventKey5 != null) {
                                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_NO_CONNECTION, "checkAuthorization(failed)", null, null, 48, null);
                                    }
                                    return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                }
                                if (checkAuthorizationResult.getErrorCategory() != TelemetryErrorCategory.ERROR_CATEGORY_PPU_ACTIONABLE_INPUT) {
                                    if (telemetryEventKey5 != null) {
                                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "checkAuthorization(failed)", null, null, 48, null);
                                    }
                                    return handlePpuFlow(tokenResult2.getToken(), checkAuthorizationResult.getPpuResponse(), telemetryEventKey5);
                                }
                                telemetryEventKey7 = telemetryEventKey5;
                                if (telemetryEventKey7 != null) {
                                    telemetryEventKey5 = telemetryEventKey7;
                                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "checkAuthorization(failed)", null, null, 48, null);
                                    telemetryEventKey6 = telemetryEventKey5;
                                } else {
                                    telemetryEventKey6 = telemetryEventKey7;
                                }
                                return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                telemetryEventKey10 = telemetryEventKey6;
                            } else {
                                telemetryEventKey8 = telemetryEventKey5;
                                Session session$IdentitySDK_release6 = getSession$IdentitySDK_release();
                                String accessToken5 = tokenResult2.getToken().getAccessToken();
                                c01002.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                                c01002.L$1 = SpillingKt.nullOutSpilledVariable(biometricSignInRoute3);
                                c01002.L$2 = telemetryEventKey8;
                                c01002.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                                c01002.L$4 = SpillingKt.nullOutSpilledVariable(biometricOutcome);
                                c01002.L$5 = tokenResult2;
                                c01002.L$6 = SpillingKt.nullOutSpilledVariable(str4);
                                c01002.L$7 = SpillingKt.nullOutSpilledVariable(checkAuthorizationResult);
                                c01002.I$0 = i2;
                                c01002.label = 4;
                                objFetchGuest = session$IdentitySDK_release6.fetchGuest(str4, accessToken5, telemetryEventKey8, null, c01002);
                                if (objFetchGuest != coroutine_suspended) {
                                    telemetryEventKey9 = telemetryEventKey8;
                                    serviceGuestResult = (ServiceGuestResult) objFetchGuest;
                                    if (serviceGuestResult.getError() == null) {
                                        if (serviceGuestResult.getGuest() == null) {
                                            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Refresh guest failed missing guest", LogCategory.DEFAULT, null, 8, null);
                                            if (telemetryEventKey9 != null) {
                                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_GUEST, null, null, null, 56, null);
                                            }
                                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                        }
                                        TelemetryEventKey telemetryEventKey14 = telemetryEventKey9;
                                        getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), tokenResult2.getToken(), Token.class, telemetryEventKey14);
                                        getSession$IdentitySDK_release().storeGuest(serviceGuestResult.getGuest(), telemetryEventKey14);
                                        if (getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey14)) {
                                        }
                                    }
                                    Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Refresh guest failed with " + serviceGuestResult.getError(), LogCategory.DEFAULT, null, 8, null);
                                    if (telemetryEventKey9 != null) {
                                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "error(guestResult.error is " + serviceGuestResult.getError() + ")", null, null, 48, null);
                                    }
                                    return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                }
                            }
                            if (telemetryEventKey10 != null) {
                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                            }
                            getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                        }
                    }
                    Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Token exchange failed", LogCategory.DEFAULT, null, 8, null);
                    if (telemetryEventKey3 != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey3, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE, "nativeTokenExchange(failed)", null, null, 48, null);
                    }
                    return BiometricBypassResult.PromptStandardUI.INSTANCE;
                }
                return coroutine_suspended;
            } catch (Exception e15) {
                e = e15;
                telemetryEventKey10 = telemetryEventKey2;
            }
            telemetryEventKey2 = telemetryEventKey10;
        } catch (Exception e16) {
            e = e16;
        }
    }

    @NotNull
    public final Context getAppContext() {
        return this.appContext;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0104  */
    /* JADX WARN: Code duplicated, block: B:30:0x0111  */
    /* JADX WARN: Code duplicated, block: B:32:0x0115  */
    /* JADX WARN: Code duplicated, block: B:33:0x011a  */
    /* JADX WARN: Code duplicated, block: B:35:0x0121  */
    /* JADX WARN: Code duplicated, block: B:67:0x0264  */
    /* JADX WARN: Code duplicated, block: B:69:0x027f  */
    /* JADX WARN: Code duplicated, block: B:71:0x028c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0299  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:77:0x02da  */
    /* JADX WARN: Code duplicated, block: B:79:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x02ff  */
    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    @Nullable
    public Object getBridgeBiometricResponse(@NotNull Context context, @Nullable String str, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super String> continuation) {
        C01011 c01011;
        JsonObject jsonObject;
        Ref.BooleanRef booleanRef;
        String str2;
        String str3;
        Gson gson;
        Object objFromJson;
        JsonObject jsonObject2;
        String str4;
        JsonObject jsonObject3;
        IdentityBiometricSupport identityBiometricSupport;
        IdentityBiometricSupport identityBiometricSupport2;
        TelemetryEventKey telemetryEventKey2;
        TelemetryEventKey telemetryEventKey3;
        JsonObject jsonObject4;
        Ref.BooleanRef booleanRef2;
        TelemetryEventKey telemetryEventKey4;
        TelemetryEventKey telemetryEventKey5;
        boolean zAuthenticateAndDecryptPassword;
        TelemetryEventKey telemetryEventKey6;
        JsonObject jsonObject5;
        IdentityBiometricSupport identityBiometricSupport3;
        JsonObject jsonObject6;
        TelemetryEventKey telemetryEventKey7;
        String strOptString;
        IdentityBiometricSupport identityBiometricSupport4 = this;
        if (continuation instanceof C01011) {
            c01011 = (C01011) continuation;
            int i = c01011.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01011.label = i - Integer.MIN_VALUE;
            } else {
                c01011 = identityBiometricSupport4.new C01011(continuation);
            }
        } else {
            c01011 = identityBiometricSupport4.new C01011(continuation);
        }
        Object objAuthenticate = c01011.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01011.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objAuthenticate);
            if (!identityBiometricSupport4.isBiometricEnabled(str)) {
                return C4Constants.LogDomain.DEFAULT;
            }
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identityBiometricSupport4.getTelemetry$IdentitySDK_release(), str, EventAction.LOG_BIOMETRIC_ATTEMPT, null, null, null, false, null, null, 252, null);
            jsonObject = new JsonObject();
            if (!identityBiometricSupport4.isOptedOut(telemetryEventKeyStartEvent$default)) {
                booleanRef = new Ref.BooleanRef();
                String str5 = (String) identityBiometricSupport4.getSecureStorage$IdentitySDK_release().getOptional(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, null, String.class, telemetryEventKeyStartEvent$default);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = C4Constants.LogDomain.DEFAULT;
                if (str5 == null) {
                    str2 = (String) identityBiometricSupport4.getSecureStorage$IdentitySDK_release().getOptional("password", null, String.class, telemetryEventKeyStartEvent$default);
                    if (str2 != null) {
                        gson = identityBiometricSupport4.gson;
                        if (gson == null) {
                            objFromJson = gson.fromJson(str2, String.class);
                        } else {
                            objFromJson = GsonInstrumentation.fromJson(gson, str2, String.class);
                        }
                        str3 = (String) objFromJson;
                    } else {
                        str3 = null;
                    }
                    objectRef.element = str3;
                } else {
                    String str6 = str5.length() > 0 ? str5 : null;
                    if (str6 != null) {
                        Stumper.d$default(identityBiometricSupport4.getStumper$IdentitySDK_release(), TAG, "Using LegacyPassword", null, null, 12, null);
                        booleanRef.element = true;
                        objectRef.element = str6;
                    } else {
                        str2 = (String) identityBiometricSupport4.getSecureStorage$IdentitySDK_release().getOptional("password", null, String.class, telemetryEventKeyStartEvent$default);
                        if (str2 != null) {
                            gson = identityBiometricSupport4.gson;
                            if (gson == null) {
                                objFromJson = gson.fromJson(str2, String.class);
                            } else {
                                objFromJson = GsonInstrumentation.fromJson(gson, str2, String.class);
                            }
                            str3 = (String) objFromJson;
                        } else {
                            str3 = null;
                        }
                        objectRef.element = str3;
                    }
                }
                jsonObject2 = new JsonObject();
                String str7 = (String) identityBiometricSupport4.getSecureStorage$IdentitySDK_release().getOptional(LOGIN_VALUE, null, String.class, telemetryEventKeyStartEvent$default);
                if (str7 != null) {
                    Gson gson2 = identityBiometricSupport4.gson;
                    str4 = (String) (gson2 == null ? gson2.fromJson(str7, String.class) : GsonInstrumentation.fromJson(gson2, str7, String.class));
                } else {
                    str4 = null;
                }
                jsonObject2.addProperty(LOGIN_VALUE, str4);
                jsonObject2.addProperty("password", (String) objectRef.element);
                String strOptString2 = LegacyBiometricSupportKt.optString(jsonObject2, LOGIN_VALUE);
                String strOptString3 = LegacyBiometricSupportKt.optString(jsonObject2, "password");
                if (strOptString2.length() == 0 || strOptString3.length() == 0) {
                    Stumper.d$default(identityBiometricSupport4.getStumper$IdentitySDK_release(), TAG, "LoginValue or Password was empty", null, null, 12, null);
                    jsonObject3 = jsonObject;
                    identityBiometricSupport4.updateBridgeResponseAndCompleteTrackingWithError(jsonObject3, STATE_NOT_INITIALIZED, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE);
                    identityBiometricSupport = this;
                } else {
                    jsonObject.addProperty(LOGIN_VALUE, strOptString2);
                    if (!getBiometricBypassCancelled()) {
                        identityBiometricSupport2 = this;
                        if (booleanRef.element) {
                            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Using Legacy Biometrics Code", null, null, 12, null);
                            Telemetry.appendCodes$default(identityBiometricSupport2.getTelemetry$IdentitySDK_release(), telemetryEventKeyStartEvent$default, null, null, "used(legacyBiometrics)", null, null, 54, null);
                            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                            zAuthenticateAndDecryptPassword = identityBiometricSupport2.getLegacyBiometrics$IdentitySDK_release().authenticateAndDecryptPassword(context, telemetryEventKey2, jsonObject2);
                            telemetryEventKey5 = telemetryEventKey;
                        } else {
                            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
                            if (identityBiometricSupport2.getBiometricAuthenticated()) {
                                Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "User already authenticated", null, null, 12, null);
                                telemetryEventKey5 = telemetryEventKey;
                                zAuthenticateAndDecryptPassword = true;
                            } else {
                                Context applicationContext = context.getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                String strMaskLoginValue = identityBiometricSupport2.maskLoginValue(strOptString2);
                                c01011.L$0 = SpillingKt.nullOutSpilledVariable(context);
                                c01011.L$1 = SpillingKt.nullOutSpilledVariable(str);
                                c01011.L$2 = telemetryEventKey;
                                c01011.L$3 = SpillingKt.nullOutSpilledVariable(C4Constants.LogDomain.DEFAULT);
                                c01011.L$4 = telemetryEventKey2;
                                c01011.L$5 = jsonObject;
                                c01011.L$6 = booleanRef;
                                c01011.L$7 = SpillingKt.nullOutSpilledVariable(str5);
                                c01011.L$8 = SpillingKt.nullOutSpilledVariable(objectRef);
                                c01011.L$9 = jsonObject2;
                                c01011.L$10 = SpillingKt.nullOutSpilledVariable(strOptString2);
                                c01011.L$11 = SpillingKt.nullOutSpilledVariable(strOptString3);
                                c01011.label = 1;
                                objAuthenticate = identityBiometricSupport2.authenticate(applicationContext, strMaskLoginValue, telemetryEventKey2, c01011);
                                if (objAuthenticate == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                                telemetryEventKey3 = telemetryEventKey;
                                jsonObject4 = jsonObject;
                                booleanRef2 = booleanRef;
                                telemetryEventKey4 = telemetryEventKey2;
                            }
                        }
                        if (zAuthenticateAndDecryptPassword) {
                            jsonObject4 = jsonObject;
                            jsonObject4 = jsonObject;
                            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication successful", null, null, 12, null);
                            strOptString = LegacyBiometricSupportKt.optString(jsonObject2, "password");
                            if (strOptString.length() > 0) {
                                jsonObject4.addProperty("password", strOptString);
                                jsonObject4.addProperty(STATE_KEY, "success");
                                if (booleanRef.element) {
                                    identityBiometricSupport2.getSecureStorage$IdentitySDK_release().remove(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, telemetryEventKey2);
                                }
                                identityBiometricSupport2.setCredentialsSentToPage(true);
                                if (telemetryEventKey5 != null) {
                                    Telemetry.appendCodes$default(identityBiometricSupport2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, INFO_CREDENTIALS_SENT_TO_PAGE, null, null, 54, null);
                                }
                                Telemetry.finishEvent$default(identityBiometricSupport2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                                identityBiometricSupport3 = identityBiometricSupport2;
                                jsonObject6 = jsonObject4;
                            } else {
                                jsonObject6 = jsonObject4;
                                identityBiometricSupport2.updateBridgeResponseAndCompleteTrackingWithError(jsonObject6, STATE_NOT_INITIALIZED, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON);
                                identityBiometricSupport3 = this;
                            }
                        } else {
                            jsonObject4 = jsonObject;
                            jsonObject4 = jsonObject;
                            jsonObject6 = jsonObject4;
                            telemetryEventKey7 = telemetryEventKey2;
                            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication Failed", null, null, 12, null);
                            if (jsonObject2.has(LOGIN_VALUE)) {
                                identityBiometricSupport3 = this;
                                identityBiometricSupport3.updateBridgeResponseAndCompleteTrackingWithError(jsonObject6, STATE_CANCELLED_BY_USER, telemetryEventKey7, null, null);
                            } else {
                                jsonObject6.remove(LOGIN_VALUE);
                                identityBiometricSupport3 = this;
                                identityBiometricSupport3.updateBridgeResponseAndCompleteTrackingWithError(jsonObject6, STATE_NOT_INITIALIZED, telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null);
                            }
                        }
                        jsonObject5 = jsonObject6;
                        telemetryEventKey6 = telemetryEventKey5;
                        identityBiometricSupport3.recordCredentialsWithheld(LegacyBiometricSupportKt.optString(jsonObject5, STATE_KEY), telemetryEventKey6);
                        String string = jsonObject5.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                        return string;
                    }
                    jsonObject3 = jsonObject;
                    identityBiometricSupport4 = this;
                    identityBiometricSupport4.updateBridgeResponseAndCompleteTrackingWithError(jsonObject3, STATE_CANCELLED_BY_USER, telemetryEventKeyStartEvent$default, null, null);
                }
                JsonObject jsonObject7 = jsonObject3;
                telemetryEventKey6 = telemetryEventKey;
                jsonObject5 = jsonObject7;
                identityBiometricSupport3 = identityBiometricSupport;
                identityBiometricSupport3.recordCredentialsWithheld(LegacyBiometricSupportKt.optString(jsonObject5, STATE_KEY), telemetryEventKey6);
                String string2 = jsonObject5.toString();
                Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                return string2;
            }
            Stumper.d$default(identityBiometricSupport4.getStumper$IdentitySDK_release(), TAG, "User is optedOut", null, null, 12, null);
            jsonObject3 = jsonObject;
            identityBiometricSupport4.updateBridgeResponseAndCompleteTrackingWithError(jsonObject3, STATE_OPTED_OUT, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null);
            identityBiometricSupport = identityBiometricSupport4;
            JsonObject jsonObject8 = jsonObject3;
            telemetryEventKey6 = telemetryEventKey;
            jsonObject5 = jsonObject8;
            identityBiometricSupport3 = identityBiometricSupport;
            identityBiometricSupport3.recordCredentialsWithheld(LegacyBiometricSupportKt.optString(jsonObject5, STATE_KEY), telemetryEventKey6);
            String string3 = jsonObject5.toString();
            Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
            return string3;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        JsonObject jsonObject9 = (JsonObject) c01011.L$9;
        booleanRef2 = (Ref.BooleanRef) c01011.L$6;
        jsonObject4 = (JsonObject) c01011.L$5;
        telemetryEventKey4 = (TelemetryEventKey) c01011.L$4;
        telemetryEventKey3 = (TelemetryEventKey) c01011.L$2;
        ResultKt.throwOnFailure(objAuthenticate);
        jsonObject2 = jsonObject9;
        identityBiometricSupport2 = identityBiometricSupport4;
        zAuthenticateAndDecryptPassword = ((Boolean) objAuthenticate).booleanValue();
        telemetryEventKey2 = telemetryEventKey4;
        telemetryEventKey5 = telemetryEventKey3;
        booleanRef = booleanRef2;
        if (zAuthenticateAndDecryptPassword) {
            jsonObject4 = jsonObject;
            jsonObject4 = jsonObject;
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication successful", null, null, 12, null);
            strOptString = LegacyBiometricSupportKt.optString(jsonObject2, "password");
            if (strOptString.length() > 0) {
                jsonObject4.addProperty("password", strOptString);
                jsonObject4.addProperty(STATE_KEY, "success");
                if (booleanRef.element) {
                    identityBiometricSupport2.getSecureStorage$IdentitySDK_release().remove(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, telemetryEventKey2);
                }
                identityBiometricSupport2.setCredentialsSentToPage(true);
                if (telemetryEventKey5 != null) {
                    Telemetry.appendCodes$default(identityBiometricSupport2.getTelemetry$IdentitySDK_release(), telemetryEventKey5, null, null, INFO_CREDENTIALS_SENT_TO_PAGE, null, null, 54, null);
                }
                Telemetry.finishEvent$default(identityBiometricSupport2.getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, null, false, null, 62, null);
                identityBiometricSupport3 = identityBiometricSupport2;
                jsonObject6 = jsonObject4;
            } else {
                jsonObject6 = jsonObject4;
                identityBiometricSupport2.updateBridgeResponseAndCompleteTrackingWithError(jsonObject6, STATE_NOT_INITIALIZED, telemetryEventKey2, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON);
                identityBiometricSupport3 = this;
            }
        } else {
            jsonObject4 = jsonObject;
            jsonObject4 = jsonObject;
            jsonObject6 = jsonObject4;
            telemetryEventKey7 = telemetryEventKey2;
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication Failed", null, null, 12, null);
            if (jsonObject2.has(LOGIN_VALUE)) {
                jsonObject6.remove(LOGIN_VALUE);
                identityBiometricSupport3 = this;
                identityBiometricSupport3.updateBridgeResponseAndCompleteTrackingWithError(jsonObject6, STATE_NOT_INITIALIZED, telemetryEventKey7, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null);
            } else {
                identityBiometricSupport3 = this;
                identityBiometricSupport3.updateBridgeResponseAndCompleteTrackingWithError(jsonObject6, STATE_CANCELLED_BY_USER, telemetryEventKey7, null, null);
            }
        }
        jsonObject5 = jsonObject6;
        telemetryEventKey6 = telemetryEventKey5;
        identityBiometricSupport3.recordCredentialsWithheld(LegacyBiometricSupportKt.optString(jsonObject5, STATE_KEY), telemetryEventKey6);
        String string4 = jsonObject5.toString();
        Intrinsics.checkNotNullExpressionValue(string4, "toString(...)");
        return string4;
    }

    @NotNull
    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    @NotNull
    public final V4BiometricSupport getLegacyBiometrics$IdentitySDK_release() {
        V4BiometricSupport v4BiometricSupport = this.legacyBiometrics;
        if (v4BiometricSupport != null) {
            return v4BiometricSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("legacyBiometrics");
        return null;
    }

    @NotNull
    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
        return null;
    }

    @NotNull
    public final Session getSession$IdentitySDK_release() {
        Session session = this.session;
        if (session != null) {
            return session;
        }
        Intrinsics.throwUninitializedPropertyAccessException("session");
        return null;
    }

    @NotNull
    public final SiteConfigController getSiteConfigController$IdentitySDK_release() {
        SiteConfigController siteConfigController = this.siteConfigController;
        if (siteConfigController != null) {
            return siteConfigController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigController");
        return null;
    }

    @NotNull
    public final Stumper getStumper$IdentitySDK_release() {
        Stumper stumper = this.stumper;
        if (stumper != null) {
            return stumper;
        }
        Intrinsics.throwUninitializedPropertyAccessException("stumper");
        return null;
    }

    @NotNull
    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
        return null;
    }

    @NotNull
    public final Telemetry getTelemetry$IdentitySDK_release() {
        Telemetry telemetry = this.telemetry;
        if (telemetry != null) {
            return telemetry;
        }
        Intrinsics.throwUninitializedPropertyAccessException("telemetry");
        return null;
    }

    @NotNull
    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public boolean hasStoredPassword(@Nullable TelemetryEventKey telemetryEventKey) {
        String str = null;
        CharSequence charSequence = (CharSequence) getSecureStorage$IdentitySDK_release().getOptional(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, null, String.class, telemetryEventKey);
        if (charSequence != null && charSequence.length() != 0) {
            return true;
        }
        String str2 = (String) getSecureStorage$IdentitySDK_release().getOptional("password", null, String.class, telemetryEventKey);
        if (str2 != null) {
            Gson gson = this.gson;
            str = (String) (gson == null ? gson.fromJson(str2, String.class) : GsonInstrumentation.fromJson(gson, str2, String.class));
        }
        return (str == null || str.length() == 0) ? false : true;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    /* JADX INFO: renamed from: isBiometricAuthenticated, reason: from getter */
    public boolean getBiometricAuthenticated() {
        return this.biometricAuthenticated;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    /* JADX INFO: renamed from: isBiometricBypassCancelled, reason: from getter */
    public boolean getBiometricBypassCancelled() {
        return this.biometricBypassCancelled;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public boolean isBiometricEnabled(@Nullable String conversationID) {
        boolean z = e.h(this.appContext).b(15) == 0;
        if (!z && e.h(this.appContext).b(255) == 0) {
            Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), conversationID, EventAction.LOG_BIOMETRIC_WEAK, null, null, null, true, null, null, 220, null);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "The device has Biometric Class 2 (Weak) but not Strong, meaning it does not support biometrics for Disney Identity purposes.", null, null, 12, null);
        }
        return z && getSiteConfigController$IdentitySDK_release().isBiometricEnabledForClient();
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public boolean isOptedOut(@Nullable TelemetryEventKey telemetryEventKey) {
        String str = null;
        String str2 = (String) getSecureStorage$IdentitySDK_release().getOptional(biometricsOptOutKey(), null, String.class, telemetryEventKey);
        if (str2 != null) {
            Gson gson = this.gson;
            str = (String) (gson == null ? gson.fromJson(str2, String.class) : GsonInstrumentation.fromJson(gson, str2, String.class));
        }
        return Intrinsics.areEqual(str, UXProxyConstants.FlowControl.TRUE_VALUE);
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public void setBiometricAuthenticated(boolean cancelled) {
        this.biometricAuthenticated = cancelled;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public void setBiometricBypassCancelled(boolean cancelled) {
        this.biometricBypassCancelled = cancelled;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public void setCredentialsSentToPage(boolean sent) {
        this.credentialsSentToPage = sent;
    }

    public final void setIdentityConfig$IdentitySDK_release(@NotNull IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setLegacyBiometrics$IdentitySDK_release(@NotNull V4BiometricSupport v4BiometricSupport) {
        Intrinsics.checkNotNullParameter(v4BiometricSupport, "<set-?>");
        this.legacyBiometrics = v4BiometricSupport;
    }

    public final void setSecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setSession$IdentitySDK_release(@NotNull Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final void setSiteConfigController$IdentitySDK_release(@NotNull SiteConfigController siteConfigController) {
        Intrinsics.checkNotNullParameter(siteConfigController, "<set-?>");
        this.siteConfigController = siteConfigController;
    }

    public final void setStumper$IdentitySDK_release(@NotNull Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(@NotNull SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(@NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setUnsecureStorage$IdentitySDK_release(@NotNull LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    /* JADX INFO: renamed from: wereCredentialsSentToPage, reason: from getter */
    public boolean getCredentialsSentToPage() {
        return this.credentialsSentToPage;
    }
}
