package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import com.disney.wdpro.hawkeye.headless.ble.extensions.FlowExtensionsKt;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogEvent;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogger;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.UninitializedPropertyAccessException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: BleCentralManager.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ&\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J/\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0014J\u001d\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u00160\nH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J \u0010\u0018\u001a\u00020\u00192\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u001bH\u0002J*\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d0\n2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/BleCentralManagerImpl;", "Lcom/disney/wdpro/hawkeye/headless/ble/BleCentralManager;", "bleLogger", "Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;", "bleScanner", "Lcom/disney/wdpro/hawkeye/headless/ble/BleScanner;", "permissionsAndFeaturesChecker", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;", "(Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;Lcom/disney/wdpro/hawkeye/headless/ble/BleScanner;Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;)V", "connect", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "context", "Landroid/content/Context;", "bluetoothDevice", "Landroid/bluetooth/BluetoothDevice;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "address", "", "(Landroid/content/Context;Ljava/lang/String;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBondedDevices", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logConnectionException", "", "throwable", "", "scan", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/disney/wdpro/hawkeye/headless/ble/Advertisement;", "period", "", "serviceDataFilter", "Ljava/util/UUID;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class BleCentralManagerImpl implements BleCentralManager {
    private final HawkeyeBleLogger bleLogger;
    private final BleScanner bleScanner;
    private final HawkeyeHeadlessPermissionsAndFeaturesChecker permissionsAndFeaturesChecker;

    public BleCentralManagerImpl(HawkeyeBleLogger bleLogger, BleScanner bleScanner, HawkeyeHeadlessPermissionsAndFeaturesChecker permissionsAndFeaturesChecker) {
        Intrinsics.checkNotNullParameter(bleLogger, "bleLogger");
        Intrinsics.checkNotNullParameter(bleScanner, "bleScanner");
        Intrinsics.checkNotNullParameter(permissionsAndFeaturesChecker, "permissionsAndFeaturesChecker");
        this.bleLogger = bleLogger;
        this.bleScanner = bleScanner;
        this.permissionsAndFeaturesChecker = permissionsAndFeaturesChecker;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.BleCentralManager
    public HawkeyeResult<Flow<List<Advertisement>>> scan(long period, final UUID serviceDataFilter) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(serviceDataFilter, "serviceDataFilter");
        HawkeyeResult advertisements = this.bleScanner.getAdvertisements();
        if (advertisements instanceof HawkeyeResult.Success) {
            final Flow flow = (Flow) ((HawkeyeResult.Success) advertisements).getData();
            return new HawkeyeResult.Success(FlowExtensionsKt.timedChunk(new Flow<Advertisement>() { // from class: com.disney.wdpro.hawkeye.headless.ble.BleCentralManagerImpl$scan$$inlined$filter$1
                public Object collect(FlowCollector flowCollector, Continuation continuation) {
                    Object objCollect = flow.collect(new AnonymousClass2(flowCollector, serviceDataFilter), continuation);
                    return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BleCentralManagerImpl$scan$$inlined$filter$1$2, reason: invalid class name */
                /* JADX INFO: compiled from: Emitters.kt */
                @Metadata(d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "value", "", "emit", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "<anonymous>"}, k = 3, mv = {1, 7, 1})
                public static final class AnonymousClass2<T> implements FlowCollector, SuspendFunction {
                    final /* synthetic */ UUID $serviceDataFilter$inlined;
                    final /* synthetic */ FlowCollector $this_unsafeFlow;

                    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BleCentralManagerImpl$scan$$inlined$filter$1$2$1, reason: invalid class name */
                    /* JADX INFO: compiled from: Emitters.kt */
                    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
                    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BleCentralManagerImpl$scan$$inlined$filter$1$2", f = "BleCentralManager.kt", i = {}, l = {223}, m = "emit", n = {}, s = {})
                    public static final class AnonymousClass1 extends ContinuationImpl {
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(Continuation continuation) {
                            super(continuation);
                        }

                        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= IntCompanionObject.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(FlowCollector flowCollector, UUID uuid) {
                        this.$this_unsafeFlow = flowCollector;
                        this.$serviceDataFilter$inlined = uuid;
                    }

                    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                    public final Object emit(Object obj, Continuation continuation) {
                        AnonymousClass1 anonymousClass1;
                        String name;
                        if (continuation instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) continuation;
                            int i = anonymousClass1.label;
                            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - IntCompanionObject.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(continuation);
                            }
                        } else {
                            anonymousClass1 = new AnonymousClass1(continuation);
                        }
                        Object obj2 = anonymousClass1.result;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            ResultKt.throwOnFailure(obj2);
                            FlowCollector flowCollector = this.$this_unsafeFlow;
                            Advertisement advertisement = (Advertisement) obj;
                            if (advertisement.serviceData(this.$serviceDataFilter$inlined) != null && (name = advertisement.getName()) != null && name.length() != 0) {
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(obj, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(obj2);
                        }
                        return Unit.INSTANCE;
                    }
                }
            }, period, new Function1<Advertisement, String>() { // from class: com.disney.wdpro.hawkeye.headless.ble.BleCentralManagerImpl.scan.2
                @Override // kotlin.jvm.functions.Function1
                public final String invoke(Advertisement it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getAddress();
                }
            }));
        }
        if (advertisements instanceof HawkeyeResult.Failure) {
            return advertisements;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BleCentralManager
    public Object getBondedDevices(Continuation<? super HawkeyeResult<? extends Set<BluetoothDevice>>> continuation) {
        return this.bleScanner.getBondedDevices();
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BleCentralManager
    public Object connect(Context context, String str, CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<? extends BluetoothPeripheral>> continuation) {
        Object systemService = context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothDevice bluetoothDevice = ((BluetoothManager) systemService).getAdapter().getRemoteDevice(str);
        Intrinsics.checkNotNullExpressionValue(bluetoothDevice, "bluetoothDevice");
        return connect(context, bluetoothDevice, coroutineScope);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.UninitializedPropertyAccessException */
    private final HawkeyeResult<BluetoothPeripheral> connect(Context context, BluetoothDevice bluetoothDevice, CoroutineScope coroutineScope) throws NoWhenBranchMatchedException, UninitializedPropertyAccessException {
        Object obj;
        HawkeyeResult<BluetoothPeripheral> failure;
        HawkeyeBleLogger hawkeyeBleLogger = this.bleLogger;
        String address = bluetoothDevice.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "bluetoothDevice.address");
        hawkeyeBleLogger.log(new HawkeyeBleLogEvent.ConnectingToDeviceEvent(address));
        BluetoothPeripheralImpl bluetoothPeripheralImpl = new BluetoothPeripheralImpl(coroutineScope, bluetoothDevice, this.permissionsAndFeaturesChecker, this.bleLogger, context);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(bluetoothPeripheralImpl.initAndConnect());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            failure = (HawkeyeResult) obj;
            if (failure instanceof HawkeyeResult.Success) {
                failure = new HawkeyeResult.Success<>(bluetoothPeripheralImpl);
            } else if (!(failure instanceof HawkeyeResult.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            failure = null;
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            logConnectionException(context, bluetoothDevice, th2);
            failure = new HawkeyeResult.Failure(new Exception(th2));
        }
        if (failure != null) {
            return failure;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectResult");
        return null;
    }

    private final void logConnectionException(Context context, BluetoothDevice bluetoothDevice, Throwable throwable) {
        String name = "No permission for getting device.name";
        String message = throwable.getMessage();
        if (message == null) {
            message = "Exception didn't have any message";
        }
        try {
            if (context.checkSelfPermission("android.permission.BLUETOOTH_CONNECT") == 0) {
                name = bluetoothDevice.getName();
            }
        } catch (Exception unused) {
        }
        this.bleLogger.log(new HawkeyeBleLogEvent.DeviceConnectionFailureEvent("An exception occurred when trying to connect to " + name + ": " + message));
    }
}
