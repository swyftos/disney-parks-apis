package com.disney.id.android.core.recaptcha;

import android.app.Application;
import android.content.Context;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.bridge.BridgeResult;
import com.disney.id.android.core.logging.LogCategory;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.InternalSDKError;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.lightbox.LightboxActivity;
import com.disney.id.android.model.Recaptcha;
import com.disney.id.android.telemetry.EventAction;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.android.recaptcha.RecaptchaClient;
import com.google.android.recaptcha.RecaptchaException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.k3;
import kotlinx.coroutines.m3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wo0.a;
import wo0.g;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 -2\u00020\u0001:\u0001-B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ!\u0010\u000f\u001a\u00020\u000e2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J*\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0082@¢\u0006\u0004\b\u0015\u0010\u0016J4\u0010\u001b\u001a\u00020\u000e2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b\u001b\u0010\u001cJ2\u0010 \u001a\u00020\u001f2\u0006\u0010\u0011\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\"R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010#R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010$R\u0014\u0010&\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010*\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u0010+R\u001c\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0(8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010+¨\u0006."}, d2 = {"Lcom/disney/id/android/core/recaptcha/IdentityRecaptchaProvider;", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "Landroid/content/Context;", "appContext", "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "<init>", "(Landroid/content/Context;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;)V", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "parentEventKey", C4Constants.LogDomain.DEFAULT, UXProxyConstants.Telemetry.REASON_KEY, C4Constants.LogDomain.DEFAULT, "emitSkippedInit", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Ljava/lang/String;)V", UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, C4Constants.LogDomain.DEFAULT, BridgeResult.TIMEOUT, "Lcom/disney/id/android/core/recaptcha/ClientResult;", "getClient", "(Ljava/lang/String;JLcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/model/Recaptcha;", "recaptcha", C4Constants.LogDomain.DEFAULT, "hasSessionProvider", "initialize", "(Lcom/disney/id/android/model/Recaptcha;JZLcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/google/android/recaptcha/RecaptchaAction;", "action", "Lcom/disney/id/android/core/recaptcha/RecaptchaResult;", "execute", "(Ljava/lang/String;Lcom/google/android/recaptcha/RecaptchaAction;JLcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/content/Context;", "Lcom/disney/id/android/core/logging/Stumper;", "Lcom/disney/id/android/telemetry/Telemetry;", "Lwo0/a;", "mutex", "Lwo0/a;", "Ljava/util/concurrent/atomic/AtomicReference;", "Lcom/google/android/recaptcha/RecaptchaClient;", "cachedClient", "Ljava/util/concurrent/atomic/AtomicReference;", "cachedSiteKey", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nIdentityRecaptchaProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IdentityRecaptchaProvider.kt\ncom/disney/id/android/core/recaptcha/IdentityRecaptchaProvider\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,359:1\n116#2,11:360\n116#2,10:371\n*S KotlinDebug\n*F\n+ 1 IdentityRecaptchaProvider.kt\ncom/disney/id/android/core/recaptcha/IdentityRecaptchaProvider\n*L\n144#1:360,11\n169#1:371,10\n*E\n"})
public final class IdentityRecaptchaProvider implements RecaptchaProvider {

    @NotNull
    private static final String ERROR_NO_APPLICATION_CONTEXT = "noApplicationContext";

    @NotNull
    private static final String OUTCOME_CANCELLED = "cancelled";

    @NotNull
    private static final String OUTCOME_FAILED = "failed";

    @NotNull
    private static final String OUTCOME_SKIPPED = "skipped";

    @NotNull
    private static final String OUTCOME_SUCCESS = "success";

    @NotNull
    private static final String OUTCOME_TIMED_OUT = "timedOut";

    @NotNull
    private static final String REASON_DISABLED = "disabled";

    @NotNull
    private static final String REASON_EMPTY_SITE_KEY = "emptySiteKey";

    @NotNull
    private static final String REASON_NO_CLIENT = "noClient";

    @NotNull
    private static final String REASON_NO_CONFIG = "noConfig";

    @NotNull
    private static final String REASON_NO_SESSION_PROVIDER = "noSessionProvider";

    @NotNull
    private static final String TAG = "IdentityRecaptchaProvider";

    @NotNull
    private final Context appContext;

    @NotNull
    private final AtomicReference<RecaptchaClient> cachedClient;

    @NotNull
    private final AtomicReference<String> cachedSiteKey;

    @NotNull
    private final a mutex;

    @Nullable
    private final Stumper stumper;

    @NotNull
    private final Telemetry telemetry;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/disney/id/android/core/recaptcha/IdentityRecaptchaProvider$Companion;", C4Constants.LogDomain.DEFAULT, "<init>", "()V", "TAG", C4Constants.LogDomain.DEFAULT, "OUTCOME_SUCCESS", "OUTCOME_CANCELLED", "OUTCOME_FAILED", "OUTCOME_TIMED_OUT", "OUTCOME_SKIPPED", "executeInfo", "outcome", LightboxActivity.ACTION_NAME_EXTRA, UXProxyConstants.Telemetry.DETAIL_KEY, "ERROR_NO_APPLICATION_CONTEXT", "REASON_NO_CONFIG", "REASON_DISABLED", "REASON_EMPTY_SITE_KEY", "REASON_NO_CLIENT", "REASON_NO_SESSION_PROVIDER", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String executeInfo(String outcome, String actionName, String detail) {
            String str = "outcome(" + outcome + "),action(" + actionName + ")";
            if (detail == null || detail.length() == 0) {
                return str;
            }
            return str + "," + detail;
        }

        static /* synthetic */ String executeInfo$default(Companion companion, String str, String str2, String str3, int i, Object obj) {
            if ((i & 4) != 0) {
                str3 = null;
            }
            return companion.executeInfo(str, str2, str3);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider$execute$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider", f = "IdentityRecaptchaProvider.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {365, 170, 201}, m = "execute", n = {UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, "action", "parentEventKey", "$this$withLock_u24default$iv", BridgeResult.TIMEOUT, "$i$f$withLock", UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, "action", "parentEventKey", "$this$withLock_u24default$iv", BridgeResult.TIMEOUT, "$i$f$withLock", "$i$a$-withLock$default-IdentityRecaptchaProvider$execute$2", UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, "action", "parentEventKey", "$this$withLock_u24default$iv", "executeEventKey", "client", BridgeResult.TIMEOUT, "$i$f$withLock", "$i$a$-withLock$default-IdentityRecaptchaProvider$execute$2"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "I$0", "I$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityRecaptchaProvider.this.execute(null, null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider$getClient$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider", f = "IdentityRecaptchaProvider.kt", i = {0, 0, 0, 0, 0, 0, 0}, l = {307}, m = "getClient", n = {UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, "parentEventKey", "existingClient", "existingSiteKey", "initEventKey", "application", BridgeResult.TIMEOUT}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0"})
    static final class C01171 extends ContinuationImpl {
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C01171(Continuation<? super C01171> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityRecaptchaProvider.this.getClient(null, 0L, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider$initialize$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.recaptcha.IdentityRecaptchaProvider", f = "IdentityRecaptchaProvider.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {365, 145}, m = "initialize", n = {"recaptcha", "parentEventKey", UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, "$this$withLock_u24default$iv", BridgeResult.TIMEOUT, "hasSessionProvider", "$i$f$withLock", "recaptcha", "parentEventKey", UXProxyConstants.InvisibleChallenge.SITE_KEY_KEY, "$this$withLock_u24default$iv", BridgeResult.TIMEOUT, "hasSessionProvider", "$i$f$withLock", "$i$a$-withLock$default-IdentityRecaptchaProvider$initialize$2"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "Z$0", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "Z$0", "I$0", "I$1"})
    static final class C01181 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        C01181(Continuation<? super C01181> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return IdentityRecaptchaProvider.this.initialize(null, 0L, false, null, this);
        }
    }

    public IdentityRecaptchaProvider(@NotNull Context context, @Nullable Stumper stumper, @NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(context, "appContext");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.appContext = context;
        this.stumper = stumper;
        this.telemetry = telemetry;
        this.mutex = g.b(false, 1, (Object) null);
        this.cachedClient = new AtomicReference<>(null);
        this.cachedSiteKey = new AtomicReference<>(null);
    }

    private final void emitSkippedInit(TelemetryEventKey parentEventKey, String reason) {
        Telemetry telemetry = this.telemetry;
        String conversationId = parentEventKey != null ? parentEventKey.getConversationId() : null;
        Telemetry.startEvent$default(telemetry, conversationId, EventAction.EVENT_RECAPTCHA_INIT, "outcome(skipped),reason(" + reason + ")", null, null, true, null, null, 216, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    public final Object getClient(String str, long j, TelemetryEventKey telemetryEventKey, Continuation<? super ClientResult> continuation) {
        C01171 c01171;
        TelemetryEventKey telemetryEventKey2;
        Throwable th;
        TelemetryEventKey telemetryEventKey3;
        CancellationException e;
        RecaptchaException e2;
        TelemetryEventKey telemetryEventKey4;
        String str2 = str;
        if (continuation instanceof C01171) {
            c01171 = (C01171) continuation;
            int i = c01171.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                c01171.label = i - Integer.MIN_VALUE;
            } else {
                c01171 = new C01171(continuation);
            }
        } else {
            c01171 = new C01171(continuation);
        }
        Object objD = c01171.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c01171.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objD);
            RecaptchaClient recaptchaClient = this.cachedClient.get();
            String str3 = this.cachedSiteKey.get();
            if (recaptchaClient != null) {
                if (str3 == null || Intrinsics.areEqual(str3, str2)) {
                    return new ClientResult.Success(recaptchaClient);
                }
                Stumper stumper = this.stumper;
                if (stumper != null) {
                    Stumper.w$default(stumper, TAG, "Site key conflict — client is already initialized with a different site key. Only one site key is supported per app runtime.", LogCategory.SECURE, null, 8, null);
                }
                return new ClientResult.Failure(new InternalSDKError.Invalid("reCAPTCHA site key conflict: only one site key can be used per runtime. Existing key and requested key differ."));
            }
            TelemetryEventKey telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(this.telemetry, telemetryEventKey != null ? telemetryEventKey.getConversationId() : null, EventAction.EVENT_RECAPTCHA_INIT, null, null, null, false, null, null, 252, null);
            Context applicationContext = this.appContext.getApplicationContext();
            Application application = applicationContext instanceof Application ? (Application) applicationContext : null;
            if (application == null) {
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKeyStartEvent$default, null, null, "outcome(failed),error(noApplicationContext)", false, null, 54, null);
                return new ClientResult.Failure(new InternalSDKError.Invalid("Failed to get Application Context"));
            }
            telemetryEventKey2 = telemetryEventKeyStartEvent$default;
            try {
                Duration.Companion companion = Duration.Companion;
                long duration = DurationKt.toDuration(j, DurationUnit.MILLISECONDS);
                IdentityRecaptchaProvider$getClient$client$1 identityRecaptchaProvider$getClient$client$1 = new IdentityRecaptchaProvider$getClient$client$1(application, str2, null);
                c01171.L$0 = str2;
                c01171.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey);
                c01171.L$2 = SpillingKt.nullOutSpilledVariable(recaptchaClient);
                c01171.L$3 = SpillingKt.nullOutSpilledVariable(str3);
                c01171.L$4 = telemetryEventKey2;
                c01171.L$5 = SpillingKt.nullOutSpilledVariable(application);
                c01171.J$0 = j;
                c01171.label = 1;
                objD = m3.d(duration, identityRecaptchaProvider$getClient$client$1, c01171);
                if (objD == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } catch (k3 unused) {
                telemetryEventKey4 = telemetryEventKey2;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey4, null, null, "outcome(timedOut)", false, null, 54, null);
                return new ClientResult.Failure(new InternalSDKError.Invalid("Timed out getting reCAPTCHA client"));
            } catch (RecaptchaException e3) {
                e2 = e3;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, "outcome(failed),error(" + e2.getMessage() + ")", false, null, 54, null);
                return new ClientResult.Failure(new InternalSDKError.Invalid("Unable to fetch reCAPTCHA client are you using an Android ClientId?"));
            } catch (CancellationException e4) {
                e = e4;
                telemetryEventKey3 = telemetryEventKey2;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey3, null, null, "outcome(cancelled)", false, null, 54, null);
                throw e;
            } catch (Throwable th2) {
                th = th2;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, "outcome(failed),error(" + th.getMessage() + ")", false, null, 54, null);
                return new ClientResult.Failure(new InternalSDKError.Error(th));
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            telemetryEventKey3 = (TelemetryEventKey) c01171.L$4;
            str2 = (String) c01171.L$0;
            try {
                ResultKt.throwOnFailure(objD);
                telemetryEventKey2 = telemetryEventKey3;
            } catch (RecaptchaException e5) {
                e2 = e5;
                telemetryEventKey2 = telemetryEventKey3;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, "outcome(failed),error(" + e2.getMessage() + ")", false, null, 54, null);
                return new ClientResult.Failure(new InternalSDKError.Invalid("Unable to fetch reCAPTCHA client are you using an Android ClientId?"));
            } catch (k3 unused2) {
                telemetryEventKey4 = telemetryEventKey3;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey4, null, null, "outcome(timedOut)", false, null, 54, null);
                return new ClientResult.Failure(new InternalSDKError.Invalid("Timed out getting reCAPTCHA client"));
            } catch (CancellationException e6) {
                e = e6;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey3, null, null, "outcome(cancelled)", false, null, 54, null);
                throw e;
            } catch (Throwable th3) {
                th = th3;
                telemetryEventKey2 = telemetryEventKey3;
                Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, "outcome(failed),error(" + th.getMessage() + ")", false, null, 54, null);
                return new ClientResult.Failure(new InternalSDKError.Error(th));
            }
        }
        RecaptchaClient recaptchaClient2 = (RecaptchaClient) objD;
        Telemetry.finishEvent$default(this.telemetry, telemetryEventKey2, null, null, "outcome(success)", false, null, 54, null);
        this.cachedClient.set(recaptchaClient2);
        this.cachedSiteKey.set(str2);
        return new ClientResult.Success(recaptchaClient2);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:46:0x011b A[Catch: all -> 0x012c, TryCatch #10 {all -> 0x012c, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218, B:75:0x021b, B:76:0x0245, B:44:0x0115, B:46:0x011b, B:48:0x0125, B:52:0x0131, B:53:0x0149, B:77:0x0246, B:79:0x024a, B:81:0x024e, B:82:0x0273, B:84:0x0277, B:86:0x027e, B:89:0x02ca, B:90:0x02cf), top: B:115:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0125 A[Catch: all -> 0x012c, TryCatch #10 {all -> 0x012c, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218, B:75:0x021b, B:76:0x0245, B:44:0x0115, B:46:0x011b, B:48:0x0125, B:52:0x0131, B:53:0x0149, B:77:0x0246, B:79:0x024a, B:81:0x024e, B:82:0x0273, B:84:0x0277, B:86:0x027e, B:89:0x02ca, B:90:0x02cf), top: B:115:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x012f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0171  */
    /* JADX WARN: Code duplicated, block: B:59:0x0178 A[Catch: all -> 0x012c, CancellationException -> 0x01af, TryCatch #2 {CancellationException -> 0x01af, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218), top: B:109:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x01b1 A[Catch: all -> 0x012c, CancellationException -> 0x01af, TryCatch #2 {CancellationException -> 0x01af, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218), top: B:109:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x01b5 A[Catch: all -> 0x012c, CancellationException -> 0x01af, TryCatch #2 {CancellationException -> 0x01af, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218), top: B:109:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x01b9 A[Catch: all -> 0x012c, CancellationException -> 0x01af, TryCatch #2 {CancellationException -> 0x01af, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218), top: B:109:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:72:0x0218 A[Catch: all -> 0x012c, CancellationException -> 0x01af, TRY_ENTER, TRY_LEAVE, TryCatch #2 {CancellationException -> 0x01af, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218), top: B:109:0x0172 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x0246 A[Catch: all -> 0x012c, TryCatch #10 {all -> 0x012c, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218, B:75:0x021b, B:76:0x0245, B:44:0x0115, B:46:0x011b, B:48:0x0125, B:52:0x0131, B:53:0x0149, B:77:0x0246, B:79:0x024a, B:81:0x024e, B:82:0x0273, B:84:0x0277, B:86:0x027e, B:89:0x02ca, B:90:0x02cf), top: B:115:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:79:0x024a A[Catch: all -> 0x012c, TryCatch #10 {all -> 0x012c, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218, B:75:0x021b, B:76:0x0245, B:44:0x0115, B:46:0x011b, B:48:0x0125, B:52:0x0131, B:53:0x0149, B:77:0x0246, B:79:0x024a, B:81:0x024e, B:82:0x0273, B:84:0x0277, B:86:0x027e, B:89:0x02ca, B:90:0x02cf), top: B:115:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:81:0x024e A[Catch: all -> 0x012c, TryCatch #10 {all -> 0x012c, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218, B:75:0x021b, B:76:0x0245, B:44:0x0115, B:46:0x011b, B:48:0x0125, B:52:0x0131, B:53:0x0149, B:77:0x0246, B:79:0x024a, B:81:0x024e, B:82:0x0273, B:84:0x0277, B:86:0x027e, B:89:0x02ca, B:90:0x02cf), top: B:115:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0277 A[Catch: all -> 0x012c, TryCatch #10 {all -> 0x012c, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218, B:75:0x021b, B:76:0x0245, B:44:0x0115, B:46:0x011b, B:48:0x0125, B:52:0x0131, B:53:0x0149, B:77:0x0246, B:79:0x024a, B:81:0x024e, B:82:0x0273, B:84:0x0277, B:86:0x027e, B:89:0x02ca, B:90:0x02cf), top: B:115:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x027d  */
    /* JADX WARN: Code duplicated, block: B:89:0x02ca A[Catch: all -> 0x012c, TRY_ENTER, TryCatch #10 {all -> 0x012c, blocks: (B:57:0x0172, B:59:0x0178, B:64:0x01b1, B:66:0x01b5, B:68:0x01b9, B:69:0x01d7, B:72:0x0218, B:75:0x021b, B:76:0x0245, B:44:0x0115, B:46:0x011b, B:48:0x0125, B:52:0x0131, B:53:0x0149, B:77:0x0246, B:79:0x024a, B:81:0x024e, B:82:0x0273, B:84:0x0277, B:86:0x027e, B:89:0x02ca, B:90:0x02cf), top: B:115:0x0115 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:100:0x02e0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:68:0x01b9, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:81:0x024e, please report this as an issue */
    @Override // com.disney.id.android.core.recaptcha.RecaptchaProvider
    @Nullable
    public Object execute(@NotNull String str, @NotNull RecaptchaAction recaptchaAction, long j, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super RecaptchaResult> continuation) {
        Continuation<? super ClientResult> anonymousClass1;
        Stumper stumper;
        String str2;
        TelemetryEventKey telemetryEventKey2;
        long j2;
        a aVar;
        int i;
        RecaptchaAction recaptchaAction2;
        a aVar2;
        Continuation<? super ClientResult> continuation2;
        String str3;
        long j3;
        TelemetryEventKey telemetryEventKey3;
        IdentityRecaptchaProvider identityRecaptchaProvider;
        long j4;
        TelemetryEventKey telemetryEventKey4;
        Continuation<? super ClientResult> continuation3;
        int i2;
        int i3;
        RecaptchaAction recaptchaAction3;
        String str4;
        ClientResult clientResult;
        Stumper stumper2;
        String conversationId;
        Object failure;
        String conversationId2;
        TelemetryEventKey telemetryEventKeyStartEvent$default;
        TelemetryEventKey telemetryEventKey5;
        Object obj;
        Throwable th;
        Stumper stumper3;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i4 = anonymousClass1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i4 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj2 = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = anonymousClass1.label;
        try {
            try {
                try {
                    try {
                        try {
                            if (i5 == 0) {
                                ResultKt.throwOnFailure(obj2);
                                a aVar3 = this.mutex;
                                str2 = str;
                                anonymousClass1.L$0 = str2;
                                anonymousClass1.L$1 = recaptchaAction;
                                anonymousClass1.L$2 = telemetryEventKey;
                                anonymousClass1.L$3 = aVar3;
                                anonymousClass1.J$0 = j;
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (aVar3.q((Object) null, anonymousClass1) != coroutine_suspended) {
                                    telemetryEventKey2 = telemetryEventKey;
                                    j2 = j;
                                    aVar = aVar3;
                                    i = 0;
                                    recaptchaAction2 = recaptchaAction;
                                }
                                return coroutine_suspended;
                            }
                            if (i5 != 1) {
                                if (i5 == 2) {
                                    int i6 = anonymousClass1.I$1;
                                    int i7 = anonymousClass1.I$0;
                                    long j5 = anonymousClass1.J$0;
                                    a aVar4 = (a) anonymousClass1.L$3;
                                    TelemetryEventKey telemetryEventKey6 = (TelemetryEventKey) anonymousClass1.L$2;
                                    RecaptchaAction recaptchaAction4 = (RecaptchaAction) anonymousClass1.L$1;
                                    str4 = (String) anonymousClass1.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj2);
                                        continuation3 = anonymousClass1;
                                        identityRecaptchaProvider = this;
                                        i2 = i7;
                                        aVar2 = aVar4;
                                        i3 = i6;
                                        recaptchaAction3 = recaptchaAction4;
                                        telemetryEventKey4 = telemetryEventKey6;
                                        j4 = j5;
                                        try {
                                            clientResult = (ClientResult) obj2;
                                            if (clientResult instanceof ClientResult.Success) {
                                                RecaptchaClient client = ((ClientResult.Success) clientResult).getClient();
                                                Telemetry telemetry = identityRecaptchaProvider.telemetry;
                                                if (telemetryEventKey4 != null) {
                                                    conversationId2 = telemetryEventKey4.getConversationId();
                                                } else {
                                                    conversationId2 = null;
                                                }
                                                telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry, conversationId2, EventAction.EVENT_RECAPTCHA_EXECUTE, null, null, null, false, null, null, 252, null);
                                                try {
                                                    continuation3.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                                                    continuation3.L$1 = recaptchaAction3;
                                                    continuation3.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey4);
                                                    continuation3.L$3 = aVar2;
                                                    continuation3.L$4 = telemetryEventKeyStartEvent$default;
                                                    continuation3.L$5 = SpillingKt.nullOutSpilledVariable(client);
                                                    continuation3.J$0 = j4;
                                                    continuation3.I$0 = i2;
                                                    continuation3.I$1 = i3;
                                                    continuation3.label = 3;
                                                    obj = client.execute-0E7RQCE(recaptchaAction3, j4, continuation3);
                                                    if (obj != coroutine_suspended) {
                                                        telemetryEventKey5 = telemetryEventKeyStartEvent$default;
                                                        th = Result.exceptionOrNull-impl(obj);
                                                        if (th == null) {
                                                            if (th instanceof CancellationException) {
                                                                throw th;
                                                            }
                                                            stumper3 = identityRecaptchaProvider.stumper;
                                                            if (stumper3 != null) {
                                                                Stumper.e$default(stumper3, TAG, "failed reCAPTCHA execute: " + th, LogCategory.SECURE, null, 8, null);
                                                            }
                                                            Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_RECAPTCHA_ERROR, INSTANCE.executeInfo(OUTCOME_FAILED, recaptchaAction3.getAction(), "error(" + th.getMessage() + ")"), false, null, 48, null);
                                                            RecaptchaResult.Failure failure2 = new RecaptchaResult.Failure(new InternalSDKError.Error(th));
                                                            aVar2.E((Object) null);
                                                            return failure2;
                                                        }
                                                        Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, null, null, Companion.executeInfo$default(INSTANCE, "success", recaptchaAction3.getAction(), null, 4, null), false, null, 54, null);
                                                        failure = new RecaptchaResult.Success((String) obj);
                                                    }
                                                    return coroutine_suspended;
                                                } catch (CancellationException e) {
                                                    e = e;
                                                    telemetryEventKey5 = telemetryEventKeyStartEvent$default;
                                                    Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, null, null, Companion.executeInfo$default(INSTANCE, OUTCOME_CANCELLED, recaptchaAction3.getAction(), null, 4, null), false, null, 54, null);
                                                    throw e;
                                                }
                                            }
                                            if (clientResult instanceof ClientResult.Failure) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            stumper2 = identityRecaptchaProvider.stumper;
                                            if (stumper2 != null) {
                                                Stumper.e$default(stumper2, TAG, "failed to get reCAPTCHA client: " + ((ClientResult.Failure) clientResult).getError(), LogCategory.SECURE, null, 8, null);
                                            }
                                            Telemetry telemetry2 = identityRecaptchaProvider.telemetry;
                                            if (telemetryEventKey4 != null) {
                                                conversationId = telemetryEventKey4.getConversationId();
                                            } else {
                                                conversationId = null;
                                            }
                                            Telemetry.startEvent$default(telemetry2, conversationId, EventAction.EVENT_RECAPTCHA_EXECUTE, INSTANCE.executeInfo(OUTCOME_FAILED, recaptchaAction3.getAction(), "reason(noClient),error(" + ((ClientResult.Failure) clientResult).getError().getCode() + ")"), TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, true, null, null, 192, null);
                                            failure = new RecaptchaResult.Failure(((ClientResult.Failure) clientResult).getError());
                                            aVar2.E((Object) null);
                                            return failure;
                                        } catch (Throwable th2) {
                                            th = th2;
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        aVar2 = aVar4;
                                    }
                                } else {
                                    if (i5 != 3) {
                                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }
                                    TelemetryEventKey telemetryEventKey7 = (TelemetryEventKey) anonymousClass1.L$4;
                                    aVar2 = (a) anonymousClass1.L$3;
                                    recaptchaAction3 = (RecaptchaAction) anonymousClass1.L$1;
                                    try {
                                        ResultKt.throwOnFailure(obj2);
                                        obj = ((Result) obj2).unbox-impl();
                                        identityRecaptchaProvider = this;
                                        telemetryEventKey5 = telemetryEventKey7;
                                        try {
                                            th = Result.exceptionOrNull-impl(obj);
                                            if (th == null) {
                                                Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, null, null, Companion.executeInfo$default(INSTANCE, "success", recaptchaAction3.getAction(), null, 4, null), false, null, 54, null);
                                                failure = new RecaptchaResult.Success((String) obj);
                                                aVar2.E((Object) null);
                                                return failure;
                                            }
                                            if (th instanceof CancellationException) {
                                                throw th;
                                            }
                                            stumper3 = identityRecaptchaProvider.stumper;
                                            if (stumper3 != null) {
                                                Stumper.e$default(stumper3, TAG, "failed reCAPTCHA execute: " + th, LogCategory.SECURE, null, 8, null);
                                            }
                                            Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_RECAPTCHA_ERROR, INSTANCE.executeInfo(OUTCOME_FAILED, recaptchaAction3.getAction(), "error(" + th.getMessage() + ")"), false, null, 48, null);
                                            RecaptchaResult.Failure failure3 = new RecaptchaResult.Failure(new InternalSDKError.Error(th));
                                            aVar2.E((Object) null);
                                            return failure3;
                                        } catch (CancellationException e2) {
                                            e = e2;
                                            Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, null, null, Companion.executeInfo$default(INSTANCE, OUTCOME_CANCELLED, recaptchaAction3.getAction(), null, 4, null), false, null, 54, null);
                                            throw e;
                                        }
                                    } catch (CancellationException e3) {
                                        e = e3;
                                        identityRecaptchaProvider = this;
                                        telemetryEventKey5 = telemetryEventKey7;
                                        Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, null, null, Companion.executeInfo$default(INSTANCE, OUTCOME_CANCELLED, recaptchaAction3.getAction(), null, 4, null), false, null, 54, null);
                                        throw e;
                                    } catch (Throwable th4) {
                                        th = th4;
                                    }
                                }
                                aVar2.E((Object) null);
                                throw th;
                            }
                            int i8 = anonymousClass1.I$0;
                            j2 = anonymousClass1.J$0;
                            aVar = (a) anonymousClass1.L$3;
                            telemetryEventKey2 = (TelemetryEventKey) anonymousClass1.L$2;
                            recaptchaAction2 = (RecaptchaAction) anonymousClass1.L$1;
                            String str5 = (String) anonymousClass1.L$0;
                            ResultKt.throwOnFailure(obj2);
                            i = i8;
                            str2 = str5;
                            Object client2 = getClient(str3, j3, telemetryEventKey3, continuation2);
                            identityRecaptchaProvider = this;
                            j4 = j3;
                            telemetryEventKey4 = telemetryEventKey3;
                            continuation3 = continuation2;
                            if (client2 != coroutine_suspended) {
                                i2 = i;
                                obj2 = client2;
                                i3 = 0;
                                recaptchaAction3 = recaptchaAction2;
                                str4 = str3;
                                aVar2 = aVar;
                                clientResult = (ClientResult) obj2;
                                if (clientResult instanceof ClientResult.Success) {
                                    RecaptchaClient client3 = ((ClientResult.Success) clientResult).getClient();
                                    Telemetry telemetry3 = identityRecaptchaProvider.telemetry;
                                    if (telemetryEventKey4 != null) {
                                        conversationId2 = telemetryEventKey4.getConversationId();
                                    } else {
                                        conversationId2 = null;
                                    }
                                    telemetryEventKeyStartEvent$default = Telemetry.startEvent$default(telemetry3, conversationId2, EventAction.EVENT_RECAPTCHA_EXECUTE, null, null, null, false, null, null, 252, null);
                                    continuation3.L$0 = SpillingKt.nullOutSpilledVariable(str4);
                                    continuation3.L$1 = recaptchaAction3;
                                    continuation3.L$2 = SpillingKt.nullOutSpilledVariable(telemetryEventKey4);
                                    continuation3.L$3 = aVar2;
                                    continuation3.L$4 = telemetryEventKeyStartEvent$default;
                                    continuation3.L$5 = SpillingKt.nullOutSpilledVariable(client3);
                                    continuation3.J$0 = j4;
                                    continuation3.I$0 = i2;
                                    continuation3.I$1 = i3;
                                    continuation3.label = 3;
                                    obj = client3.execute-0E7RQCE(recaptchaAction3, j4, continuation3);
                                    if (obj != coroutine_suspended) {
                                        telemetryEventKey5 = telemetryEventKeyStartEvent$default;
                                        th = Result.exceptionOrNull-impl(obj);
                                        if (th == null) {
                                            if (th instanceof CancellationException) {
                                                throw th;
                                            }
                                            stumper3 = identityRecaptchaProvider.stumper;
                                            if (stumper3 != null) {
                                                Stumper.e$default(stumper3, TAG, "failed reCAPTCHA execute: " + th, LogCategory.SECURE, null, 8, null);
                                            }
                                            Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_RECAPTCHA_ERROR, INSTANCE.executeInfo(OUTCOME_FAILED, recaptchaAction3.getAction(), "error(" + th.getMessage() + ")"), false, null, 48, null);
                                            RecaptchaResult.Failure failure4 = new RecaptchaResult.Failure(new InternalSDKError.Error(th));
                                            aVar2.E((Object) null);
                                            return failure4;
                                        }
                                        Telemetry.finishEvent$default(identityRecaptchaProvider.telemetry, telemetryEventKey5, null, null, Companion.executeInfo$default(INSTANCE, "success", recaptchaAction3.getAction(), null, 4, null), false, null, 54, null);
                                        failure = new RecaptchaResult.Success((String) obj);
                                    }
                                } else {
                                    if (clientResult instanceof ClientResult.Failure) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    stumper2 = identityRecaptchaProvider.stumper;
                                    if (stumper2 != null) {
                                        Stumper.e$default(stumper2, TAG, "failed to get reCAPTCHA client: " + ((ClientResult.Failure) clientResult).getError(), LogCategory.SECURE, null, 8, null);
                                    }
                                    Telemetry telemetry4 = identityRecaptchaProvider.telemetry;
                                    if (telemetryEventKey4 != null) {
                                        conversationId = telemetryEventKey4.getConversationId();
                                    } else {
                                        conversationId = null;
                                    }
                                    Telemetry.startEvent$default(telemetry4, conversationId, EventAction.EVENT_RECAPTCHA_EXECUTE, INSTANCE.executeInfo(OUTCOME_FAILED, recaptchaAction3.getAction(), "reason(noClient),error(" + ((ClientResult.Failure) clientResult).getError().getCode() + ")"), TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_MISSING_VALUE, true, null, null, 192, null);
                                    failure = new RecaptchaResult.Failure(((ClientResult.Failure) clientResult).getError());
                                }
                                aVar2.E((Object) null);
                                return failure;
                            }
                            return coroutine_suspended;
                        } catch (Throwable th5) {
                            th = th5;
                            aVar2 = aVar;
                        }
                        anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(str2);
                        anonymousClass1.L$1 = recaptchaAction2;
                        anonymousClass1.L$2 = telemetryEventKey2;
                        anonymousClass1.L$3 = aVar;
                        anonymousClass1.J$0 = j2;
                        anonymousClass1.I$0 = i;
                        anonymousClass1.I$1 = 0;
                        anonymousClass1.label = 2;
                        continuation2 = anonymousClass1;
                        str3 = str2;
                        j3 = j2;
                        telemetryEventKey3 = telemetryEventKey2;
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    anonymousClass1 = this;
                    stumper = anonymousClass1.stumper;
                    if (stumper != null) {
                        Stumper.e$default(stumper, TAG, "reCAPTCHA execute failed unexpectedly: " + th.getMessage(), LogCategory.SECURE, null, 8, null);
                    }
                    return new RecaptchaResult.Failure(new InternalSDKError.Error(th));
                }
            } catch (CancellationException e4) {
                throw e4;
            }
        } catch (Throwable th8) {
            th = th8;
            stumper = anonymousClass1.stumper;
            if (stumper != null) {
                Stumper.e$default(stumper, TAG, "reCAPTCHA execute failed unexpectedly: " + th.getMessage(), LogCategory.SECURE, null, 8, null);
            }
            return new RecaptchaResult.Failure(new InternalSDKError.Error(th));
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    @Override // com.disney.id.android.core.recaptcha.RecaptchaProvider
    @Nullable
    public Object initialize(@Nullable Recaptcha recaptcha, long j, boolean z, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Unit> continuation) {
        C01181 c01181;
        a aVar;
        long j2;
        Recaptcha recaptcha2;
        TelemetryEventKey telemetryEventKey2;
        String str;
        int i;
        a aVar2;
        boolean z2 = z;
        if (continuation instanceof C01181) {
            c01181 = (C01181) continuation;
            int i2 = c01181.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                c01181.label = i2 - Integer.MIN_VALUE;
            } else {
                c01181 = new C01181(continuation);
            }
        } else {
            c01181 = new C01181(continuation);
        }
        Object client = c01181.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = c01181.label;
        try {
            try {
                try {
                    if (i3 == 0) {
                        ResultKt.throwOnFailure(client);
                        if (!z2) {
                            Stumper stumper = this.stumper;
                            if (stumper != null) {
                                Stumper.d$default(stumper, TAG, "Skipping reCAPTCHA warm-up — no SessionProvider", null, null, 12, null);
                            }
                            emitSkippedInit(telemetryEventKey, REASON_NO_SESSION_PROVIDER);
                            return Unit.INSTANCE;
                        }
                        if (recaptcha == null) {
                            Stumper stumper2 = this.stumper;
                            if (stumper2 != null) {
                                Stumper.d$default(stumper2, TAG, "Skipping reCAPTCHA warm-up — no recaptcha section in site config", null, null, 12, null);
                            }
                            emitSkippedInit(telemetryEventKey, REASON_NO_CONFIG);
                            return Unit.INSTANCE;
                        }
                        if (!Intrinsics.areEqual(recaptcha.getEnabled(), Boxing.boxBoolean(true))) {
                            Stumper stumper3 = this.stumper;
                            if (stumper3 != null) {
                                Stumper.d$default(stumper3, TAG, "Skipping reCAPTCHA warm-up — recaptcha disabled in site config", null, null, 12, null);
                            }
                            emitSkippedInit(telemetryEventKey, REASON_DISABLED);
                            return Unit.INSTANCE;
                        }
                        String siteKey = recaptcha.getSiteKey();
                        if (siteKey != null && siteKey.length() != 0) {
                            aVar = this.mutex;
                            c01181.L$0 = SpillingKt.nullOutSpilledVariable(recaptcha);
                            c01181.L$1 = telemetryEventKey;
                            c01181.L$2 = siteKey;
                            c01181.L$3 = aVar;
                            j2 = j;
                            c01181.J$0 = j2;
                            c01181.Z$0 = z2;
                            c01181.I$0 = 0;
                            c01181.label = 1;
                            if (aVar.q((Object) null, c01181) != coroutine_suspended) {
                                recaptcha2 = recaptcha;
                                telemetryEventKey2 = telemetryEventKey;
                                str = siteKey;
                                i = 0;
                            }
                            return coroutine_suspended;
                        }
                        Stumper stumper4 = this.stumper;
                        if (stumper4 != null) {
                            Stumper.d$default(stumper4, TAG, "Skipping reCAPTCHA warm-up — siteKey null or empty", null, null, 12, null);
                        }
                        emitSkippedInit(telemetryEventKey, REASON_EMPTY_SITE_KEY);
                        return Unit.INSTANCE;
                    }
                    if (i3 != 1) {
                        if (i3 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        aVar2 = (a) c01181.L$3;
                        try {
                            ResultKt.throwOnFailure(client);
                            aVar2.E((Object) null);
                            return Unit.INSTANCE;
                        } catch (Throwable th) {
                            th = th;
                            aVar2.E((Object) null);
                            throw th;
                        }
                    }
                    int i4 = c01181.I$0;
                    boolean z3 = c01181.Z$0;
                    j2 = c01181.J$0;
                    aVar = (a) c01181.L$3;
                    str = (String) c01181.L$2;
                    telemetryEventKey2 = (TelemetryEventKey) c01181.L$1;
                    recaptcha2 = (Recaptcha) c01181.L$0;
                    ResultKt.throwOnFailure(client);
                    i = i4;
                    z2 = z3;
                    client = getClient(str, j2, telemetryEventKey2, c01181);
                    if (client != coroutine_suspended) {
                        aVar2 = aVar;
                        aVar2.E((Object) null);
                        return Unit.INSTANCE;
                    }
                    return coroutine_suspended;
                } catch (Throwable th2) {
                    th = th2;
                    aVar2 = aVar;
                    aVar2.E((Object) null);
                    throw th;
                }
                c01181.L$0 = SpillingKt.nullOutSpilledVariable(recaptcha2);
                c01181.L$1 = SpillingKt.nullOutSpilledVariable(telemetryEventKey2);
                c01181.L$2 = SpillingKt.nullOutSpilledVariable(str);
                c01181.L$3 = aVar;
                c01181.J$0 = j2;
                c01181.Z$0 = z2;
                c01181.I$0 = i;
                c01181.I$1 = 0;
                c01181.label = 2;
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (CancellationException e) {
            throw e;
        } catch (Throwable th4) {
            Stumper stumper5 = this.stumper;
            if (stumper5 != null) {
                Stumper.e$default(stumper5, TAG, "reCAPTCHA warm-up failed unexpectedly: " + th4.getMessage(), LogCategory.SECURE, null, 8, null);
            }
        }
    }
}
