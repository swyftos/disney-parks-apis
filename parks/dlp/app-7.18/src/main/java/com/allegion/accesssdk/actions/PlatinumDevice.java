package com.allegion.accesssdk.actions;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.allegion.accessblecredential.ble.CredentialBLEDevice;
import com.allegion.accessblecredential.ble.CredentialBLEPeripheral;
import com.allegion.accessblecredential.communication.AlPlatinumMediator;
import com.allegion.accessblecredential.enums.AlProtocolVersion;
import com.allegion.accessblecredential.exception.AlBleComponentException;
import com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener;
import com.allegion.accesssdk.BuildConfig;
import com.allegion.accesssdk.R;
import com.allegion.accesssdk.assemblies.PlatinumDeviceDependenciesAssembly;
import com.allegion.accesssdk.enums.MobileAccessBLEState;
import com.allegion.accesssdk.enums.PayloadState;
import com.allegion.accesssdk.exceptions.MobileAccessException;
import com.allegion.accesssdk.exceptions.MobileAccessExceptionType;
import com.allegion.accesssdk.interfaces.DeviceAccessible;
import com.allegion.accesssdk.interfaces.DeviceAccessibleDelegate;
import com.allegion.accesssdk.interfaces.InitializableNoTourPayloadManagement;
import com.allegion.accesssdk.interfaces.MobileAccessBLEStateManagement;
import com.allegion.accesssdk.managers.DeviceSearchManager;
import com.allegion.accesssdk.managers.StateManager;
import com.allegion.accesssdk.models.AccessPayload;
import com.allegion.accesssdk.models.NoTourPayload;
import com.allegion.accesssdk.models.responses.AccessResponse;
import com.allegion.accesssdk.utilities.AnalyticsConstants;
import com.allegion.accesssdk.utilities.LoggingUtility;
import com.allegion.accesssdk.utilities.StringHelper;
import com.allegion.analytics.appcenter.tracker.IAlEventTracker;
import com.allegion.logging.AlLog;
import java.util.HashMap;
import java.util.Queue;
import java.util.UUID;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
@Metadata(d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001:\u0001_B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020\u0006H\u0002J\b\u0010K\u001a\u00020IH\u0002J\u0006\u0010L\u001a\u00020IJ\u0006\u0010M\u001a\u00020IJ\r\u0010N\u001a\u00020IH\u0000¢\u0006\u0002\bOJ\r\u0010P\u001a\u00020IH\u0000¢\u0006\u0002\bQJ\u0006\u0010R\u001a\u00020IJ\u0010\u0010S\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u000fH\u0002J\b\u0010U\u001a\u00020IH\u0002J\b\u0010V\u001a\u00020IH\u0002J\u0010\u0010W\u001a\u00020I2\u0006\u0010J\u001a\u00020\u0006H\u0016J\b\u0010X\u001a\u00020IH\u0002J\b\u0010Y\u001a\u00020IH\u0002J\b\u0010Z\u001a\u00020IH\u0002J\b\u0010[\u001a\u00020IH\u0002J\u0010\u0010\\\u001a\u00020I2\u0006\u0010]\u001a\u00020^H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R*\u0010\r\u001a\u001e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000ej\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u0010`\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00060\u0013j\u0002`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u001f\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\"\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b#\u0010!R\u0011\u0010$\u001a\u00020%¢\u0006\b\n\u0000\u001a\u0004\b$\u0010&R\u001c\u0010'\u001a\u0004\u0018\u00010(X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\u0011\u0010-\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b.\u0010!R\u0014\u0010/\u001a\b\u0012\u0004\u0012\u00020(00X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u00101\u001a\u000202X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00103\u001a\u000204X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u00060\u0013j\u0002`\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u00106\u001a\u000207¢\u0006\b\n\u0000\u001a\u0004\b8\u00109R\u000e\u0010:\u001a\u00020;X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020\u0010X\u0082D¢\u0006\u0002\n\u0000R\u0011\u0010=\u001a\u00020>¢\u0006\b\n\u0000\u001a\u0004\b?\u0010@R\u0019\u0010A\u001a\n B*\u0004\u0018\u00010\u000f0\u000f¢\u0006\b\n\u0000\u001a\u0004\bC\u0010!R\u000e\u0010D\u001a\u00020EX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010F\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\bG\u0010!¨\u0006`"}, d2 = {"Lcom/allegion/accesssdk/actions/PlatinumDevice;", "Lcom/allegion/accesssdk/interfaces/DeviceAccessible;", "dependencies", "Lcom/allegion/accesssdk/assemblies/PlatinumDeviceDependenciesAssembly;", "(Lcom/allegion/accesssdk/assemblies/PlatinumDeviceDependenciesAssembly;)V", "accessPayload", "Lcom/allegion/accesssdk/models/AccessPayload;", "getAccessPayload", "()Lcom/allegion/accesssdk/models/AccessPayload;", "setAccessPayload", "(Lcom/allegion/accesssdk/models/AccessPayload;)V", "analyticsProvider", "Lcom/allegion/analytics/appcenter/tracker/IAlEventTracker;", "analyticsValues", "Ljava/util/HashMap;", "", "", "Lkotlin/collections/HashMap;", "connectionTimeoutRunnable", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "currentPayloadState", "Lcom/allegion/accesssdk/enums/PayloadState;", "delegate", "Lcom/allegion/accesssdk/interfaces/DeviceAccessibleDelegate;", "getDelegate", "()Lcom/allegion/accesssdk/interfaces/DeviceAccessibleDelegate;", "setDelegate", "(Lcom/allegion/accesssdk/interfaces/DeviceAccessibleDelegate;)V", BuildConfig.DEVICE_KEY_REFERENCE, "Lcom/allegion/accessblecredential/ble/CredentialBLEDevice;", "deviceTypeModel", "getDeviceTypeModel", "()Ljava/lang/String;", "deviceTypeName", "getDeviceTypeName", "isShortRange", "", "()Z", "lastSentNoTourPayload", "Lcom/allegion/accesssdk/models/NoTourPayload;", "getLastSentNoTourPayload$AccessSdk_prodRelease", "()Lcom/allegion/accesssdk/models/NoTourPayload;", "setLastSentNoTourPayload$AccessSdk_prodRelease", "(Lcom/allegion/accesssdk/models/NoTourPayload;)V", "name", "getName", "noTourPayloadQueue", "Ljava/util/Queue;", "payloadManager", "Lcom/allegion/accesssdk/interfaces/InitializableNoTourPayloadManagement;", "payloadTimeoutHandler", "Landroid/os/Handler;", "payloadTimeoutRunnable", "peripheral", "Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;", "getPeripheral", "()Lcom/allegion/accessblecredential/ble/CredentialBLEPeripheral;", "platinumMediator", "Lcom/allegion/accessblecredential/communication/AlPlatinumMediator;", "processTimeout", "rssi", "", "getRssi", "()I", "serialNumber", "kotlin.jvm.PlatformType", "getSerialNumber", "stateManager", "Lcom/allegion/accesssdk/interfaces/MobileAccessBLEStateManagement;", "uuid", "getUuid", "addNoTourPayloads", "", "payload", "checkForInitializationAndAuthentication", "clearDeviceCache", AnalyticsConstants.PLATINUM_CONNECT_ACTION, "didConnectionTimeOut", "didConnectionTimeOut$AccessSdk_prodRelease", "didPayloadTimeOut", "didPayloadTimeOut$AccessSdk_prodRelease", AnalyticsConstants.PLATINUM_DISCONNECT_ACTION, "getAnalyticsTimeValue", "label", "resetState", "sendNextPayload", "sendPayload", "transitionToClearingDeviceCacheIfValid", "transitionToConnectingDeviceIfValid", "transitionToIdle", "transitionToSendingDevicePayloadIfValid", "transitionToState", "state", "Lcom/allegion/accesssdk/enums/MobileAccessBLEState;", "PeripheralInteractionListenerImpl", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPlatinumDevice.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PlatinumDevice.kt\ncom/allegion/accesssdk/actions/PlatinumDevice\n+ 2 Runnable.kt\nkotlinx/coroutines/RunnableKt\n+ 3 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,689:1\n17#2:690\n17#2:691\n26#3:692\n*S KotlinDebug\n*F\n+ 1 PlatinumDevice.kt\ncom/allegion/accesssdk/actions/PlatinumDevice\n*L\n75#1:690\n76#1:691\n147#1:692\n*E\n"})
public final class PlatinumDevice implements DeviceAccessible {
    public AccessPayload accessPayload;

    @NotNull
    private final IAlEventTracker analyticsProvider;

    @NotNull
    private final HashMap<String, Long> analyticsValues;

    @NotNull
    private final Runnable connectionTimeoutRunnable;

    @NotNull
    private PayloadState currentPayloadState;

    @Nullable
    private DeviceAccessibleDelegate delegate;

    @NotNull
    private final CredentialBLEDevice device;

    @NotNull
    private final String deviceTypeModel;

    @NotNull
    private final String deviceTypeName;
    private final boolean isShortRange;

    @Nullable
    private NoTourPayload lastSentNoTourPayload;

    @NotNull
    private final String name;

    @NotNull
    private Queue<NoTourPayload> noTourPayloadQueue;

    @NotNull
    private final InitializableNoTourPayloadManagement payloadManager;

    @NotNull
    private final Handler payloadTimeoutHandler;

    @NotNull
    private final Runnable payloadTimeoutRunnable;

    @NotNull
    private final CredentialBLEPeripheral peripheral;

    @NotNull
    private final AlPlatinumMediator platinumMediator;
    private final long processTimeout;
    private final int rssi;
    private final String serialNumber;

    @NotNull
    private final MobileAccessBLEStateManagement stateManager;

    @NotNull
    private final String uuid;

    public PlatinumDevice(@NotNull PlatinumDeviceDependenciesAssembly platinumDeviceDependenciesAssembly) {
        Intrinsics.checkNotNullParameter(platinumDeviceDependenciesAssembly, "dependencies");
        this.currentPayloadState = PayloadState.IDLE;
        CredentialBLEDevice device = platinumDeviceDependenciesAssembly.getDevice();
        this.device = device;
        this.analyticsProvider = platinumDeviceDependenciesAssembly.getAnalyticsProvider().track();
        this.stateManager = platinumDeviceDependenciesAssembly.getStateManager();
        this.payloadManager = platinumDeviceDependenciesAssembly.getInitializablePayloadManager();
        this.platinumMediator = platinumDeviceDependenciesAssembly.getPlatinumMediator(new PeripheralInteractionListenerImpl());
        this.peripheral = platinumDeviceDependenciesAssembly.getCredentialBLEPeripheral();
        this.deviceTypeModel = device.getDeviceType().getModel();
        this.deviceTypeName = device.getDeviceType().name();
        String name = device.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        this.name = name;
        this.serialNumber = device.getSerialNumber();
        this.rssi = device.getRssiSearchValue();
        String uuid = device.getUuid();
        Intrinsics.checkNotNullExpressionValue(uuid, "getUuid(...)");
        this.uuid = uuid;
        this.isShortRange = device.getIsShortRange();
        this.analyticsValues = new HashMap<>();
        this.noTourPayloadQueue = new LinkedBlockingQueue();
        this.processTimeout = 24000L;
        this.connectionTimeoutRunnable = new Runnable() { // from class: com.allegion.accesssdk.actions.PlatinumDevice$special$$inlined$Runnable$1
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.didConnectionTimeOut$AccessSdk_prodRelease();
            }
        };
        this.payloadTimeoutRunnable = new Runnable() { // from class: com.allegion.accesssdk.actions.PlatinumDevice$special$$inlined$Runnable$2
            @Override // java.lang.Runnable
            public final void run() {
                this.this$0.didPayloadTimeOut$AccessSdk_prodRelease();
            }
        };
        this.payloadTimeoutHandler = new Handler(Looper.getMainLooper());
    }

    @Override // com.allegion.accesssdk.interfaces.DeviceAccessible
    @Nullable
    public DeviceAccessibleDelegate getDelegate() {
        return this.delegate;
    }

    @Override // com.allegion.accesssdk.interfaces.DeviceAccessible
    public void setDelegate(@Nullable DeviceAccessibleDelegate deviceAccessibleDelegate) {
        this.delegate = deviceAccessibleDelegate;
    }

    @NotNull
    public final CredentialBLEPeripheral getPeripheral() {
        return this.peripheral;
    }

    @NotNull
    public final String getDeviceTypeModel() {
        return this.deviceTypeModel;
    }

    @NotNull
    public final String getDeviceTypeName() {
        return this.deviceTypeName;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final String getSerialNumber() {
        return this.serialNumber;
    }

    public final int getRssi() {
        return this.rssi;
    }

    @NotNull
    public final String getUuid() {
        return this.uuid;
    }

    /* JADX INFO: renamed from: isShortRange, reason: from getter */
    public final boolean getIsShortRange() {
        return this.isShortRange;
    }

    @NotNull
    public final AccessPayload getAccessPayload() {
        AccessPayload accessPayload = this.accessPayload;
        if (accessPayload != null) {
            return accessPayload;
        }
        Intrinsics.throwUninitializedPropertyAccessException("accessPayload");
        return null;
    }

    public final void setAccessPayload(@NotNull AccessPayload accessPayload) {
        Intrinsics.checkNotNullParameter(accessPayload, "<set-?>");
        this.accessPayload = accessPayload;
    }

    @Nullable
    /* JADX INFO: renamed from: getLastSentNoTourPayload$AccessSdk_prodRelease, reason: from getter */
    public final NoTourPayload getLastSentNoTourPayload() {
        return this.lastSentNoTourPayload;
    }

    public final void setLastSentNoTourPayload$AccessSdk_prodRelease(@Nullable NoTourPayload noTourPayload) {
        this.lastSentNoTourPayload = noTourPayload;
    }

    public final void connect() throws MobileAccessException {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, AnalyticsConstants.PLATINUM_CONNECT_ACTION, null, 2, null);
        transitionToConnectingDeviceIfValid();
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00601(null), 2, (Object) null);
        this.currentPayloadState = PayloadState.CONNECTING;
        this.peripheral.connect();
        this.payloadTimeoutHandler.postDelayed(this.connectionTimeoutRunnable, this.processTimeout);
        this.analyticsValues.put(AnalyticsConstants.PLATINUM_CONNECT_ACTION, Long.valueOf(System.currentTimeMillis()));
        LoggingUtility.Companion.logMethodExit$default(companion, AnalyticsConstants.PLATINUM_CONNECT_ACTION, null, null, 6, null);
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.PlatinumDevice$connect$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.PlatinumDevice$connect$1", f = "PlatinumDevice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00601 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00601(Continuation<? super C00601> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PlatinumDevice.this.new C00601(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceAccessibleDelegate delegate = PlatinumDevice.this.getDelegate();
            if (delegate != null) {
                delegate.onPayloadStateChanged(new AccessResponse(PlatinumDevice.this, PayloadState.CONNECTING));
            }
            return Unit.INSTANCE;
        }
    }

    public final void disconnect() throws MobileAccessException {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, AnalyticsConstants.PLATINUM_DISCONNECT_ACTION, null, 2, null);
        if (this.peripheral.isConnected() || this.stateManager.getCurrentState() == MobileAccessBLEState.CONNECTING_DEVICE) {
            this.peripheral.disconnect(false);
            LoggingUtility.Companion.logMethodExit$default(companion, AnalyticsConstants.PLATINUM_DISCONNECT_ACTION, null, null, 6, null);
            return;
        }
        AlLog.d("An attempt to disconnect with no currently connected device was made", new Object[0]);
        this.analyticsProvider.failureEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_DISCONNECT_FAILURE_ACTION, new Pair("Description", "PlatinumDevice failed to disconnect as no device was connected"));
        Exception exc = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.unable_to_perform_ble_operation_error_description), companion2.getString(R.string.not_connected_failure_reason), companion2.getString(R.string.not_connected_recovery_suggestion), null, 32, null);
    }

    @Override // com.allegion.accesssdk.interfaces.DeviceAccessible
    public void sendPayload(@NotNull AccessPayload payload) throws MobileAccessException {
        Intrinsics.checkNotNullParameter(payload, "payload");
        if (this.peripheral.isConnected()) {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "sendPayload", null, 2, null);
            transitionToSendingDevicePayloadIfValid();
            setAccessPayload(payload);
            addNoTourPayloads(payload);
            sendNextPayload();
            this.analyticsValues.put(AnalyticsConstants.PLATINUM_SEND_ACTION, Long.valueOf(System.currentTimeMillis()));
            LoggingUtility.Companion.logMethodExit$default(companion, "sendPayload", null, null, 6, null);
            return;
        }
        if (this.currentPayloadState == PayloadState.IDLE) {
            connect();
        }
    }

    private final void addNoTourPayloads(AccessPayload payload) {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "addNoTourPayloads", null, 2, null);
        NoTourPayload[] noTourPayloadArrRetrieveNoTourPayloads = new NoTourPayload[0];
        if (this.device.getDeviceProtocolVersion() == AlProtocolVersion.PLATINUM_V3 && this.device.getSerialNumber() != null) {
            try {
                InitializableNoTourPayloadManagement initializableNoTourPayloadManagement = this.payloadManager;
                UUID rightID = payload.getRightID();
                String str = this.serialNumber;
                Intrinsics.checkNotNull(str);
                noTourPayloadArrRetrieveNoTourPayloads = initializableNoTourPayloadManagement.retrieveNoTourPayloads(rightID, str);
            } catch (Exception unused) {
                AlLog.e("Failed to retrieve no tour payloads", new Object[0]);
                transitionToIdle();
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion2 = StringHelper.INSTANCE;
                throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.unable_to_perform_ble_operation_error_description), companion2.getString(R.string.retrieve_no_tour_payload_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
            }
        }
        AlLog.d("Adding " + noTourPayloadArrRetrieveNoTourPayloads.length + " no tour payloads to queue.", new Object[0]);
        CollectionsKt.addAll(this.noTourPayloadQueue, noTourPayloadArrRetrieveNoTourPayloads);
        LoggingUtility.Companion.logMethodExit$default(companion, "addNoTourPayloads", null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendNextPayload() {
        LoggingUtility.Companion.logMethodEntry$default(LoggingUtility.INSTANCE, "sendNextPayload", null, 2, null);
        try {
            if (!this.noTourPayloadQueue.isEmpty()) {
                AlLog.d("Sending NoTour payload...", new Object[0]);
                NoTourPayload noTourPayloadPoll = this.noTourPayloadQueue.poll();
                Intrinsics.checkNotNull(noTourPayloadPoll);
                NoTourPayload noTourPayload = noTourPayloadPoll;
                this.lastSentNoTourPayload = noTourPayload;
                this.platinumMediator.sendPayload(noTourPayload.getContent());
                this.payloadTimeoutHandler.postDelayed(this.payloadTimeoutRunnable, this.processTimeout);
            } else {
                try {
                    AlLog.d("Sending Access payload", new Object[0]);
                    this.platinumMediator.sendPayload(getAccessPayload().getContent());
                    this.payloadTimeoutHandler.postDelayed(this.payloadTimeoutRunnable, this.processTimeout);
                } catch (AlBleComponentException e) {
                    AlLog.e("Unable to send access payload. error: " + e, new Object[0]);
                    BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new C00611(null), 2, (Object) null);
                    transitionToIdle();
                }
            }
        } catch (Exception e2) {
            AlLog.e("Unable to send no tour payload. error: " + e2, new Object[0]);
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass2(e2, null), 2, (Object) null);
            transitionToIdle();
        }
        LoggingUtility.Companion.logMethodExit$default(LoggingUtility.INSTANCE, "sendNextPayload", null, null, 6, null);
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.PlatinumDevice$sendNextPayload$1, reason: invalid class name and case insensitive filesystem */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.PlatinumDevice$sendNextPayload$1", f = "PlatinumDevice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class C00611 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        C00611(Continuation<? super C00611> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PlatinumDevice.this.new C00611(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceAccessibleDelegate delegate = PlatinumDevice.this.getDelegate();
            if (delegate != null) {
                Exception exc = new Exception();
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                delegate.onPayloadError(new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_perform_ble_operation_error_description), companion.getString(R.string.send_payload_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null));
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.PlatinumDevice$sendNextPayload$2, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.PlatinumDevice$sendNextPayload$2", f = "PlatinumDevice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Exception $exception;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(Exception exc, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$exception = exc;
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PlatinumDevice.this.new AnonymousClass2(this.$exception, continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceAccessibleDelegate delegate = PlatinumDevice.this.getDelegate();
            if (delegate != null) {
                Exception exc = this.$exception;
                MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
                StringHelper.Companion companion = StringHelper.INSTANCE;
                delegate.onPayloadError(new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_perform_ble_operation_error_description), companion.getString(R.string.send_payload_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null));
            }
            return Unit.INSTANCE;
        }
    }

    public final void clearDeviceCache() throws MobileAccessException {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "clearDeviceCache", null, 2, null);
        transitionToClearingDeviceCacheIfValid();
        this.platinumMediator.clearDeviceCache();
        AlLog.d("clearDeviceCache - successfully cleared device cache.", new Object[0]);
        transitionToIdle();
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new AnonymousClass1(null), 2, (Object) null);
        this.currentPayloadState = PayloadState.IDLE;
        LoggingUtility.Companion.logMethodExit$default(companion, "clearDeviceCache", null, null, 6, null);
    }

    /* JADX INFO: renamed from: com.allegion.accesssdk.actions.PlatinumDevice$clearDeviceCache$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 9, 0}, xi = 48)
    @DebugMetadata(c = "com.allegion.accesssdk.actions.PlatinumDevice$clearDeviceCache$1", f = "PlatinumDevice.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return PlatinumDevice.this.new AnonymousClass1(continuation);
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            DeviceAccessibleDelegate delegate = PlatinumDevice.this.getDelegate();
            if (delegate != null) {
                delegate.onPayloadStateChanged(new AccessResponse(PlatinumDevice.this, PayloadState.IDLE));
            }
            return Unit.INSTANCE;
        }
    }

    public final /* synthetic */ void didConnectionTimeOut$AccessSdk_prodRelease() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "didConnectionTimeOut", null, 2, null);
        AlLog.d("didConnectionTimeOut - Connect timeout: " + this.processTimeout + " sec", new Object[0]);
        this.analyticsProvider.failureEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_CONNECT_FAILURE_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_CONNECT_ACTION) + " - connect failure"));
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$didConnectionTimeOut$1(this, null), 2, (Object) null);
        this.currentPayloadState = PayloadState.IDLE;
        resetState();
        LoggingUtility.Companion.logMethodExit$default(companion, "didConnectionTimeOut", null, null, 6, null);
    }

    public final /* synthetic */ void didPayloadTimeOut$AccessSdk_prodRelease() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "didPayloadTimeOut", null, 2, null);
        AlLog.d("didPayloadTimeOut - Payload timeout: " + this.processTimeout + " sec", new Object[0]);
        this.analyticsProvider.failureEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_SEND_FAILED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_SEND_ACTION) + " - send payload failed"));
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$didPayloadTimeOut$1(this, null), 2, (Object) null);
        this.currentPayloadState = PayloadState.ACCESS_FAIL;
        resetState();
        LoggingUtility.Companion.logMethodExit$default(companion, "didPayloadTimeOut", null, null, 6, null);
    }

    private final void resetState() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "resetState", null, 2, null);
        this.payloadTimeoutHandler.removeCallbacks(this.payloadTimeoutRunnable);
        this.analyticsValues.clear();
        this.noTourPayloadQueue.clear();
        this.peripheral.disconnect(false);
        transitionToIdle();
        LoggingUtility.Companion.logMethodExit$default(companion, "resetState", null, null, 6, null);
    }

    private final void checkForInitializationAndAuthentication() {
        if (!this.stateManager.getLocalIsInitialized()) {
            AlLog.e("An attempt to connect to a device was made on an uninitialized SDK", new Object[0]);
            transitionToIdle();
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_perform_ble_operation_error_description), companion.getString(R.string.not_initialized_failure_reason), companion.getString(R.string.initialize_the_sdk_recovery_suggestion), null, 32, null);
        }
        if (this.stateManager.getLocalIsAuthenticated()) {
            return;
        }
        AlLog.e("An attempt to connect to a device was made prior to authentication of the SDK", new Object[0]);
        transitionToIdle();
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.OPERATION_FAILED;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.unable_to_perform_ble_operation_error_description), companion2.getString(R.string.not_authenticated_failure_reason), companion2.getString(R.string.authenticate_the_sdk_recovery_suggestion), null, 32, null);
    }

    private final void transitionToConnectingDeviceIfValid() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "transitionToConnectingDeviceIfValid", null, 2, null);
        transitionToState(MobileAccessBLEState.CONNECTING_DEVICE);
        checkForInitializationAndAuthentication();
        if (this.peripheral.isConnected()) {
            AlLog.e("An attempt to connect to an already connected device was made", new Object[0]);
            transitionToIdle();
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.OPERATION_FAILED;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.unable_to_perform_ble_operation_error_description), companion2.getString(R.string.already_connected_failure_reason), companion2.getString(R.string.already_connected_recovery_suggestion), null, 32, null);
        }
        LoggingUtility.Companion.logMethodExit$default(companion, "transitionToConnectingDeviceIfValid", null, null, 6, null);
    }

    private final void transitionToSendingDevicePayloadIfValid() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "transitionToSendingDevicePayloadIfValid", null, 2, null);
        transitionToState(MobileAccessBLEState.SENDING_DEVICE_PAYLOAD);
        checkForInitializationAndAuthentication();
        LoggingUtility.Companion.logMethodExit$default(companion, "transitionToSendingDevicePayloadIfValid", null, null, 6, null);
    }

    private final void transitionToClearingDeviceCacheIfValid() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "transitionToClearingDeviceCacheIfValid", null, 2, null);
        transitionToState(MobileAccessBLEState.CLEARING_DEVICE_CACHE);
        checkForInitializationAndAuthentication();
        LoggingUtility.Companion.logMethodExit$default(companion, "transitionToClearingDeviceCacheIfValid", null, null, 6, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void transitionToIdle() {
        LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
        LoggingUtility.Companion.logMethodEntry$default(companion, "transitionToIdle", null, 2, null);
        if (!this.stateManager.transitionToState(MobileAccessBLEState.IDLE).getTransitionResult()) {
            AlLog.e("Failed to transition to idle state.", new Object[0]);
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.ILLEGAL_STATE;
            StringHelper.Companion companion2 = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion2.getString(R.string.unable_to_transition_to_idle_error_description), companion2.getString(R.string.unable_to_transition_to_idle_failure_reason), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        LoggingUtility.Companion.logMethodExit$default(companion, "transitionToIdle", null, null, 6, null);
    }

    private final void transitionToState(MobileAccessBLEState state) {
        StateManager.TransitionResult transitionResultTransitionToState = this.stateManager.transitionToState(state);
        if (transitionResultTransitionToState.getPreTransitionState() == state) {
            AlLog.e("Already in the " + state.name() + " state.", new Object[0]);
            this.analyticsProvider.failureEvent(DeviceSearchManager.ANALYTIC_TAG, state.name(), new Pair("Description", "Already in the " + state.name() + " state."));
            Exception exc = new Exception();
            MobileAccessExceptionType mobileAccessExceptionType = MobileAccessExceptionType.REQUESTED_OPERATION_IN_PROGRESS;
            StringHelper.Companion companion = StringHelper.INSTANCE;
            throw new MobileAccessException(exc, mobileAccessExceptionType, companion.getString(R.string.unable_to_transition_states_error_description), companion.getString(R.string.already_in_selected_state_failure_reason), companion.getString(R.string.default_recovery_suggestion), null, 32, null);
        }
        if (transitionResultTransitionToState.getTransitionResult()) {
            return;
        }
        AlLog.e("Failed to transition to " + state.name() + " state.", new Object[0]);
        this.analyticsProvider.failureEvent(DeviceSearchManager.ANALYTIC_TAG, state.name(), new Pair("Description", "Failed to transition to the " + state.name() + " state."));
        Exception exc2 = new Exception();
        MobileAccessExceptionType mobileAccessExceptionType2 = MobileAccessExceptionType.ILLEGAL_STATE;
        StringHelper.Companion companion2 = StringHelper.INSTANCE;
        throw new MobileAccessException(exc2, mobileAccessExceptionType2, companion2.getString(R.string.transition_to_specific_state_failed_error_description, state.name()), companion2.getString(R.string.transition_to_specific_state_failed_failure_reason, state.name()), companion2.getString(R.string.default_recovery_suggestion), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final long getAnalyticsTimeValue(String label) {
        if (!this.analyticsValues.containsKey(label)) {
            return 0L;
        }
        Long l = this.analyticsValues.get(label);
        Intrinsics.checkNotNull(l, "null cannot be cast to non-null type kotlin.Long");
        return l.longValue();
    }

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0080\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\b\u0010\u0007\u001a\u00020\u0004H\u0016J\b\u0010\b\u001a\u00020\u0004H\u0016J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0016J\u0010\u0010\r\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0004H\u0016¨\u0006\u0011"}, d2 = {"Lcom/allegion/accesssdk/actions/PlatinumDevice$PeripheralInteractionListenerImpl;", "Lcom/allegion/accessblecredential/listeners/IOnPeripheralInteractionListener;", "(Lcom/allegion/accesssdk/actions/PlatinumDevice;)V", "onConnectPeripheral", "", "onDataFailure", "onDataSuccess", "onDisconnectPeripheral", "onDoorUnlockFailed", "onDoorUnlocked", "connectionTime", "", "unlockTime", "onError", "exception", "Ljava/lang/Exception;", "onSendingCredential", "AccessSdk_prodRelease"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public final class PeripheralInteractionListenerImpl implements IOnPeripheralInteractionListener {
        public PeripheralInteractionListenerImpl() {
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onConnectPeripheral() {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onConnectPeripheral", null, 2, null);
            if (PlatinumDevice.this.getPeripheral().isConnected()) {
                PlatinumDevice.this.transitionToIdle();
                PlatinumDevice.this.payloadTimeoutHandler.removeCallbacks(PlatinumDevice.this.connectionTimeoutRunnable);
                PlatinumDevice.this.analyticsProvider.successEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_CONNECT_SUCCEEDED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_CONNECT_SUCCEEDED_ACTION) + " - connect succeeded"));
                PlatinumDevice.this.currentPayloadState = PayloadState.CONNECTED;
                BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onConnectPeripheral$1(PlatinumDevice.this, null), 2, (Object) null);
            } else {
                BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onConnectPeripheral$2(PlatinumDevice.this, null), 2, (Object) null);
                PlatinumDevice.this.currentPayloadState = PayloadState.CONNECTING;
            }
            LoggingUtility.Companion.logMethodExit$default(companion, "onConnectPeripheral", null, null, 6, null);
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onDisconnectPeripheral() {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onDisconnectPeripheral", null, 2, null);
            PlatinumDevice.this.payloadTimeoutHandler.removeCallbacks(PlatinumDevice.this.connectionTimeoutRunnable);
            PlatinumDevice.this.analyticsProvider.successEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_DISCONNECT_SUCCEEDED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_DISCONNECT_ACTION) + " - connect succeeded"));
            if (PlatinumDevice.this.stateManager.getCurrentState() == MobileAccessBLEState.CONNECTING_DEVICE) {
                PlatinumDevice.this.transitionToIdle();
            }
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onDisconnectPeripheral$1(PlatinumDevice.this, null), 2, (Object) null);
            PlatinumDevice.this.currentPayloadState = PayloadState.IDLE;
            LoggingUtility.Companion.logMethodExit$default(companion, "onDisconnectPeripheral", null, null, 6, null);
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onDataFailure() {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onDataFailure", null, 2, null);
            PlatinumDevice.this.payloadTimeoutHandler.removeCallbacks(PlatinumDevice.this.payloadTimeoutRunnable);
            PlatinumDevice.this.analyticsProvider.failureEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_SEND_FAILED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_SEND_ACTION) + " - send payload failed"));
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onDataFailure$1(PlatinumDevice.this, null), 2, (Object) null);
            PlatinumDevice.this.currentPayloadState = PayloadState.DATA_FAIL;
            PlatinumDevice.this.sendNextPayload();
            LoggingUtility.Companion.logMethodExit$default(companion, "onDataFailure", null, null, 6, null);
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onDataSuccess() {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onDataSuccess", null, 2, null);
            AlLog.d("Data succeeded with " + PlatinumDevice.this.getPeripheral().getName() + " (" + PlatinumDevice.this.device.getSerialNumber() + ")", new Object[0]);
            PlatinumDevice.this.payloadTimeoutHandler.removeCallbacks(PlatinumDevice.this.payloadTimeoutRunnable);
            PlatinumDevice.this.analyticsProvider.successEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_SEND_SUCCEEDED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_SEND_ACTION) + " - send payload succeeded"));
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onDataSuccess$1(PlatinumDevice.this, null), 2, (Object) null);
            PlatinumDevice.this.currentPayloadState = PayloadState.DATA_SUCCESS;
            if (PlatinumDevice.this.getLastSentNoTourPayload() != null) {
                InitializableNoTourPayloadManagement initializableNoTourPayloadManagement = PlatinumDevice.this.payloadManager;
                NoTourPayload lastSentNoTourPayload = PlatinumDevice.this.getLastSentNoTourPayload();
                Intrinsics.checkNotNull(lastSentNoTourPayload);
                initializableNoTourPayloadManagement.deleteNoTourPayload(lastSentNoTourPayload);
            }
            PlatinumDevice.this.sendNextPayload();
            LoggingUtility.Companion.logMethodExit$default(companion, "onDataSuccess", null, null, 6, null);
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onDoorUnlockFailed() {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onDoorUnlockFailed", null, 2, null);
            PlatinumDevice.this.payloadTimeoutHandler.removeCallbacks(PlatinumDevice.this.payloadTimeoutRunnable);
            PlatinumDevice.this.analyticsProvider.failureEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_SEND_FAILED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_SEND_ACTION) + " - send payload failed"));
            PlatinumDevice.this.transitionToIdle();
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onDoorUnlockFailed$1(PlatinumDevice.this, null), 2, (Object) null);
            PlatinumDevice.this.currentPayloadState = PayloadState.ACCESS_FAIL;
            LoggingUtility.Companion.logMethodExit$default(companion, "onDoorUnlockFailed", null, null, 6, null);
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onDoorUnlocked(long connectionTime, long unlockTime) {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onDoorUnlocked", null, 2, null);
            PlatinumDevice.this.payloadTimeoutHandler.removeCallbacks(PlatinumDevice.this.payloadTimeoutRunnable);
            PlatinumDevice.this.analyticsProvider.successEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_SEND_SUCCEEDED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_SEND_ACTION) + " - send payload succeeded"));
            PlatinumDevice.this.transitionToIdle();
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onDoorUnlocked$1(PlatinumDevice.this, null), 2, (Object) null);
            PlatinumDevice.this.currentPayloadState = PayloadState.ACCESS_SUCCESS;
            LoggingUtility.Companion.logMethodExit$default(companion, "onDoorUnlocked", null, null, 6, null);
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onError(@NotNull Exception exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onError", null, 2, null);
            PlatinumDevice.this.analyticsProvider.failureEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_OPERATION_FAILED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_CONNECT_ACTION) + " - connect failure"));
            PlatinumDevice.this.transitionToIdle();
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onError$1(PlatinumDevice.this, exception, null), 2, (Object) null);
            PlatinumDevice.this.currentPayloadState = PayloadState.IDLE;
            LoggingUtility.Companion.logMethodExit$default(companion, "onError", null, null, 6, null);
        }

        @Override // com.allegion.accessblecredential.listeners.IOnPeripheralInteractionListener
        public void onSendingCredential() {
            LoggingUtility.Companion companion = LoggingUtility.INSTANCE;
            LoggingUtility.Companion.logMethodEntry$default(companion, "onSendingCredential", null, 2, null);
            PlatinumDevice.this.payloadTimeoutHandler.removeCallbacks(PlatinumDevice.this.payloadTimeoutRunnable);
            PlatinumDevice.this.payloadTimeoutHandler.postDelayed(PlatinumDevice.this.payloadTimeoutRunnable, PlatinumDevice.this.processTimeout);
            PlatinumDevice.this.analyticsProvider.successEvent(AnalyticsConstants.PLATINUM_CATEGORY, AnalyticsConstants.PLATINUM_SEND_SUCCEEDED_ACTION, new Pair(AnalyticsConstants.TIME_LABEL, PlatinumDevice.this.getAnalyticsTimeValue(AnalyticsConstants.PLATINUM_SEND_ACTION) + " - send payload succeeded"));
            BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), (CoroutineStart) null, new PlatinumDevice$PeripheralInteractionListenerImpl$onSendingCredential$1(PlatinumDevice.this, null), 2, (Object) null);
            PlatinumDevice.this.currentPayloadState = PayloadState.SENDING;
            LoggingUtility.Companion.logMethodExit$default(companion, "onSendingCredential", null, null, 6, null);
        }
    }
}
