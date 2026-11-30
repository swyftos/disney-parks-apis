package com.disney.id.android.core.recovery;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.Identity;
import com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler;
import com.disney.id.android.core.deviceregistration.RegisteredDeviceHolder;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.core.recaptcha.RecaptchaProvider;
import com.disney.id.android.core.scalp.SiteConfigController;
import com.disney.id.android.core.scalp.SiteConfigHolder;
import com.disney.id.android.core.scalp.SiteConfigResult;
import com.disney.id.android.core.session.SessionProviderHolder;
import com.disney.id.android.core.state.IdentityState;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.Recaptcha;
import com.disney.id.android.model.Security;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import wo0.a;
import wo0.g;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u0000 )2\u00020\u0001:\u0001)BQ\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u001c\u0010\u001b\u001a\u00020\u00162\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0086@¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\"R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010#R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010$R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010%R\u0014\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(¨\u0006*"}, d2 = {"Lcom/disney/id/android/core/recovery/RecoveryHandler;", C4Constants.LogDomain.DEFAULT, "Lcom/disney/id/android/core/logging/Stumper;", "stumper", "Lcom/disney/id/android/telemetry/Telemetry;", "telemetry", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "siteConfigController", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "siteConfigHolder", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "deviceHolder", "Lcom/disney/id/android/core/deviceregistration/DeviceRegistrationHandler;", "deviceRegistrationHandler", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "recaptchaProvider", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "sessionProviderHolder", "Lkotlinx/coroutines/p0;", "defaultScope", "<init>", "(Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;Lcom/disney/id/android/core/scalp/SiteConfigController;Lcom/disney/id/android/core/scalp/SiteConfigHolder;Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;Lcom/disney/id/android/core/deviceregistration/DeviceRegistrationHandler;Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;Lcom/disney/id/android/core/session/SessionProviderHolder;Lkotlinx/coroutines/p0;)V", C4Constants.LogDomain.DEFAULT, "meetsReadyRequirements", "()Z", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "eventKey", "attemptRecovery", "(Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/id/android/core/logging/Stumper;", "Lcom/disney/id/android/telemetry/Telemetry;", "Lcom/disney/id/android/core/scalp/SiteConfigController;", "Lcom/disney/id/android/core/scalp/SiteConfigHolder;", "Lcom/disney/id/android/core/deviceregistration/RegisteredDeviceHolder;", "Lcom/disney/id/android/core/deviceregistration/DeviceRegistrationHandler;", "Lcom/disney/id/android/core/recaptcha/RecaptchaProvider;", "Lcom/disney/id/android/core/session/SessionProviderHolder;", "Lkotlinx/coroutines/p0;", "Lwo0/a;", "recoveryMutex", "Lwo0/a;", "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@SourceDebugExtension({"SMAP\nRecoveryHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RecoveryHandler.kt\ncom/disney/id/android/core/recovery/RecoveryHandler\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,132:1\n1#2:133\n*E\n"})
public final class RecoveryHandler {

    @NotNull
    private static final String TAG = "RecoveryHandler";

    @NotNull
    private final p0 defaultScope;

    @NotNull
    private final RegisteredDeviceHolder deviceHolder;

    @NotNull
    private final DeviceRegistrationHandler deviceRegistrationHandler;

    @NotNull
    private final RecaptchaProvider recaptchaProvider;

    @NotNull
    private final a recoveryMutex;

    @NotNull
    private final SessionProviderHolder sessionProviderHolder;

    @NotNull
    private final SiteConfigController siteConfigController;

    @NotNull
    private final SiteConfigHolder siteConfigHolder;

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final Telemetry telemetry;
    public static final int $stable = 8;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceRegistrationStrategy.values().length];
            try {
                iArr[DeviceRegistrationStrategy.UNIFIED_REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceRegistrationStrategy.UPGRADE_TO_UNIFIED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceRegistrationStrategy.STREAMING_REGISTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceRegistrationStrategy.BOTH_REGISTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.recovery.RecoveryHandler$attemptRecovery$1, reason: invalid class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.recovery.RecoveryHandler", f = "RecoveryHandler.kt", i = {0, 1, 1}, l = {75, 103}, m = "attemptRecovery", n = {"eventKey", "eventKey", "siteConfigResult"}, s = {"L$0", "L$0", "L$1"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RecoveryHandler.this.attemptRecovery(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.recovery.RecoveryHandler$attemptRecovery$4, reason: invalid class name */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.id.android.core.recovery.RecoveryHandler$attemptRecovery$4", f = "RecoveryHandler.kt", i = {}, l = {96}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass4 extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        final /* synthetic */ TelemetryEventKey $eventKey;
        final /* synthetic */ SiteConfigResult $siteConfigResult;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass4(SiteConfigResult siteConfigResult, TelemetryEventKey telemetryEventKey, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$siteConfigResult = siteConfigResult;
            this.$eventKey = telemetryEventKey;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return RecoveryHandler.this.new AnonymousClass4(this.$siteConfigResult, this.$eventKey, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RecaptchaProvider recaptchaProvider = RecoveryHandler.this.recaptchaProvider;
                Security security = this.$siteConfigResult.getSiteConfig().getSecurity();
                Recaptcha recaptcha = security != null ? security.getRecaptcha() : null;
                boolean z = RecoveryHandler.this.sessionProviderHolder.get() != null;
                TelemetryEventKey telemetryEventKey = this.$eventKey;
                this.label = 1;
                if (RecaptchaProvider.initialize$default(recaptchaProvider, recaptcha, 0L, z, telemetryEventKey, this, 2, null) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public RecoveryHandler(@NotNull Stumper stumper, @NotNull Telemetry telemetry, @NotNull SiteConfigController siteConfigController, @NotNull SiteConfigHolder siteConfigHolder, @NotNull RegisteredDeviceHolder registeredDeviceHolder, @NotNull DeviceRegistrationHandler deviceRegistrationHandler, @NotNull RecaptchaProvider recaptchaProvider, @NotNull SessionProviderHolder sessionProviderHolder, @NotNull p0 p0Var) {
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        Intrinsics.checkNotNullParameter(siteConfigController, "siteConfigController");
        Intrinsics.checkNotNullParameter(siteConfigHolder, "siteConfigHolder");
        Intrinsics.checkNotNullParameter(registeredDeviceHolder, "deviceHolder");
        Intrinsics.checkNotNullParameter(deviceRegistrationHandler, "deviceRegistrationHandler");
        Intrinsics.checkNotNullParameter(recaptchaProvider, "recaptchaProvider");
        Intrinsics.checkNotNullParameter(sessionProviderHolder, "sessionProviderHolder");
        Intrinsics.checkNotNullParameter(p0Var, "defaultScope");
        this.stumper = stumper;
        this.telemetry = telemetry;
        this.siteConfigController = siteConfigController;
        this.siteConfigHolder = siteConfigHolder;
        this.deviceHolder = registeredDeviceHolder;
        this.deviceRegistrationHandler = deviceRegistrationHandler;
        this.recaptchaProvider = recaptchaProvider;
        this.sessionProviderHolder = sessionProviderHolder;
        this.defaultScope = p0Var;
        this.recoveryMutex = g.b(false, 1, (Object) null);
    }

    public static /* synthetic */ Object attemptRecovery$default(RecoveryHandler recoveryHandler, TelemetryEventKey telemetryEventKey, Continuation continuation, int i, Object obj) {
        if ((i & 1) != 0) {
            telemetryEventKey = null;
        }
        return recoveryHandler.attemptRecovery(telemetryEventKey, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    /* JADX WARN: Code duplicated, block: B:95:0x01f6 A[Catch: all -> 0x0040, TryCatch #1 {all -> 0x0040, blocks: (B:14:0x0039, B:68:0x0128, B:70:0x012e, B:72:0x013e, B:73:0x0154, B:76:0x015e, B:78:0x016e, B:79:0x0184, B:93:0x01d3, B:95:0x01f6, B:96:0x021f, B:99:0x0229, B:25:0x0055, B:51:0x00bf, B:52:0x00c1, B:54:0x00c7, B:56:0x00d7, B:61:0x00f7, B:65:0x0103, B:86:0x0196, B:88:0x01b9, B:89:0x01c8, B:92:0x01d2, B:35:0x007f, B:37:0x008d, B:43:0x009e, B:45:0x00ac, B:48:0x00b2), top: B:103:0x002a, inners: #8 }] */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0125, code lost:
    
        if (r0 == r11) goto L67;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:95:0x01f6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r17v0, types: [com.disney.id.android.telemetry.TelemetryEventKey] */
    /* JADX WARN: Type inference failed for: r17v1, types: [com.disney.id.android.telemetry.TelemetryEventKey] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v15, types: [com.disney.id.android.telemetry.TelemetryEventKey, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [com.disney.id.android.telemetry.TelemetryEventKey] */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.disney.id.android.telemetry.TelemetryEventKey] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v7, types: [com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object attemptRecovery(@Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Boolean> continuation) {
        AnonymousClass1 anonymousClass1;
        TelemetryEventKey telemetryEventKey2;
        ?? r17;
        SiteConfigResult siteConfigResult;
        ?? r3;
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
        Object objInitializeSiteConfigHolder = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        ?? r4 = anonymousClass2.label;
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                if (r4 != 0) {
                                    if (r4 == 1) {
                                        TelemetryEventKey telemetryEventKey3 = (TelemetryEventKey) anonymousClass2.L$0;
                                        ResultKt.throwOnFailure(objInitializeSiteConfigHolder);
                                        r4 = telemetryEventKey3;
                                    } else {
                                        if (r4 != 2) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        TelemetryEventKey telemetryEventKey4 = (TelemetryEventKey) anonymousClass2.L$0;
                                        ResultKt.throwOnFailure(objInitializeSiteConfigHolder);
                                        r3 = telemetryEventKey4;
                                    }
                                    ?? r18 = r3;
                                    if (meetsReadyRequirements()) {
                                        Stumper.i$default(this.stumper, TAG, "Successfully recovered from degraded state", null, null, 12, null);
                                        if (r18 != 0) {
                                            Telemetry.appendCodes$default(this.telemetry, r18, null, null, "recovery(success)", null, null, 54, null);
                                        }
                                        Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                                        a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                                        return boolBoxBoolean;
                                    }
                                    Stumper.d$default(this.stumper, TAG, "Recovery attempted but requirements not met", null, null, 12, null);
                                    if (r18 != 0) {
                                        Telemetry.appendCodes$default(this.telemetry, r18, null, null, "recovery(requirements_not_met)", null, null, 54, null);
                                    }
                                    Boolean boolBoxBoolean2 = Boxing.boxBoolean(false);
                                    a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                                    return boolBoxBoolean2;
                                }
                                ResultKt.throwOnFailure(objInitializeSiteConfigHolder);
                                if (!a.a.b(this.recoveryMutex, (Object) null, 1, (Object) null)) {
                                    Stumper.d$default(this.stumper, TAG, "Recovery already in progress, skipping", null, null, 12, null);
                                    return Boxing.boxBoolean(false);
                                }
                                try {
                                    if (Identity.INSTANCE.getState().getValue() != IdentityState.DEGRADED) {
                                        Boolean boolBoxBoolean3 = Boxing.boxBoolean(false);
                                        a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                                        return boolBoxBoolean3;
                                    }
                                    if (telemetryEventKey != null) {
                                        TelemetryEventKey telemetryEventKey5 = telemetryEventKey;
                                        Telemetry.appendCodes$default(this.telemetry, telemetryEventKey5, null, null, "recovery(attempting)", null, null, 54, null);
                                        telemetryEventKey2 = telemetryEventKey5;
                                    } else {
                                        telemetryEventKey2 = telemetryEventKey;
                                    }
                                    SiteConfigController siteConfigController = this.siteConfigController;
                                    anonymousClass2.L$0 = telemetryEventKey2;
                                    anonymousClass2.label = 1;
                                    objInitializeSiteConfigHolder = siteConfigController.initializeSiteConfigHolder(telemetryEventKey2, anonymousClass2);
                                    r4 = telemetryEventKey2;
                                    if (objInitializeSiteConfigHolder != coroutine_suspended) {
                                    }
                                    return coroutine_suspended;
                                } catch (Exception e) {
                                    e = e;
                                    r4 = telemetryEventKey;
                                    Stumper.e$default(this.stumper, TAG, "Recovery attempt failed with exception: " + e.getMessage(), null, null, 12, null);
                                    if (r4 != 0) {
                                        Telemetry.appendCodes$default(this.telemetry, r4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "recovery(exception),error(" + e.getMessage() + ")", null, null, 48, null);
                                    }
                                    Boolean boolBoxBoolean4 = Boxing.boxBoolean(false);
                                    a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                                    return boolBoxBoolean4;
                                }
                                if (siteConfigResult.getSiteConfig() == null) {
                                    Stumper.w$default(this.stumper, TAG, "Recovery failed - site config unavailable after fetch attempt", null, null, 12, null);
                                    if (r17 != 0) {
                                        Telemetry.appendCodes$default(this.telemetry, r17, null, null, "recovery(site_config_unavailable)", null, null, 54, null);
                                    }
                                    Boolean boolBoxBoolean5 = Boxing.boxBoolean(false);
                                    a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                                    return boolBoxBoolean5;
                                }
                                ?? r5 = r17;
                                i.d(this.defaultScope, (CoroutineContext) null, (r0) null, new AnonymousClass4(siteConfigResult, r5, null), 3, (Object) null);
                                ?? r6 = this.deviceRegistrationHandler;
                                SiteConfig siteConfig = siteConfigResult.getSiteConfig();
                                anonymousClass2.L$0 = r5;
                                anonymousClass2.L$1 = SpillingKt.nullOutSpilledVariable(siteConfigResult);
                                anonymousClass2.label = 2;
                                Object objHandleRegistration = r6.handleRegistration(siteConfig, r5, anonymousClass2);
                                r3 = r5;
                            } catch (Exception e2) {
                                e = e2;
                                r4 = r17;
                                Stumper.e$default(this.stumper, TAG, "Recovery attempt failed with exception: " + e.getMessage(), null, null, 12, null);
                                if (r4 != 0) {
                                    Telemetry.appendCodes$default(this.telemetry, r4, TelemetryErrorCategory.ERROR_CATEGORY_CLIENT_FAILURE, TelemetryErrorCode.ERROR_CODE_UNEXPECTED_RESPONSE, "recovery(exception),error(" + e.getMessage() + ")", null, null, 48, null);
                                }
                                Boolean boolBoxBoolean6 = Boxing.boxBoolean(false);
                                a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                                return boolBoxBoolean6;
                            }
                            siteConfigResult = (SiteConfigResult) objInitializeSiteConfigHolder;
                        } catch (CancellationException e3) {
                            throw e3;
                        } catch (Exception e4) {
                            e = e4;
                            r4 = r17;
                            Stumper.w$default(this.stumper, TAG, "Failed to fetch site config during recovery: " + e.getMessage(), null, null, 12, null);
                            if (r4 != 0) {
                                Telemetry.appendCodes$default(this.telemetry, r4, null, null, "recovery(site_config_fetch_failed)", null, null, 54, null);
                            }
                            Boolean boolBoxBoolean7 = Boxing.boxBoolean(false);
                            a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                            return boolBoxBoolean7;
                        }
                        r17 = r4;
                    } catch (Throwable th) {
                        a.a.c(this.recoveryMutex, (Object) null, 1, (Object) null);
                        throw th;
                    }
                } catch (Exception e5) {
                    e = e5;
                }
            } catch (CancellationException e6) {
                throw e6;
            }
        } catch (CancellationException e7) {
            throw e7;
        } catch (Exception e8) {
            e = e8;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final boolean meetsReadyRequirements() throws NoWhenBranchMatchedException {
        SiteConfig siteConfig = this.siteConfigHolder.getSiteConfig();
        if (siteConfig == null) {
            return false;
        }
        int i = WhenMappings.$EnumSwitchMapping$0[SiteConfigExtensionsKt.getDeviceRegistrationStrategy(siteConfig).ordinal()];
        if (i == 1 || i == 2) {
            return this.deviceHolder.getUnifiedGrant() != null;
        }
        if (i == 3 || i == 4) {
            return this.deviceHolder.getStreamingGrant() != null;
        }
        throw new NoWhenBranchMatchedException();
    }
}
