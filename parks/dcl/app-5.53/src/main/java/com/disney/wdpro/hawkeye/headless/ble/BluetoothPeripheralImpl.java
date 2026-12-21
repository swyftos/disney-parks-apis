package com.disney.wdpro.hawkeye.headless.ble;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.BleGattConnectionStateKt;
import com.disney.wdpro.hawkeye.headless.ble.gatt.Callback;
import com.disney.wdpro.hawkeye.headless.ble.gatt.Connection;
import com.disney.wdpro.hawkeye.headless.ble.gatt.ConnectionKt;
import com.disney.wdpro.hawkeye.headless.ble.gatt.ConnectionLostException;
import com.disney.wdpro.hawkeye.headless.ble.gatt.GattStatus;
import com.disney.wdpro.hawkeye.headless.ble.gatt.HawkeyeConnectionState;
import com.disney.wdpro.hawkeye.headless.ble.gatt.HawkeyeDisconnectionReason;
import com.disney.wdpro.hawkeye.headless.ble.gatt.OnCharacteristicChanged;
import com.disney.wdpro.hawkeye.headless.ble.gatt.OutOfOrderGattCallbackException;
import com.disney.wdpro.hawkeye.headless.ble.gatt.Response;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogEvent;
import com.disney.wdpro.hawkeye.headless.ble.log.HawkeyeBleLogger;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: BluetoothPeripheral.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000è\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ#\u00102\u001a\u0002032\u0006\u00104\u001a\u00020!2\b\b\u0002\u00105\u001a\u000206H\u0082@ø\u0001\u0000¢\u0006\u0002\u00107J\u0017\u00108\u001a\b\u0012\u0004\u0012\u00020309H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010:J\u0011\u0010;\u001a\u000203H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010:J\u0019\u0010<\u001a\u0002032\u0006\u00104\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010=J5\u0010>\u001a\u0002H?\"\u0004\b\u0000\u0010?2\u001c\u0010@\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H?0B\u0012\u0006\u0012\u0004\u0018\u00010C0AH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010DJ\u001a\u0010E\u001a\u0004\u0018\u00010F2\u0006\u0010G\u001a\u00020H2\u0006\u0010I\u001a\u00020HH\u0016J\u0010\u0010J\u001a\u00020\u000f2\u0006\u0010K\u001a\u00020LH\u0002J\u000e\u0010M\u001a\b\u0012\u0004\u0012\u00020309H\u0016J\u0011\u0010N\u001a\u000206H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010:J\u0011\u0010O\u001a\u000206H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010:J\u001f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u000f0Q2\u0006\u0010\n\u001a\u00020\u000bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010RJ\u0019\u0010S\u001a\u0002032\u0006\u0010.\u001a\u00020TH\u0083@ø\u0001\u0000¢\u0006\u0002\u0010UJ\b\u0010V\u001a\u000203H\u0016J!\u0010W\u001a\u0002032\u0006\u0010X\u001a\u00020F2\u0006\u0010Y\u001a\u00020ZH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010[J\u000e\u0010\\\u001a\b\u0012\u0004\u0012\u00020]0QH\u0016J!\u0010^\u001a\u0002062\u0006\u0010X\u001a\u00020F2\u0006\u0010_\u001a\u00020`H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010aR\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010 \u001a\u0004\u0018\u00010!X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\"\u001a\u0004\u0018\u00010\u001dX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0014\u0010'\u001a\u00020$X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b(\u0010&R\u000e\u0010)\u001a\u00020*X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00120\u00110\u0019X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001bR\u001a\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00150/X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006b"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheralImpl;", "Lcom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheral;", "coroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "device", "Landroid/bluetooth/BluetoothDevice;", "permissionsAndFeaturesChecker", "Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;", "logger", "Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;", "context", "Landroid/content/Context;", "(Lkotlinx/coroutines/CoroutineScope;Landroid/bluetooth/BluetoothDevice;Lcom/disney/wdpro/hawkeye/headless/ble/HawkeyeHeadlessPermissionsAndFeaturesChecker;Lcom/disney/wdpro/hawkeye/headless/ble/log/HawkeyeBleLogger;Landroid/content/Context;)V", "_bondState", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", "_servicesDiscovered", "", "Landroid/bluetooth/BluetoothGattService;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/BleGattConnectionState;", "bluetoothGatt", "Landroid/bluetooth/BluetoothGatt;", "bondState", "Lkotlinx/coroutines/flow/SharedFlow;", "getBondState", "()Lkotlinx/coroutines/flow/SharedFlow;", "bondingStateListeningJob", "Lkotlinx/coroutines/Job;", "callback", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Callback;", "connection", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Connection;", "connectionListeningJob", "deviceAddress", "", "getDeviceAddress", "()Ljava/lang/String;", "deviceName", "getDeviceName", "job", "Lkotlinx/coroutines/CompletableJob;", "scope", "servicesDiscovered", "getServicesDiscovered", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "callDiscoverWithRetry", "", "deviceConnection", "retry", "", "(Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Connection;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "connect", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disconnect", "discoverServices", "(Lcom/disney/wdpro/hawkeye/headless/ble/gatt/Connection;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeHighBandwidthTransaction", "T", "transaction", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCharacteristic", "Landroid/bluetooth/BluetoothGattCharacteristic;", "serverUuid", "Ljava/util/UUID;", "charaUuid", "getDeviceBondState", "bondingState", "", "initAndConnect", "isBonded", "isConnected", "observeDeviceBondingChanged", "Lkotlinx/coroutines/flow/Flow;", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processConnectionState", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState;", "(Lcom/disney/wdpro/hawkeye/headless/ble/gatt/HawkeyeConnectionState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recycle", "setNotificationDescriptor", "characteristic", "descriptor", "Landroid/bluetooth/BluetoothGattDescriptor;", "(Landroid/bluetooth/BluetoothGattCharacteristic;Landroid/bluetooth/BluetoothGattDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startObserve", "Lcom/disney/wdpro/hawkeye/headless/ble/gatt/OnCharacteristicChanged;", "write", "payload", "", "(Landroid/bluetooth/BluetoothGattCharacteristic;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
@SuppressLint({"MissingPermission"})
public final class BluetoothPeripheralImpl implements BluetoothPeripheral {
    private final MutableSharedFlow<BondState> _bondState;
    private final MutableSharedFlow<List<BluetoothGattService>> _servicesDiscovered;
    private final MutableStateFlow<BleGattConnectionState> _state;
    private volatile BluetoothGatt bluetoothGatt;
    private final SharedFlow<BondState> bondState;
    private Job bondingStateListeningJob;
    private Callback callback;
    private volatile Connection connection;
    private Job connectionListeningJob;
    private final Context context;
    private final BluetoothDevice device;
    private final String deviceAddress;
    private final String deviceName;
    private final CompletableJob job;
    private final HawkeyeBleLogger logger;
    private final HawkeyeHeadlessPermissionsAndFeaturesChecker permissionsAndFeaturesChecker;
    private final CoroutineScope scope;
    private final SharedFlow<List<BluetoothGattService>> servicesDiscovered;
    private final StateFlow<BleGattConnectionState> state;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$callDiscoverWithRetry$1, reason: invalid class name */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {427, 430, 435, 240}, m = "callDiscoverWithRetry", n = {"this", "deviceConnection", "this_$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "retry", "this", "deviceConnection", "this_$iv", "$this$withLock_u24default$iv$iv", "retry", "this", "deviceConnection", "$this$withLock_u24default$iv$iv", "retry"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "Z$0", "L$0", "L$1", "L$2", "L$3", "Z$0", "L$0", "L$1", "L$2", "Z$0"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BluetoothPeripheralImpl.this.callDiscoverWithRetry(null, false, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$discoverServices$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 1}, l = {248, 252}, m = "discoverServices", n = {"this", "this"}, s = {"L$0", "L$0"})
    static final class C00531 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00531(Continuation<? super C00531> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BluetoothPeripheralImpl.this.discoverServices(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$executeHighBandwidthTransaction$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0}, l = {282}, m = "executeHighBandwidthTransaction", n = {"this"}, s = {"L$0"})
    static final class C00541<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        C00541(Continuation<? super C00541> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BluetoothPeripheralImpl.this.executeHighBandwidthTransaction(null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$setNotificationDescriptor$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 5, 5}, l = {430, 433, 438, 461, 464, 469}, m = "setNotificationDescriptor", n = {"this", "descriptor", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "this", "descriptor", "$this$withLock_u24default$iv$iv", "this", "descriptor", "$this$withLock_u24default$iv$iv", "this", "descriptor", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "this", "$this$withLock_u24default$iv$iv", "this", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$4", "L$0", "L$1", "L$3", "L$0", "L$1", "L$2", "L$0", "L$1", "L$3", "L$4", "L$0", "L$2", "L$0", "L$1"})
    static final class C00571 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00571(Continuation<? super C00571> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BluetoothPeripheralImpl.this.setNotificationDescriptor(null, null, this);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$write$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 0, 0, 0, 1, 2}, l = {430, 433, 438}, m = "write", n = {"characteristic", "payload", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv", "$this$withLock_u24default$iv$iv"}, s = {"L$0", "L$1", "L$3", "L$4", "L$1", "L$0"})
    static final class C00581 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        C00581(Continuation<? super C00581> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= IntCompanionObject.MIN_VALUE;
            return BluetoothPeripheralImpl.this.write(null, null, this);
        }
    }

    public BluetoothPeripheralImpl(CoroutineScope coroutineScope, BluetoothDevice device, HawkeyeHeadlessPermissionsAndFeaturesChecker permissionsAndFeaturesChecker, HawkeyeBleLogger logger, Context context) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(device, "device");
        Intrinsics.checkNotNullParameter(permissionsAndFeaturesChecker, "permissionsAndFeaturesChecker");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(context, "context");
        this.device = device;
        this.permissionsAndFeaturesChecker = permissionsAndFeaturesChecker;
        this.logger = logger;
        MutableStateFlow<BleGattConnectionState> MutableStateFlow = StateFlowKt.MutableStateFlow(new BleGattConnectionState.Disconnected(null, 1, null));
        this._state = MutableStateFlow;
        this.state = MutableStateFlow;
        MutableSharedFlow<BondState> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, (BufferOverflow) null, 6, (Object) null);
        this._bondState = mutableSharedFlowMutableSharedFlow$default;
        this.bondState = mutableSharedFlowMutableSharedFlow$default;
        MutableSharedFlow<List<BluetoothGattService>> mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(1, 0, (BufferOverflow) null, 6, (Object) null);
        this._servicesDiscovered = mutableSharedFlowMutableSharedFlow$default2;
        this.servicesDiscovered = mutableSharedFlowMutableSharedFlow$default2;
        this.callback = new Callback(logger);
        CoroutineContext coroutineContextSupervisorJob = SupervisorKt.SupervisorJob(coroutineScope.getCoroutineContext().get(Job.Key));
        coroutineContextSupervisorJob.invokeOnCompletion(new Function1<Throwable, Unit>() { // from class: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$job$1$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                invoke2(th);
                return Unit.INSTANCE;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th) {
                this.this$0.logger.log(new HawkeyeBleLogEvent.CoroutineCompletedDisconnection("The job used in the bt peripheral completed. Disconnecting"));
                this.this$0.recycle();
            }
        });
        this.job = coroutineContextSupervisorJob;
        this.scope = CoroutineScopeKt.CoroutineScope(coroutineScope.getCoroutineContext().plus(coroutineContextSupervisorJob));
        String name = device.getName();
        Intrinsics.checkNotNullExpressionValue(name, "device.name");
        this.deviceName = name;
        String address = device.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "device.address");
        this.deviceAddress = address;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        this.context = applicationContext;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public StateFlow<BleGattConnectionState> getState() {
        return this.state;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public SharedFlow<BondState> getBondState() {
        return this.bondState;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public SharedFlow<List<BluetoothGattService>> getServicesDiscovered() {
        return this.servicesDiscovered;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public String getDeviceName() {
        return this.deviceName;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public HawkeyeResult<Unit> initAndConnect() throws NoWhenBranchMatchedException {
        HawkeyeResult<Unit> hawkeyeResultCheckPermissionsAndFeaturesEnabled = this.permissionsAndFeaturesChecker.checkPermissionsAndFeaturesEnabled();
        if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Success) {
            this.bondingStateListeningJob = BuildersKt.launch$default(this.scope, Dispatchers.getDefault(), (CoroutineStart) null, new C00551(null), 2, (Object) null);
            this.connectionListeningJob = BuildersKt.launch$default(this.scope, Dispatchers.getDefault(), (CoroutineStart) null, new AnonymousClass2(null), 2, (Object) null);
            this.device.connectGatt(this.context.getApplicationContext(), false, this.callback, 2);
            return hawkeyeResultCheckPermissionsAndFeaturesEnabled;
        }
        if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Failure) {
            return hawkeyeResultCheckPermissionsAndFeaturesEnabled;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$initAndConnect$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$initAndConnect$1", f = "BluetoothPeripheral.kt", i = {0}, l = {160, 160}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
    static final class C00551 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C00551(Continuation<? super C00551> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00551 c00551 = BluetoothPeripheralImpl.this.new C00551(continuation);
            c00551.L$0 = obj;
            return c00551;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C00551) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004d, code lost:
        
            if (((kotlinx.coroutines.flow.Flow) r6).collect(r3, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            final CoroutineScope coroutineScope;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                coroutineScope = (CoroutineScope) this.L$0;
                BluetoothPeripheralImpl bluetoothPeripheralImpl = BluetoothPeripheralImpl.this;
                Context context = bluetoothPeripheralImpl.context;
                this.L$0 = coroutineScope;
                this.label = 1;
                obj = bluetoothPeripheralImpl.observeDeviceBondingChanged(context, this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
            final BluetoothPeripheralImpl bluetoothPeripheralImpl2 = BluetoothPeripheralImpl.this;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl.initAndConnect.1.1
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((BondState) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(BondState bondState, Continuation<? super Unit> continuation) {
                    Object objEmit;
                    return (CoroutineScopeKt.isActive(coroutineScope) && (objEmit = bluetoothPeripheralImpl2._bondState.emit(bondState, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objEmit : Unit.INSTANCE;
                }
            };
            this.L$0 = null;
            this.label = 2;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$initAndConnect$2, reason: invalid class name */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$initAndConnect$2", f = "BluetoothPeripheral.kt", i = {}, l = {167}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = BluetoothPeripheralImpl.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                StateFlow<HawkeyeConnectionState> connectionStateFlow = BluetoothPeripheralImpl.this.callback.getConnectionStateFlow();
                final BluetoothPeripheralImpl bluetoothPeripheralImpl = BluetoothPeripheralImpl.this;
                FlowCollector flowCollector = new FlowCollector() { // from class: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl.initAndConnect.2.1
                    public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                        return emit((HawkeyeConnectionState) obj2, (Continuation<? super Unit>) continuation);
                    }

                    public final Object emit(HawkeyeConnectionState hawkeyeConnectionState, Continuation<? super Unit> continuation) {
                        if (!CoroutineScopeKt.isActive(coroutineScope)) {
                            return Unit.INSTANCE;
                        }
                        bluetoothPeripheralImpl._state.setValue(BleGattConnectionStateKt.hawkeyeConenctionStateToBleGattConnectionState(hawkeyeConnectionState));
                        Object objProcessConnectionState = bluetoothPeripheralImpl.processConnectionState(hawkeyeConnectionState, continuation);
                        return objProcessConnectionState == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objProcessConnectionState : Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (connectionStateFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public Object connect(Continuation<? super HawkeyeResult<Unit>> continuation) throws NoWhenBranchMatchedException {
        try {
            HawkeyeResult<Unit> hawkeyeResultCheckPermissionsAndFeaturesEnabled = this.permissionsAndFeaturesChecker.checkPermissionsAndFeaturesEnabled();
            if (hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Failure) {
                return hawkeyeResultCheckPermissionsAndFeaturesEnabled;
            }
            if (!(hawkeyeResultCheckPermissionsAndFeaturesEnabled instanceof HawkeyeResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            if (this.connection != null && CoroutineScopeKt.isActive(this.scope) && Intrinsics.areEqual(this._state.getValue(), BleGattConnectionState.Connected.INSTANCE)) {
                return new HawkeyeResult.Success(Unit.INSTANCE);
            }
            return initAndConnect();
        } catch (Exception e) {
            return new HawkeyeResult.Failure(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final Object processConnectionState(HawkeyeConnectionState hawkeyeConnectionState, Continuation<? super Unit> continuation) {
        if (hawkeyeConnectionState instanceof HawkeyeConnectionState.Connected) {
            this.logger.log(new HawkeyeBleLogEvent.ProcessConnectionStateEvent("The connection state is Connected"));
            HawkeyeConnectionState.Connected connected = (HawkeyeConnectionState.Connected) hawkeyeConnectionState;
            this.bluetoothGatt = connected.getBluetoothGatt();
            Connection connection = new Connection(connected.getBluetoothGatt(), this.callback);
            this.connection = connection;
            Object objDiscoverServices = discoverServices(connection, continuation);
            return objDiscoverServices == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDiscoverServices : Unit.INSTANCE;
        }
        if (hawkeyeConnectionState instanceof HawkeyeConnectionState.Disconnected) {
            HawkeyeBleLogger hawkeyeBleLogger = this.logger;
            StringBuilder sb = new StringBuilder();
            sb.append("The device ");
            sb.append(this.device.getName());
            sb.append(" disconnected, the reason was: ");
            HawkeyeConnectionState.Disconnected disconnected = (HawkeyeConnectionState.Disconnected) hawkeyeConnectionState;
            sb.append(disconnected.getReason());
            hawkeyeBleLogger.log(new HawkeyeBleLogEvent.ProcessConnectionStateEvent(sb.toString()));
            HawkeyeDisconnectionReason reason = disconnected.getReason();
            if (reason == null) {
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(reason, HawkeyeDisconnectionReason.BondingNeeded.INSTANCE)) {
                this.logger.log(new HawkeyeBleLogEvent.ProcessConnectionStateEvent("The device " + this.device.getName() + " needs bonding, manually creating one."));
                this.device.createBond();
            } else {
                recycle();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:42:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:50:0x0112 A[Catch: all -> 0x014c, TryCatch #7 {all -> 0x014c, blocks: (B:47:0x0102, B:48:0x0104, B:50:0x0112, B:54:0x0119, B:60:0x0128, B:61:0x014b, B:64:0x014e, B:65:0x0157), top: B:95:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0116  */
    /* JADX WARN: Code duplicated, block: B:53:0x0118  */
    /* JADX WARN: Code duplicated, block: B:56:0x011d A[Catch: Exception -> 0x0122, TRY_ENTER, TRY_LEAVE, TryCatch #8 {Exception -> 0x0122, blocks: (B:56:0x011d, B:73:0x0166, B:74:0x0169), top: B:96:0x0025 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0128 A[Catch: all -> 0x014c, TRY_ENTER, TryCatch #7 {all -> 0x014c, blocks: (B:47:0x0102, B:48:0x0104, B:50:0x0112, B:54:0x0119, B:60:0x0128, B:61:0x014b, B:64:0x014e, B:65:0x0157), top: B:95:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x014e A[Catch: all -> 0x014c, TryCatch #7 {all -> 0x014c, blocks: (B:47:0x0102, B:48:0x0104, B:50:0x0112, B:54:0x0119, B:60:0x0128, B:61:0x014b, B:64:0x014e, B:65:0x0157), top: B:95:0x0102 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x016f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01b0, code lost:
    
        if (r8.callDiscoverWithRetry(r11, false, r0) == r1) goto L80;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x0128, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x016f, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10, types: [com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v14, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v23 */
    /* JADX WARN: Type inference failed for: r10v24, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v25, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v30 */
    /* JADX WARN: Type inference failed for: r10v31 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v3, types: [com.disney.wdpro.hawkeye.headless.ble.gatt.Connection] */
    /* JADX WARN: Type inference failed for: r12v0, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v16 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v30, types: [com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v7, types: [com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1, types: [com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object callDiscoverWithRetry(Connection connection, boolean z, Continuation<? super Unit> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        ?? r8;
        Exception e;
        ?? r11;
        ?? r12;
        CoroutineDispatcher coroutineDispatcher;
        ?? r13;
        Mutex mutex;
        Connection connection2;
        ?? r10;
        Connection connection3;
        Throwable th;
        Mutex mutex2;
        BluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1 bluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1;
        ?? r5;
        ?? r14;
        Connection connection4;
        Connection connection5;
        ?? r2;
        Object objReceive;
        Object obj;
        boolean z2;
        ?? r15;
        Response response;
        Response response2;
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
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj2);
                try {
                    CoroutineDispatcher main = Dispatchers.getMain();
                    Mutex mutex3 = connection.lock;
                    anonymousClass1.L$0 = this;
                    anonymousClass1.L$1 = connection;
                    anonymousClass1.L$2 = connection;
                    anonymousClass1.L$3 = main;
                    anonymousClass1.L$4 = mutex3;
                    anonymousClass1.Z$0 = z;
                    anonymousClass1.label = 1;
                    if (mutex3.lock((Object) null, anonymousClass1) != coroutine_suspended) {
                        Connection connection6 = connection;
                        coroutineDispatcher = main;
                        r13 = z;
                        mutex = mutex3;
                        connection2 = connection6;
                        connection3 = connection6;
                        this = this;
                        bluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1 = new BluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1(connection2, null, r10);
                        anonymousClass1.L$0 = r10;
                        anonymousClass1.L$1 = connection3;
                        anonymousClass1.L$2 = connection2;
                        anonymousClass1.L$3 = mutex;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.Z$0 = r13;
                        anonymousClass1.label = 2;
                        if (BuildersKt.withContext(coroutineDispatcher, bluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1, anonymousClass1) != coroutine_suspended) {
                            r5 = r10;
                            mutex2 = mutex;
                            r14 = r13;
                            connection4 = connection2;
                            connection5 = connection3;
                            Channel<Response> onResponse = connection4.callback.getOnResponse();
                            anonymousClass1.L$0 = r5;
                            anonymousClass1.L$1 = connection5;
                            anonymousClass1.L$2 = mutex2;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.Z$0 = r14;
                            anonymousClass1.label = 3;
                            objReceive = onResponse.receive(anonymousClass1);
                            if (objReceive != coroutine_suspended) {
                                obj = objReceive;
                                z2 = r14 == true ? 1 : 0;
                                r15 = r5;
                                response = (Response) obj;
                                if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                    throw new Connection.GattStatusException(response.toString());
                                }
                                if (response instanceof Response.OnServicesDiscovered) {
                                    response2 = response;
                                } else {
                                    response2 = null;
                                }
                                if (((Response.OnServicesDiscovered) response2) != null) {
                                    throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                }
                                mutex2.unlock((Object) null);
                                return Unit.INSTANCE;
                            }
                        }
                    }
                } catch (Exception e2) {
                    r8 = this;
                    e = e2;
                    r11 = connection;
                    r12 = z;
                    if (r12 != 0) {
                        r8.logger.log(new HawkeyeBleLogEvent.DiscoverServicesEvent("Exception message: " + e.getMessage() + "\nstackTrace: " + e.getStackTrace() + "\nTrying again."));
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.label = 4;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 1) {
                boolean z3 = anonymousClass1.Z$0;
                Mutex mutex4 = (Mutex) anonymousClass1.L$4;
                coroutineDispatcher = (CoroutineDispatcher) anonymousClass1.L$3;
                Connection connection7 = (Connection) anonymousClass1.L$2;
                Connection connection8 = (Connection) anonymousClass1.L$1;
                BluetoothPeripheralImpl bluetoothPeripheralImpl = (BluetoothPeripheralImpl) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    r13 = z3;
                    mutex = mutex4;
                    r10 = bluetoothPeripheralImpl;
                    connection2 = connection7;
                    connection3 = connection8;
                    try {
                        bluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1 = new BluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1(connection2, null, r10);
                        anonymousClass1.L$0 = r10;
                        anonymousClass1.L$1 = connection3;
                        anonymousClass1.L$2 = connection2;
                        anonymousClass1.L$3 = mutex;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.Z$0 = r13;
                        anonymousClass1.label = 2;
                        if (BuildersKt.withContext(coroutineDispatcher, bluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1, anonymousClass1) != coroutine_suspended) {
                            r5 = r10;
                            mutex2 = mutex;
                            r14 = r13;
                            connection4 = connection2;
                            connection5 = connection3;
                            Channel<Response> onResponse2 = connection4.callback.getOnResponse();
                            anonymousClass1.L$0 = r5;
                            anonymousClass1.L$1 = connection5;
                            anonymousClass1.L$2 = mutex2;
                            anonymousClass1.L$3 = null;
                            anonymousClass1.Z$0 = r14;
                            anonymousClass1.label = 3;
                            objReceive = onResponse2.receive(anonymousClass1);
                            if (objReceive != coroutine_suspended) {
                                obj = objReceive;
                                z2 = r14 == true ? 1 : 0;
                                r15 = r5;
                                response = (Response) obj;
                                if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                    throw new Connection.GattStatusException(response.toString());
                                }
                                if (response instanceof Response.OnServicesDiscovered) {
                                    response2 = null;
                                } else {
                                    response2 = response;
                                }
                                if (((Response.OnServicesDiscovered) response2) != null) {
                                    throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                }
                                mutex2.unlock((Object) null);
                                return Unit.INSTANCE;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        mutex2 = mutex;
                        mutex2.unlock((Object) null);
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    r11 = connection8;
                    r8 = bluetoothPeripheralImpl;
                    r12 = z3;
                    if (r12 != 0) {
                        r8.logger.log(new HawkeyeBleLogEvent.DiscoverServicesEvent("Exception message: " + e.getMessage() + "\nstackTrace: " + e.getStackTrace() + "\nTrying again."));
                        anonymousClass1.L$0 = null;
                        anonymousClass1.L$1 = null;
                        anonymousClass1.L$2 = null;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.L$4 = null;
                        anonymousClass1.label = 4;
                    }
                }
                return coroutine_suspended;
            }
            if (i2 == 2) {
                r14 = anonymousClass1.Z$0;
                mutex2 = (Mutex) anonymousClass1.L$3;
                Connection connection9 = (Connection) anonymousClass1.L$2;
                connection5 = (Connection) anonymousClass1.L$1;
                r5 = (BluetoothPeripheralImpl) anonymousClass1.L$0;
                try {
                    ResultKt.throwOnFailure(obj2);
                    connection5 = connection5;
                    r5 = r5;
                    r14 = r14;
                    connection4 = connection9;
                    try {
                        Channel<Response> onResponse3 = connection4.callback.getOnResponse();
                        anonymousClass1.L$0 = r5;
                        anonymousClass1.L$1 = connection5;
                        anonymousClass1.L$2 = mutex2;
                        anonymousClass1.L$3 = null;
                        anonymousClass1.Z$0 = r14;
                        anonymousClass1.label = 3;
                        objReceive = onResponse3.receive(anonymousClass1);
                        if (objReceive != coroutine_suspended) {
                            obj = objReceive;
                            z2 = r14 == true ? 1 : 0;
                            r15 = r5;
                            response = (Response) obj;
                            if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                throw new Connection.GattStatusException(response.toString());
                            }
                            if (response instanceof Response.OnServicesDiscovered) {
                                response2 = null;
                            } else {
                                response2 = response;
                            }
                            if (((Response.OnServicesDiscovered) response2) != null) {
                                throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                            }
                            mutex2.unlock((Object) null);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    } catch (ConnectionLostException e4) {
                        r2 = r5;
                        throw e4;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            }
            if (i2 == 3) {
                r14 = anonymousClass1.Z$0;
                mutex2 = (Mutex) anonymousClass1.L$2;
                r2 = (BluetoothPeripheralImpl) anonymousClass1.L$0;
                try {
                    try {
                        ResultKt.throwOnFailure(obj2);
                        z2 = r14 == true ? 1 : 0;
                        r15 = r2;
                        obj = obj2;
                        try {
                            try {
                                response = (Response) obj;
                                if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                    throw new Connection.GattStatusException(response.toString());
                                }
                                if (response instanceof Response.OnServicesDiscovered) {
                                    response2 = null;
                                } else {
                                    response2 = response;
                                }
                                if (((Response.OnServicesDiscovered) response2) != null) {
                                    throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                }
                                mutex2.unlock((Object) null);
                            } catch (Throwable th4) {
                                th = th4;
                                mutex2.unlock((Object) null);
                                throw th;
                            }
                        } catch (ConnectionLostException e5) {
                            throw e5;
                        }
                    } catch (ConnectionLostException e6) {
                        throw e6;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    mutex2.unlock((Object) null);
                    throw th;
                }
            } else {
                if (i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj2);
            }
            return Unit.INSTANCE;
        } catch (Exception e7) {
            r8 = this;
            e = e7;
            r11 = z;
            r12 = obj2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:31:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009d, code lost:
    
        if (r4.emit(r1, r2) == r3) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object discoverServices(Connection connection, Continuation<? super Unit> continuation) {
        C00531 c00531;
        Unit unit;
        List<BluetoothGattService> services;
        BluetoothPeripheralImpl bluetoothPeripheralImpl = this;
        if (continuation instanceof C00531) {
            c00531 = (C00531) continuation;
            int i = c00531.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00531.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00531 = bluetoothPeripheralImpl.new C00531(continuation);
            }
        } else {
            c00531 = bluetoothPeripheralImpl.new C00531(continuation);
        }
        Object obj = c00531.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00531.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            c00531.L$0 = bluetoothPeripheralImpl;
            c00531.label = 1;
            if (bluetoothPeripheralImpl.callDiscoverWithRetry(connection, true, c00531) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i2 == 1) {
            bluetoothPeripheralImpl = (BluetoothPeripheralImpl) c00531.L$0;
            ResultKt.throwOnFailure(obj);
        } else {
            if (i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bluetoothPeripheralImpl = (BluetoothPeripheralImpl) c00531.L$0;
            ResultKt.throwOnFailure(obj);
        }
        unit = Unit.INSTANCE;
        if (unit == null) {
            bluetoothPeripheralImpl.logger.log(new HawkeyeBleLogEvent.DiscoverServicesEvent("Services were empty"));
        }
        return Unit.INSTANCE;
        BluetoothGatt bluetoothGatt = bluetoothPeripheralImpl.bluetoothGatt;
        if (bluetoothGatt == null || (services = bluetoothGatt.getServices()) == null) {
            unit = null;
        } else {
            bluetoothPeripheralImpl.logger.log(new HawkeyeBleLogEvent.DiscoverServicesEvent("Services being emitted: " + CollectionsKt.joinToString$default(services, null, null, null, 0, null, new Function1<BluetoothGattService, CharSequence>() { // from class: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$discoverServices$2$1
                @Override // kotlin.jvm.functions.Function1
                public final CharSequence invoke(BluetoothGattService bluetoothGattService) {
                    String string = bluetoothGattService.getUuid().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "it.uuid.toString()");
                    return string;
                }
            }, 31, null)));
            if (CoroutineScopeKt.isActive(bluetoothPeripheralImpl.scope)) {
                MutableSharedFlow<List<BluetoothGattService>> mutableSharedFlow = bluetoothPeripheralImpl._servicesDiscovered;
                c00531.L$0 = bluetoothPeripheralImpl;
                c00531.label = 2;
            }
            unit = Unit.INSTANCE;
        }
        if (unit == null) {
            bluetoothPeripheralImpl.logger.log(new HawkeyeBleLogEvent.DiscoverServicesEvent("Services were empty"));
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public Object isConnected(Continuation<? super Boolean> continuation) {
        Object systemService = this.context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothManager bluetoothManager = (BluetoothManager) systemService;
        bluetoothManager.getAdapter().getBondedDevices().contains(this.device);
        return Boxing.boxBoolean(bluetoothManager.getConnectionState(this.device, 7) == 2);
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public Object isBonded(Continuation<? super Boolean> continuation) {
        Object systemService = this.context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        return Boxing.boxBoolean(((BluetoothManager) systemService).getAdapter().getBondedDevices().contains(this.device));
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public BluetoothGattCharacteristic getCharacteristic(UUID serverUuid, UUID charaUuid) {
        BluetoothGattService service;
        Intrinsics.checkNotNullParameter(serverUuid, "serverUuid");
        Intrinsics.checkNotNullParameter(charaUuid, "charaUuid");
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt == null || (service = bluetoothGatt.getService(serverUuid)) == null) {
            return null;
        }
        return service.getCharacteristic(charaUuid);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v5, types: [android.bluetooth.BluetoothGatt] */
    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public <T> Object executeHighBandwidthTransaction(Function1<? super Continuation<? super T>, ? extends Object> function1, Continuation<? super T> continuation) {
        C00541 c00541;
        ?? r5;
        if (continuation instanceof C00541) {
            c00541 = (C00541) continuation;
            int i = c00541.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00541.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00541 = new C00541(continuation);
            }
        } else {
            c00541 = new C00541(continuation);
        }
        Object objInvoke = c00541.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00541.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                BluetoothGatt bluetoothGatt = this.bluetoothGatt;
                if (bluetoothGatt != null) {
                    Boxing.boxBoolean(bluetoothGatt.requestConnectionPriority(1));
                }
                c00541.L$0 = this;
                c00541.label = 1;
                objInvoke = function1.invoke(c00541);
                this = this;
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                BluetoothPeripheralImpl bluetoothPeripheralImpl = (BluetoothPeripheralImpl) c00541.L$0;
                ResultKt.throwOnFailure(objInvoke);
                r5 = bluetoothPeripheralImpl;
            }
            this = r5.bluetoothGatt;
            if (this != 0) {
                Boxing.boxBoolean(this.requestConnectionPriority(0));
            }
            return objInvoke;
        } catch (Throwable th) {
            BluetoothGatt bluetoothGatt2 = this.bluetoothGatt;
            if (bluetoothGatt2 != null) {
                Boxing.boxBoolean(bluetoothGatt2.requestConnectionPriority(0));
            }
            throw th;
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public void recycle() {
        try {
            Job job = this.bondingStateListeningJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            this.callback.recycle();
            this.callback = new Callback(this.logger);
            Connection connection = this.connection;
            if (connection != null) {
                connection.close();
            }
            this.connection = null;
            this.bluetoothGatt = null;
            this._state.setValue(new BleGattConnectionState.Disconnected(null, 1, null));
            Job job2 = this.connectionListeningJob;
            if (job2 != null) {
                Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public Object disconnect(Continuation<? super Unit> continuation) {
        try {
            recycle();
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:64:0x0118 A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:53:0x00de, B:64:0x0118, B:66:0x0122, B:70:0x0132, B:69:0x012a, B:60:0x0111, B:61:0x0114, B:26:0x0064, B:31:0x006e, B:33:0x0074, B:14:0x0031, B:44:0x00c3, B:45:0x00c5, B:47:0x00d3, B:51:0x00da, B:55:0x00e2, B:56:0x0105, B:57:0x0106, B:58:0x010f, B:59:0x0110, B:23:0x004c, B:41:0x00ae, B:37:0x0095), top: B:82:0x0025, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0121  */
    /* JADX WARN: Code duplicated, block: B:68:0x0128  */
    /* JADX WARN: Code duplicated, block: B:69:0x012a A[Catch: all -> 0x0068, TryCatch #1 {all -> 0x0068, blocks: (B:53:0x00de, B:64:0x0118, B:66:0x0122, B:70:0x0132, B:69:0x012a, B:60:0x0111, B:61:0x0114, B:26:0x0064, B:31:0x006e, B:33:0x0074, B:14:0x0031, B:44:0x00c3, B:45:0x00c5, B:47:0x00d3, B:51:0x00da, B:55:0x00e2, B:56:0x0105, B:57:0x0106, B:58:0x010f, B:59:0x0110, B:23:0x004c, B:41:0x00ae, B:37:0x0095), top: B:82:0x0025, inners: #0 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x014c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0151  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c0, code lost:
    
        if (r11 == r1) goto L43;
     */
    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object write(BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr, Continuation<? super Boolean> continuation) {
        C00581 c00581;
        Object obj;
        Response.OnCharacteristicWrite onCharacteristicWrite;
        Connection connection;
        byte[] bArr2;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2;
        CoroutineDispatcher coroutineDispatcher;
        Connection connection2;
        GattStatus gattStatusM9725boximpl;
        int iM9726constructorimpl;
        boolean zM9728equalsimpl0;
        if (continuation instanceof C00581) {
            c00581 = (C00581) continuation;
            int i = c00581.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00581.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00581 = new C00581(continuation);
            }
        } else {
            c00581 = new C00581(continuation);
        }
        Object objReceive = c00581.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = c00581.label;
        try {
            try {
                try {
                    if (i2 != 0) {
                        if (i2 == 1) {
                            this = (Mutex) c00581.L$4;
                            coroutineDispatcher = (CoroutineDispatcher) c00581.L$3;
                            connection = (Connection) c00581.L$2;
                            bArr2 = (byte[]) c00581.L$1;
                            bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) c00581.L$0;
                            ResultKt.throwOnFailure(objReceive);
                        } else if (i2 == 2) {
                            this = (Mutex) c00581.L$1;
                            connection2 = (Connection) c00581.L$0;
                            ResultKt.throwOnFailure(objReceive);
                            Channel<Response> onResponse = connection2.callback.getOnResponse();
                            c00581.L$0 = this;
                            c00581.L$1 = null;
                            c00581.label = 3;
                            objReceive = onResponse.receive(c00581);
                        } else {
                            if (i2 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            this = (Mutex) c00581.L$0;
                            ResultKt.throwOnFailure(objReceive);
                        }
                        Response response = (Response) objReceive;
                        if (!GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                            throw new Connection.GattStatusException(response.toString());
                        }
                        onCharacteristicWrite = (Response.OnCharacteristicWrite) (!(response instanceof Response.OnCharacteristicWrite) ? null : response);
                        if (onCharacteristicWrite == null) {
                            throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                        }
                        this.unlock((Object) null);
                        if (onCharacteristicWrite != null) {
                            gattStatusM9725boximpl = GattStatus.m9725boximpl(onCharacteristicWrite.getStatus());
                        } else {
                            gattStatusM9725boximpl = null;
                        }
                        iM9726constructorimpl = GattStatus.m9726constructorimpl(0);
                        if (gattStatusM9725boximpl == null) {
                            zM9728equalsimpl0 = false;
                        } else {
                            zM9728equalsimpl0 = GattStatus.m9728equalsimpl0(gattStatusM9725boximpl.getValue(), iM9726constructorimpl);
                        }
                        obj = Result.constructor-impl(Boxing.boxBoolean(zM9728equalsimpl0));
                        Boolean bool = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
                        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
                    }
                    ResultKt.throwOnFailure(objReceive);
                    Result.Companion companion = Result.Companion;
                    Connection connection3 = this.connection;
                    if (connection3 != null) {
                        CoroutineDispatcher io = Dispatchers.getIO();
                        BluetoothPeripheralImpl bluetoothPeripheralImpl = connection3.lock;
                        c00581.L$0 = bluetoothGattCharacteristic;
                        c00581.L$1 = bArr;
                        c00581.L$2 = connection3;
                        c00581.L$3 = io;
                        c00581.L$4 = bluetoothPeripheralImpl;
                        c00581.label = 1;
                        if (bluetoothPeripheralImpl.lock((Object) null, c00581) != coroutine_suspended) {
                            connection = connection3;
                            this = bluetoothPeripheralImpl;
                            bArr2 = bArr;
                            bluetoothGattCharacteristic2 = bluetoothGattCharacteristic;
                            coroutineDispatcher = io;
                        }
                        return coroutine_suspended;
                    }
                    onCharacteristicWrite = null;
                    if (onCharacteristicWrite != null) {
                        gattStatusM9725boximpl = GattStatus.m9725boximpl(onCharacteristicWrite.getStatus());
                    } else {
                        gattStatusM9725boximpl = null;
                    }
                    iM9726constructorimpl = GattStatus.m9726constructorimpl(0);
                    if (gattStatusM9725boximpl == null) {
                        zM9728equalsimpl0 = false;
                    } else {
                        zM9728equalsimpl0 = GattStatus.m9728equalsimpl0(gattStatusM9725boximpl.getValue(), iM9726constructorimpl);
                    }
                    obj = Result.constructor-impl(Boxing.boxBoolean(zM9728equalsimpl0));
                    Boolean bool2 = (Boolean) (Result.isFailure-impl(obj) ? null : obj);
                    return Boxing.boxBoolean(bool2 != null ? bool2.booleanValue() : false);
                    BluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1 bluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1 = new BluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1(connection, null, bluetoothGattCharacteristic2, bArr2);
                    c00581.L$0 = connection;
                    c00581.L$1 = this;
                    c00581.L$2 = null;
                    c00581.L$3 = null;
                    c00581.L$4 = null;
                    c00581.label = 2;
                    if (BuildersKt.withContext(coroutineDispatcher, bluetoothPeripheralImpl$write$lambda$5$$inlined$execute$default$1, c00581) != coroutine_suspended) {
                        connection2 = connection;
                        Channel<Response> onResponse2 = connection2.callback.getOnResponse();
                        c00581.L$0 = this;
                        c00581.L$1 = null;
                        c00581.label = 3;
                        objReceive = onResponse2.receive(c00581);
                    }
                    return coroutine_suspended;
                } catch (Throwable th) {
                    this.unlock((Object) null);
                    throw th;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th2));
            }
        } catch (ConnectionLostException e) {
            throw e;
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public Flow<OnCharacteristicChanged> startObserve() {
        return this.callback.getOnCharacteristicChanged();
    }

    /* JADX WARN: Code duplicated, block: B:102:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:103:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:105:0x01d2 A[Catch: all -> 0x0074, TRY_ENTER, TryCatch #9 {all -> 0x0074, blocks: (B:144:0x0282, B:25:0x006f, B:105:0x01d2, B:107:0x01d6), top: B:169:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x01d6 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #9 {all -> 0x0074, blocks: (B:144:0x0282, B:25:0x006f, B:105:0x01d2, B:107:0x01d6), top: B:169:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:114:0x020e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0228  */
    /* JADX WARN: Code duplicated, block: B:122:0x0239 A[Catch: all -> 0x003e, TryCatch #14 {all -> 0x003e, blocks: (B:13:0x0039, B:119:0x0229, B:120:0x022b, B:122:0x0239, B:126:0x0240, B:132:0x024c, B:133:0x026b, B:134:0x026c, B:135:0x0275, B:138:0x027a), top: B:165:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x023d  */
    /* JADX WARN: Code duplicated, block: B:125:0x023f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0244 A[Catch: all -> 0x0249, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x0249, blocks: (B:128:0x0244, B:141:0x027d, B:142:0x0280), top: B:169:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x024c A[Catch: all -> 0x003e, TRY_ENTER, TryCatch #14 {all -> 0x003e, blocks: (B:13:0x0039, B:119:0x0229, B:120:0x022b, B:122:0x0239, B:126:0x0240, B:132:0x024c, B:133:0x026b, B:134:0x026c, B:135:0x0275, B:138:0x027a), top: B:165:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x026c A[Catch: all -> 0x003e, TryCatch #14 {all -> 0x003e, blocks: (B:13:0x0039, B:119:0x0229, B:120:0x022b, B:122:0x0239, B:126:0x0240, B:132:0x024c, B:133:0x026b, B:134:0x026c, B:135:0x0275, B:138:0x027a), top: B:165:0x0039 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0281  */
    /* JADX WARN: Code duplicated, block: B:149:0x0297  */
    /* JADX WARN: Code duplicated, block: B:152:0x029c  */
    /* JADX WARN: Code duplicated, block: B:156:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:158:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:58:0x0116  */
    /* JADX WARN: Code duplicated, block: B:62:0x0135  */
    /* JADX WARN: Code duplicated, block: B:66:0x0147 A[Catch: all -> 0x0088, TryCatch #4 {all -> 0x0088, blocks: (B:30:0x0083, B:63:0x0137, B:64:0x0139, B:66:0x0147, B:70:0x014e, B:76:0x015a, B:77:0x0179, B:78:0x017a, B:79:0x0183, B:82:0x0187), top: B:169:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x014b  */
    /* JADX WARN: Code duplicated, block: B:69:0x014d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0152 A[Catch: all -> 0x0158, TRY_ENTER, TRY_LEAVE, TryCatch #11 {all -> 0x0158, blocks: (B:72:0x0152, B:85:0x018c, B:86:0x018f), top: B:169:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x015a A[Catch: all -> 0x0088, TRY_ENTER, TryCatch #4 {all -> 0x0088, blocks: (B:30:0x0083, B:63:0x0137, B:64:0x0139, B:66:0x0147, B:70:0x014e, B:76:0x015a, B:77:0x0179, B:78:0x017a, B:79:0x0183, B:82:0x0187), top: B:169:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x017a A[Catch: all -> 0x0088, TryCatch #4 {all -> 0x0088, blocks: (B:30:0x0083, B:63:0x0137, B:64:0x0139, B:66:0x0147, B:70:0x014e, B:76:0x015a, B:77:0x0179, B:78:0x017a, B:79:0x0183, B:82:0x0187), top: B:169:0x0026 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:95:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:98:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:99:0x01bf  */
    /* JADX WARN: Instruction removed from duplicated block: B:132:0x024c, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:76:0x015a, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [android.bluetooth.BluetoothGattCharacteristic] */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v25 */
    /* JADX WARN: Type inference failed for: r11v31 */
    /* JADX WARN: Type inference failed for: r11v36 */
    /* JADX WARN: Type inference failed for: r11v37 */
    /* JADX WARN: Type inference failed for: r11v39 */
    /* JADX WARN: Type inference failed for: r11v42 */
    /* JADX WARN: Type inference failed for: r11v46 */
    /* JADX WARN: Type inference failed for: r11v48 */
    /* JADX WARN: Type inference failed for: r11v57 */
    /* JADX WARN: Type inference failed for: r11v58 */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.bluetooth.BluetoothGattDescriptor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v31 */
    /* JADX WARN: Type inference failed for: r12v32 */
    /* JADX WARN: Type inference failed for: r12v34, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v38, types: [android.bluetooth.BluetoothGattDescriptor] */
    /* JADX WARN: Type inference failed for: r12v39 */
    /* JADX WARN: Type inference failed for: r12v40 */
    /* JADX WARN: Type inference failed for: r12v41 */
    /* JADX WARN: Type inference failed for: r12v43 */
    /* JADX WARN: Type inference failed for: r12v49, types: [com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl] */
    /* JADX WARN: Type inference failed for: r12v51 */
    /* JADX WARN: Type inference failed for: r12v52 */
    /* JADX WARN: Type inference failed for: r12v53 */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v3, types: [android.bluetooth.BluetoothGattDescriptor] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [android.bluetooth.BluetoothGattDescriptor, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v20 */
    /* JADX WARN: Type inference failed for: r7v21 */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6, types: [com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheral
    public Object setNotificationDescriptor(BluetoothGattCharacteristic bluetoothGattCharacteristic, BluetoothGattDescriptor bluetoothGattDescriptor, Continuation<? super Unit> continuation) throws ConnectionLostException {
        C00571 c00571;
        ?? r7;
        Object obj;
        ?? r2;
        ?? r8;
        Object obj2;
        Response.OnDescriptorWrite onDescriptorWrite;
        GattStatus gattStatusM9725boximpl;
        int iM9726constructorimpl;
        boolean zM9728equalsimpl0;
        Connection connection;
        Response.OnDescriptorWrite onDescriptorWrite2;
        CoroutineDispatcher io;
        Mutex mutex;
        Connection connection2;
        Mutex mutex2;
        ?? r9;
        ?? r3;
        BluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1 bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1;
        Connection connection3;
        ?? r12;
        ?? r11;
        ?? r10;
        GattStatus gattStatusM9725boximpl2;
        Response response;
        Response response2;
        Response.OnDescriptorWrite onDescriptorWrite3;
        BluetoothPeripheralImpl bluetoothPeripheralImpl;
        ?? r4;
        Connection connection4;
        CoroutineDispatcher coroutineDispatcher;
        BluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1 bluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1;
        Connection connection5;
        ?? r13;
        BluetoothPeripheralImpl bluetoothPeripheralImpl2;
        ?? r14;
        BluetoothPeripheralImpl bluetoothPeripheralImpl3;
        Response response3;
        Response response4;
        if (continuation instanceof C00571) {
            c00571 = (C00571) continuation;
            int i = c00571.label;
            if ((i & IntCompanionObject.MIN_VALUE) != 0) {
                c00571.label = i - IntCompanionObject.MIN_VALUE;
            } else {
                c00571 = new C00571(continuation);
            }
        } else {
            c00571 = new C00571(continuation);
        }
        Object objReceive = c00571.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    try {
                        switch (c00571.label) {
                            case 0:
                                ResultKt.throwOnFailure(objReceive);
                                BluetoothGatt bluetoothGatt = this.bluetoothGatt;
                                if (bluetoothGatt != null) {
                                    Boxing.boxBoolean(bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic, true));
                                }
                                try {
                                    Result.Companion companion = Result.Companion;
                                    Connection connection6 = this.connection;
                                    if (connection6 == null) {
                                        onDescriptorWrite3 = null;
                                        bluetoothGattDescriptor = bluetoothGattDescriptor;
                                        obj2 = Result.constructor-impl(onDescriptorWrite3);
                                        r8 = this;
                                        r2 = bluetoothGattDescriptor;
                                        if (Result.isFailure-impl(obj2)) {
                                            obj2 = null;
                                        }
                                        onDescriptorWrite = (Response.OnDescriptorWrite) obj2;
                                        if (onDescriptorWrite != null) {
                                            gattStatusM9725boximpl = GattStatus.m9725boximpl(onDescriptorWrite.getStatus());
                                        } else {
                                            gattStatusM9725boximpl = null;
                                        }
                                        iM9726constructorimpl = GattStatus.m9726constructorimpl(0);
                                        if (gattStatusM9725boximpl == null) {
                                            zM9728equalsimpl0 = false;
                                        } else {
                                            zM9728equalsimpl0 = GattStatus.m9728equalsimpl0(gattStatusM9725boximpl.getValue(), iM9726constructorimpl);
                                        }
                                        if (!zM9728equalsimpl0) {
                                            connection = r8.connection;
                                            if (connection != null) {
                                                io = Dispatchers.getIO();
                                                mutex = connection.lock;
                                                c00571.L$0 = r8;
                                                c00571.L$1 = r2;
                                                c00571.L$2 = connection;
                                                c00571.L$3 = io;
                                                c00571.L$4 = mutex;
                                                c00571.label = 4;
                                                if (mutex.lock((Object) null, c00571) != coroutine_suspended) {
                                                    connection2 = connection;
                                                    mutex2 = mutex;
                                                    r3 = r2;
                                                    r9 = r8;
                                                    bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1(connection2, null, r3);
                                                    c00571.L$0 = r9;
                                                    c00571.L$1 = connection2;
                                                    c00571.L$2 = mutex2;
                                                    c00571.L$3 = null;
                                                    c00571.L$4 = null;
                                                    c00571.label = 5;
                                                    if (BuildersKt.withContext(io, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                                        connection3 = connection2;
                                                        r12 = r9;
                                                        Channel<Response> onResponse = connection3.callback.getOnResponse();
                                                        c00571.L$0 = r12;
                                                        c00571.L$1 = mutex2;
                                                        c00571.L$2 = null;
                                                        c00571.label = 6;
                                                        objReceive = onResponse.receive(c00571);
                                                        if (objReceive != coroutine_suspended) {
                                                            r11 = r12;
                                                            response = (Response) objReceive;
                                                            if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                                                throw new Connection.GattStatusException(response.toString());
                                                            }
                                                            if (response instanceof Response.OnDescriptorWrite) {
                                                                response2 = response;
                                                            } else {
                                                                response2 = null;
                                                            }
                                                            onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                                            if (onDescriptorWrite2 != null) {
                                                                throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                                            }
                                                            mutex2.unlock((Object) null);
                                                            r7 = r11;
                                                        }
                                                    }
                                                }
                                            } else {
                                                onDescriptorWrite2 = null;
                                                r7 = r8;
                                            }
                                            obj = Result.constructor-impl(onDescriptorWrite2);
                                            r10 = r7;
                                            if (Result.isFailure-impl(obj)) {
                                                obj = null;
                                            }
                                            Response.OnDescriptorWrite onDescriptorWrite4 = (Response.OnDescriptorWrite) obj;
                                            if (onDescriptorWrite4 != null) {
                                            }
                                            if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                                r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                r10.recycle();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    CoroutineDispatcher io2 = Dispatchers.getIO();
                                    bluetoothPeripheralImpl = connection6.lock;
                                    c00571.L$0 = this;
                                    c00571.L$1 = bluetoothGattDescriptor;
                                    c00571.L$2 = connection6;
                                    c00571.L$3 = io2;
                                    c00571.L$4 = bluetoothPeripheralImpl;
                                    c00571.label = 1;
                                    if (bluetoothPeripheralImpl.lock((Object) null, c00571) != coroutine_suspended) {
                                        r4 = bluetoothGattDescriptor;
                                        connection4 = connection6;
                                        coroutineDispatcher = io2;
                                        try {
                                            bluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1(connection4, null, r4);
                                            c00571.L$0 = this;
                                            c00571.L$1 = r4;
                                            c00571.L$2 = connection4;
                                            c00571.L$3 = bluetoothPeripheralImpl;
                                            c00571.L$4 = null;
                                            c00571.label = 2;
                                            if (BuildersKt.withContext(coroutineDispatcher, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                                connection5 = connection4;
                                                r13 = r4;
                                                bluetoothPeripheralImpl2 = this;
                                                this = bluetoothPeripheralImpl;
                                                try {
                                                    Channel<Response> onResponse2 = connection5.callback.getOnResponse();
                                                    c00571.L$0 = bluetoothPeripheralImpl2;
                                                    c00571.L$1 = r13;
                                                    c00571.L$2 = this;
                                                    c00571.L$3 = null;
                                                    c00571.label = 3;
                                                    objReceive = onResponse2.receive(c00571);
                                                    if (objReceive != coroutine_suspended) {
                                                        r14 = r13;
                                                        bluetoothPeripheralImpl3 = bluetoothPeripheralImpl2;
                                                        response3 = (Response) objReceive;
                                                        if (GattStatus.m9728equalsimpl0(response3.getStatus(), ConnectionKt.GattSuccess)) {
                                                            throw new Connection.GattStatusException(response3.toString());
                                                        }
                                                        if (response3 instanceof Response.OnDescriptorWrite) {
                                                            response4 = response3;
                                                        } else {
                                                            response4 = null;
                                                        }
                                                        onDescriptorWrite3 = (Response.OnDescriptorWrite) response4;
                                                        if (onDescriptorWrite3 != null) {
                                                            throw new OutOfOrderGattCallbackException("Unexpected response type " + response3.getClass().getSimpleName() + " received");
                                                        }
                                                        this.unlock((Object) null);
                                                        this = bluetoothPeripheralImpl3;
                                                        bluetoothGattDescriptor = r14;
                                                        obj2 = Result.constructor-impl(onDescriptorWrite3);
                                                        r8 = this;
                                                        r2 = bluetoothGattDescriptor;
                                                        if (Result.isFailure-impl(obj2)) {
                                                            obj2 = null;
                                                        }
                                                        onDescriptorWrite = (Response.OnDescriptorWrite) obj2;
                                                        if (onDescriptorWrite != null) {
                                                            gattStatusM9725boximpl = GattStatus.m9725boximpl(onDescriptorWrite.getStatus());
                                                        } else {
                                                            gattStatusM9725boximpl = null;
                                                        }
                                                        iM9726constructorimpl = GattStatus.m9726constructorimpl(0);
                                                        if (gattStatusM9725boximpl == null) {
                                                            zM9728equalsimpl0 = false;
                                                        } else {
                                                            zM9728equalsimpl0 = GattStatus.m9728equalsimpl0(gattStatusM9725boximpl.getValue(), iM9726constructorimpl);
                                                        }
                                                        if (!zM9728equalsimpl0) {
                                                            connection = r8.connection;
                                                            if (connection != null) {
                                                                io = Dispatchers.getIO();
                                                                mutex = connection.lock;
                                                                c00571.L$0 = r8;
                                                                c00571.L$1 = r2;
                                                                c00571.L$2 = connection;
                                                                c00571.L$3 = io;
                                                                c00571.L$4 = mutex;
                                                                c00571.label = 4;
                                                                if (mutex.lock((Object) null, c00571) != coroutine_suspended) {
                                                                    connection2 = connection;
                                                                    mutex2 = mutex;
                                                                    r3 = r2;
                                                                    r9 = r8;
                                                                    try {
                                                                        bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1(connection2, null, r3);
                                                                        c00571.L$0 = r9;
                                                                        c00571.L$1 = connection2;
                                                                        c00571.L$2 = mutex2;
                                                                        c00571.L$3 = null;
                                                                        c00571.L$4 = null;
                                                                        c00571.label = 5;
                                                                        if (BuildersKt.withContext(io, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                                                            connection3 = connection2;
                                                                            r12 = r9;
                                                                            try {
                                                                                Channel<Response> onResponse3 = connection3.callback.getOnResponse();
                                                                                c00571.L$0 = r12;
                                                                                c00571.L$1 = mutex2;
                                                                                c00571.L$2 = null;
                                                                                c00571.label = 6;
                                                                                objReceive = onResponse3.receive(c00571);
                                                                                if (objReceive != coroutine_suspended) {
                                                                                    r11 = r12;
                                                                                    response = (Response) objReceive;
                                                                                    if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                                                                        throw new Connection.GattStatusException(response.toString());
                                                                                    }
                                                                                    if (response instanceof Response.OnDescriptorWrite) {
                                                                                        response2 = null;
                                                                                    } else {
                                                                                        response2 = response;
                                                                                    }
                                                                                    onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                                                                    if (onDescriptorWrite2 != null) {
                                                                                        throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                                                                    }
                                                                                    mutex2.unlock((Object) null);
                                                                                    r7 = r11;
                                                                                }
                                                                            } catch (ConnectionLostException e) {
                                                                                throw e;
                                                                            }
                                                                        }
                                                                    } catch (Throwable th) {
                                                                        th = th;
                                                                        mutex2.unlock((Object) null);
                                                                        throw th;
                                                                    }
                                                                }
                                                            } else {
                                                                onDescriptorWrite2 = null;
                                                                r7 = r8;
                                                            }
                                                            obj = Result.constructor-impl(onDescriptorWrite2);
                                                            r10 = r7;
                                                            if (Result.isFailure-impl(obj)) {
                                                                obj = null;
                                                            }
                                                            Response.OnDescriptorWrite onDescriptorWrite5 = (Response.OnDescriptorWrite) obj;
                                                            gattStatusM9725boximpl2 = onDescriptorWrite5 != null ? GattStatus.m9725boximpl(onDescriptorWrite5.getStatus()) : null;
                                                            if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                                                r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                                r10.recycle();
                                                            }
                                                        }
                                                        return Unit.INSTANCE;
                                                    }
                                                } catch (ConnectionLostException e2) {
                                                    throw e2;
                                                }
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            this = bluetoothPeripheralImpl;
                                            this.unlock((Object) null);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th3) {
                                    ?? r15 = bluetoothGattDescriptor;
                                    bluetoothGattDescriptor = this;
                                    th = th3;
                                    bluetoothGattCharacteristic = r15;
                                    Result.Companion companion2 = Result.Companion;
                                    r2 = bluetoothGattCharacteristic;
                                    r8 = bluetoothGattDescriptor;
                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                return coroutine_suspended;
                            case 1:
                                BluetoothPeripheralImpl bluetoothPeripheralImpl4 = (Mutex) c00571.L$4;
                                coroutineDispatcher = (CoroutineDispatcher) c00571.L$3;
                                connection4 = (Connection) c00571.L$2;
                                BluetoothGattDescriptor bluetoothGattDescriptor2 = (BluetoothGattDescriptor) c00571.L$1;
                                BluetoothPeripheralImpl bluetoothPeripheralImpl5 = (BluetoothPeripheralImpl) c00571.L$0;
                                try {
                                    ResultKt.throwOnFailure(objReceive);
                                    bluetoothPeripheralImpl = bluetoothPeripheralImpl4;
                                    this = bluetoothPeripheralImpl5;
                                    r4 = bluetoothGattDescriptor2;
                                    bluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1(connection4, null, r4);
                                    c00571.L$0 = this;
                                    c00571.L$1 = r4;
                                    c00571.L$2 = connection4;
                                    c00571.L$3 = bluetoothPeripheralImpl;
                                    c00571.L$4 = null;
                                    c00571.label = 2;
                                    if (BuildersKt.withContext(coroutineDispatcher, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$7$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                        connection5 = connection4;
                                        r13 = r4;
                                        bluetoothPeripheralImpl2 = this;
                                        this = bluetoothPeripheralImpl;
                                        Channel<Response> onResponse4 = connection5.callback.getOnResponse();
                                        c00571.L$0 = bluetoothPeripheralImpl2;
                                        c00571.L$1 = r13;
                                        c00571.L$2 = this;
                                        c00571.L$3 = null;
                                        c00571.label = 3;
                                        objReceive = onResponse4.receive(c00571);
                                        if (objReceive != coroutine_suspended) {
                                            r14 = r13;
                                            bluetoothPeripheralImpl3 = bluetoothPeripheralImpl2;
                                            response3 = (Response) objReceive;
                                            if (GattStatus.m9728equalsimpl0(response3.getStatus(), ConnectionKt.GattSuccess)) {
                                                throw new Connection.GattStatusException(response3.toString());
                                            }
                                            if (response3 instanceof Response.OnDescriptorWrite) {
                                                response4 = null;
                                            } else {
                                                response4 = response3;
                                            }
                                            onDescriptorWrite3 = (Response.OnDescriptorWrite) response4;
                                            if (onDescriptorWrite3 != null) {
                                                throw new OutOfOrderGattCallbackException("Unexpected response type " + response3.getClass().getSimpleName() + " received");
                                            }
                                            this.unlock((Object) null);
                                            this = bluetoothPeripheralImpl3;
                                            bluetoothGattDescriptor = r14;
                                            obj2 = Result.constructor-impl(onDescriptorWrite3);
                                            r8 = this;
                                            r2 = bluetoothGattDescriptor;
                                            if (Result.isFailure-impl(obj2)) {
                                                obj2 = null;
                                            }
                                            onDescriptorWrite = (Response.OnDescriptorWrite) obj2;
                                            if (onDescriptorWrite != null) {
                                                gattStatusM9725boximpl = GattStatus.m9725boximpl(onDescriptorWrite.getStatus());
                                            } else {
                                                gattStatusM9725boximpl = null;
                                            }
                                            iM9726constructorimpl = GattStatus.m9726constructorimpl(0);
                                            if (gattStatusM9725boximpl == null) {
                                                zM9728equalsimpl0 = false;
                                            } else {
                                                zM9728equalsimpl0 = GattStatus.m9728equalsimpl0(gattStatusM9725boximpl.getValue(), iM9726constructorimpl);
                                            }
                                            if (!zM9728equalsimpl0) {
                                                connection = r8.connection;
                                                if (connection != null) {
                                                    io = Dispatchers.getIO();
                                                    mutex = connection.lock;
                                                    c00571.L$0 = r8;
                                                    c00571.L$1 = r2;
                                                    c00571.L$2 = connection;
                                                    c00571.L$3 = io;
                                                    c00571.L$4 = mutex;
                                                    c00571.label = 4;
                                                    if (mutex.lock((Object) null, c00571) != coroutine_suspended) {
                                                        connection2 = connection;
                                                        mutex2 = mutex;
                                                        r3 = r2;
                                                        r9 = r8;
                                                        bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1(connection2, null, r3);
                                                        c00571.L$0 = r9;
                                                        c00571.L$1 = connection2;
                                                        c00571.L$2 = mutex2;
                                                        c00571.L$3 = null;
                                                        c00571.L$4 = null;
                                                        c00571.label = 5;
                                                        if (BuildersKt.withContext(io, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                                            connection3 = connection2;
                                                            r12 = r9;
                                                            Channel<Response> onResponse5 = connection3.callback.getOnResponse();
                                                            c00571.L$0 = r12;
                                                            c00571.L$1 = mutex2;
                                                            c00571.L$2 = null;
                                                            c00571.label = 6;
                                                            objReceive = onResponse5.receive(c00571);
                                                            if (objReceive != coroutine_suspended) {
                                                                r11 = r12;
                                                                response = (Response) objReceive;
                                                                if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                                                    throw new Connection.GattStatusException(response.toString());
                                                                }
                                                                if (response instanceof Response.OnDescriptorWrite) {
                                                                    response2 = null;
                                                                } else {
                                                                    response2 = response;
                                                                }
                                                                onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                                                if (onDescriptorWrite2 != null) {
                                                                    throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                                                }
                                                                mutex2.unlock((Object) null);
                                                                r7 = r11;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    onDescriptorWrite2 = null;
                                                    r7 = r8;
                                                }
                                                obj = Result.constructor-impl(onDescriptorWrite2);
                                                r10 = r7;
                                                if (Result.isFailure-impl(obj)) {
                                                    obj = null;
                                                }
                                                Response.OnDescriptorWrite onDescriptorWrite6 = (Response.OnDescriptorWrite) obj;
                                                if (onDescriptorWrite6 != null) {
                                                }
                                                if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                                    r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                    r10.recycle();
                                                }
                                            }
                                            return Unit.INSTANCE;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    bluetoothGattCharacteristic = bluetoothGattDescriptor2;
                                    bluetoothGattDescriptor = bluetoothPeripheralImpl5;
                                    Result.Companion companion3 = Result.Companion;
                                    r2 = bluetoothGattCharacteristic;
                                    r8 = bluetoothGattDescriptor;
                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                }
                                return coroutine_suspended;
                            case 2:
                                this = (Mutex) c00571.L$3;
                                connection5 = (Connection) c00571.L$2;
                                r13 = (BluetoothGattDescriptor) c00571.L$1;
                                bluetoothPeripheralImpl2 = (BluetoothPeripheralImpl) c00571.L$0;
                                try {
                                    ResultKt.throwOnFailure(objReceive);
                                    r13 = r13;
                                    Channel<Response> onResponse6 = connection5.callback.getOnResponse();
                                    c00571.L$0 = bluetoothPeripheralImpl2;
                                    c00571.L$1 = r13;
                                    c00571.L$2 = this;
                                    c00571.L$3 = null;
                                    c00571.label = 3;
                                    objReceive = onResponse6.receive(c00571);
                                    if (objReceive != coroutine_suspended) {
                                        r14 = r13;
                                        bluetoothPeripheralImpl3 = bluetoothPeripheralImpl2;
                                        response3 = (Response) objReceive;
                                        if (GattStatus.m9728equalsimpl0(response3.getStatus(), ConnectionKt.GattSuccess)) {
                                            throw new Connection.GattStatusException(response3.toString());
                                        }
                                        if (response3 instanceof Response.OnDescriptorWrite) {
                                            response4 = null;
                                        } else {
                                            response4 = response3;
                                        }
                                        onDescriptorWrite3 = (Response.OnDescriptorWrite) response4;
                                        if (onDescriptorWrite3 != null) {
                                            throw new OutOfOrderGattCallbackException("Unexpected response type " + response3.getClass().getSimpleName() + " received");
                                        }
                                        this.unlock((Object) null);
                                        this = bluetoothPeripheralImpl3;
                                        bluetoothGattDescriptor = r14;
                                        obj2 = Result.constructor-impl(onDescriptorWrite3);
                                        r8 = this;
                                        r2 = bluetoothGattDescriptor;
                                        if (Result.isFailure-impl(obj2)) {
                                            obj2 = null;
                                        }
                                        onDescriptorWrite = (Response.OnDescriptorWrite) obj2;
                                        if (onDescriptorWrite != null) {
                                            gattStatusM9725boximpl = GattStatus.m9725boximpl(onDescriptorWrite.getStatus());
                                        } else {
                                            gattStatusM9725boximpl = null;
                                        }
                                        iM9726constructorimpl = GattStatus.m9726constructorimpl(0);
                                        if (gattStatusM9725boximpl == null) {
                                            zM9728equalsimpl0 = false;
                                        } else {
                                            zM9728equalsimpl0 = GattStatus.m9728equalsimpl0(gattStatusM9725boximpl.getValue(), iM9726constructorimpl);
                                        }
                                        if (!zM9728equalsimpl0) {
                                            connection = r8.connection;
                                            if (connection != null) {
                                                io = Dispatchers.getIO();
                                                mutex = connection.lock;
                                                c00571.L$0 = r8;
                                                c00571.L$1 = r2;
                                                c00571.L$2 = connection;
                                                c00571.L$3 = io;
                                                c00571.L$4 = mutex;
                                                c00571.label = 4;
                                                if (mutex.lock((Object) null, c00571) != coroutine_suspended) {
                                                    connection2 = connection;
                                                    mutex2 = mutex;
                                                    r3 = r2;
                                                    r9 = r8;
                                                    bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1(connection2, null, r3);
                                                    c00571.L$0 = r9;
                                                    c00571.L$1 = connection2;
                                                    c00571.L$2 = mutex2;
                                                    c00571.L$3 = null;
                                                    c00571.L$4 = null;
                                                    c00571.label = 5;
                                                    if (BuildersKt.withContext(io, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                                        connection3 = connection2;
                                                        r12 = r9;
                                                        Channel<Response> onResponse7 = connection3.callback.getOnResponse();
                                                        c00571.L$0 = r12;
                                                        c00571.L$1 = mutex2;
                                                        c00571.L$2 = null;
                                                        c00571.label = 6;
                                                        objReceive = onResponse7.receive(c00571);
                                                        if (objReceive != coroutine_suspended) {
                                                            r11 = r12;
                                                            response = (Response) objReceive;
                                                            if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                                                throw new Connection.GattStatusException(response.toString());
                                                            }
                                                            if (response instanceof Response.OnDescriptorWrite) {
                                                                response2 = null;
                                                            } else {
                                                                response2 = response;
                                                            }
                                                            onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                                            if (onDescriptorWrite2 != null) {
                                                                throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                                            }
                                                            mutex2.unlock((Object) null);
                                                            r7 = r11;
                                                        }
                                                    }
                                                }
                                            } else {
                                                onDescriptorWrite2 = null;
                                                r7 = r8;
                                            }
                                            obj = Result.constructor-impl(onDescriptorWrite2);
                                            r10 = r7;
                                            if (Result.isFailure-impl(obj)) {
                                                obj = null;
                                            }
                                            Response.OnDescriptorWrite onDescriptorWrite7 = (Response.OnDescriptorWrite) obj;
                                            if (onDescriptorWrite7 != null) {
                                            }
                                            if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                                r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                r10.recycle();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    return coroutine_suspended;
                                } catch (Throwable th5) {
                                    th = th5;
                                    this.unlock((Object) null);
                                    throw th;
                                }
                            case 3:
                                this = (Mutex) c00571.L$2;
                                BluetoothGattDescriptor bluetoothGattDescriptor3 = (BluetoothGattDescriptor) c00571.L$1;
                                bluetoothPeripheralImpl3 = (BluetoothPeripheralImpl) c00571.L$0;
                                try {
                                    ResultKt.throwOnFailure(objReceive);
                                    r14 = bluetoothGattDescriptor3;
                                    response3 = (Response) objReceive;
                                    if (GattStatus.m9728equalsimpl0(response3.getStatus(), ConnectionKt.GattSuccess)) {
                                        throw new Connection.GattStatusException(response3.toString());
                                    }
                                    if (response3 instanceof Response.OnDescriptorWrite) {
                                        response4 = null;
                                    } else {
                                        response4 = response3;
                                    }
                                    onDescriptorWrite3 = (Response.OnDescriptorWrite) response4;
                                    if (onDescriptorWrite3 != null) {
                                        throw new OutOfOrderGattCallbackException("Unexpected response type " + response3.getClass().getSimpleName() + " received");
                                    }
                                    this.unlock((Object) null);
                                    this = bluetoothPeripheralImpl3;
                                    bluetoothGattDescriptor = r14;
                                    obj2 = Result.constructor-impl(onDescriptorWrite3);
                                    r8 = this;
                                    r2 = bluetoothGattDescriptor;
                                    if (Result.isFailure-impl(obj2)) {
                                        obj2 = null;
                                    }
                                    onDescriptorWrite = (Response.OnDescriptorWrite) obj2;
                                    if (onDescriptorWrite != null) {
                                        gattStatusM9725boximpl = GattStatus.m9725boximpl(onDescriptorWrite.getStatus());
                                    } else {
                                        gattStatusM9725boximpl = null;
                                    }
                                    iM9726constructorimpl = GattStatus.m9726constructorimpl(0);
                                    if (gattStatusM9725boximpl == null) {
                                        zM9728equalsimpl0 = false;
                                    } else {
                                        zM9728equalsimpl0 = GattStatus.m9728equalsimpl0(gattStatusM9725boximpl.getValue(), iM9726constructorimpl);
                                    }
                                    if (!zM9728equalsimpl0) {
                                        connection = r8.connection;
                                        if (connection != null) {
                                            io = Dispatchers.getIO();
                                            mutex = connection.lock;
                                            c00571.L$0 = r8;
                                            c00571.L$1 = r2;
                                            c00571.L$2 = connection;
                                            c00571.L$3 = io;
                                            c00571.L$4 = mutex;
                                            c00571.label = 4;
                                            if (mutex.lock((Object) null, c00571) != coroutine_suspended) {
                                                connection2 = connection;
                                                mutex2 = mutex;
                                                r3 = r2;
                                                r9 = r8;
                                                bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1(connection2, null, r3);
                                                c00571.L$0 = r9;
                                                c00571.L$1 = connection2;
                                                c00571.L$2 = mutex2;
                                                c00571.L$3 = null;
                                                c00571.L$4 = null;
                                                c00571.label = 5;
                                                if (BuildersKt.withContext(io, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                                    connection3 = connection2;
                                                    r12 = r9;
                                                    Channel<Response> onResponse8 = connection3.callback.getOnResponse();
                                                    c00571.L$0 = r12;
                                                    c00571.L$1 = mutex2;
                                                    c00571.L$2 = null;
                                                    c00571.label = 6;
                                                    objReceive = onResponse8.receive(c00571);
                                                    if (objReceive != coroutine_suspended) {
                                                        r11 = r12;
                                                        response = (Response) objReceive;
                                                        if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                                            throw new Connection.GattStatusException(response.toString());
                                                        }
                                                        if (response instanceof Response.OnDescriptorWrite) {
                                                            response2 = null;
                                                        } else {
                                                            response2 = response;
                                                        }
                                                        onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                                        if (onDescriptorWrite2 != null) {
                                                            throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                                        }
                                                        mutex2.unlock((Object) null);
                                                        r7 = r11;
                                                    }
                                                }
                                            }
                                            return coroutine_suspended;
                                        }
                                        onDescriptorWrite2 = null;
                                        r7 = r8;
                                        obj = Result.constructor-impl(onDescriptorWrite2);
                                        r10 = r7;
                                        if (Result.isFailure-impl(obj)) {
                                            obj = null;
                                        }
                                        Response.OnDescriptorWrite onDescriptorWrite8 = (Response.OnDescriptorWrite) obj;
                                        if (onDescriptorWrite8 != null) {
                                        }
                                        if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                            r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                            r10.recycle();
                                        }
                                    }
                                    return Unit.INSTANCE;
                                } catch (ConnectionLostException e3) {
                                    throw e3;
                                }
                            case 4:
                                mutex2 = (Mutex) c00571.L$4;
                                io = (CoroutineDispatcher) c00571.L$3;
                                connection2 = (Connection) c00571.L$2;
                                BluetoothGattDescriptor bluetoothGattDescriptor4 = (BluetoothGattDescriptor) c00571.L$1;
                                BluetoothPeripheralImpl bluetoothPeripheralImpl6 = (BluetoothPeripheralImpl) c00571.L$0;
                                ResultKt.throwOnFailure(objReceive);
                                r3 = bluetoothGattDescriptor4;
                                r9 = bluetoothPeripheralImpl6;
                                bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1 = new BluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1(connection2, null, r3);
                                c00571.L$0 = r9;
                                c00571.L$1 = connection2;
                                c00571.L$2 = mutex2;
                                c00571.L$3 = null;
                                c00571.L$4 = null;
                                c00571.label = 5;
                                if (BuildersKt.withContext(io, bluetoothPeripheralImpl$setNotificationDescriptor$lambda$9$$inlined$execute$default$1, c00571) != coroutine_suspended) {
                                    connection3 = connection2;
                                    r12 = r9;
                                    Channel<Response> onResponse9 = connection3.callback.getOnResponse();
                                    c00571.L$0 = r12;
                                    c00571.L$1 = mutex2;
                                    c00571.L$2 = null;
                                    c00571.label = 6;
                                    objReceive = onResponse9.receive(c00571);
                                    if (objReceive != coroutine_suspended) {
                                        r11 = r12;
                                        response = (Response) objReceive;
                                        if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                            throw new Connection.GattStatusException(response.toString());
                                        }
                                        if (response instanceof Response.OnDescriptorWrite) {
                                            response2 = null;
                                        } else {
                                            response2 = response;
                                        }
                                        onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                        if (onDescriptorWrite2 != null) {
                                            throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                        }
                                        mutex2.unlock((Object) null);
                                        r7 = r11;
                                        obj = Result.constructor-impl(onDescriptorWrite2);
                                        r10 = r7;
                                        if (Result.isFailure-impl(obj)) {
                                            obj = null;
                                        }
                                        Response.OnDescriptorWrite onDescriptorWrite9 = (Response.OnDescriptorWrite) obj;
                                        if (onDescriptorWrite9 != null) {
                                        }
                                        if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                            r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                            r10.recycle();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                                return coroutine_suspended;
                            case 5:
                                mutex2 = (Mutex) c00571.L$2;
                                connection3 = (Connection) c00571.L$1;
                                r12 = (BluetoothPeripheralImpl) c00571.L$0;
                                try {
                                    ResultKt.throwOnFailure(objReceive);
                                    r12 = r12;
                                    Channel<Response> onResponse10 = connection3.callback.getOnResponse();
                                    c00571.L$0 = r12;
                                    c00571.L$1 = mutex2;
                                    c00571.L$2 = null;
                                    c00571.label = 6;
                                    objReceive = onResponse10.receive(c00571);
                                    if (objReceive != coroutine_suspended) {
                                        r11 = r12;
                                        response = (Response) objReceive;
                                        if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                            throw new Connection.GattStatusException(response.toString());
                                        }
                                        if (response instanceof Response.OnDescriptorWrite) {
                                            response2 = null;
                                        } else {
                                            response2 = response;
                                        }
                                        onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                        if (onDescriptorWrite2 != null) {
                                            throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                        }
                                        mutex2.unlock((Object) null);
                                        r7 = r11;
                                        obj = Result.constructor-impl(onDescriptorWrite2);
                                        r10 = r7;
                                        if (Result.isFailure-impl(obj)) {
                                            obj = null;
                                        }
                                        Response.OnDescriptorWrite onDescriptorWrite10 = (Response.OnDescriptorWrite) obj;
                                        if (onDescriptorWrite10 != null) {
                                        }
                                        if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                            r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                            r10.recycle();
                                        }
                                        return Unit.INSTANCE;
                                    }
                                    return coroutine_suspended;
                                } catch (Throwable th6) {
                                    th = th6;
                                    mutex2.unlock((Object) null);
                                    throw th;
                                }
                            case 6:
                                mutex2 = (Mutex) c00571.L$1;
                                BluetoothPeripheralImpl bluetoothPeripheralImpl7 = (BluetoothPeripheralImpl) c00571.L$0;
                                try {
                                    try {
                                        ResultKt.throwOnFailure(objReceive);
                                        r11 = bluetoothPeripheralImpl7;
                                        response = (Response) objReceive;
                                        if (GattStatus.m9728equalsimpl0(response.getStatus(), ConnectionKt.GattSuccess)) {
                                            throw new Connection.GattStatusException(response.toString());
                                        }
                                        if (response instanceof Response.OnDescriptorWrite) {
                                            response2 = null;
                                        } else {
                                            response2 = response;
                                        }
                                        onDescriptorWrite2 = (Response.OnDescriptorWrite) response2;
                                        if (onDescriptorWrite2 != null) {
                                            throw new OutOfOrderGattCallbackException("Unexpected response type " + response.getClass().getSimpleName() + " received");
                                        }
                                        mutex2.unlock((Object) null);
                                        r7 = r11;
                                        obj = Result.constructor-impl(onDescriptorWrite2);
                                        r10 = r7;
                                        if (Result.isFailure-impl(obj)) {
                                            obj = null;
                                        }
                                        Response.OnDescriptorWrite onDescriptorWrite11 = (Response.OnDescriptorWrite) obj;
                                        if (onDescriptorWrite11 != null) {
                                        }
                                        if (!(gattStatusM9725boximpl2 != null ? GattStatus.m9728equalsimpl0(gattStatusM9725boximpl2.getValue(), GattStatus.m9726constructorimpl(0)) : false)) {
                                            r10.logger.log(new HawkeyeBleLogEvent.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                            r10.recycle();
                                        }
                                        return Unit.INSTANCE;
                                    } catch (ConnectionLostException e4) {
                                        throw e4;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    mutex2.unlock((Object) null);
                                    throw th;
                                }
                            default:
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Throwable th9) {
                    th = th9;
                    r7 = bluetoothGattCharacteristic;
                    Result.Companion companion4 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                    r10 = r7;
                }
            } catch (Throwable th10) {
                th = th10;
                Result.Companion companion5 = Result.Companion;
                obj = Result.constructor-impl(ResultKt.createFailure(th));
                r10 = r7;
            }
        } catch (Throwable th11) {
            th = th11;
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$observeDeviceBondingChanged$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: BluetoothPeripheral.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/disney/wdpro/hawkeye/headless/ble/BondState;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$observeDeviceBondingChanged$2", f = "BluetoothPeripheral.kt", i = {}, l = {404}, m = "invokeSuspend", n = {}, s = {})
    static final class C00562 extends SuspendLambda implements Function2<ProducerScope<? super BondState>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C00562(Context context, Continuation<? super C00562> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C00562 c00562 = BluetoothPeripheralImpl.this.new C00562(this.$context, continuation);
            c00562.L$0 = obj;
            return c00562;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProducerScope<? super BondState> producerScope, Continuation<? super Unit> continuation) {
            return ((C00562) create(producerScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v1, types: [android.content.BroadcastReceiver, com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1] */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final ProducerScope producerScope = (ProducerScope) this.L$0;
                final BluetoothPeripheralImpl bluetoothPeripheralImpl = BluetoothPeripheralImpl.this;
                final Context context = this.$context;
                final ?? r1 = new BroadcastReceiver() { // from class: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1
                    @Override // android.content.BroadcastReceiver
                    public void onReceive(Context context2, Intent intent) {
                        Intrinsics.checkNotNullParameter(intent, "intent");
                        if (Intrinsics.areEqual(intent.getAction(), "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                            BluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1$onReceive$deviceBondStateMapper$1 bluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1$onReceive$deviceBondStateMapper$1 = new BluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1$onReceive$deviceBondStateMapper$1(bluetoothPeripheralImpl);
                            Bundle extras = intent.getExtras();
                            BondState bondStateInvoke = extras != null ? bluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1$onReceive$deviceBondStateMapper$1.invoke(Integer.valueOf(extras.getInt("android.bluetooth.device.extra.BOND_STATE"))) : null;
                            Bundle extras2 = intent.getExtras();
                            if ((extras2 != null ? bluetoothPeripheralImpl$observeDeviceBondingChanged$2$receiver$1$onReceive$deviceBondStateMapper$1.invoke(Integer.valueOf(extras2.getInt("android.bluetooth.device.extra.PREVIOUS_BOND_STATE"))) : null) == BondState.Bonding && bondStateInvoke == BondState.NotBonded) {
                                bondStateInvoke = BondState.BondingCancelled;
                            }
                            if (bondStateInvoke == null) {
                                BluetoothPeripheralImpl bluetoothPeripheralImpl2 = bluetoothPeripheralImpl;
                                bondStateInvoke = bluetoothPeripheralImpl2.getDeviceBondState(bluetoothPeripheralImpl2.device.getBondState());
                            }
                            producerScope.trySend-JP2dKIU(bondStateInvoke);
                            checkForConnectionRetryDueToBonding(bondStateInvoke);
                        }
                    }

                    private final void checkForConnectionRetryDueToBonding(BondState bondingState) {
                        HawkeyeConnectionState hawkeyeConnectionState = (HawkeyeConnectionState) bluetoothPeripheralImpl.callback.getConnectionStateFlow().getValue();
                        if (bondingState == BondState.Bonded && (hawkeyeConnectionState instanceof HawkeyeConnectionState.Disconnected) && (((HawkeyeConnectionState.Disconnected) hawkeyeConnectionState).getReason() instanceof HawkeyeDisconnectionReason.BondingNeeded)) {
                            bluetoothPeripheralImpl.device.connectGatt(context, false, bluetoothPeripheralImpl.callback, 2);
                        }
                    }
                };
                BluetoothPeripheralImpl bluetoothPeripheralImpl2 = BluetoothPeripheralImpl.this;
                producerScope.trySend-JP2dKIU(bluetoothPeripheralImpl2.getDeviceBondState(bluetoothPeripheralImpl2.device.getBondState()));
                this.$context.registerReceiver(r1, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
                final Context context2 = this.$context;
                Function0<Unit> function0 = new Function0<Unit>() { // from class: com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl.observeDeviceBondingChanged.2.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        context2.unregisterReceiver(r1);
                    }
                };
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, function0, this) == coroutine_suspended) {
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
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object observeDeviceBondingChanged(Context context, Continuation<? super Flow<? extends BondState>> continuation) {
        return FlowKt.callbackFlow(new C00562(context, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BondState getDeviceBondState(int bondingState) {
        switch (bondingState) {
            case 10:
                return BondState.NotBonded;
            case 11:
                return BondState.Bonding;
            case 12:
                return BondState.Bonded;
            default:
                return BondState.NotBonded;
        }
    }
}
