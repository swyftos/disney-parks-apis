package com.disney.id.android.core.biometrics;

import android.content.Context;
import android.content.Intent;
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
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import s.e;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(d1 = {"\u0000¬\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0001\u0018\u0000 l2\u00020\u0001:\u0001lB\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010C\u001a\u00020DH\u0016J\u0012\u0010E\u001a\u00020A2\b\u0010F\u001a\u0004\u0018\u00010GH\u0016J \u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020\u00032\b\u0010J\u001a\u0004\u0018\u00010DH\u0096@¢\u0006\u0002\u0010KJ*\u0010L\u001a\u00020A2\u0006\u0010I\u001a\u00020\u00032\b\u0010M\u001a\u0004\u0018\u00010D2\b\u0010F\u001a\u0004\u0018\u00010GH\u0096@¢\u0006\u0002\u0010NJ\u001a\u0010O\u001a\u00020P2\u0006\u0010I\u001a\u00020\u00032\b\u0010M\u001a\u0004\u0018\u00010DH\u0002J\u0012\u0010Q\u001a\u00020A2\b\u0010R\u001a\u0004\u0018\u00010DH\u0016J \u0010S\u001a\u00020T2\u0006\u0010I\u001a\u00020\u00032\b\u0010F\u001a\u0004\u0018\u00010GH\u0096@¢\u0006\u0002\u0010UJ4\u0010V\u001a\u00020P2\u0006\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020D2\u0006\u0010F\u001a\u00020G2\b\u0010Z\u001a\u0004\u0018\u00010[2\b\u0010\\\u001a\u0004\u0018\u00010]H\u0002J\u0014\u0010^\u001a\u0004\u0018\u00010D2\b\u0010_\u001a\u0004\u0018\u00010DH\u0002J\b\u0010`\u001a\u00020AH\u0016J\u0010\u0010a\u001a\u00020P2\u0006\u0010b\u001a\u00020AH\u0016J\b\u0010c\u001a\u00020AH\u0016J\u0010\u0010d\u001a\u00020P2\u0006\u0010b\u001a\u00020AH\u0016J0\u0010e\u001a\u00020T2\u0006\u0010f\u001a\u00020g2\u0014\u0010h\u001a\u0010\u0012\u0004\u0012\u00020j\u0018\u00010ij\u0004\u0018\u0001`k2\b\u0010F\u001a\u0004\u0018\u00010GH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R$\u0010\b\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\t8\u0000@\u0000X\u0081.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0011\u0010\u000b\u001a\u0004\b\u0012\u0010\r\"\u0004\b\u0013\u0010\u000fR\u001e\u0010\u0014\u001a\u00020\u00158\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001e\u0010\u001a\u001a\u00020\u001b8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001e\u0010 \u001a\u00020!8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010&\u001a\u00020'8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001e\u0010,\u001a\u00020-8\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001e\u00102\u001a\u0002038\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u001e\u00108\u001a\u0002098\u0000@\u0000X\u0081.¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R\u000e\u0010>\u001a\u00020?X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020AX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006m"}, d2 = {"Lcom/disney/id/android/core/biometrics/IdentityBiometricSupport;", "Lcom/disney/id/android/core/biometrics/BiometricSupport;", "appContext", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "getAppContext", "()Landroid/content/Context;", "secureStorage", "Lcom/disney/id/android/storage/LocalStorage;", "getSecureStorage$IdentitySDK_release$annotations", "()V", "getSecureStorage$IdentitySDK_release", "()Lcom/disney/id/android/storage/LocalStorage;", "setSecureStorage$IdentitySDK_release", "(Lcom/disney/id/android/storage/LocalStorage;)V", "unsecureStorage", "getUnsecureStorage$IdentitySDK_release$annotations", "getUnsecureStorage$IdentitySDK_release", "setUnsecureStorage$IdentitySDK_release", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "getStumper$IdentitySDK_release", "()Lcom/disney/id/android/core/logging/Stumper;", "setStumper$IdentitySDK_release", "(Lcom/disney/id/android/core/logging/Stumper;)V", "siteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "getSiteConfigController$IdentitySDK_release", "()Lcom/disney/id/android/core/scalp/SiteConfigController;", "setSiteConfigController$IdentitySDK_release", "(Lcom/disney/id/android/core/scalp/SiteConfigController;)V", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "getTelemetry$IdentitySDK_release", "()Lcom/disney/id/android/telemetry/Telemetry;", "setTelemetry$IdentitySDK_release", "(Lcom/disney/id/android/telemetry/Telemetry;)V", "swid", "Lcom/disney/id/android/core/swid/SWID;", "getSwid$IdentitySDK_release", "()Lcom/disney/id/android/core/swid/SWID;", "setSwid$IdentitySDK_release", "(Lcom/disney/id/android/core/swid/SWID;)V", "session", "Lcom/disney/id/android/session/Session;", "getSession$IdentitySDK_release", "()Lcom/disney/id/android/session/Session;", "setSession$IdentitySDK_release", "(Lcom/disney/id/android/session/Session;)V", "identityConfig", "Lcom/disney/id/android/core/configuration/IdentityConfig;", "getIdentityConfig$IdentitySDK_release", "()Lcom/disney/id/android/core/configuration/IdentityConfig;", "setIdentityConfig$IdentitySDK_release", "(Lcom/disney/id/android/core/configuration/IdentityConfig;)V", "legacyBiometrics", "Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "getLegacyBiometrics$IdentitySDK_release", "()Lcom/disney/id/android/core/biometrics/V4BiometricSupport;", "setLegacyBiometrics$IdentitySDK_release", "(Lcom/disney/id/android/core/biometrics/V4BiometricSupport;)V", "gson", "Lcom/google/gson/Gson;", "biometricBypassCancelled", "", "biometricAuthenticated", "biometricsOptOutKey", "", "isOptedOut", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "getBridgeBiometricResponse", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "passedInConversationId", "(Landroid/content/Context;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "authenticate", "loginId", "(Landroid/content/Context;Ljava/lang/String;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "launchBiometricActivity", "", "isBiometricEnabled", "conversationID", "bypassAuthUI", "Lcom/disney/id/android/core/biometrics/BiometricBypassResult;", "(Landroid/content/Context;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBridgeResponseAndCompleteTrackingWithError", "response", "Lcom/google/gson/JsonObject;", IdentityBiometricSupport.STATE_KEY, "errorCategory", "Lcom/disney/id/android/error/TelemetryErrorCategory;", "errorCode", "Lcom/disney/id/android/error/TelemetryErrorCode;", "maskLoginValue", IdentityBiometricSupport.LOGIN_VALUE, "isBiometricBypassCancelled", "setBiometricBypassCancelled", "cancelled", "isBiometricAuthenticated", "setBiometricAuthenticated", "handlePpuFlow", "token", "Lcom/disney/id/android/core/token/Token;", "ppuResponseData", "Lcom/disney/id/android/network/OrchestrationResponse;", "Lcom/disney/id/android/model/CheckAuthorizationResponse;", "Lcom/disney/id/android/model/PpuResponseData;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@Instrumented
@SourceDebugExtension({"SMAP\nIdentityBiometricSupport.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityBiometricSupport.kt\ncom/disney/id/android/core/biometrics/IdentityBiometricSupport\n+ 2 LocalStorage.kt\ncom/disney/id/android/storage/LocalStorageKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,757:1\n111#2:758\n111#2:760\n111#2:761\n111#2:762\n111#2:763\n91#2:764\n91#2:769\n1#3:759\n37#4:765\n36#4,3:766\n*S KotlinDebug\n*F\n+ 1 IdentityBiometricSupport.kt\ncom/disney/id/android/core/biometrics/IdentityBiometricSupport\n*L\n225#1:758\n266#1:760\n275#1:761\n279#1:762\n452#1:763\n585#1:764\n725#1:769\n643#1:765\n643#1:766,3\n*E\n"})
public final class IdentityBiometricSupport implements BiometricSupport {
    public static final String BIOMETRICS_OPT_OUT = "biometricsOptOut";
    public static final String LOGIN_VALUE = "loginValue";
    public static final String PASSWORD_KEY = "password";
    private static final String STATE_CANCELLED_BY_USER = "cancelledByUser";
    private static final String STATE_KEY = "state";
    private static final String STATE_NOT_INITIALIZED = "notInitialized";
    private static final String STATE_OPTED_OUT = "optedOut";
    private static final String STATE_SUCCESS = "success";
    private static final String TAG = "IdentityBiometricSupport";
    private final Context appContext;
    private boolean biometricAuthenticated;
    private boolean biometricBypassCancelled;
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

    /* JADX INFO: renamed from: com.disney.id.android.core.biometrics.IdentityBiometricSupport$bypassAuthUI$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.biometrics.IdentityBiometricSupport", f = "IdentityBiometricSupport.kt", i = {0, 0, 0, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3}, l = {466, 484, 518, 552}, m = "bypassAuthUI", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, "authenticated", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, "tokenResult", "swid", "authenticated", OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "telemetryEventKey", IdentityBiometricSupport.LOGIN_VALUE, "tokenResult", "swid", "checkAuthResult", "authenticated"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityBiometricSupport.this.bypassAuthUI(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.biometrics.IdentityBiometricSupport$getBridgeBiometricResponse$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.id.android.core.biometrics.IdentityBiometricSupport", f = "IdentityBiometricSupport.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, l = {323}, m = "getBridgeBiometricResponse", n = {OneIDTrackerEvent.EVENT_PARAM_REPORTING_CONTEXT, "passedInConversationId", "response", "telemetryEventKey", "jsonResponse", "useLegacyBiometrics", "legacyPassword", "passwordToUse", "credentialsJson", IdentityBiometricSupport.LOGIN_VALUE, "password"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10"})
    static final class C02141 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$10;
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

        C02141(Continuation<? super C02141> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityBiometricSupport.this.getBridgeBiometricResponse(null, null, this);
        }
    }

    @Inject
    public IdentityBiometricSupport(Context context) {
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

    private final void updateBridgeResponseAndCompleteTrackingWithError(JsonObject response, String state, TelemetryEventKey telemetryEventKey, TelemetryErrorCategory errorCategory, TelemetryErrorCode errorCode) {
        response.addProperty(STATE_KEY, state);
        Telemetry telemetry$IdentitySDK_release = getTelemetry$IdentitySDK_release();
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format(Locale.US, "state(%s)", Arrays.copyOf(new Object[]{state}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        Telemetry.finishEvent$default(telemetry$IdentitySDK_release, telemetryEventKey, errorCategory, errorCode, str, false, null, 48, null);
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public Object authenticate(Context context, String str, TelemetryEventKey telemetryEventKey, Continuation<? super Boolean> continuation) {
        launchBiometricActivity(context, str);
        return BiometricResultManager.INSTANCE.awaitAuthenticationResult(continuation);
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public String biometricsOptOutKey() {
        return getIdentityConfig$IdentitySDK_release().getClientId() + ".biometricsOptOut";
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0233 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:101:0x0235 A[Catch: Exception -> 0x024b, TRY_ENTER, TryCatch #3 {Exception -> 0x024b, blocks: (B:96:0x020c, B:101:0x0235, B:104:0x0250), top: B:186:0x020c }] */
    /* JADX WARN: Code duplicated, block: B:106:0x0253 A[Catch: Exception -> 0x02aa, TRY_ENTER, TRY_LEAVE, TryCatch #5 {Exception -> 0x02aa, blocks: (B:98:0x0214, B:106:0x0253, B:123:0x02a4), top: B:190:0x0214 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x025b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x027b  */
    /* JADX WARN: Code duplicated, block: B:119:0x028c  */
    /* JADX WARN: Code duplicated, block: B:129:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:132:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:139:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:142:0x02fc A[Catch: Exception -> 0x034e, TryCatch #1 {Exception -> 0x034e, blocks: (B:140:0x02f4, B:142:0x02fc, B:144:0x0322, B:147:0x0353, B:149:0x0356, B:151:0x035c, B:153:0x036f), top: B:183:0x02f4 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0322 A[Catch: Exception -> 0x034e, TryCatch #1 {Exception -> 0x034e, blocks: (B:140:0x02f4, B:142:0x02fc, B:144:0x0322, B:147:0x0353, B:149:0x0356, B:151:0x035c, B:153:0x036f), top: B:183:0x02f4 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0356 A[Catch: Exception -> 0x034e, TryCatch #1 {Exception -> 0x034e, blocks: (B:140:0x02f4, B:142:0x02fc, B:144:0x0322, B:147:0x0353, B:149:0x0356, B:151:0x035c, B:153:0x036f), top: B:183:0x02f4 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x035c A[Catch: Exception -> 0x034e, TryCatch #1 {Exception -> 0x034e, blocks: (B:140:0x02f4, B:142:0x02fc, B:144:0x0322, B:147:0x0353, B:149:0x0356, B:151:0x035c, B:153:0x036f), top: B:183:0x02f4 }] */
    /* JADX WARN: Code duplicated, block: B:153:0x036f A[Catch: Exception -> 0x034e, TRY_LEAVE, TryCatch #1 {Exception -> 0x034e, blocks: (B:140:0x02f4, B:142:0x02fc, B:144:0x0322, B:147:0x0353, B:149:0x0356, B:151:0x035c, B:153:0x036f), top: B:183:0x02f4 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x0387  */
    /* JADX WARN: Code duplicated, block: B:158:0x038c A[Catch: Exception -> 0x005a, TryCatch #12 {Exception -> 0x005a, blocks: (B:16:0x0053, B:156:0x0389, B:158:0x038c, B:160:0x03b8, B:162:0x03bb, B:33:0x00b3, B:36:0x00bb, B:38:0x00c9, B:40:0x00cd, B:42:0x00d6, B:46:0x00df, B:47:0x00f1, B:49:0x00f4, B:41:0x00d2), top: B:202:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x03b8 A[Catch: Exception -> 0x005a, TryCatch #12 {Exception -> 0x005a, blocks: (B:16:0x0053, B:156:0x0389, B:158:0x038c, B:160:0x03b8, B:162:0x03bb, B:33:0x00b3, B:36:0x00bb, B:38:0x00c9, B:40:0x00cd, B:42:0x00d6, B:46:0x00df, B:47:0x00f1, B:49:0x00f4, B:41:0x00d2), top: B:202:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03bb A[Catch: Exception -> 0x005a, TRY_LEAVE, TryCatch #12 {Exception -> 0x005a, blocks: (B:16:0x0053, B:156:0x0389, B:158:0x038c, B:160:0x03b8, B:162:0x03bb, B:33:0x00b3, B:36:0x00bb, B:38:0x00c9, B:40:0x00cd, B:42:0x00d6, B:46:0x00df, B:47:0x00f1, B:49:0x00f4, B:41:0x00d2), top: B:202:0x0031 }] */
    /* JADX WARN: Code duplicated, block: B:174:0x03e5 A[Catch: Exception -> 0x0195, TryCatch #8 {Exception -> 0x0195, blocks: (B:67:0x0175, B:69:0x017d, B:72:0x0185, B:74:0x018f, B:172:0x03d2, B:174:0x03e5, B:175:0x03fa), top: B:196:0x0175 }] */
    /* JADX WARN: Code duplicated, block: B:178:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:181:0x0290 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:190:0x0214 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x019c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:197:0x025d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x018f A[Catch: Exception -> 0x0195, TRY_LEAVE, TryCatch #8 {Exception -> 0x0195, blocks: (B:67:0x0175, B:69:0x017d, B:72:0x0185, B:74:0x018f, B:172:0x03d2, B:174:0x03e5, B:175:0x03fa), top: B:196:0x0175 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01b1 A[Catch: Exception -> 0x01c9, TRY_LEAVE, TryCatch #6 {Exception -> 0x01c9, blocks: (B:79:0x019c, B:81:0x01b1), top: B:192:0x019c }] */
    /* JADX WARN: Code duplicated, block: B:85:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:88:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code duplicated, block: B:95:0x0203  */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x02fc, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:144:0x0322, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:178:0x03ff, please report this as an issue */
    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public Object bypassAuthUI(Context context, TelemetryEventKey telemetryEventKey, Continuation<? super BiometricBypassResult> continuation) {
        AnonymousClass1 anonymousClass1;
        String str;
        Context context2;
        TelemetryEventKey telemetryEventKey2;
        boolean z;
        String str2;
        Context context3;
        TelemetryEventKey telemetryEventKey3;
        TokenResult tokenResult;
        String subject;
        TelemetryEventKey telemetryEventKey4;
        Object objCheckAuthorization;
        TokenResult tokenResult2;
        String str3;
        boolean z2;
        String str4;
        Context context4;
        TelemetryEventKey telemetryEventKey5;
        TelemetryEventKey telemetryEventKey6;
        CheckAuthorizationResult checkAuthorizationResult;
        TelemetryEventKey telemetryEventKey7;
        TelemetryEventKey telemetryEventKey8;
        TelemetryEventKey telemetryEventKey9;
        ServiceGuestResult serviceGuestResult;
        TelemetryEventKey telemetryEventKey10 = telemetryEventKey;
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
        Object objAuthenticate = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        try {
            try {
                if (i2 == 0) {
                    ResultKt.throwOnFailure(objAuthenticate);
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
                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(context);
                    anonymousClass2.L$1 = telemetryEventKey10;
                    anonymousClass2.L$2 = str;
                    anonymousClass2.label = 1;
                    context2 = context;
                    objAuthenticate = authenticate(context2, strMaskLoginValue, telemetryEventKey10, anonymousClass2);
                    if (objAuthenticate != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                if (i2 == 1) {
                    str = (String) anonymousClass2.L$2;
                    telemetryEventKey10 = (TelemetryEventKey) anonymousClass2.L$1;
                    context2 = (Context) anonymousClass2.L$0;
                    ResultKt.throwOnFailure(objAuthenticate);
                } else if (i2 != 2) {
                    if (i2 == 3) {
                        boolean z3 = anonymousClass2.Z$0;
                        String str6 = (String) anonymousClass2.L$4;
                        TokenResult tokenResult3 = (TokenResult) anonymousClass2.L$3;
                        String str7 = (String) anonymousClass2.L$2;
                        telemetryEventKey6 = (TelemetryEventKey) anonymousClass2.L$1;
                        context4 = (Context) anonymousClass2.L$0;
                        try {
                            ResultKt.throwOnFailure(objAuthenticate);
                            z2 = z3;
                            tokenResult2 = tokenResult3;
                            str3 = str7;
                            str4 = str6;
                            telemetryEventKey5 = telemetryEventKey6;
                            try {
                                checkAuthorizationResult = (CheckAuthorizationResult) objAuthenticate;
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
                                    String str8 = str3;
                                    telemetryEventKey8 = telemetryEventKey5;
                                    try {
                                        Session session$IdentitySDK_release = getSession$IdentitySDK_release();
                                        String accessToken = tokenResult2.getToken().getAccessToken();
                                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                                        anonymousClass2.L$1 = telemetryEventKey8;
                                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                                        anonymousClass2.L$3 = tokenResult2;
                                        anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str4);
                                        anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(checkAuthorizationResult);
                                        anonymousClass2.Z$0 = z2;
                                        anonymousClass2.label = 4;
                                        try {
                                            objAuthenticate = session$IdentitySDK_release.fetchGuest(str4, accessToken, telemetryEventKey8, null, anonymousClass2);
                                            if (objAuthenticate != coroutine_suspended) {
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
                    if (i2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    tokenResult2 = (TokenResult) anonymousClass2.L$3;
                    TelemetryEventKey telemetryEventKey11 = (TelemetryEventKey) anonymousClass2.L$1;
                    ResultKt.throwOnFailure(objAuthenticate);
                    telemetryEventKey9 = telemetryEventKey11;
                    try {
                        serviceGuestResult = (ServiceGuestResult) objAuthenticate;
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
                    z = anonymousClass2.Z$0;
                    str2 = (String) anonymousClass2.L$2;
                    TelemetryEventKey telemetryEventKey13 = (TelemetryEventKey) anonymousClass2.L$1;
                    Context context5 = (Context) anonymousClass2.L$0;
                    try {
                        ResultKt.throwOnFailure(objAuthenticate);
                        telemetryEventKey3 = telemetryEventKey13;
                        context3 = context5;
                        try {
                            tokenResult = (TokenResult) objAuthenticate;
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
                                        telemetryEventKey2 = telemetryEventKey3;
                                        telemetryEventKey10 = telemetryEventKey2;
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
                                    anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                                    anonymousClass2.L$1 = telemetryEventKey4;
                                    anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                                    anonymousClass2.L$3 = tokenResult;
                                    anonymousClass2.L$4 = subject;
                                    anonymousClass2.Z$0 = z;
                                    anonymousClass2.label = 3;
                                    try {
                                        objCheckAuthorization = session$IdentitySDK_release2.checkAuthorization(telemetryEventKey4, null, subject, accessToken2, anonymousClass2);
                                        if (objCheckAuthorization != coroutine_suspended) {
                                            boolean z4 = z;
                                            tokenResult2 = tokenResult;
                                            objAuthenticate = objCheckAuthorization;
                                            str3 = str2;
                                            z2 = z4;
                                            str4 = subject;
                                            context4 = context3;
                                            telemetryEventKey5 = telemetryEventKey4;
                                            checkAuthorizationResult = (CheckAuthorizationResult) objAuthenticate;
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
                                                String str9 = str3;
                                                telemetryEventKey8 = telemetryEventKey5;
                                                Session session$IdentitySDK_release3 = getSession$IdentitySDK_release();
                                                String accessToken3 = tokenResult2.getToken().getAccessToken();
                                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                                                anonymousClass2.L$1 = telemetryEventKey8;
                                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str9);
                                                anonymousClass2.L$3 = tokenResult2;
                                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str4);
                                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(checkAuthorizationResult);
                                                anonymousClass2.Z$0 = z2;
                                                anonymousClass2.label = 4;
                                                objAuthenticate = session$IdentitySDK_release3.fetchGuest(str4, accessToken3, telemetryEventKey8, null, anonymousClass2);
                                                if (objAuthenticate != coroutine_suspended) {
                                                    telemetryEventKey9 = telemetryEventKey8;
                                                    serviceGuestResult = (ServiceGuestResult) objAuthenticate;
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
                        telemetryEventKey10 = telemetryEventKey13;
                    }
                }
                boolean zBooleanValue = ((Boolean) objAuthenticate).booleanValue();
                setBiometricAuthenticated(zBooleanValue);
                if (!zBooleanValue) {
                    setBiometricBypassCancelled(true);
                    if (telemetryEventKey2 != null) {
                        Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "authenticated(false)", null, null, 54, null);
                    }
                    return BiometricBypassResult.PromptStandardUI.INSTANCE;
                }
                if (telemetryEventKey2 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey2, null, null, "authenticated(true)", null, null, 54, null);
                }
                Session session$IdentitySDK_release4 = getSession$IdentitySDK_release();
                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(context2);
                anonymousClass2.L$1 = telemetryEventKey2;
                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str);
                anonymousClass2.Z$0 = zBooleanValue;
                anonymousClass2.label = 2;
                Object objExchangeSSOToken = session$IdentitySDK_release4.exchangeSSOToken(str, telemetryEventKey2, null, anonymousClass2);
                if (objExchangeSSOToken != coroutine_suspended) {
                    String str10 = str;
                    z = zBooleanValue;
                    objAuthenticate = objExchangeSSOToken;
                    str2 = str10;
                    context3 = context2;
                    telemetryEventKey3 = telemetryEventKey2;
                    tokenResult = (TokenResult) objAuthenticate;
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
                        anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(context3);
                        anonymousClass2.L$1 = telemetryEventKey4;
                        anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str2);
                        anonymousClass2.L$3 = tokenResult;
                        anonymousClass2.L$4 = subject;
                        anonymousClass2.Z$0 = z;
                        anonymousClass2.label = 3;
                        objCheckAuthorization = session$IdentitySDK_release5.checkAuthorization(telemetryEventKey4, null, subject, accessToken4, anonymousClass2);
                        if (objCheckAuthorization != coroutine_suspended) {
                            boolean z5 = z;
                            tokenResult2 = tokenResult;
                            objAuthenticate = objCheckAuthorization;
                            str3 = str2;
                            z2 = z5;
                            str4 = subject;
                            context4 = context3;
                            telemetryEventKey5 = telemetryEventKey4;
                            checkAuthorizationResult = (CheckAuthorizationResult) objAuthenticate;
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
                                String str11 = str3;
                                telemetryEventKey8 = telemetryEventKey5;
                                Session session$IdentitySDK_release6 = getSession$IdentitySDK_release();
                                String accessToken5 = tokenResult2.getToken().getAccessToken();
                                anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(context4);
                                anonymousClass2.L$1 = telemetryEventKey8;
                                anonymousClass2.L$2 = SpillingKt.nullOutSpilledVariable(str11);
                                anonymousClass2.L$3 = tokenResult2;
                                anonymousClass2.L$4 = SpillingKt.nullOutSpilledVariable(str4);
                                anonymousClass2.L$5 = SpillingKt.nullOutSpilledVariable(checkAuthorizationResult);
                                anonymousClass2.Z$0 = z2;
                                anonymousClass2.label = 4;
                                objAuthenticate = session$IdentitySDK_release6.fetchGuest(str4, accessToken5, telemetryEventKey8, null, anonymousClass2);
                                if (objAuthenticate != coroutine_suspended) {
                                    telemetryEventKey9 = telemetryEventKey8;
                                    serviceGuestResult = (ServiceGuestResult) objAuthenticate;
                                    if (serviceGuestResult.getError() == null) {
                                        if (serviceGuestResult.getGuest() == null) {
                                            Stumper.e$default(getStumper$IdentitySDK_release(), TAG, "Refresh guest failed missing guest", LogCategory.DEFAULT, null, 8, null);
                                            if (telemetryEventKey9 != null) {
                                                Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey9, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_MISSING_GUEST, null, null, null, 56, null);
                                            }
                                            return BiometricBypassResult.PromptStandardUI.INSTANCE;
                                        }
                                        TelemetryEventKey telemetryEventKey15 = telemetryEventKey9;
                                        getSecureStorage$IdentitySDK_release().put(IdentityBridgeKt.tokenKey(getIdentityConfig$IdentitySDK_release()), tokenResult2.getToken(), Token.class, telemetryEventKey15);
                                        getSession$IdentitySDK_release().storeGuest(serviceGuestResult.getGuest(), telemetryEventKey15);
                                        if (getSession$IdentitySDK_release().loadGuestFromStorage(telemetryEventKey15)) {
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
                if (telemetryEventKey10 != null) {
                    Telemetry.appendCodes$default(getTelemetry$IdentitySDK_release(), telemetryEventKey10, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON, "exception(" + e.getMessage() + ")", null, null, 48, null);
                }
                getStumper$IdentitySDK_release().e(TAG, "Error during biometric bypass", LogCategory.DEFAULT, e);
                return BiometricBypassResult.PromptStandardUI.INSTANCE;
            }
            telemetryEventKey2 = telemetryEventKey10;
        } catch (Exception e16) {
            e = e16;
        }
    }

    public final Context getAppContext() {
        return this.appContext;
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:29:0x0103  */
    /* JADX WARN: Code duplicated, block: B:31:0x0107  */
    /* JADX WARN: Code duplicated, block: B:32:0x010c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0113  */
    /* JADX WARN: Code duplicated, block: B:65:0x0240  */
    /* JADX WARN: Code duplicated, block: B:67:0x0259  */
    /* JADX WARN: Code duplicated, block: B:69:0x0267  */
    /* JADX WARN: Code duplicated, block: B:71:0x0283  */
    /* JADX WARN: Code duplicated, block: B:72:0x028f  */
    /* JADX WARN: Code duplicated, block: B:74:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:75:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public Object getBridgeBiometricResponse(Context context, String str, Continuation<? super String> continuation) {
        C02141 c02141;
        TelemetryEventKey telemetryEventKey;
        JsonObject jsonObject;
        Ref.BooleanRef booleanRef;
        String str2;
        String str3;
        Gson gson;
        Object objFromJson;
        TelemetryEventKey telemetryEventKey2;
        JsonObject jsonObject2;
        Ref.BooleanRef booleanRef2;
        JsonObject jsonObject3;
        JsonObject jsonObject4;
        JsonObject jsonObject5;
        boolean zAuthenticateAndDecryptPassword;
        JsonObject jsonObject6;
        String strOptString;
        IdentityBiometricSupport identityBiometricSupport = this;
        if (continuation instanceof C02141) {
            c02141 = (C02141) continuation;
            int i = c02141.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c02141.label = i - Integer.MIN_VALUE;
            } else {
                c02141 = identityBiometricSupport.new C02141(continuation);
            }
        } else {
            c02141 = identityBiometricSupport.new C02141(continuation);
        }
        Object obj = c02141.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c02141.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            if (!identityBiometricSupport.isBiometricEnabled(str)) {
                return "";
            }
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(identityBiometricSupport.getTelemetry$IdentitySDK_release(), str, EventAction.LOG_BIOMETRIC_ATTEMPT, null, null, null, false, null, null, 252, null);
            JsonObject jsonObject7 = new JsonObject();
            if (identityBiometricSupport.isOptedOut(telemetryEventKeyStartEvent$default)) {
                Stumper.d$default(identityBiometricSupport.getStumper$IdentitySDK_release(), TAG, "User is optedOut", null, null, 12, null);
                jsonObject = jsonObject7;
                identityBiometricSupport.updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_OPTED_OUT, telemetryEventKeyStartEvent$default, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null);
            } else {
                telemetryEventKey = telemetryEventKeyStartEvent$default;
                jsonObject = jsonObject7;
                booleanRef = new Ref.BooleanRef();
                String str4 = null;
                String str5 = (String) identityBiometricSupport.getSecureStorage$IdentitySDK_release().getOptional(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, null, String.class, telemetryEventKey);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = "";
                if (str5 == null) {
                    str2 = (String) identityBiometricSupport.getSecureStorage$IdentitySDK_release().getOptional("password", null, String.class, telemetryEventKey);
                    if (str2 != null) {
                        gson = identityBiometricSupport.gson;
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
                        Stumper.d$default(identityBiometricSupport.getStumper$IdentitySDK_release(), TAG, "Using LegacyPassword", null, null, 12, null);
                        booleanRef.element = true;
                        objectRef.element = str6;
                    } else {
                        str2 = (String) identityBiometricSupport.getSecureStorage$IdentitySDK_release().getOptional("password", null, String.class, telemetryEventKey);
                        if (str2 != null) {
                            gson = identityBiometricSupport.gson;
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
                JsonObject jsonObject8 = new JsonObject();
                String str7 = (String) identityBiometricSupport.getSecureStorage$IdentitySDK_release().getOptional(LOGIN_VALUE, null, String.class, telemetryEventKey);
                if (str7 != null) {
                    Gson gson2 = identityBiometricSupport.gson;
                    str4 = (String) (gson2 == null ? gson2.fromJson(str7, String.class) : GsonInstrumentation.fromJson(gson2, str7, String.class));
                }
                jsonObject8.addProperty(LOGIN_VALUE, str4);
                jsonObject8.addProperty("password", (String) objectRef.element);
                String strOptString2 = LegacyBiometricSupportKt.optString(jsonObject8, LOGIN_VALUE);
                String strOptString3 = LegacyBiometricSupportKt.optString(jsonObject8, "password");
                if (strOptString2.length() == 0 || strOptString3.length() == 0) {
                    Stumper.d$default(identityBiometricSupport.getStumper$IdentitySDK_release(), TAG, "LoginValue or Password was empty", null, null, 12, null);
                    identityBiometricSupport.updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_NOT_INITIALIZED, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, TelemetryErrorCode.ERROR_CODE_INVALID_VALUE);
                } else {
                    jsonObject.addProperty(LOGIN_VALUE, strOptString2);
                    if (getBiometricBypassCancelled()) {
                        updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_CANCELLED_BY_USER, telemetryEventKey, null, null);
                    } else {
                        identityBiometricSupport = this;
                        if (identityBiometricSupport.getBiometricAuthenticated()) {
                            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "User already authenticated", null, null, 12, null);
                            jsonObject4 = jsonObject;
                            jsonObject5 = jsonObject8;
                            zAuthenticateAndDecryptPassword = true;
                        } else if (booleanRef.element) {
                            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Using Legacy Biometrics Code", null, null, 12, null);
                            Telemetry.appendCodes$default(identityBiometricSupport.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, "used(legacyBiometrics)", null, null, 54, null);
                            jsonObject4 = jsonObject;
                            jsonObject5 = jsonObject8;
                            zAuthenticateAndDecryptPassword = identityBiometricSupport.getLegacyBiometrics$IdentitySDK_release().authenticateAndDecryptPassword(context, telemetryEventKey, jsonObject8);
                        } else {
                            Context applicationContext = context.getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                            String strMaskLoginValue = identityBiometricSupport.maskLoginValue(strOptString2);
                            c02141.L$0 = SpillingKt.nullOutSpilledVariable(context);
                            c02141.L$1 = SpillingKt.nullOutSpilledVariable(str);
                            c02141.L$2 = SpillingKt.nullOutSpilledVariable("");
                            c02141.L$3 = telemetryEventKey;
                            c02141.L$4 = jsonObject;
                            c02141.L$5 = booleanRef;
                            c02141.L$6 = SpillingKt.nullOutSpilledVariable(str5);
                            c02141.L$7 = SpillingKt.nullOutSpilledVariable(objectRef);
                            c02141.L$8 = jsonObject8;
                            c02141.L$9 = SpillingKt.nullOutSpilledVariable(strOptString2);
                            c02141.L$10 = SpillingKt.nullOutSpilledVariable(strOptString3);
                            c02141.label = 1;
                            Object objAuthenticate = identityBiometricSupport.authenticate(applicationContext, strMaskLoginValue, telemetryEventKey, c02141);
                            if (objAuthenticate == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            telemetryEventKey2 = telemetryEventKey;
                            jsonObject2 = jsonObject8;
                            booleanRef2 = booleanRef;
                            jsonObject3 = jsonObject;
                            obj = objAuthenticate;
                        }
                        if (zAuthenticateAndDecryptPassword) {
                            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication successful", null, null, 12, null);
                            strOptString = LegacyBiometricSupportKt.optString(jsonObject5, "password");
                            if (strOptString.length() > 0) {
                                jsonObject4.addProperty("password", strOptString);
                                jsonObject4.addProperty(STATE_KEY, "success");
                                if (booleanRef.element) {
                                    identityBiometricSupport.getSecureStorage$IdentitySDK_release().remove(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, telemetryEventKey);
                                }
                                Telemetry.finishEvent$default(identityBiometricSupport.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                                jsonObject = jsonObject4;
                            } else {
                                jsonObject = jsonObject4;
                                identityBiometricSupport.updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_NOT_INITIALIZED, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON);
                            }
                        } else {
                            jsonObject6 = jsonObject4;
                            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication Failed", null, null, 12, null);
                            if (jsonObject5.has(LOGIN_VALUE)) {
                                jsonObject = jsonObject6;
                                updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_CANCELLED_BY_USER, telemetryEventKey, null, null);
                            } else {
                                jsonObject6.remove(LOGIN_VALUE);
                                jsonObject = jsonObject6;
                                updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_NOT_INITIALIZED, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null);
                            }
                        }
                    }
                }
            }
            String string = jsonObject.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        jsonObject2 = (JsonObject) c02141.L$8;
        booleanRef2 = (Ref.BooleanRef) c02141.L$5;
        jsonObject3 = (JsonObject) c02141.L$4;
        telemetryEventKey2 = (TelemetryEventKey) c02141.L$3;
        ResultKt.throwOnFailure(obj);
        JsonObject jsonObject9 = jsonObject3;
        zAuthenticateAndDecryptPassword = ((Boolean) obj).booleanValue();
        jsonObject5 = jsonObject2;
        telemetryEventKey = telemetryEventKey2;
        jsonObject4 = jsonObject9;
        booleanRef = booleanRef2;
        if (zAuthenticateAndDecryptPassword) {
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication successful", null, null, 12, null);
            strOptString = LegacyBiometricSupportKt.optString(jsonObject5, "password");
            if (strOptString.length() > 0) {
                jsonObject4.addProperty("password", strOptString);
                jsonObject4.addProperty(STATE_KEY, "success");
                if (booleanRef.element) {
                    identityBiometricSupport.getSecureStorage$IdentitySDK_release().remove(IdentityMigrationHandler.LEGACY_PASSWORD_STAGING_KEY, telemetryEventKey);
                }
                Telemetry.finishEvent$default(identityBiometricSupport.getTelemetry$IdentitySDK_release(), telemetryEventKey, null, null, null, false, null, 62, null);
                jsonObject = jsonObject4;
            } else {
                jsonObject = jsonObject4;
                identityBiometricSupport.updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_NOT_INITIALIZED, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_INVALID_JSON);
            }
        } else {
            jsonObject6 = jsonObject4;
            Stumper.Companion.d$default(Stumper.INSTANCE, TAG, "Authentication Failed", null, null, 12, null);
            if (jsonObject5.has(LOGIN_VALUE)) {
                jsonObject6.remove(LOGIN_VALUE);
                jsonObject = jsonObject6;
                updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_NOT_INITIALIZED, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_FAILURE_BY_DESIGN, null);
            } else {
                jsonObject = jsonObject6;
                updateBridgeResponseAndCompleteTrackingWithError(jsonObject, STATE_CANCELLED_BY_USER, telemetryEventKey, null, null);
            }
        }
        String string2 = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    public final IdentityConfig getIdentityConfig$IdentitySDK_release() {
        IdentityConfig identityConfig = this.identityConfig;
        if (identityConfig != null) {
            return identityConfig;
        }
        Intrinsics.throwUninitializedPropertyAccessException("identityConfig");
        return null;
    }

    public final V4BiometricSupport getLegacyBiometrics$IdentitySDK_release() {
        V4BiometricSupport v4BiometricSupport = this.legacyBiometrics;
        if (v4BiometricSupport != null) {
            return v4BiometricSupport;
        }
        Intrinsics.throwUninitializedPropertyAccessException("legacyBiometrics");
        return null;
    }

    public final LocalStorage getSecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.secureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("secureStorage");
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

    public final SiteConfigController getSiteConfigController$IdentitySDK_release() {
        SiteConfigController siteConfigController = this.siteConfigController;
        if (siteConfigController != null) {
            return siteConfigController;
        }
        Intrinsics.throwUninitializedPropertyAccessException("siteConfigController");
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

    public final SWID getSwid$IdentitySDK_release() {
        SWID swid = this.swid;
        if (swid != null) {
            return swid;
        }
        Intrinsics.throwUninitializedPropertyAccessException("swid");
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

    public final LocalStorage getUnsecureStorage$IdentitySDK_release() {
        LocalStorage localStorage = this.unsecureStorage;
        if (localStorage != null) {
            return localStorage;
        }
        Intrinsics.throwUninitializedPropertyAccessException("unsecureStorage");
        return null;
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
    public boolean isBiometricEnabled(String conversationID) {
        boolean z = e.h(this.appContext).b(15) == 0;
        if (!z && e.h(this.appContext).b(255) == 0) {
            Telemetry.startEvent$default(getTelemetry$IdentitySDK_release(), conversationID, EventAction.LOG_BIOMETRIC_WEAK, null, null, null, true, null, null, 220, null);
            Stumper.d$default(getStumper$IdentitySDK_release(), TAG, "The device has Biometric Class 2 (Weak) but not Strong, meaning it does not support biometrics for Disney Identity purposes.", null, null, 12, null);
        }
        return z && getSiteConfigController$IdentitySDK_release().isBiometricEnabledForClient();
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public boolean isOptedOut(TelemetryEventKey telemetryEventKey) {
        String str = null;
        String str2 = (String) getSecureStorage$IdentitySDK_release().getOptional(biometricsOptOutKey(), null, String.class, telemetryEventKey);
        if (str2 != null) {
            Gson gson = this.gson;
            str = (String) (gson == null ? gson.fromJson(str2, String.class) : GsonInstrumentation.fromJson(gson, str2, String.class));
        }
        return Intrinsics.areEqual(str, "true");
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public void setBiometricAuthenticated(boolean cancelled) {
        this.biometricAuthenticated = cancelled;
    }

    @Override // com.disney.id.android.core.biometrics.BiometricSupport
    public void setBiometricBypassCancelled(boolean cancelled) {
        this.biometricBypassCancelled = cancelled;
    }

    public final void setIdentityConfig$IdentitySDK_release(IdentityConfig identityConfig) {
        Intrinsics.checkNotNullParameter(identityConfig, "<set-?>");
        this.identityConfig = identityConfig;
    }

    public final void setLegacyBiometrics$IdentitySDK_release(V4BiometricSupport v4BiometricSupport) {
        Intrinsics.checkNotNullParameter(v4BiometricSupport, "<set-?>");
        this.legacyBiometrics = v4BiometricSupport;
    }

    public final void setSecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.secureStorage = localStorage;
    }

    public final void setSession$IdentitySDK_release(Session session) {
        Intrinsics.checkNotNullParameter(session, "<set-?>");
        this.session = session;
    }

    public final void setSiteConfigController$IdentitySDK_release(SiteConfigController siteConfigController) {
        Intrinsics.checkNotNullParameter(siteConfigController, "<set-?>");
        this.siteConfigController = siteConfigController;
    }

    public final void setStumper$IdentitySDK_release(Stumper stumper) {
        Intrinsics.checkNotNullParameter(stumper, "<set-?>");
        this.stumper = stumper;
    }

    public final void setSwid$IdentitySDK_release(SWID swid) {
        Intrinsics.checkNotNullParameter(swid, "<set-?>");
        this.swid = swid;
    }

    public final void setTelemetry$IdentitySDK_release(Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(telemetry, "<set-?>");
        this.telemetry = telemetry;
    }

    public final void setUnsecureStorage$IdentitySDK_release(LocalStorage localStorage) {
        Intrinsics.checkNotNullParameter(localStorage, "<set-?>");
        this.unsecureStorage = localStorage;
    }
}
