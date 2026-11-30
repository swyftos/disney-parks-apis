package com.disney.id.android.core.deviceregistration;

import com.couchbase.lite.internal.core.C4Constants;
import com.disney.id.android.core.logging.Stumper;
import com.disney.id.android.error.TelemetryErrorCategory;
import com.disney.id.android.error.TelemetryErrorCode;
import com.disney.id.android.extensions.SiteConfigExtensionsKt;
import com.disney.id.android.model.DeviceRegistrationStrategy;
import com.disney.id.android.model.SiteConfig;
import com.disney.id.android.session.RegisterDeviceResult;
import com.disney.id.android.session.Session;
import com.disney.id.android.telemetry.Telemetry;
import com.disney.id.android.telemetry.TelemetryEventKey;
import com.disney.id.android.uxproxy.UXProxyConstants;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@kotlin.Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\"\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0082@¢\u0006\u0002\u0010\u0015J$\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0017\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/disney/id/android/core/deviceregistration/DeviceRegistrationHandler;", C4Constants.LogDomain.DEFAULT, "session", "Lcom/disney/id/android/session/Session;", "stumper", "Lcom/disney/id/android/core/logging/Stumper;", "telemetry", "Lcom/disney/id/android/telemetry/Telemetry;", "<init>", "(Lcom/disney/id/android/session/Session;Lcom/disney/id/android/core/logging/Stumper;Lcom/disney/id/android/telemetry/Telemetry;)V", "handleRegistration", C4Constants.LogDomain.DEFAULT, "siteConfig", "Lcom/disney/id/android/model/SiteConfig;", "telemetryEventKey", "Lcom/disney/id/android/telemetry/TelemetryEventKey;", "(Lcom/disney/id/android/model/SiteConfig;Lcom/disney/id/android/telemetry/TelemetryEventKey;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeStrategy", "Lcom/disney/id/android/session/RegisterDeviceResult;", "strategy", "Lcom/disney/id/android/model/DeviceRegistrationStrategy;", "(Lcom/disney/id/android/model/DeviceRegistrationStrategy;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logResult", UXProxyConstants.Telemetry.RESULT_KEY, "Companion", "IdentitySDK_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
public final class DeviceRegistrationHandler {

    @NotNull
    private static final String TAG = "DeviceRegistrationHandler";

    @NotNull
    private final Session session;

    @NotNull
    private final Stumper stumper;

    @NotNull
    private final Telemetry telemetry;
    public static final int $stable = 8;

    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DeviceRegistrationStrategy.values().length];
            try {
                iArr[DeviceRegistrationStrategy.UNIFIED_REGISTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DeviceRegistrationStrategy.BOTH_REGISTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DeviceRegistrationStrategy.UPGRADE_TO_UNIFIED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[DeviceRegistrationStrategy.STREAMING_REGISTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: renamed from: com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler$handleRegistration$1, reason: invalid class name */
    @kotlin.Metadata(k = 3, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @DebugMetadata(c = "com.disney.id.android.core.deviceregistration.DeviceRegistrationHandler", f = "DeviceRegistrationHandler.kt", i = {0, 0, 0}, l = {52}, m = "handleRegistration", n = {"siteConfig", "telemetryEventKey", "strategy"}, s = {"L$0", "L$1", "L$2"})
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
            return DeviceRegistrationHandler.this.handleRegistration(null, null, this);
        }
    }

    public DeviceRegistrationHandler(@NotNull Session session, @NotNull Stumper stumper, @NotNull Telemetry telemetry) {
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(stumper, "stumper");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        this.session = session;
        this.stumper = stumper;
        this.telemetry = telemetry;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object executeStrategy(DeviceRegistrationStrategy deviceRegistrationStrategy, Continuation<? super RegisterDeviceResult> continuation) throws NoWhenBranchMatchedException {
        int i = WhenMappings.$EnumSwitchMapping$0[deviceRegistrationStrategy.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            Stumper.i$default(this.stumper, TAG, "Skipping device registration - Client SDK will handle it", null, null, 12, null);
            return null;
        }
        Stumper.i$default(this.stumper, TAG, "Performing unified device registration for strategy: " + deviceRegistrationStrategy, null, null, 12, null);
        Object objRegisterDevice = this.session.registerDevice(continuation);
        return objRegisterDevice == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objRegisterDevice : (RegisterDeviceResult) objRegisterDevice;
    }

    private final void logResult(RegisterDeviceResult result, DeviceRegistrationStrategy strategy, TelemetryEventKey telemetryEventKey) {
        if (result == null) {
            Stumper.i$default(this.stumper, TAG, "Skipping device registration - Client SDK will handle it", null, null, 12, null);
            return;
        }
        if (result.getError() == null) {
            if (result.getRegisteredDevice() != null) {
                Stumper.d$default(this.stumper, TAG, "Device registration successful: " + result.getRegisteredDevice().getDeviceId(), null, null, 12, null);
                return;
            }
            return;
        }
        Stumper.w$default(this.stumper, TAG, "Device registration failed: " + result.getError().getCode(), null, null, 12, null);
        if (telemetryEventKey != null) {
            Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, TelemetryErrorCategory.ERROR_CATEGORY_SERVICE_INTERACTION_ERROR, TelemetryErrorCode.ERROR_CODE_DEVICE_NOT_FOUND, "device_registration_failed(" + strategy.name() + ")", null, null, 48, null);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    @Nullable
    public final Object handleRegistration(@Nullable SiteConfig siteConfig, @Nullable TelemetryEventKey telemetryEventKey, @NotNull Continuation<? super Unit> continuation) throws NoWhenBranchMatchedException {
        AnonymousClass1 anonymousClass1;
        TelemetryEventKey telemetryEventKey2;
        DeviceRegistrationStrategy deviceRegistrationStrategy;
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
        Object objExecuteStrategy = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = anonymousClass2.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(objExecuteStrategy);
            DeviceRegistrationStrategy deviceRegistrationStrategy2 = SiteConfigExtensionsKt.getDeviceRegistrationStrategy(siteConfig);
            Stumper.i$default(this.stumper, TAG, "Device Registration Strategy: " + deviceRegistrationStrategy2, null, null, 12, null);
            if (telemetryEventKey != null) {
                Telemetry.appendCodes$default(this.telemetry, telemetryEventKey, null, null, "device_strategy(" + deviceRegistrationStrategy2.name() + ")", null, null, 54, null);
            }
            anonymousClass2.L$0 = SpillingKt.nullOutSpilledVariable(siteConfig);
            anonymousClass2.L$1 = telemetryEventKey;
            anonymousClass2.L$2 = deviceRegistrationStrategy2;
            anonymousClass2.label = 1;
            objExecuteStrategy = executeStrategy(deviceRegistrationStrategy2, anonymousClass2);
            if (objExecuteStrategy == coroutine_suspended) {
                return coroutine_suspended;
            }
            telemetryEventKey2 = telemetryEventKey;
            deviceRegistrationStrategy = deviceRegistrationStrategy2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            deviceRegistrationStrategy = (DeviceRegistrationStrategy) anonymousClass2.L$2;
            telemetryEventKey2 = (TelemetryEventKey) anonymousClass2.L$1;
            ResultKt.throwOnFailure(objExecuteStrategy);
        }
        logResult((RegisterDeviceResult) objExecuteStrategy, deviceRegistrationStrategy, telemetryEventKey2);
        return Unit.INSTANCE;
    }
}
