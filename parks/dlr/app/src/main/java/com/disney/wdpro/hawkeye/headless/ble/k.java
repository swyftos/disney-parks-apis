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
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.a0;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.f2;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ot.OnCharacteristicChanged;
import ym0.t;
import ym0.v;
import zm0.c0;
import zm0.d0;
import zm0.h0;
import zm0.j0;
import zm0.s0;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0096@¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0015\u0010\u0013J\u0010\u0010\u0016\u001a\u00020\u0014H\u0096@¢\u0006\u0004\b\u0016\u0010\u0013J!\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ4\u0010\"\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u001d2\u001c\u0010!\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001f\u0012\u0006\u0012\u0004\u0018\u00010 0\u001eH\u0096@¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000fH\u0016¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u000fH\u0096@¢\u0006\u0004\b&\u0010\u0013J \u0010*\u001a\u00020\u00142\u0006\u0010'\u001a\u00020\u001a2\u0006\u0010)\u001a\u00020(H\u0096@¢\u0006\u0004\b*\u0010+J\u0015\u0010.\u001a\b\u0012\u0004\u0012\u00020-0,H\u0016¢\u0006\u0004\b.\u0010/J \u00102\u001a\u00020\u000f2\u0006\u0010'\u001a\u00020\u001a2\u0006\u00101\u001a\u000200H\u0096@¢\u0006\u0004\b2\u00103J\u0018\u00106\u001a\u00020\u000f2\u0006\u00105\u001a\u000204H\u0083@¢\u0006\u0004\b6\u00107J\"\u0010;\u001a\u00020\u000f2\u0006\u00109\u001a\u0002082\b\b\u0002\u0010:\u001a\u00020\u0014H\u0082@¢\u0006\u0004\b;\u0010<J\u0018\u0010=\u001a\u00020\u000f2\u0006\u00109\u001a\u000208H\u0082@¢\u0006\u0004\b=\u0010>J\u001e\u0010@\u001a\b\u0012\u0004\u0012\u00020?0,2\u0006\u0010\u000b\u001a\u00020\nH\u0082@¢\u0006\u0004\b@\u0010AJ\u0017\u0010D\u001a\u00020?2\u0006\u0010C\u001a\u00020BH\u0002¢\u0006\u0004\bD\u0010ER\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010FR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010GR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010HR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020J0I8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010LR \u00105\u001a\b\u0012\u0004\u0012\u00020J0M8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u0010N\u001a\u0004\bO\u0010PR\u001a\u0010R\u001a\b\u0012\u0004\u0012\u00020?0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bR\u0010SR \u0010U\u001a\b\u0012\u0004\u0012\u00020?0T8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bW\u0010XR \u0010[\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0Y0Q8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b[\u0010SR&\u0010\\\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020Z0Y0T8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\\\u0010V\u001a\u0004\b]\u0010XR\u0016\u0010_\u001a\u00020^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`R\u0018\u0010a\u001a\u0004\u0018\u0001088\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u0004\u0018\u00010c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bd\u0010eR\u0014\u0010g\u001a\u00020f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bg\u0010hR\u0014\u0010i\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0018\u0010l\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0018\u0010n\u001a\u0004\u0018\u00010k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bn\u0010mR\u001c\u0010p\u001a\u0004\u0018\u00010o8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bp\u0010q\u001a\u0004\br\u0010sR\u001a\u0010t\u001a\u00020o8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bt\u0010q\u001a\u0004\bu\u0010sR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010v¨\u0006w"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/k;", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "Lkotlinx/coroutines/p0;", "coroutineScope", "Landroid/bluetooth/BluetoothDevice;", "device", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "permissionsAndFeaturesChecker", "Lpt/c;", "logger", "Landroid/content/Context;", "context", "<init>", "(Lkotlinx/coroutines/p0;Landroid/bluetooth/BluetoothDevice;Lcom/disney/wdpro/hawkeye/headless/ble/n;Lpt/c;Landroid/content/Context;)V", "Lwt/a;", StringUtils.EMPTY, "F", "()Lwt/a;", "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "g", "f", "Ljava/util/UUID;", "serverUuid", "charaUuid", "Landroid/bluetooth/BluetoothGattCharacteristic;", "n", "(Ljava/util/UUID;Ljava/util/UUID;)Landroid/bluetooth/BluetoothGattCharacteristic;", "T", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", StringUtils.EMPTY, "transaction", "l", "(Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "c", "()V", "m", "characteristic", StringUtils.EMPTY, "payload", "h", "(Landroid/bluetooth/BluetoothGattCharacteristic;[BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lzm0/i;", "Lot/k;", "j", "()Lzm0/i;", "Landroid/bluetooth/BluetoothGattDescriptor;", "descriptor", "e", "(Landroid/bluetooth/BluetoothGattCharacteristic;Landroid/bluetooth/BluetoothGattDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lot/i;", "state", "I", "(Lot/i;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lot/f;", "deviceConnection", "retry", "B", "(Lot/f;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "C", "(Lot/f;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "H", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "bondingState", "E", "(I)Lcom/disney/wdpro/hawkeye/headless/ble/m;", "Landroid/bluetooth/BluetoothDevice;", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "Lpt/c;", "Lzm0/d0;", "Lot/a;", "_state", "Lzm0/d0;", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "Lzm0/c0;", "_bondState", "Lzm0/c0;", "Lzm0/h0;", "bondState", "Lzm0/h0;", "i", "()Lzm0/h0;", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothGattService;", "_servicesDiscovered", "servicesDiscovered", "d", "Lot/d;", "callback", "Lot/d;", "connection", "Lot/f;", "Landroid/bluetooth/BluetoothGatt;", "bluetoothGatt", "Landroid/bluetooth/BluetoothGatt;", "Lkotlinx/coroutines/a0;", "job", "Lkotlinx/coroutines/a0;", "scope", "Lkotlinx/coroutines/p0;", "Lkotlinx/coroutines/f2;", "connectionListeningJob", "Lkotlinx/coroutines/f2;", "bondingStateListeningJob", StringUtils.EMPTY, "deviceName", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "deviceAddress", "k", "Landroid/content/Context;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"MissingPermission"})
@SourceDebugExtension({"SMAP\nBluetoothPeripheral.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BluetoothPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheralImpl\n+ 2 Connection.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/Connection\n+ 3 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,420:1\n59#2:421\n60#2,17:430\n77#2:449\n56#2,4:450\n60#2,17:462\n77#2:481\n56#2,4:482\n60#2,17:494\n77#2:513\n56#2,4:514\n60#2,17:526\n77#2:545\n116#3,8:422\n125#3,2:447\n116#3,8:454\n125#3,2:479\n116#3,8:486\n125#3,2:511\n116#3,8:518\n125#3,2:543\n*S KotlinDebug\n*F\n+ 1 BluetoothPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheralImpl\n*L\n233#1:421\n233#1:430,17\n233#1:449\n324#1:450,4\n324#1:462,17\n324#1:481\n342#1:482,4\n342#1:494,17\n342#1:513\n351#1:514,4\n351#1:526,17\n351#1:545\n233#1:422,8\n233#1:447,2\n324#1:454,8\n324#1:479,2\n342#1:486,8\n342#1:511,2\n351#1:518,8\n351#1:543,2\n*E\n"})
public final class k implements com.disney.wdpro.hawkeye.headless.ble.h {

    @NotNull
    private final c0<m> _bondState;

    @NotNull
    private final c0<List<BluetoothGattService>> _servicesDiscovered;

    @NotNull
    private final d0<ot.a> _state;

    @Nullable
    private volatile BluetoothGatt bluetoothGatt;

    @NotNull
    private final h0<m> bondState;

    @Nullable
    private f2 bondingStateListeningJob;

    @NotNull
    private ot.d callback;

    @Nullable
    private volatile ot.f connection;

    @Nullable
    private f2 connectionListeningJob;

    @NotNull
    private final Context context;

    @NotNull
    private final BluetoothDevice device;

    @NotNull
    private final String deviceAddress;

    @Nullable
    private final String deviceName;

    @NotNull
    private final a0 job;

    @NotNull
    private final pt.c logger;

    @NotNull
    private final n permissionsAndFeaturesChecker;

    @NotNull
    private final p0 scope;

    @NotNull
    private final h0<List<BluetoothGattService>> servicesDiscovered;

    @NotNull
    private final StateFlow<ot.a> state;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$callDiscoverWithRetry$$inlined$execute$1", f = "BluetoothPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connection.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/Connection$execute$2$1\n+ 2 BluetoothPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheralImpl\n*L\n1#1,91:1\n234#2,2:92\n*E\n"})
    public static final class a extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        int label;
        final /* synthetic */ k this$0;
        final /* synthetic */ ot.f this$0$inline_fun;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ot.f fVar, Continuation continuation, k kVar) {
            super(2, continuation);
            this.this$0$inline_fun = fVar;
            this.this$0 = kVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.this$0$inline_fun, continuation, this.this$0);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BluetoothGatt bluetoothGatt = this.this$0$inline_fun.getBluetoothGatt();
            this.this$0.logger.a(new pt.b.DiscoverServicesEvent("started"));
            if (bluetoothGatt.discoverServices()) {
                return Boxing.boxBoolean(true);
            }
            throw new ot.f.a();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3}, l = {427, 430, 435, 240}, m = "callDiscoverWithRetry", n = {"deviceConnection", "this_$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "retry", "$i$f$execute", "$i$f$withLock", "deviceConnection", "this_$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "retry", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv", "deviceConnection", "this_$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "retry", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv", "deviceConnection", "e", "retry"}, s = {"L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "Z$0", "I$0", "I$1", "I$2", "L$0", "L$1", "Z$0"}, v = 1)
    static final class b extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        b(Continuation<? super b> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return k.this.B(null, false, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 1, 1, 1}, l = {248, 252}, m = "discoverServices", n = {"deviceConnection", "deviceConnection", "services", "$i$a$-let-BluetoothPeripheralImpl$discoverServices$2"}, s = {"L$0", "L$0", "L$1", "I$0"}, v = 1)
    static final class c extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return k.this.C(null, this);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0}, l = {282}, m = "executeHighBandwidthTransaction", n = {"transaction"}, s = {"L$0"}, v = 1)
    static final class d<T> extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        d(Continuation<? super d> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return k.this.l(null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$initAndConnect$1", f = "BluetoothPeripheral.kt", i = {0, 1}, l = {160, 160}, m = "invokeSuspend", n = {"$this$launch", "$this$launch"}, s = {"L$0", "L$0"}, v = 1)
    static final class e extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements zm0.j {
            final /* synthetic */ p0 $$this$launch;
            final /* synthetic */ k this$0;

            a(p0 p0Var, k kVar) {
                this.$$this$launch = p0Var;
                this.this$0 = kVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(m mVar, Continuation<? super Unit> continuation) {
                Object objEmit;
                return (q0.i(this.$$this$launch) && (objEmit = this.this$0._bondState.emit(mVar, continuation)) == IntrinsicsKt.getCOROUTINE_SUSPENDED()) ? objEmit : Unit.INSTANCE;
            }
        }

        e(Continuation<? super e> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            e eVar = k.this.new e(continuation);
            eVar.L$0 = obj;
            return eVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (((zm0.i) r6).collect(r2, r5) == r1) goto L15;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                }
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
            k kVar = k.this;
            Context context = kVar.context;
            this.L$0 = p0Var;
            this.label = 1;
            obj = kVar.H(context, this);
            if (obj != coroutine_suspended) {
            }
            return coroutine_suspended;
            a aVar = new a(p0Var, k.this);
            this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
            this.label = 2;
        }

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$initAndConnect$2", f = "BluetoothPeripheral.kt", i = {0}, l = {167}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"}, v = 1)
    static final class f extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        static final class a<T> implements zm0.j {
            final /* synthetic */ p0 $$this$launch;
            final /* synthetic */ k this$0;

            a(p0 p0Var, k kVar) {
                this.$$this$launch = p0Var;
                this.this$0 = kVar;
            }

            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(ot.i iVar, Continuation<? super Unit> continuation) {
                if (!q0.i(this.$$this$launch)) {
                    return Unit.INSTANCE;
                }
                this.this$0._state.setValue(ot.b.a(iVar));
                Object objI = this.this$0.I(iVar, continuation);
                return objI == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objI : Unit.INSTANCE;
            }
        }

        f(Continuation<? super f> continuation) {
            super(2, continuation);
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            f fVar = k.this.new f(continuation);
            fVar.L$0 = obj;
            return fVar;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.KotlinNothingValueException */
        public final Object invokeSuspend(Object obj) throws KotlinNothingValueException {
            p0 p0Var = (p0) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow<ot.i> stateFlowC = k.this.callback.c();
                a aVar = new a(p0Var, k.this);
                this.L$0 = SpillingKt.nullOutSpilledVariable(p0Var);
                this.label = 1;
                if (stateFlowC.collect(aVar, this) == coroutine_suspended) {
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

        public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lym0/v;", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", StringUtils.EMPTY, "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$observeDeviceBondingChanged$2", f = "BluetoothPeripheral.kt", i = {0, 0, 0}, l = {404}, m = "invokeSuspend", n = {"$this$callbackFlow", "receiver", "filter"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    static final class g extends SuspendLambda implements Function2<v<? super m>, Continuation<? super Unit>, Object> {
        final /* synthetic */ Context $context;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J!\u0010\u000b\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"com/disney/wdpro/hawkeye/headless/ble/k$g$a", "Landroid/content/BroadcastReceiver;", "Lcom/disney/wdpro/hawkeye/headless/ble/m;", "bondingState", StringUtils.EMPTY, "a", "(Lcom/disney/wdpro/hawkeye/headless/ble/m;)V", "Landroid/content/Context;", "context", "Landroid/content/Intent;", "intent", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        public static final class a extends BroadcastReceiver {
            final /* synthetic */ v<m> $$this$callbackFlow;
            final /* synthetic */ Context $context;
            final /* synthetic */ k this$0;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.k$g$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            static final /* synthetic */ class C0060a extends FunctionReferenceImpl implements Function1<Integer, m> {
                C0060a(Object obj) {
                    super(1, obj, k.class, "getDeviceBondState", "getDeviceBondState(I)Lcom/disney/wdpro/hawkeye/headless/ble/BondState;", 0);
                }

                public final m a(int i) {
                    return ((k) ((CallableReference) this).receiver).E(i);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    return a(((Number) obj).intValue());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            a(k kVar, v<? super m> vVar, Context context) {
                this.this$0 = kVar;
                this.$$this$callbackFlow = vVar;
                this.$context = context;
            }

            private final void a(m bondingState) {
                ot.i iVar = (ot.i) this.this$0.callback.c().getValue();
                if (bondingState == m.Bonded && (iVar instanceof ot.i.Disconnected) && (((ot.i.Disconnected) iVar).getReason() instanceof ot.j.a)) {
                    this.this$0.device.connectGatt(this.$context, false, this.this$0.callback, 2);
                }
            }

            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(intent, "intent");
                if (Intrinsics.areEqual(intent.getAction(), "android.bluetooth.device.action.BOND_STATE_CHANGED")) {
                    C0060a c0060a = new C0060a(this.this$0);
                    Bundle extras = intent.getExtras();
                    m mVarE = extras != null ? (m) c0060a.invoke(Integer.valueOf(extras.getInt("android.bluetooth.device.extra.BOND_STATE"))) : null;
                    Bundle extras2 = intent.getExtras();
                    if ((extras2 != null ? (m) c0060a.invoke(Integer.valueOf(extras2.getInt("android.bluetooth.device.extra.PREVIOUS_BOND_STATE"))) : null) == m.Bonding && mVarE == m.NotBonded) {
                        mVarE = m.BondingCancelled;
                    }
                    if (mVarE == null) {
                        k kVar = this.this$0;
                        mVarE = kVar.E(kVar.device.getBondState());
                    }
                    this.$$this$callbackFlow.e(mVarE);
                    a(mVarE);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(Context context, Continuation<? super g> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(Context context, a aVar) {
            context.unregisterReceiver(aVar);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            g gVar = k.this.new g(this.$context, continuation);
            gVar.L$0 = obj;
            return gVar;
        }

        public final Object invokeSuspend(Object obj) {
            v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final a aVar = new a(k.this, vVar, this.$context);
                k kVar = k.this;
                vVar.e(kVar.E(kVar.device.getBondState()));
                IntentFilter intentFilter = new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED");
                this.$context.registerReceiver(aVar, intentFilter);
                final Context context = this.$context;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.headless.ble.l
                    public final Object invoke() {
                        return k.g.c(context, aVar);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(aVar);
                this.L$2 = SpillingKt.nullOutSpilledVariable(intentFilter);
                this.label = 1;
                if (t.b(vVar, function0, this) == coroutine_suspended) {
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

        public final Object invoke(v<? super m> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5}, l = {430, 433, 438, 462, 465, 470}, m = "setNotificationDescriptor", n = {"characteristic", "descriptor", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$setNotificationDescriptor$result$1", "$i$f$execute", "$i$f$withLock", "characteristic", "descriptor", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$setNotificationDescriptor$result$1", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv", "characteristic", "descriptor", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$setNotificationDescriptor$result$1", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv", "characteristic", "descriptor", "result", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$setNotificationDescriptor$2", "$i$f$execute", "$i$f$withLock", "characteristic", "descriptor", "result", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$setNotificationDescriptor$2", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv", "characteristic", "descriptor", "result", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$setNotificationDescriptor$2", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class h extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        int label;
        /* synthetic */ Object result;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return k.this.e(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$setNotificationDescriptor$lambda$0$$inlined$execute$default$1", f = "BluetoothPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connection.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/Connection$execute$2$1\n+ 2 BluetoothPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheralImpl\n*L\n1#1,91:1\n343#2:92\n*E\n"})
    public static final class i extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ BluetoothGattDescriptor $descriptor$inlined;
        int label;
        final /* synthetic */ ot.f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(ot.f fVar, Continuation continuation, BluetoothGattDescriptor bluetoothGattDescriptor) {
            super(2, continuation);
            this.this$0 = fVar;
            this.$descriptor$inlined = bluetoothGattDescriptor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.this$0, continuation, this.$descriptor$inlined);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getBluetoothGatt().writeDescriptor(this.$descriptor$inlined)) {
                return Boxing.boxBoolean(true);
            }
            throw new ot.f.a();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$setNotificationDescriptor$lambda$1$$inlined$execute$default$1", f = "BluetoothPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connection.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/Connection$execute$2$1\n+ 2 BluetoothPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheralImpl\n*L\n1#1,91:1\n352#2:92\n*E\n"})
    public static final class j extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ BluetoothGattDescriptor $descriptor$inlined;
        int label;
        final /* synthetic */ ot.f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(ot.f fVar, Continuation continuation, BluetoothGattDescriptor bluetoothGattDescriptor) {
            super(2, continuation);
            this.this$0 = fVar;
            this.$descriptor$inlined = bluetoothGattDescriptor;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.this$0, continuation, this.$descriptor$inlined);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.this$0.getBluetoothGatt().writeDescriptor(this.$descriptor$inlined)) {
                return Boxing.boxBoolean(true);
            }
            throw new ot.f.a();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.k$k, reason: collision with other inner class name */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl", f = "BluetoothPeripheral.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 2}, l = {430, 433, 438}, m = "write", n = {"characteristic", "payload", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$write$2", "$i$f$execute", "$i$f$withLock", "characteristic", "payload", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$write$2", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv", "characteristic", "payload", "$this$iv", "$completion$iv", "dispatcher$iv", "$this$withLock_u24default$iv$iv", "$i$a$-runCatching-BluetoothPeripheralImpl$write$2", "$i$f$execute", "$i$f$withLock", "$i$a$-withLock$default-Connection$execute$2$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3"}, v = 1)
    static final class C0061k extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        int label;
        /* synthetic */ Object result;

        C0061k(Continuation<? super C0061k> continuation) {
            super(continuation);
        }

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return k.this.h(null, null, this);
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "<anonymous>", "(Lkotlinx/coroutines/p0;)Z"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BluetoothPeripheralImpl$write$lambda$0$$inlined$execute$default$1", f = "BluetoothPeripheral.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nConnection.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Connection.kt\ncom/disney/wdpro/hawkeye/headless/ble/gatt/Connection$execute$2$1\n+ 2 BluetoothPeripheral.kt\ncom/disney/wdpro/hawkeye/headless/ble/BluetoothPeripheralImpl\n*L\n1#1,91:1\n325#2,4:92\n*E\n"})
    public static final class l extends SuspendLambda implements Function2<p0, Continuation<? super Boolean>, Object> {
        final /* synthetic */ BluetoothGattCharacteristic $characteristic$inlined;
        final /* synthetic */ byte[] $payload$inlined;
        int label;
        final /* synthetic */ ot.f this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ot.f fVar, Continuation continuation, BluetoothGattCharacteristic bluetoothGattCharacteristic, byte[] bArr) {
            super(2, continuation);
            this.this$0 = fVar;
            this.$characteristic$inlined = bluetoothGattCharacteristic;
            this.$payload$inlined = bArr;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new l(this.this$0, continuation, this.$characteristic$inlined, this.$payload$inlined);
        }

        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            BluetoothGatt bluetoothGatt = this.this$0.getBluetoothGatt();
            BluetoothGattCharacteristic bluetoothGattCharacteristic = this.$characteristic$inlined;
            bluetoothGattCharacteristic.setValue(this.$payload$inlined);
            bluetoothGattCharacteristic.setWriteType(2);
            if (bluetoothGatt.writeCharacteristic(bluetoothGattCharacteristic)) {
                return Boxing.boxBoolean(true);
            }
            throw new ot.f.a();
        }

        public final Object invoke(p0 p0Var, Continuation<? super Boolean> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public k(@NotNull p0 p0Var, @NotNull BluetoothDevice bluetoothDevice, @NotNull n nVar, @NotNull pt.c cVar, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(p0Var, "coroutineScope");
        Intrinsics.checkNotNullParameter(bluetoothDevice, "device");
        Intrinsics.checkNotNullParameter(nVar, "permissionsAndFeaturesChecker");
        Intrinsics.checkNotNullParameter(cVar, "logger");
        Intrinsics.checkNotNullParameter(context, "context");
        this.device = bluetoothDevice;
        this.permissionsAndFeaturesChecker = nVar;
        this.logger = cVar;
        d0<ot.a> d0VarA = s0.a(new ot.a.Disconnected(null, 1, null));
        this._state = d0VarA;
        this.state = d0VarA;
        c0<m> c0VarB = j0.b(1, 0, (ym0.a) null, 6, (Object) null);
        this._bondState = c0VarB;
        this.bondState = c0VarB;
        c0<List<BluetoothGattService>> c0VarB2 = j0.b(1, 0, (ym0.a) null, 6, (Object) null);
        this._servicesDiscovered = c0VarB2;
        this.servicesDiscovered = c0VarB2;
        this.callback = new ot.d(cVar);
        a0 a0VarA = b3.a(p0Var.getCoroutineContext().get(f2.f0));
        a0VarA.invokeOnCompletion(new Function1() { // from class: com.disney.wdpro.hawkeye.headless.ble.i
            public final Object invoke(Object obj) {
                return k.G(this.a, (Throwable) obj);
            }
        });
        this.job = a0VarA;
        this.scope = q0.a(p0Var.getCoroutineContext().plus(a0VarA));
        this.deviceName = bluetoothDevice.getName();
        String address = bluetoothDevice.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        this.deviceAddress = address;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        this.context = applicationContext;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0128  */
    /* JADX WARN: Code duplicated, block: B:50:0x0139 A[Catch: all -> 0x0171, TryCatch #1 {all -> 0x0171, blocks: (B:48:0x0129, B:50:0x0139, B:54:0x0140, B:60:0x014d, B:61:0x0170, B:64:0x0173, B:65:0x017c), top: B:84:0x0129 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x013d  */
    /* JADX WARN: Code duplicated, block: B:53:0x013f  */
    /* JADX WARN: Code duplicated, block: B:56:0x0144 A[Catch: Exception -> 0x0149, TRY_ENTER, TRY_LEAVE, TryCatch #4 {Exception -> 0x0149, blocks: (B:56:0x0144, B:70:0x0182, B:71:0x0185), top: B:89:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:60:0x014d A[Catch: all -> 0x0171, TRY_ENTER, TryCatch #1 {all -> 0x0171, blocks: (B:48:0x0129, B:50:0x0139, B:54:0x0140, B:60:0x014d, B:61:0x0170, B:64:0x0173, B:65:0x017c), top: B:84:0x0129 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0173 A[Catch: all -> 0x0171, TryCatch #1 {all -> 0x0171, blocks: (B:48:0x0129, B:50:0x0139, B:54:0x0140, B:60:0x014d, B:61:0x0170, B:64:0x0173, B:65:0x017c), top: B:84:0x0129 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x018d  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01d6, code lost:
    
        if (B(r2, false, r3) == r4) goto L79;
     */
    /* JADX WARN: Instruction removed from duplicated block: B:60:0x014d, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:77:0x018d, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(ot.f fVar, boolean z, Continuation<? super Unit> continuation) throws Throwable {
        b bVar;
        ?? r12;
        gn0.a aVar;
        l0 l0Var;
        ot.f fVar2;
        ot.f fVar3;
        int i2;
        int i3;
        ?? r13;
        int i4;
        int i5;
        int i6;
        ?? r9;
        ot.m mVar;
        ot.m mVar2;
        ot.f fVar4 = fVar;
        if (continuation instanceof b) {
            bVar = (b) continuation;
            int i7 = bVar.label;
            if ((i7 & Integer.MIN_VALUE) != 0) {
                bVar.label = i7 - Integer.MIN_VALUE;
            } else {
                bVar = new b(continuation);
            }
        } else {
            bVar = new b(continuation);
        }
        Object objL = bVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i8 = bVar.label;
        try {
            try {
                if (i8 == 0) {
                    ResultKt.throwOnFailure(objL);
                    try {
                        l0 l0VarC = g1.c();
                        aVar = fVar4.lock;
                        bVar.L$0 = fVar4;
                        bVar.L$1 = fVar4;
                        bVar.L$2 = l0VarC;
                        bVar.L$3 = aVar;
                        r12 = z;
                        try {
                            bVar.Z$0 = r12;
                            bVar.I$0 = 0;
                            bVar.I$1 = 0;
                            bVar.label = 1;
                            if (aVar.q((Object) null, bVar) != coroutine_suspended) {
                                l0Var = l0VarC;
                                fVar2 = fVar4;
                                fVar3 = fVar2;
                                i2 = 0;
                                i3 = 0;
                                r13 = r12;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            if (r12 != 0) {
                                this.logger.a(new pt.b.DiscoverServicesEvent("Exception message: " + e.getMessage() + "\nstackTrace: " + e.getStackTrace() + "\nTrying again."));
                                bVar.L$0 = SpillingKt.nullOutSpilledVariable(fVar4);
                                bVar.L$1 = SpillingKt.nullOutSpilledVariable(e);
                                bVar.L$2 = null;
                                bVar.L$3 = null;
                                bVar.Z$0 = r12;
                                bVar.label = 4;
                            }
                        }
                    } catch (Exception e3) {
                        e = e3;
                        r12 = z;
                    }
                    return coroutine_suspended;
                }
                if (i8 != 1) {
                    if (i8 != 2) {
                        if (i8 == 3) {
                            boolean z2 = bVar.Z$0;
                            aVar = (gn0.a) bVar.L$3;
                            try {
                                ResultKt.throwOnFailure(objL);
                                try {
                                    mVar = (ot.m) objL;
                                    if (!ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                        throw new ot.f.b(mVar.toString());
                                    }
                                    if (mVar instanceof ot.m.OnServicesDiscovered) {
                                        mVar2 = mVar;
                                    } else {
                                        mVar2 = null;
                                    }
                                    if (((ot.m.OnServicesDiscovered) mVar2) == null) {
                                        throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                    }
                                    aVar.u((Object) null);
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        } else {
                            if (i8 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            ResultKt.throwOnFailure(objL);
                        }
                        return Unit.INSTANCE;
                    }
                    i6 = bVar.I$2;
                    int i9 = bVar.I$1;
                    i4 = bVar.I$0;
                    boolean z3 = bVar.Z$0;
                    gn0.a aVar2 = (gn0.a) bVar.L$3;
                    l0Var = (l0) bVar.L$2;
                    fVar2 = (ot.f) bVar.L$1;
                    fVar3 = (ot.f) bVar.L$0;
                    try {
                        ResultKt.throwOnFailure(objL);
                        i5 = i9;
                        aVar = aVar2;
                        r9 = z3;
                        try {
                            ym0.g<ot.m> gVarE = fVar2.callback.e();
                            bVar.L$0 = fVar3;
                            bVar.L$1 = SpillingKt.nullOutSpilledVariable(fVar2);
                            bVar.L$2 = SpillingKt.nullOutSpilledVariable(l0Var);
                            bVar.L$3 = aVar;
                            bVar.Z$0 = r9;
                            bVar.I$0 = i4;
                            bVar.I$1 = i5;
                            bVar.I$2 = i6;
                            bVar.label = 3;
                            objL = gVarE.l(bVar);
                            if (objL != coroutine_suspended) {
                                mVar = (ot.m) objL;
                                if (!ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                    throw new ot.f.b(mVar.toString());
                                }
                                if (mVar instanceof ot.m.OnServicesDiscovered) {
                                    mVar2 = null;
                                } else {
                                    mVar2 = mVar;
                                }
                                if (((ot.m.OnServicesDiscovered) mVar2) == null) {
                                    aVar.u((Object) null);
                                    return Unit.INSTANCE;
                                }
                                throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                            }
                            return coroutine_suspended;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        aVar = aVar2;
                    }
                    aVar.u((Object) null);
                    throw th;
                }
                i3 = bVar.I$1;
                int i10 = bVar.I$0;
                boolean z4 = bVar.Z$0;
                gn0.a aVar3 = (gn0.a) bVar.L$3;
                l0Var = (l0) bVar.L$2;
                fVar2 = (ot.f) bVar.L$1;
                fVar3 = (ot.f) bVar.L$0;
                try {
                    ResultKt.throwOnFailure(objL);
                    i2 = i10;
                    aVar = aVar3;
                    r13 = z4;
                } catch (Exception e4) {
                    e = e4;
                    r12 = z4;
                    fVar4 = fVar3;
                    if (r12 != 0) {
                        this.logger.a(new pt.b.DiscoverServicesEvent("Exception message: " + e.getMessage() + "\nstackTrace: " + e.getStackTrace() + "\nTrying again."));
                        bVar.L$0 = SpillingKt.nullOutSpilledVariable(fVar4);
                        bVar.L$1 = SpillingKt.nullOutSpilledVariable(e);
                        bVar.L$2 = null;
                        bVar.L$3 = null;
                        bVar.Z$0 = r12;
                        bVar.label = 4;
                    }
                }
                a aVar4 = new a(fVar2, null, this);
                bVar.L$0 = fVar3;
                bVar.L$1 = fVar2;
                bVar.L$2 = SpillingKt.nullOutSpilledVariable(l0Var);
                bVar.L$3 = aVar;
                bVar.Z$0 = r13;
                bVar.I$0 = i2;
                bVar.I$1 = i3;
                bVar.I$2 = 0;
                bVar.label = 2;
                if (kotlinx.coroutines.i.g(l0Var, aVar4, bVar) != coroutine_suspended) {
                    i4 = i2;
                    i5 = i3;
                    i6 = 0;
                    r9 = r13;
                    ym0.g<ot.m> gVarE2 = fVar2.callback.e();
                    bVar.L$0 = fVar3;
                    bVar.L$1 = SpillingKt.nullOutSpilledVariable(fVar2);
                    bVar.L$2 = SpillingKt.nullOutSpilledVariable(l0Var);
                    bVar.L$3 = aVar;
                    bVar.Z$0 = r9;
                    bVar.I$0 = i4;
                    bVar.I$1 = i5;
                    bVar.I$2 = i6;
                    bVar.label = 3;
                    objL = gVarE2.l(bVar);
                    if (objL != coroutine_suspended) {
                        mVar = (ot.m) objL;
                        if (!ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                            throw new ot.f.b(mVar.toString());
                        }
                        if (mVar instanceof ot.m.OnServicesDiscovered) {
                            mVar2 = null;
                        } else {
                            mVar2 = mVar;
                        }
                        if (((ot.m.OnServicesDiscovered) mVar2) == null) {
                            aVar.u((Object) null);
                            return Unit.INSTANCE;
                        }
                        throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                    }
                }
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e5) {
            e = e5;
            r12 = fVar4;
        }
        return coroutine_suspended;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00b7, code lost:
    
        if (r0.emit(r4, r2) == r3) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object C(ot.f fVar, Continuation<? super Unit> continuation) {
        c cVar;
        ot.f fVar2;
        List<BluetoothGattService> services;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i2 = cVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                cVar.label = i2 - Integer.MIN_VALUE;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object obj = cVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = cVar.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(obj);
            cVar.L$0 = SpillingKt.nullOutSpilledVariable(fVar);
            cVar.label = 1;
            fVar2 = fVar;
            if (B(fVar2, true, cVar) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i3 == 1) {
            ot.f fVar3 = (ot.f) cVar.L$0;
            ResultKt.throwOnFailure(obj);
            fVar2 = fVar3;
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt == null || (services = bluetoothGatt.getServices()) == null) {
            this.logger.a(new pt.b.DiscoverServicesEvent("Services were empty"));
        } else {
            this.logger.a(new pt.b.DiscoverServicesEvent("Services being emitted: " + CollectionsKt.joinToString$default(services, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.disney.wdpro.hawkeye.headless.ble.j
                public final Object invoke(Object obj2) {
                    return k.D((BluetoothGattService) obj2);
                }
            }, 31, (Object) null)));
            if (q0.i(this.scope)) {
                c0<List<BluetoothGattService>> c0Var = this._servicesDiscovered;
                cVar.L$0 = SpillingKt.nullOutSpilledVariable(fVar2);
                cVar.L$1 = SpillingKt.nullOutSpilledVariable(services);
                cVar.I$0 = 0;
                cVar.label = 2;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence D(BluetoothGattService bluetoothGattService) {
        String string = bluetoothGattService.getUuid().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final m E(int bondingState) {
        switch (bondingState) {
            case 10:
                return m.NotBonded;
            case 11:
                return m.Bonding;
            case 12:
                return m.Bonded;
            default:
                return m.NotBonded;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G(k kVar, Throwable th) {
        kVar.logger.a(new pt.b.CoroutineCompletedDisconnection("The job used in the bt peripheral completed. Disconnecting"));
        kVar.c();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object H(Context context, Continuation<? super zm0.i<? extends m>> continuation) {
        return zm0.k.f(new g(context, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public final Object I(ot.i iVar, Continuation<? super Unit> continuation) {
        if (iVar instanceof ot.i.Connected) {
            this.logger.a(new pt.b.ProcessConnectionStateEvent("The connection state is Connected"));
            ot.i.Connected connected = (ot.i.Connected) iVar;
            this.bluetoothGatt = connected.getBluetoothGatt();
            ot.f fVar = new ot.f(connected.getBluetoothGatt(), this.callback);
            this.connection = fVar;
            Object objC = C(fVar, continuation);
            return objC == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objC : Unit.INSTANCE;
        }
        if (iVar instanceof ot.i.Disconnected) {
            ot.i.Disconnected disconnected = (ot.i.Disconnected) iVar;
            this.logger.a(new pt.b.ProcessConnectionStateEvent("The device " + this.device.getName() + " disconnected, the reason was: " + disconnected.getReason()));
            ot.j reason = disconnected.getReason();
            if (reason == null) {
                return Unit.INSTANCE;
            }
            if (Intrinsics.areEqual(reason, ot.j.a.INSTANCE)) {
                this.logger.a(new pt.b.ProcessConnectionStateEvent("The device " + this.device.getName() + " needs bonding, manually creating one."));
                Boxing.boxBoolean(this.device.createBond());
            } else {
                c();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @NotNull
    public wt.a<Unit> F() throws NoWhenBranchMatchedException {
        wt.a<Unit> aVarA = this.permissionsAndFeaturesChecker.a();
        if (!(aVarA instanceof wt.a.Success)) {
            if (aVarA instanceof wt.a.Failure) {
                return aVarA;
            }
            throw new NoWhenBranchMatchedException();
        }
        this.bondingStateListeningJob = kotlinx.coroutines.i.d(this.scope, g1.a(), (r0) null, new e(null), 2, (Object) null);
        this.connectionListeningJob = kotlinx.coroutines.i.d(this.scope, g1.a(), (r0) null, new f(null), 2, (Object) null);
        this.device.connectGatt(this.context.getApplicationContext(), false, this.callback, 2);
        return aVarA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public Object a(@NotNull Continuation<? super wt.a<Unit>> continuation) throws NoWhenBranchMatchedException {
        try {
            wt.a<Unit> aVarA = this.permissionsAndFeaturesChecker.a();
            if (aVarA instanceof wt.a.Failure) {
                return aVarA;
            }
            if (aVarA instanceof wt.a.Success) {
                return (this.connection != null && q0.i(this.scope) && Intrinsics.areEqual(this._state.getValue(), ot.a.C0107a.INSTANCE)) ? new wt.a.Success(Unit.INSTANCE) : F();
            }
            throw new NoWhenBranchMatchedException();
        } catch (Exception e2) {
            return new wt.a.Failure(e2);
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    /* JADX INFO: renamed from: b, reason: from getter */
    public String getDeviceName() {
        return this.deviceName;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    public void c() {
        try {
            f2 f2Var = this.bondingStateListeningJob;
            if (f2Var != null) {
                f2.a.b(f2Var, (CancellationException) null, 1, (Object) null);
            }
            this.callback.f();
            this.callback = new ot.d(this.logger);
            ot.f fVar = this.connection;
            if (fVar != null) {
                fVar.c();
            }
            this.connection = null;
            this.bluetoothGatt = null;
            this._state.setValue(new ot.a.Disconnected(null, 1, null));
            f2 f2Var2 = this.connectionListeningJob;
            if (f2Var2 != null) {
                f2.a.b(f2Var2, (CancellationException) null, 1, (Object) null);
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @NotNull
    public h0<List<BluetoothGattService>> d() {
        return this.servicesDiscovered;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0291  */
    /* JADX WARN: Code duplicated, block: B:107:0x0296  */
    /* JADX WARN: Code duplicated, block: B:109:0x02a1  */
    /* JADX WARN: Code duplicated, block: B:112:0x02a9  */
    /* JADX WARN: Code duplicated, block: B:113:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:115:0x02b5 A[Catch: all -> 0x00b8, TRY_ENTER, TryCatch #14 {all -> 0x00b8, blocks: (B:140:0x039c, B:23:0x00aa, B:115:0x02b5, B:117:0x02b9), top: B:186:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x02b9 A[Catch: all -> 0x00b8, TRY_LEAVE, TryCatch #14 {all -> 0x00b8, blocks: (B:140:0x039c, B:23:0x00aa, B:115:0x02b5, B:117:0x02b9), top: B:186:0x0028 }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:126:0x0333  */
    /* JADX WARN: Code duplicated, block: B:130:0x037e  */
    /* JADX WARN: Code duplicated, block: B:133:0x038f A[Catch: all -> 0x0054, TryCatch #12 {all -> 0x0054, blocks: (B:13:0x004f, B:131:0x037f, B:133:0x038f, B:137:0x0396, B:142:0x03a1, B:143:0x03c0, B:144:0x03c1, B:145:0x03ca), top: B:194:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:135:0x0393  */
    /* JADX WARN: Code duplicated, block: B:136:0x0395  */
    /* JADX WARN: Code duplicated, block: B:139:0x039b  */
    /* JADX WARN: Code duplicated, block: B:142:0x03a1 A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #12 {all -> 0x0054, blocks: (B:13:0x004f, B:131:0x037f, B:133:0x038f, B:137:0x0396, B:142:0x03a1, B:143:0x03c0, B:144:0x03c1, B:145:0x03ca), top: B:194:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:144:0x03c1 A[Catch: all -> 0x0054, TryCatch #12 {all -> 0x0054, blocks: (B:13:0x004f, B:131:0x037f, B:133:0x038f, B:137:0x0396, B:142:0x03a1, B:143:0x03c0, B:144:0x03c1, B:145:0x03ca), top: B:194:0x004f }] */
    /* JADX WARN: Code duplicated, block: B:154:0x03d8  */
    /* JADX WARN: Code duplicated, block: B:160:0x03f1  */
    /* JADX WARN: Code duplicated, block: B:163:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:165:0x0401  */
    /* JADX WARN: Code duplicated, block: B:168:0x0409  */
    /* JADX WARN: Code duplicated, block: B:169:0x040c  */
    /* JADX WARN: Code duplicated, block: B:171:0x0416  */
    /* JADX WARN: Code duplicated, block: B:57:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x0208  */
    /* JADX WARN: Code duplicated, block: B:66:0x021a A[Catch: all -> 0x0250, TryCatch #8 {all -> 0x0250, blocks: (B:64:0x020a, B:66:0x021a, B:70:0x0221, B:78:0x0230, B:79:0x024f, B:82:0x0253, B:83:0x025c), top: B:189:0x020a }] */
    /* JADX WARN: Code duplicated, block: B:68:0x021e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0220  */
    /* JADX WARN: Code duplicated, block: B:72:0x0225  */
    /* JADX WARN: Code duplicated, block: B:78:0x0230 A[Catch: all -> 0x0250, TRY_ENTER, TryCatch #8 {all -> 0x0250, blocks: (B:64:0x020a, B:66:0x021a, B:70:0x0221, B:78:0x0230, B:79:0x024f, B:82:0x0253, B:83:0x025c), top: B:189:0x020a }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x0253 A[Catch: all -> 0x0250, TryCatch #8 {all -> 0x0250, blocks: (B:64:0x020a, B:66:0x021a, B:70:0x0221, B:78:0x0230, B:79:0x024f, B:82:0x0253, B:83:0x025c), top: B:189:0x020a }] */
    /* JADX WARN: Instruction removed from duplicated block: B:142:0x03a1, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:78:0x0230, please report this as an issue */
    /* JADX WARN: Not initialized variable reg: 8, insn: 0x022d: MOVE (r7 I:??[OBJECT, ARRAY]) = (r8 I:??[OBJECT, ARRAY]), block:B:76:0x022d */
    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public Object e(@NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NotNull BluetoothGattDescriptor bluetoothGattDescriptor, @NotNull Continuation<? super Unit> continuation) {
        h hVar;
        ot.h hVar2;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2;
        BluetoothGattCharacteristic bluetoothGattCharacteristic3;
        BluetoothGattDescriptor bluetoothGattDescriptor2;
        Object obj;
        BluetoothGattDescriptor bluetoothGattDescriptor3;
        Object obj2;
        ot.m.OnDescriptorWrite onDescriptorWrite;
        ot.h hVarA;
        int iB;
        boolean zD;
        ot.f fVar;
        ot.m.OnDescriptorWrite onDescriptorWrite2;
        l0 l0VarB;
        gn0.a aVar;
        Continuation continuation2;
        ot.m.OnDescriptorWrite onDescriptorWrite3;
        h hVar3;
        ot.f fVar2;
        BluetoothGattCharacteristic bluetoothGattCharacteristic4;
        BluetoothGattDescriptor bluetoothGattDescriptor4;
        int i2;
        int i3;
        l0 l0Var;
        gn0.a aVar2;
        int i4;
        gn0.a aVar3;
        j jVar;
        gn0.a aVar4;
        ot.m.OnDescriptorWrite onDescriptorWrite4;
        BluetoothGattCharacteristic bluetoothGattCharacteristic5;
        int i5;
        int i6;
        Object obj3;
        ot.m.OnDescriptorWrite onDescriptorWrite5;
        ot.h hVarA2;
        int iB2;
        boolean zD2;
        ot.m mVar;
        ot.m mVar2;
        ot.f fVar3;
        ot.m.OnDescriptorWrite onDescriptorWrite6;
        Continuation continuation3;
        h hVar4;
        BluetoothGattCharacteristic bluetoothGattCharacteristic6;
        BluetoothGattDescriptor bluetoothGattDescriptor5;
        int i7;
        int i8;
        l0 l0Var2;
        gn0.a aVar5;
        int i9;
        gn0.a aVar6;
        Object obj4;
        i iVar;
        int i10;
        int i11;
        BluetoothGattCharacteristic bluetoothGattCharacteristic7;
        ot.f fVar4;
        int i12;
        BluetoothGattCharacteristic bluetoothGattCharacteristic8;
        Object objL;
        BluetoothGattCharacteristic bluetoothGattCharacteristic9;
        ot.m mVar3;
        ot.m mVar4;
        ot.m.OnDescriptorWrite onDescriptorWrite7;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i13 = hVar.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                hVar.label = i13 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        } else {
            hVar = new h(continuation);
        }
        Object objL2 = hVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        try {
            try {
                try {
                    switch (hVar.label) {
                        case 0:
                            ResultKt.throwOnFailure(objL2);
                            BluetoothGatt bluetoothGatt = this.bluetoothGatt;
                            bluetoothGattCharacteristic3 = bluetoothGattCharacteristic;
                            if (bluetoothGatt != null) {
                                Boxing.boxBoolean(bluetoothGatt.setCharacteristicNotification(bluetoothGattCharacteristic3, true));
                            }
                            try {
                                Result.Companion companion = Result.Companion;
                                fVar3 = this.connection;
                                if (fVar3 == null) {
                                    bluetoothGattDescriptor3 = bluetoothGattDescriptor;
                                    onDescriptorWrite6 = null;
                                    obj = Result.constructor-impl(onDescriptorWrite6);
                                    if (Result.isFailure-impl(obj)) {
                                        obj = null;
                                    }
                                    onDescriptorWrite = (ot.m.OnDescriptorWrite) obj;
                                    if (onDescriptorWrite != null) {
                                        hVarA = ot.h.a(onDescriptorWrite.getStatus());
                                    } else {
                                        hVarA = null;
                                    }
                                    iB = ot.h.b(0);
                                    if (hVarA == null) {
                                        zD = false;
                                    } else {
                                        zD = ot.h.d(hVarA.getValue(), iB);
                                    }
                                    if (!zD) {
                                        fVar = this.connection;
                                        if (fVar != null) {
                                            l0VarB = g1.b();
                                            aVar = fVar.lock;
                                            hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic3);
                                            hVar.L$1 = bluetoothGattDescriptor3;
                                            hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite);
                                            hVar.L$3 = fVar;
                                            hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar);
                                            hVar.L$5 = l0VarB;
                                            hVar.L$6 = aVar;
                                            hVar.I$0 = 0;
                                            hVar.I$1 = 0;
                                            hVar.I$2 = 0;
                                            hVar.label = 4;
                                            continuation2 = null;
                                            if (aVar.q((Object) null, hVar) != coroutine_suspended) {
                                                onDescriptorWrite3 = onDescriptorWrite;
                                                hVar3 = hVar;
                                                fVar2 = fVar;
                                                bluetoothGattCharacteristic4 = bluetoothGattCharacteristic3;
                                                bluetoothGattDescriptor4 = bluetoothGattDescriptor3;
                                                i2 = 0;
                                                i3 = 0;
                                                l0Var = l0VarB;
                                                aVar2 = aVar;
                                                i4 = 0;
                                                jVar = new j(fVar2, continuation2, bluetoothGattDescriptor4);
                                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic4);
                                                hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite3);
                                                hVar.L$3 = fVar2;
                                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                hVar.L$6 = aVar2;
                                                hVar.I$0 = i3;
                                                hVar.I$1 = i2;
                                                hVar.I$2 = i4;
                                                hVar.I$3 = 0;
                                                hVar.label = 5;
                                                if (kotlinx.coroutines.i.g(l0Var, jVar, hVar) != coroutine_suspended) {
                                                    ot.m.OnDescriptorWrite onDescriptorWrite8 = onDescriptorWrite3;
                                                    aVar4 = aVar2;
                                                    onDescriptorWrite4 = onDescriptorWrite8;
                                                    bluetoothGattCharacteristic5 = bluetoothGattCharacteristic4;
                                                    i5 = i2;
                                                    i6 = 0;
                                                    BluetoothGattCharacteristic bluetoothGattCharacteristic10 = bluetoothGattCharacteristic5;
                                                    ym0.g<ot.m> gVarE = fVar2.callback.e();
                                                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic10);
                                                    hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                    hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite4);
                                                    hVar.L$3 = SpillingKt.nullOutSpilledVariable(fVar2);
                                                    hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                    hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                    hVar.L$6 = aVar4;
                                                    hVar.I$0 = i3;
                                                    hVar.I$1 = i5;
                                                    hVar.I$2 = i4;
                                                    hVar.I$3 = i6;
                                                    hVar.label = 6;
                                                    objL2 = gVarE.l(hVar);
                                                    if (objL2 != coroutine_suspended) {
                                                        aVar3 = aVar4;
                                                        mVar = (ot.m) objL2;
                                                        if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                                            throw new ot.f.b(mVar.toString());
                                                        }
                                                        if (mVar instanceof ot.m.OnDescriptorWrite) {
                                                            mVar2 = mVar;
                                                        } else {
                                                            mVar2 = null;
                                                        }
                                                        onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                                        if (onDescriptorWrite2 != null) {
                                                            throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                                        }
                                                        aVar3.u((Object) null);
                                                        hVar2 = null;
                                                        Result.Companion companion2 = Result.Companion;
                                                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                                        obj3 = obj2;
                                                        if (Result.isFailure-impl(obj3)) {
                                                            obj3 = hVar2;
                                                        }
                                                        onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                                        if (onDescriptorWrite5 != null) {
                                                            hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                                        } else {
                                                            hVarA2 = hVar2;
                                                        }
                                                        iB2 = ot.h.b(0);
                                                        if (hVarA2 == null) {
                                                            zD2 = false;
                                                        } else {
                                                            zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                                        }
                                                        if (!zD2) {
                                                            this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                            c();
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            hVar2 = null;
                                            onDescriptorWrite2 = null;
                                        }
                                        obj2 = Result.constructor-impl(onDescriptorWrite2);
                                        obj3 = obj2;
                                        if (Result.isFailure-impl(obj3)) {
                                            obj3 = hVar2;
                                        }
                                        onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                        if (onDescriptorWrite5 != null) {
                                            hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                        } else {
                                            hVarA2 = hVar2;
                                        }
                                        iB2 = ot.h.b(0);
                                        if (hVarA2 == null) {
                                            zD2 = false;
                                        } else {
                                            zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                        }
                                        if (!zD2) {
                                            this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                            c();
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                                l0 l0VarB2 = g1.b();
                                gn0.a aVar7 = fVar3.lock;
                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic3);
                                bluetoothGattDescriptor2 = bluetoothGattDescriptor;
                                try {
                                    hVar.L$1 = bluetoothGattDescriptor2;
                                    hVar.L$2 = fVar3;
                                    hVar.L$3 = SpillingKt.nullOutSpilledVariable(hVar);
                                    hVar.L$4 = l0VarB2;
                                    hVar.L$5 = aVar7;
                                    hVar.I$0 = 0;
                                    hVar.I$1 = 0;
                                    hVar.I$2 = 0;
                                    hVar.label = 1;
                                    continuation3 = null;
                                    if (aVar7.q((Object) null, hVar) != coroutine_suspended) {
                                        hVar4 = hVar;
                                        bluetoothGattCharacteristic6 = bluetoothGattCharacteristic3;
                                        bluetoothGattDescriptor5 = bluetoothGattDescriptor2;
                                        i7 = 0;
                                        i8 = 0;
                                        l0Var2 = l0VarB2;
                                        aVar5 = aVar7;
                                        i9 = 0;
                                        try {
                                            iVar = new i(fVar3, continuation3, bluetoothGattDescriptor5);
                                            hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic6);
                                            hVar.L$1 = bluetoothGattDescriptor5;
                                            hVar.L$2 = fVar3;
                                            hVar.L$3 = SpillingKt.nullOutSpilledVariable(hVar4);
                                            hVar.L$4 = SpillingKt.nullOutSpilledVariable(l0Var2);
                                            hVar.L$5 = aVar5;
                                            hVar.I$0 = i7;
                                            hVar.I$1 = i9;
                                            hVar.I$2 = i8;
                                            hVar.I$3 = 0;
                                            hVar.label = 2;
                                            if (kotlinx.coroutines.i.g(l0Var2, iVar, hVar) != coroutine_suspended) {
                                                aVar6 = aVar5;
                                                i10 = i7;
                                                i11 = i9;
                                                bluetoothGattCharacteristic7 = bluetoothGattCharacteristic6;
                                                bluetoothGattDescriptor3 = bluetoothGattDescriptor5;
                                                fVar4 = fVar3;
                                                i12 = 0;
                                                try {
                                                    ym0.g<ot.m> gVarE2 = fVar4.callback.e();
                                                    bluetoothGattCharacteristic8 = bluetoothGattCharacteristic7;
                                                    try {
                                                        hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic8);
                                                        hVar.L$1 = bluetoothGattDescriptor3;
                                                        hVar.L$2 = SpillingKt.nullOutSpilledVariable(fVar4);
                                                        hVar.L$3 = SpillingKt.nullOutSpilledVariable(hVar4);
                                                        hVar.L$4 = SpillingKt.nullOutSpilledVariable(l0Var2);
                                                        hVar.L$5 = aVar6;
                                                        hVar.I$0 = i10;
                                                        hVar.I$1 = i11;
                                                        hVar.I$2 = i8;
                                                        hVar.I$3 = i12;
                                                        hVar.label = 3;
                                                        objL = gVarE2.l(hVar);
                                                        if (objL != coroutine_suspended) {
                                                            bluetoothGattCharacteristic9 = bluetoothGattCharacteristic8;
                                                            try {
                                                                mVar3 = (ot.m) objL;
                                                                if (ot.h.d(mVar3.getStatus(), ot.g.GattSuccess)) {
                                                                    throw new ot.f.b(mVar3.toString());
                                                                }
                                                                if (mVar3 instanceof ot.m.OnDescriptorWrite) {
                                                                    mVar4 = mVar3;
                                                                } else {
                                                                    mVar4 = null;
                                                                }
                                                                onDescriptorWrite7 = (ot.m.OnDescriptorWrite) mVar4;
                                                                if (onDescriptorWrite7 != null) {
                                                                    throw new ot.l("Unexpected response type " + mVar3.getClass().getSimpleName() + " received");
                                                                }
                                                                aVar6.u((Object) null);
                                                                onDescriptorWrite6 = onDescriptorWrite7;
                                                                bluetoothGattCharacteristic3 = bluetoothGattCharacteristic9;
                                                                try {
                                                                    obj = Result.constructor-impl(onDescriptorWrite6);
                                                                    break;
                                                                } catch (Throwable th) {
                                                                    th = th;
                                                                    bluetoothGattDescriptor2 = bluetoothGattDescriptor3;
                                                                    Result.Companion companion3 = Result.Companion;
                                                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                                                    bluetoothGattDescriptor3 = bluetoothGattDescriptor2;
                                                                }
                                                                if (Result.isFailure-impl(obj)) {
                                                                    obj = null;
                                                                }
                                                                onDescriptorWrite = (ot.m.OnDescriptorWrite) obj;
                                                                if (onDescriptorWrite != null) {
                                                                    hVarA = ot.h.a(onDescriptorWrite.getStatus());
                                                                } else {
                                                                    hVarA = null;
                                                                }
                                                                iB = ot.h.b(0);
                                                                if (hVarA == null) {
                                                                    zD = false;
                                                                } else {
                                                                    zD = ot.h.d(hVarA.getValue(), iB);
                                                                }
                                                                if (!zD) {
                                                                    fVar = this.connection;
                                                                    if (fVar != null) {
                                                                        l0VarB = g1.b();
                                                                        aVar = fVar.lock;
                                                                        hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic3);
                                                                        hVar.L$1 = bluetoothGattDescriptor3;
                                                                        hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite);
                                                                        hVar.L$3 = fVar;
                                                                        hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar);
                                                                        hVar.L$5 = l0VarB;
                                                                        hVar.L$6 = aVar;
                                                                        hVar.I$0 = 0;
                                                                        hVar.I$1 = 0;
                                                                        hVar.I$2 = 0;
                                                                        hVar.label = 4;
                                                                        continuation2 = null;
                                                                        try {
                                                                            if (aVar.q((Object) null, hVar) != coroutine_suspended) {
                                                                                onDescriptorWrite3 = onDescriptorWrite;
                                                                                hVar3 = hVar;
                                                                                fVar2 = fVar;
                                                                                bluetoothGattCharacteristic4 = bluetoothGattCharacteristic3;
                                                                                bluetoothGattDescriptor4 = bluetoothGattDescriptor3;
                                                                                i2 = 0;
                                                                                i3 = 0;
                                                                                l0Var = l0VarB;
                                                                                aVar2 = aVar;
                                                                                i4 = 0;
                                                                                try {
                                                                                    jVar = new j(fVar2, continuation2, bluetoothGattDescriptor4);
                                                                                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic4);
                                                                                    hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                                                    hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite3);
                                                                                    hVar.L$3 = fVar2;
                                                                                    hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                                                    hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                                                    hVar.L$6 = aVar2;
                                                                                    hVar.I$0 = i3;
                                                                                    hVar.I$1 = i2;
                                                                                    hVar.I$2 = i4;
                                                                                    hVar.I$3 = 0;
                                                                                    hVar.label = 5;
                                                                                    if (kotlinx.coroutines.i.g(l0Var, jVar, hVar) != coroutine_suspended) {
                                                                                        ot.m.OnDescriptorWrite onDescriptorWrite9 = onDescriptorWrite3;
                                                                                        aVar4 = aVar2;
                                                                                        onDescriptorWrite4 = onDescriptorWrite9;
                                                                                        bluetoothGattCharacteristic5 = bluetoothGattCharacteristic4;
                                                                                        i5 = i2;
                                                                                        i6 = 0;
                                                                                        BluetoothGattCharacteristic bluetoothGattCharacteristic11 = bluetoothGattCharacteristic5;
                                                                                        ym0.g<ot.m> gVarE3 = fVar2.callback.e();
                                                                                        hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic11);
                                                                                        hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                                                        hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite4);
                                                                                        hVar.L$3 = SpillingKt.nullOutSpilledVariable(fVar2);
                                                                                        hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                                                        hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                                                        hVar.L$6 = aVar4;
                                                                                        hVar.I$0 = i3;
                                                                                        hVar.I$1 = i5;
                                                                                        hVar.I$2 = i4;
                                                                                        hVar.I$3 = i6;
                                                                                        hVar.label = 6;
                                                                                        objL2 = gVarE3.l(hVar);
                                                                                        if (objL2 != coroutine_suspended) {
                                                                                            aVar3 = aVar4;
                                                                                            mVar = (ot.m) objL2;
                                                                                            if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                                                                                throw new ot.f.b(mVar.toString());
                                                                                            }
                                                                                            if (mVar instanceof ot.m.OnDescriptorWrite) {
                                                                                                mVar2 = null;
                                                                                            } else {
                                                                                                mVar2 = mVar;
                                                                                            }
                                                                                            onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                                                                            if (onDescriptorWrite2 != null) {
                                                                                                throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                                                                            }
                                                                                            aVar3.u((Object) null);
                                                                                            hVar2 = null;
                                                                                            Result.Companion companion4 = Result.Companion;
                                                                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                                                                            obj3 = obj2;
                                                                                            if (Result.isFailure-impl(obj3)) {
                                                                                                obj3 = hVar2;
                                                                                            }
                                                                                            onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                                                                            if (onDescriptorWrite5 != null) {
                                                                                                hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                                                                            } else {
                                                                                                hVarA2 = hVar2;
                                                                                            }
                                                                                            iB2 = ot.h.b(0);
                                                                                            if (hVarA2 == null) {
                                                                                                zD2 = false;
                                                                                            } else {
                                                                                                zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                                                                            }
                                                                                            if (!zD2) {
                                                                                                this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                                                                c();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th2) {
                                                                                    th = th2;
                                                                                    aVar3 = aVar2;
                                                                                    aVar3.u((Object) null);
                                                                                    throw th;
                                                                                }
                                                                            }
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            hVar2 = null;
                                                                            Result.Companion companion5 = Result.Companion;
                                                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                                                        }
                                                                    } else {
                                                                        hVar2 = null;
                                                                        onDescriptorWrite2 = null;
                                                                    }
                                                                    obj2 = Result.constructor-impl(onDescriptorWrite2);
                                                                    obj3 = obj2;
                                                                    if (Result.isFailure-impl(obj3)) {
                                                                        obj3 = hVar2;
                                                                    }
                                                                    onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                                                    if (onDescriptorWrite5 != null) {
                                                                        hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                                                    } else {
                                                                        hVarA2 = hVar2;
                                                                    }
                                                                    iB2 = ot.h.b(0);
                                                                    if (hVarA2 == null) {
                                                                        zD2 = false;
                                                                    } else {
                                                                        zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                                                    }
                                                                    if (!zD2) {
                                                                        this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                                        c();
                                                                    }
                                                                }
                                                                return Unit.INSTANCE;
                                                            } catch (Throwable th4) {
                                                                th = th4;
                                                                obj4 = null;
                                                                aVar6.u(obj4);
                                                                throw th;
                                                            }
                                                        }
                                                    } catch (Throwable th5) {
                                                        th = th5;
                                                        obj4 = null;
                                                        aVar6.u(obj4);
                                                        throw th;
                                                    }
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    bluetoothGattCharacteristic8 = bluetoothGattCharacteristic7;
                                                }
                                            }
                                        } catch (Throwable th7) {
                                            th = th7;
                                            aVar6 = aVar5;
                                            obj4 = null;
                                            aVar6.u(obj4);
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    Result.Companion companion6 = Result.Companion;
                                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                                    bluetoothGattDescriptor3 = bluetoothGattDescriptor2;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                bluetoothGattDescriptor2 = bluetoothGattDescriptor;
                            }
                            return coroutine_suspended;
                        case 1:
                            int i14 = hVar.I$2;
                            int i15 = hVar.I$1;
                            i7 = hVar.I$0;
                            aVar5 = (gn0.a) hVar.L$5;
                            l0 l0Var3 = (l0) hVar.L$4;
                            h hVar5 = (h) hVar.L$3;
                            ot.f fVar5 = (ot.f) hVar.L$2;
                            bluetoothGattDescriptor5 = (BluetoothGattDescriptor) hVar.L$1;
                            bluetoothGattCharacteristic6 = (BluetoothGattCharacteristic) hVar.L$0;
                            try {
                                ResultKt.throwOnFailure(objL2);
                                i8 = i14;
                                fVar3 = fVar5;
                                hVar4 = hVar5;
                                l0Var2 = l0Var3;
                                i9 = i15;
                                continuation3 = null;
                                iVar = new i(fVar3, continuation3, bluetoothGattDescriptor5);
                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic6);
                                hVar.L$1 = bluetoothGattDescriptor5;
                                hVar.L$2 = fVar3;
                                hVar.L$3 = SpillingKt.nullOutSpilledVariable(hVar4);
                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(l0Var2);
                                hVar.L$5 = aVar5;
                                hVar.I$0 = i7;
                                hVar.I$1 = i9;
                                hVar.I$2 = i8;
                                hVar.I$3 = 0;
                                hVar.label = 2;
                                if (kotlinx.coroutines.i.g(l0Var2, iVar, hVar) != coroutine_suspended) {
                                    aVar6 = aVar5;
                                    i10 = i7;
                                    i11 = i9;
                                    bluetoothGattCharacteristic7 = bluetoothGattCharacteristic6;
                                    bluetoothGattDescriptor3 = bluetoothGattDescriptor5;
                                    fVar4 = fVar3;
                                    i12 = 0;
                                    ym0.g<ot.m> gVarE4 = fVar4.callback.e();
                                    bluetoothGattCharacteristic8 = bluetoothGattCharacteristic7;
                                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic8);
                                    hVar.L$1 = bluetoothGattDescriptor3;
                                    hVar.L$2 = SpillingKt.nullOutSpilledVariable(fVar4);
                                    hVar.L$3 = SpillingKt.nullOutSpilledVariable(hVar4);
                                    hVar.L$4 = SpillingKt.nullOutSpilledVariable(l0Var2);
                                    hVar.L$5 = aVar6;
                                    hVar.I$0 = i10;
                                    hVar.I$1 = i11;
                                    hVar.I$2 = i8;
                                    hVar.I$3 = i12;
                                    hVar.label = 3;
                                    objL = gVarE4.l(hVar);
                                    if (objL != coroutine_suspended) {
                                        bluetoothGattCharacteristic9 = bluetoothGattCharacteristic8;
                                        mVar3 = (ot.m) objL;
                                        if (ot.h.d(mVar3.getStatus(), ot.g.GattSuccess)) {
                                            throw new ot.f.b(mVar3.toString());
                                        }
                                        if (mVar3 instanceof ot.m.OnDescriptorWrite) {
                                            mVar4 = null;
                                        } else {
                                            mVar4 = mVar3;
                                        }
                                        onDescriptorWrite7 = (ot.m.OnDescriptorWrite) mVar4;
                                        if (onDescriptorWrite7 != null) {
                                            throw new ot.l("Unexpected response type " + mVar3.getClass().getSimpleName() + " received");
                                        }
                                        aVar6.u((Object) null);
                                        onDescriptorWrite6 = onDescriptorWrite7;
                                        bluetoothGattCharacteristic3 = bluetoothGattCharacteristic9;
                                        obj = Result.constructor-impl(onDescriptorWrite6);
                                        if (Result.isFailure-impl(obj)) {
                                            obj = null;
                                        }
                                        onDescriptorWrite = (ot.m.OnDescriptorWrite) obj;
                                        if (onDescriptorWrite != null) {
                                            hVarA = ot.h.a(onDescriptorWrite.getStatus());
                                        } else {
                                            hVarA = null;
                                        }
                                        iB = ot.h.b(0);
                                        if (hVarA == null) {
                                            zD = false;
                                        } else {
                                            zD = ot.h.d(hVarA.getValue(), iB);
                                        }
                                        if (!zD) {
                                            fVar = this.connection;
                                            if (fVar != null) {
                                                l0VarB = g1.b();
                                                aVar = fVar.lock;
                                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic3);
                                                hVar.L$1 = bluetoothGattDescriptor3;
                                                hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite);
                                                hVar.L$3 = fVar;
                                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar);
                                                hVar.L$5 = l0VarB;
                                                hVar.L$6 = aVar;
                                                hVar.I$0 = 0;
                                                hVar.I$1 = 0;
                                                hVar.I$2 = 0;
                                                hVar.label = 4;
                                                continuation2 = null;
                                                if (aVar.q((Object) null, hVar) != coroutine_suspended) {
                                                    onDescriptorWrite3 = onDescriptorWrite;
                                                    hVar3 = hVar;
                                                    fVar2 = fVar;
                                                    bluetoothGattCharacteristic4 = bluetoothGattCharacteristic3;
                                                    bluetoothGattDescriptor4 = bluetoothGattDescriptor3;
                                                    i2 = 0;
                                                    i3 = 0;
                                                    l0Var = l0VarB;
                                                    aVar2 = aVar;
                                                    i4 = 0;
                                                    jVar = new j(fVar2, continuation2, bluetoothGattDescriptor4);
                                                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic4);
                                                    hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                    hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite3);
                                                    hVar.L$3 = fVar2;
                                                    hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                    hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                    hVar.L$6 = aVar2;
                                                    hVar.I$0 = i3;
                                                    hVar.I$1 = i2;
                                                    hVar.I$2 = i4;
                                                    hVar.I$3 = 0;
                                                    hVar.label = 5;
                                                    if (kotlinx.coroutines.i.g(l0Var, jVar, hVar) != coroutine_suspended) {
                                                        ot.m.OnDescriptorWrite onDescriptorWrite10 = onDescriptorWrite3;
                                                        aVar4 = aVar2;
                                                        onDescriptorWrite4 = onDescriptorWrite10;
                                                        bluetoothGattCharacteristic5 = bluetoothGattCharacteristic4;
                                                        i5 = i2;
                                                        i6 = 0;
                                                        BluetoothGattCharacteristic bluetoothGattCharacteristic12 = bluetoothGattCharacteristic5;
                                                        ym0.g<ot.m> gVarE5 = fVar2.callback.e();
                                                        hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic12);
                                                        hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                        hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite4);
                                                        hVar.L$3 = SpillingKt.nullOutSpilledVariable(fVar2);
                                                        hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                        hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                        hVar.L$6 = aVar4;
                                                        hVar.I$0 = i3;
                                                        hVar.I$1 = i5;
                                                        hVar.I$2 = i4;
                                                        hVar.I$3 = i6;
                                                        hVar.label = 6;
                                                        objL2 = gVarE5.l(hVar);
                                                        if (objL2 != coroutine_suspended) {
                                                            aVar3 = aVar4;
                                                            mVar = (ot.m) objL2;
                                                            if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                                                throw new ot.f.b(mVar.toString());
                                                            }
                                                            if (mVar instanceof ot.m.OnDescriptorWrite) {
                                                                mVar2 = null;
                                                            } else {
                                                                mVar2 = mVar;
                                                            }
                                                            onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                                            if (onDescriptorWrite2 != null) {
                                                                throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                                            }
                                                            aVar3.u((Object) null);
                                                            hVar2 = null;
                                                            Result.Companion companion7 = Result.Companion;
                                                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                                            obj3 = obj2;
                                                            if (Result.isFailure-impl(obj3)) {
                                                                obj3 = hVar2;
                                                            }
                                                            onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                                            if (onDescriptorWrite5 != null) {
                                                                hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                                            } else {
                                                                hVarA2 = hVar2;
                                                            }
                                                            iB2 = ot.h.b(0);
                                                            if (hVarA2 == null) {
                                                                zD2 = false;
                                                            } else {
                                                                zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                                            }
                                                            if (!zD2) {
                                                                this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                                c();
                                                            }
                                                        }
                                                    }
                                                }
                                            } else {
                                                hVar2 = null;
                                                onDescriptorWrite2 = null;
                                            }
                                            obj2 = Result.constructor-impl(onDescriptorWrite2);
                                            obj3 = obj2;
                                            if (Result.isFailure-impl(obj3)) {
                                                obj3 = hVar2;
                                            }
                                            onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                            if (onDescriptorWrite5 != null) {
                                                hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                            } else {
                                                hVarA2 = hVar2;
                                            }
                                            iB2 = ot.h.b(0);
                                            if (hVarA2 == null) {
                                                zD2 = false;
                                            } else {
                                                zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                            }
                                            if (!zD2) {
                                                this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                c();
                                            }
                                        }
                                        return Unit.INSTANCE;
                                    }
                                }
                            } catch (Throwable th10) {
                                th = th10;
                                bluetoothGattDescriptor2 = bluetoothGattDescriptor5;
                                bluetoothGattCharacteristic3 = bluetoothGattCharacteristic6;
                                Result.Companion companion8 = Result.Companion;
                                obj = Result.constructor-impl(ResultKt.createFailure(th));
                                bluetoothGattDescriptor3 = bluetoothGattDescriptor2;
                            }
                            return coroutine_suspended;
                        case 2:
                            i12 = hVar.I$3;
                            int i16 = hVar.I$2;
                            i11 = hVar.I$1;
                            i10 = hVar.I$0;
                            gn0.a aVar8 = (gn0.a) hVar.L$5;
                            l0Var2 = (l0) hVar.L$4;
                            hVar4 = (h) hVar.L$3;
                            fVar4 = (ot.f) hVar.L$2;
                            bluetoothGattDescriptor3 = (BluetoothGattDescriptor) hVar.L$1;
                            BluetoothGattCharacteristic bluetoothGattCharacteristic13 = (BluetoothGattCharacteristic) hVar.L$0;
                            try {
                                ResultKt.throwOnFailure(objL2);
                                i8 = i16;
                                aVar6 = aVar8;
                                bluetoothGattCharacteristic7 = bluetoothGattCharacteristic13;
                                ym0.g<ot.m> gVarE6 = fVar4.callback.e();
                                bluetoothGattCharacteristic8 = bluetoothGattCharacteristic7;
                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic8);
                                hVar.L$1 = bluetoothGattDescriptor3;
                                hVar.L$2 = SpillingKt.nullOutSpilledVariable(fVar4);
                                hVar.L$3 = SpillingKt.nullOutSpilledVariable(hVar4);
                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(l0Var2);
                                hVar.L$5 = aVar6;
                                hVar.I$0 = i10;
                                hVar.I$1 = i11;
                                hVar.I$2 = i8;
                                hVar.I$3 = i12;
                                hVar.label = 3;
                                objL = gVarE6.l(hVar);
                                if (objL != coroutine_suspended) {
                                    bluetoothGattCharacteristic9 = bluetoothGattCharacteristic8;
                                    mVar3 = (ot.m) objL;
                                    if (ot.h.d(mVar3.getStatus(), ot.g.GattSuccess)) {
                                        throw new ot.f.b(mVar3.toString());
                                    }
                                    if (mVar3 instanceof ot.m.OnDescriptorWrite) {
                                        mVar4 = null;
                                    } else {
                                        mVar4 = mVar3;
                                    }
                                    onDescriptorWrite7 = (ot.m.OnDescriptorWrite) mVar4;
                                    if (onDescriptorWrite7 != null) {
                                        throw new ot.l("Unexpected response type " + mVar3.getClass().getSimpleName() + " received");
                                    }
                                    aVar6.u((Object) null);
                                    onDescriptorWrite6 = onDescriptorWrite7;
                                    bluetoothGattCharacteristic3 = bluetoothGattCharacteristic9;
                                    obj = Result.constructor-impl(onDescriptorWrite6);
                                    if (Result.isFailure-impl(obj)) {
                                        obj = null;
                                    }
                                    onDescriptorWrite = (ot.m.OnDescriptorWrite) obj;
                                    if (onDescriptorWrite != null) {
                                        hVarA = ot.h.a(onDescriptorWrite.getStatus());
                                    } else {
                                        hVarA = null;
                                    }
                                    iB = ot.h.b(0);
                                    if (hVarA == null) {
                                        zD = false;
                                    } else {
                                        zD = ot.h.d(hVarA.getValue(), iB);
                                    }
                                    if (!zD) {
                                        fVar = this.connection;
                                        if (fVar != null) {
                                            l0VarB = g1.b();
                                            aVar = fVar.lock;
                                            hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic3);
                                            hVar.L$1 = bluetoothGattDescriptor3;
                                            hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite);
                                            hVar.L$3 = fVar;
                                            hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar);
                                            hVar.L$5 = l0VarB;
                                            hVar.L$6 = aVar;
                                            hVar.I$0 = 0;
                                            hVar.I$1 = 0;
                                            hVar.I$2 = 0;
                                            hVar.label = 4;
                                            continuation2 = null;
                                            if (aVar.q((Object) null, hVar) != coroutine_suspended) {
                                                onDescriptorWrite3 = onDescriptorWrite;
                                                hVar3 = hVar;
                                                fVar2 = fVar;
                                                bluetoothGattCharacteristic4 = bluetoothGattCharacteristic3;
                                                bluetoothGattDescriptor4 = bluetoothGattDescriptor3;
                                                i2 = 0;
                                                i3 = 0;
                                                l0Var = l0VarB;
                                                aVar2 = aVar;
                                                i4 = 0;
                                                jVar = new j(fVar2, continuation2, bluetoothGattDescriptor4);
                                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic4);
                                                hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite3);
                                                hVar.L$3 = fVar2;
                                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                hVar.L$6 = aVar2;
                                                hVar.I$0 = i3;
                                                hVar.I$1 = i2;
                                                hVar.I$2 = i4;
                                                hVar.I$3 = 0;
                                                hVar.label = 5;
                                                if (kotlinx.coroutines.i.g(l0Var, jVar, hVar) != coroutine_suspended) {
                                                    ot.m.OnDescriptorWrite onDescriptorWrite11 = onDescriptorWrite3;
                                                    aVar4 = aVar2;
                                                    onDescriptorWrite4 = onDescriptorWrite11;
                                                    bluetoothGattCharacteristic5 = bluetoothGattCharacteristic4;
                                                    i5 = i2;
                                                    i6 = 0;
                                                    BluetoothGattCharacteristic bluetoothGattCharacteristic14 = bluetoothGattCharacteristic5;
                                                    ym0.g<ot.m> gVarE7 = fVar2.callback.e();
                                                    hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic14);
                                                    hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                    hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite4);
                                                    hVar.L$3 = SpillingKt.nullOutSpilledVariable(fVar2);
                                                    hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                    hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                    hVar.L$6 = aVar4;
                                                    hVar.I$0 = i3;
                                                    hVar.I$1 = i5;
                                                    hVar.I$2 = i4;
                                                    hVar.I$3 = i6;
                                                    hVar.label = 6;
                                                    objL2 = gVarE7.l(hVar);
                                                    if (objL2 != coroutine_suspended) {
                                                        aVar3 = aVar4;
                                                        mVar = (ot.m) objL2;
                                                        if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                                            throw new ot.f.b(mVar.toString());
                                                        }
                                                        if (mVar instanceof ot.m.OnDescriptorWrite) {
                                                            mVar2 = null;
                                                        } else {
                                                            mVar2 = mVar;
                                                        }
                                                        onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                                        if (onDescriptorWrite2 != null) {
                                                            throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                                        }
                                                        aVar3.u((Object) null);
                                                        hVar2 = null;
                                                        Result.Companion companion9 = Result.Companion;
                                                        obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                                        obj3 = obj2;
                                                        if (Result.isFailure-impl(obj3)) {
                                                            obj3 = hVar2;
                                                        }
                                                        onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                                        if (onDescriptorWrite5 != null) {
                                                            hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                                        } else {
                                                            hVarA2 = hVar2;
                                                        }
                                                        iB2 = ot.h.b(0);
                                                        if (hVarA2 == null) {
                                                            zD2 = false;
                                                        } else {
                                                            zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                                        }
                                                        if (!zD2) {
                                                            this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                            c();
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            hVar2 = null;
                                            onDescriptorWrite2 = null;
                                        }
                                        obj2 = Result.constructor-impl(onDescriptorWrite2);
                                        obj3 = obj2;
                                        if (Result.isFailure-impl(obj3)) {
                                            obj3 = hVar2;
                                        }
                                        onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                        if (onDescriptorWrite5 != null) {
                                            hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                        } else {
                                            hVarA2 = hVar2;
                                        }
                                        iB2 = ot.h.b(0);
                                        if (hVarA2 == null) {
                                            zD2 = false;
                                        } else {
                                            zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                        }
                                        if (!zD2) {
                                            this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                            c();
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th11) {
                                th = th11;
                                aVar6 = aVar8;
                                obj4 = null;
                                aVar6.u(obj4);
                                throw th;
                            }
                        case 3:
                            aVar6 = (gn0.a) hVar.L$5;
                            BluetoothGattDescriptor bluetoothGattDescriptor6 = (BluetoothGattDescriptor) hVar.L$1;
                            bluetoothGattCharacteristic9 = (BluetoothGattCharacteristic) hVar.L$0;
                            try {
                                ResultKt.throwOnFailure(objL2);
                                bluetoothGattDescriptor3 = bluetoothGattDescriptor6;
                                objL = objL2;
                                mVar3 = (ot.m) objL;
                                if (ot.h.d(mVar3.getStatus(), ot.g.GattSuccess)) {
                                    throw new ot.f.b(mVar3.toString());
                                }
                                if (mVar3 instanceof ot.m.OnDescriptorWrite) {
                                    mVar4 = null;
                                } else {
                                    mVar4 = mVar3;
                                }
                                onDescriptorWrite7 = (ot.m.OnDescriptorWrite) mVar4;
                                if (onDescriptorWrite7 != null) {
                                    throw new ot.l("Unexpected response type " + mVar3.getClass().getSimpleName() + " received");
                                }
                                aVar6.u((Object) null);
                                onDescriptorWrite6 = onDescriptorWrite7;
                                bluetoothGattCharacteristic3 = bluetoothGattCharacteristic9;
                                obj = Result.constructor-impl(onDescriptorWrite6);
                                if (Result.isFailure-impl(obj)) {
                                    obj = null;
                                }
                                onDescriptorWrite = (ot.m.OnDescriptorWrite) obj;
                                if (onDescriptorWrite != null) {
                                    hVarA = ot.h.a(onDescriptorWrite.getStatus());
                                } else {
                                    hVarA = null;
                                }
                                iB = ot.h.b(0);
                                if (hVarA == null) {
                                    zD = false;
                                } else {
                                    zD = ot.h.d(hVarA.getValue(), iB);
                                }
                                if (!zD) {
                                    fVar = this.connection;
                                    if (fVar != null) {
                                        l0VarB = g1.b();
                                        aVar = fVar.lock;
                                        hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic3);
                                        hVar.L$1 = bluetoothGattDescriptor3;
                                        hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite);
                                        hVar.L$3 = fVar;
                                        hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar);
                                        hVar.L$5 = l0VarB;
                                        hVar.L$6 = aVar;
                                        hVar.I$0 = 0;
                                        hVar.I$1 = 0;
                                        hVar.I$2 = 0;
                                        hVar.label = 4;
                                        continuation2 = null;
                                        if (aVar.q((Object) null, hVar) != coroutine_suspended) {
                                            onDescriptorWrite3 = onDescriptorWrite;
                                            hVar3 = hVar;
                                            fVar2 = fVar;
                                            bluetoothGattCharacteristic4 = bluetoothGattCharacteristic3;
                                            bluetoothGattDescriptor4 = bluetoothGattDescriptor3;
                                            i2 = 0;
                                            i3 = 0;
                                            l0Var = l0VarB;
                                            aVar2 = aVar;
                                            i4 = 0;
                                            jVar = new j(fVar2, continuation2, bluetoothGattDescriptor4);
                                            hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic4);
                                            hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                            hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite3);
                                            hVar.L$3 = fVar2;
                                            hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                            hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                            hVar.L$6 = aVar2;
                                            hVar.I$0 = i3;
                                            hVar.I$1 = i2;
                                            hVar.I$2 = i4;
                                            hVar.I$3 = 0;
                                            hVar.label = 5;
                                            if (kotlinx.coroutines.i.g(l0Var, jVar, hVar) != coroutine_suspended) {
                                                ot.m.OnDescriptorWrite onDescriptorWrite12 = onDescriptorWrite3;
                                                aVar4 = aVar2;
                                                onDescriptorWrite4 = onDescriptorWrite12;
                                                bluetoothGattCharacteristic5 = bluetoothGattCharacteristic4;
                                                i5 = i2;
                                                i6 = 0;
                                                BluetoothGattCharacteristic bluetoothGattCharacteristic15 = bluetoothGattCharacteristic5;
                                                ym0.g<ot.m> gVarE8 = fVar2.callback.e();
                                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic15);
                                                hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                                hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite4);
                                                hVar.L$3 = SpillingKt.nullOutSpilledVariable(fVar2);
                                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                                hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                                hVar.L$6 = aVar4;
                                                hVar.I$0 = i3;
                                                hVar.I$1 = i5;
                                                hVar.I$2 = i4;
                                                hVar.I$3 = i6;
                                                hVar.label = 6;
                                                objL2 = gVarE8.l(hVar);
                                                if (objL2 != coroutine_suspended) {
                                                    aVar3 = aVar4;
                                                    mVar = (ot.m) objL2;
                                                    if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                                        throw new ot.f.b(mVar.toString());
                                                    }
                                                    if (mVar instanceof ot.m.OnDescriptorWrite) {
                                                        mVar2 = null;
                                                    } else {
                                                        mVar2 = mVar;
                                                    }
                                                    onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                                    if (onDescriptorWrite2 != null) {
                                                        throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                                    }
                                                    aVar3.u((Object) null);
                                                    hVar2 = null;
                                                    Result.Companion companion10 = Result.Companion;
                                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                                    obj3 = obj2;
                                                    if (Result.isFailure-impl(obj3)) {
                                                        obj3 = hVar2;
                                                    }
                                                    onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                                    if (onDescriptorWrite5 != null) {
                                                        hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                                    } else {
                                                        hVarA2 = hVar2;
                                                    }
                                                    iB2 = ot.h.b(0);
                                                    if (hVarA2 == null) {
                                                        zD2 = false;
                                                    } else {
                                                        zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                                    }
                                                    if (!zD2) {
                                                        this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                                        c();
                                                    }
                                                }
                                            }
                                        }
                                        return coroutine_suspended;
                                    }
                                    hVar2 = null;
                                    onDescriptorWrite2 = null;
                                    obj2 = Result.constructor-impl(onDescriptorWrite2);
                                    obj3 = obj2;
                                    if (Result.isFailure-impl(obj3)) {
                                        obj3 = hVar2;
                                    }
                                    onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                    if (onDescriptorWrite5 != null) {
                                        hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                    } else {
                                        hVarA2 = hVar2;
                                    }
                                    iB2 = ot.h.b(0);
                                    if (hVarA2 == null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                    }
                                    if (!zD2) {
                                        this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                        c();
                                    }
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th12) {
                                th = th12;
                                obj4 = null;
                                aVar6.u(obj4);
                                throw th;
                            }
                        case 4:
                            int i17 = hVar.I$2;
                            i2 = hVar.I$1;
                            int i18 = hVar.I$0;
                            aVar2 = (gn0.a) hVar.L$6;
                            l0 l0Var4 = (l0) hVar.L$5;
                            h hVar6 = (h) hVar.L$4;
                            ot.f fVar6 = (ot.f) hVar.L$3;
                            onDescriptorWrite3 = (ot.m.OnDescriptorWrite) hVar.L$2;
                            BluetoothGattDescriptor bluetoothGattDescriptor7 = (BluetoothGattDescriptor) hVar.L$1;
                            BluetoothGattCharacteristic bluetoothGattCharacteristic16 = (BluetoothGattCharacteristic) hVar.L$0;
                            ResultKt.throwOnFailure(objL2);
                            fVar2 = fVar6;
                            bluetoothGattCharacteristic4 = bluetoothGattCharacteristic16;
                            i3 = i18;
                            hVar3 = hVar6;
                            bluetoothGattDescriptor4 = bluetoothGattDescriptor7;
                            continuation2 = null;
                            l0Var = l0Var4;
                            i4 = i17;
                            jVar = new j(fVar2, continuation2, bluetoothGattDescriptor4);
                            hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic4);
                            hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                            hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite3);
                            hVar.L$3 = fVar2;
                            hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                            hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                            hVar.L$6 = aVar2;
                            hVar.I$0 = i3;
                            hVar.I$1 = i2;
                            hVar.I$2 = i4;
                            hVar.I$3 = 0;
                            hVar.label = 5;
                            if (kotlinx.coroutines.i.g(l0Var, jVar, hVar) != coroutine_suspended) {
                                ot.m.OnDescriptorWrite onDescriptorWrite13 = onDescriptorWrite3;
                                aVar4 = aVar2;
                                onDescriptorWrite4 = onDescriptorWrite13;
                                bluetoothGattCharacteristic5 = bluetoothGattCharacteristic4;
                                i5 = i2;
                                i6 = 0;
                                BluetoothGattCharacteristic bluetoothGattCharacteristic17 = bluetoothGattCharacteristic5;
                                ym0.g<ot.m> gVarE9 = fVar2.callback.e();
                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic17);
                                hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite4);
                                hVar.L$3 = SpillingKt.nullOutSpilledVariable(fVar2);
                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                hVar.L$6 = aVar4;
                                hVar.I$0 = i3;
                                hVar.I$1 = i5;
                                hVar.I$2 = i4;
                                hVar.I$3 = i6;
                                hVar.label = 6;
                                objL2 = gVarE9.l(hVar);
                                if (objL2 != coroutine_suspended) {
                                    aVar3 = aVar4;
                                    mVar = (ot.m) objL2;
                                    if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                        throw new ot.f.b(mVar.toString());
                                    }
                                    if (mVar instanceof ot.m.OnDescriptorWrite) {
                                        mVar2 = null;
                                    } else {
                                        mVar2 = mVar;
                                    }
                                    onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                    if (onDescriptorWrite2 != null) {
                                        throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                    }
                                    aVar3.u((Object) null);
                                    hVar2 = null;
                                    obj2 = Result.constructor-impl(onDescriptorWrite2);
                                    obj3 = obj2;
                                    if (Result.isFailure-impl(obj3)) {
                                        obj3 = hVar2;
                                    }
                                    onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                    if (onDescriptorWrite5 != null) {
                                        hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                    } else {
                                        hVarA2 = hVar2;
                                    }
                                    iB2 = ot.h.b(0);
                                    if (hVarA2 == null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                    }
                                    if (!zD2) {
                                        this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                        c();
                                    }
                                    return Unit.INSTANCE;
                                    Result.Companion companion11 = Result.Companion;
                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                    obj3 = obj2;
                                    if (Result.isFailure-impl(obj3)) {
                                        obj3 = hVar2;
                                    }
                                    onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                    if (onDescriptorWrite5 != null) {
                                        hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                    } else {
                                        hVarA2 = hVar2;
                                    }
                                    iB2 = ot.h.b(0);
                                    if (hVarA2 == null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                    }
                                    if (!zD2) {
                                        this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                        c();
                                    }
                                    return Unit.INSTANCE;
                                }
                            }
                            return coroutine_suspended;
                        case 5:
                            i6 = hVar.I$3;
                            i4 = hVar.I$2;
                            i5 = hVar.I$1;
                            i3 = hVar.I$0;
                            aVar4 = (gn0.a) hVar.L$6;
                            l0Var = (l0) hVar.L$5;
                            hVar3 = (h) hVar.L$4;
                            fVar2 = (ot.f) hVar.L$3;
                            onDescriptorWrite4 = (ot.m.OnDescriptorWrite) hVar.L$2;
                            bluetoothGattDescriptor4 = (BluetoothGattDescriptor) hVar.L$1;
                            bluetoothGattCharacteristic5 = (BluetoothGattCharacteristic) hVar.L$0;
                            try {
                                ResultKt.throwOnFailure(objL2);
                                BluetoothGattCharacteristic bluetoothGattCharacteristic18 = bluetoothGattCharacteristic5;
                                ym0.g<ot.m> gVarE10 = fVar2.callback.e();
                                hVar.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic18);
                                hVar.L$1 = SpillingKt.nullOutSpilledVariable(bluetoothGattDescriptor4);
                                hVar.L$2 = SpillingKt.nullOutSpilledVariable(onDescriptorWrite4);
                                hVar.L$3 = SpillingKt.nullOutSpilledVariable(fVar2);
                                hVar.L$4 = SpillingKt.nullOutSpilledVariable(hVar3);
                                hVar.L$5 = SpillingKt.nullOutSpilledVariable(l0Var);
                                hVar.L$6 = aVar4;
                                hVar.I$0 = i3;
                                hVar.I$1 = i5;
                                hVar.I$2 = i4;
                                hVar.I$3 = i6;
                                hVar.label = 6;
                                objL2 = gVarE10.l(hVar);
                                if (objL2 != coroutine_suspended) {
                                    aVar3 = aVar4;
                                    mVar = (ot.m) objL2;
                                    if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                        throw new ot.f.b(mVar.toString());
                                    }
                                    if (mVar instanceof ot.m.OnDescriptorWrite) {
                                        mVar2 = null;
                                    } else {
                                        mVar2 = mVar;
                                    }
                                    onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                    if (onDescriptorWrite2 != null) {
                                        throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                    }
                                    aVar3.u((Object) null);
                                    hVar2 = null;
                                    obj2 = Result.constructor-impl(onDescriptorWrite2);
                                    obj3 = obj2;
                                    if (Result.isFailure-impl(obj3)) {
                                        obj3 = hVar2;
                                    }
                                    onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                    if (onDescriptorWrite5 != null) {
                                        hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                    } else {
                                        hVarA2 = hVar2;
                                    }
                                    iB2 = ot.h.b(0);
                                    if (hVarA2 == null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                    }
                                    if (!zD2) {
                                        this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                        c();
                                    }
                                    return Unit.INSTANCE;
                                    Result.Companion companion12 = Result.Companion;
                                    obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                                    obj3 = obj2;
                                    if (Result.isFailure-impl(obj3)) {
                                        obj3 = hVar2;
                                    }
                                    onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                    if (onDescriptorWrite5 != null) {
                                        hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                    } else {
                                        hVarA2 = hVar2;
                                    }
                                    iB2 = ot.h.b(0);
                                    if (hVarA2 == null) {
                                        zD2 = false;
                                    } else {
                                        zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                    }
                                    if (!zD2) {
                                        this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                        c();
                                    }
                                    return Unit.INSTANCE;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th13) {
                                th = th13;
                                aVar3 = aVar4;
                                aVar3.u((Object) null);
                                throw th;
                            }
                        case 6:
                            aVar3 = (gn0.a) hVar.L$6;
                            try {
                                ResultKt.throwOnFailure(objL2);
                                mVar = (ot.m) objL2;
                                if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                    throw new ot.f.b(mVar.toString());
                                }
                                if (mVar instanceof ot.m.OnDescriptorWrite) {
                                    mVar2 = null;
                                } else {
                                    mVar2 = mVar;
                                }
                                onDescriptorWrite2 = (ot.m.OnDescriptorWrite) mVar2;
                                if (onDescriptorWrite2 != null) {
                                    throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                                }
                                aVar3.u((Object) null);
                                hVar2 = null;
                                obj2 = Result.constructor-impl(onDescriptorWrite2);
                                obj3 = obj2;
                                if (Result.isFailure-impl(obj3)) {
                                    obj3 = hVar2;
                                }
                                onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                if (onDescriptorWrite5 != null) {
                                    hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                } else {
                                    hVarA2 = hVar2;
                                }
                                iB2 = ot.h.b(0);
                                if (hVarA2 == null) {
                                    zD2 = false;
                                } else {
                                    zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                }
                                if (!zD2) {
                                    this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                    c();
                                }
                                return Unit.INSTANCE;
                                obj3 = obj2;
                                if (Result.isFailure-impl(obj3)) {
                                    obj3 = hVar2;
                                }
                                onDescriptorWrite5 = (ot.m.OnDescriptorWrite) obj3;
                                if (onDescriptorWrite5 != null) {
                                    hVarA2 = ot.h.a(onDescriptorWrite5.getStatus());
                                } else {
                                    hVarA2 = hVar2;
                                }
                                iB2 = ot.h.b(0);
                                if (hVarA2 == null) {
                                    zD2 = false;
                                } else {
                                    zD2 = ot.h.d(hVarA2.getValue(), iB2);
                                }
                                if (!zD2) {
                                    this.logger.a(new pt.b.CharacteristicNotificationEvent("Error setting the characteristic notifications"));
                                    c();
                                }
                                return Unit.INSTANCE;
                            } catch (Throwable th14) {
                                th = th14;
                                aVar3.u((Object) null);
                                throw th;
                            }
                            Result.Companion companion13 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                        default:
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } catch (Throwable th15) {
                    th = th15;
                    bluetoothGattCharacteristic3 = bluetoothGattCharacteristic2;
                }
            } catch (Throwable th16) {
                th = th16;
            }
        } catch (Throwable th17) {
            th = th17;
            hVar2 = null;
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public Object f(@NotNull Continuation<? super Boolean> continuation) {
        Object systemService = this.context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        return Boxing.boxBoolean(((BluetoothManager) systemService).getAdapter().getBondedDevices().contains(this.device));
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public Object g(@NotNull Continuation<? super Boolean> continuation) {
        Object systemService = this.context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothManager bluetoothManager = (BluetoothManager) systemService;
        bluetoothManager.getAdapter().getBondedDevices().contains(this.device);
        return Boxing.boxBoolean(bluetoothManager.getConnectionState(this.device, 7) == 2);
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @NotNull
    public StateFlow<ot.a> getState() {
        return this.state;
    }

    /* JADX WARN: Code duplicated, block: B:44:0x015a  */
    /* JADX WARN: Code duplicated, block: B:47:0x016b A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:45:0x015b, B:47:0x016b, B:51:0x0172, B:58:0x017f, B:59:0x01a2, B:62:0x01a6, B:63:0x01af), top: B:94:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x016f  */
    /* JADX WARN: Code duplicated, block: B:50:0x0171  */
    /* JADX WARN: Code duplicated, block: B:53:0x0176  */
    /* JADX WARN: Code duplicated, block: B:58:0x017f A[Catch: all -> 0x01a3, TRY_ENTER, TryCatch #2 {all -> 0x01a3, blocks: (B:45:0x015b, B:47:0x016b, B:51:0x0172, B:58:0x017f, B:59:0x01a2, B:62:0x01a6, B:63:0x01af), top: B:94:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:62:0x01a6 A[Catch: all -> 0x01a3, TryCatch #2 {all -> 0x01a3, blocks: (B:45:0x015b, B:47:0x016b, B:51:0x0172, B:58:0x017f, B:59:0x01a2, B:62:0x01a6, B:63:0x01af), top: B:94:0x015b }] */
    /* JADX WARN: Code duplicated, block: B:72:0x01bd A[Catch: all -> 0x01b7, TryCatch #3 {all -> 0x01b7, blocks: (B:72:0x01bd, B:74:0x01c7, B:78:0x01d7, B:77:0x01cf, B:66:0x01b3, B:67:0x01b6), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:77:0x01cf A[Catch: all -> 0x01b7, TryCatch #3 {all -> 0x01b7, blocks: (B:72:0x01bd, B:74:0x01c7, B:78:0x01d7, B:77:0x01cf, B:66:0x01b3, B:67:0x01b6), top: B:95:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:83:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:84:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01f7  */
    /* JADX WARN: Instruction removed from duplicated block: B:58:0x017f, please report this as an issue */
    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public Object h(@NotNull BluetoothGattCharacteristic bluetoothGattCharacteristic, @NotNull byte[] bArr, @NotNull Continuation<? super Boolean> continuation) {
        C0061k c0061k;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        ot.h hVar;
        ot.m.OnCharacteristicWrite onCharacteristicWrite;
        gn0.a aVar;
        ot.f fVar;
        C0061k c0061k2;
        int i2;
        int i3;
        BluetoothGattCharacteristic bluetoothGattCharacteristic2;
        byte[] bArr2;
        l0 l0Var;
        int i4;
        int i5;
        int i6;
        int i7;
        gn0.a aVar2;
        C0061k c0061k3;
        Object obj5;
        ot.h hVarA;
        int iB;
        boolean zD;
        ot.m mVar;
        ot.m mVar2;
        if (continuation instanceof C0061k) {
            C0061k c0061k4 = (C0061k) continuation;
            int i8 = c0061k4.label;
            if ((i8 & Integer.MIN_VALUE) != 0) {
                c0061k4.label = i8 - Integer.MIN_VALUE;
                c0061k = c0061k4;
            } else {
                c0061k = new C0061k(continuation);
            }
        } else {
            c0061k = new C0061k(continuation);
        }
        Object objL = c0061k.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i9 = c0061k.label;
        Object objNullOutSpilledVariable = null;
        try {
            try {
                try {
                    if (i9 == 0) {
                        ResultKt.throwOnFailure(objL);
                        Result.Companion companion = Result.Companion;
                        ot.f fVar2 = this.connection;
                        if (fVar2 != null) {
                            l0 l0VarB = g1.b();
                            aVar = fVar2.lock;
                            c0061k.L$0 = bluetoothGattCharacteristic;
                            c0061k.L$1 = bArr;
                            c0061k.L$2 = fVar2;
                            c0061k.L$3 = SpillingKt.nullOutSpilledVariable(c0061k);
                            c0061k.L$4 = l0VarB;
                            c0061k.L$5 = aVar;
                            c0061k.I$0 = 0;
                            c0061k.I$1 = 0;
                            c0061k.I$2 = 0;
                            c0061k.label = 1;
                            if (aVar.q((Object) null, c0061k) != coroutine_suspended) {
                                fVar = fVar2;
                                c0061k2 = c0061k;
                                i2 = 0;
                                i3 = 0;
                                bluetoothGattCharacteristic2 = bluetoothGattCharacteristic;
                                bArr2 = bArr;
                                l0Var = l0VarB;
                                i4 = 0;
                            }
                            return coroutine_suspended;
                        }
                        hVar = null;
                        onCharacteristicWrite = null;
                        if (onCharacteristicWrite != null) {
                            hVarA = ot.h.a(onCharacteristicWrite.getStatus());
                        } else {
                            hVarA = hVar;
                        }
                        iB = ot.h.b(0);
                        if (hVarA == null) {
                            zD = false;
                        } else {
                            zD = ot.h.d(hVarA.getValue(), iB);
                        }
                        obj2 = Result.constructor-impl(Boxing.boxBoolean(zD));
                        obj3 = hVar;
                        if (Result.isFailure-impl(obj2)) {
                            obj4 = obj3;
                        } else {
                            obj4 = obj2;
                        }
                        Boolean bool = (Boolean) obj4;
                        return Boxing.boxBoolean(bool != null ? bool.booleanValue() : false);
                    }
                    if (i9 != 1) {
                        if (i9 == 2) {
                            i7 = c0061k.I$3;
                            int i10 = c0061k.I$2;
                            i5 = c0061k.I$1;
                            i3 = c0061k.I$0;
                            gn0.a aVar3 = (gn0.a) c0061k.L$5;
                            l0Var = (l0) c0061k.L$4;
                            C0061k c0061k5 = (C0061k) c0061k.L$3;
                            fVar = (ot.f) c0061k.L$2;
                            bArr2 = (byte[]) c0061k.L$1;
                            bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) c0061k.L$0;
                            try {
                                ResultKt.throwOnFailure(objL);
                                i6 = i10;
                                aVar = aVar3;
                                c0061k3 = c0061k5;
                                ym0.g<ot.m> gVarE = fVar.callback.e();
                                c0061k.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic2);
                                c0061k.L$1 = SpillingKt.nullOutSpilledVariable(bArr2);
                                c0061k.L$2 = SpillingKt.nullOutSpilledVariable(fVar);
                                c0061k.L$3 = SpillingKt.nullOutSpilledVariable(c0061k3);
                                c0061k.L$4 = SpillingKt.nullOutSpilledVariable(l0Var);
                                c0061k.L$5 = aVar;
                                c0061k.I$0 = i3;
                                c0061k.I$1 = i5;
                                c0061k.I$2 = i6;
                                c0061k.I$3 = i7;
                                c0061k.label = 3;
                                objL = gVarE.l(c0061k);
                                if (objL != coroutine_suspended) {
                                    aVar2 = aVar;
                                }
                                return coroutine_suspended;
                            } catch (Throwable th) {
                                th = th;
                                obj5 = null;
                                aVar2 = aVar3;
                            }
                        } else {
                            if (i9 != 3) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            aVar2 = (gn0.a) c0061k.L$5;
                            try {
                                ResultKt.throwOnFailure(objL);
                            } catch (Throwable th2) {
                                th = th2;
                                obj5 = null;
                            }
                        }
                        aVar2.u(obj5);
                        throw th;
                    }
                    i2 = c0061k.I$2;
                    int i11 = c0061k.I$1;
                    i3 = c0061k.I$0;
                    gn0.a aVar4 = (gn0.a) c0061k.L$5;
                    l0Var = (l0) c0061k.L$4;
                    C0061k c0061k6 = (C0061k) c0061k.L$3;
                    fVar = (ot.f) c0061k.L$2;
                    bArr2 = (byte[]) c0061k.L$1;
                    bluetoothGattCharacteristic2 = (BluetoothGattCharacteristic) c0061k.L$0;
                    ResultKt.throwOnFailure(objL);
                    i4 = i11;
                    aVar = aVar4;
                    c0061k2 = c0061k6;
                    try {
                        mVar = (ot.m) objL;
                        if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                            throw new ot.f.b(mVar.toString());
                        }
                        if (mVar instanceof ot.m.OnCharacteristicWrite) {
                            mVar2 = mVar;
                        } else {
                            mVar2 = null;
                        }
                        onCharacteristicWrite = (ot.m.OnCharacteristicWrite) mVar2;
                        if (onCharacteristicWrite != null) {
                            throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                        }
                        try {
                            aVar2.u((Object) null);
                            hVar = null;
                            if (onCharacteristicWrite != null) {
                                hVarA = ot.h.a(onCharacteristicWrite.getStatus());
                            } else {
                                hVarA = hVar;
                            }
                            iB = ot.h.b(0);
                            if (hVarA == null) {
                                zD = false;
                            } else {
                                zD = ot.h.d(hVarA.getValue(), iB);
                            }
                            obj2 = Result.constructor-impl(Boxing.boxBoolean(zD));
                            obj3 = hVar;
                        } catch (Throwable th3) {
                            th = th3;
                            obj = null;
                            Result.Companion companion2 = Result.Companion;
                            obj2 = Result.constructor-impl(ResultKt.createFailure(th));
                            obj3 = obj;
                        }
                        if (Result.isFailure-impl(obj2)) {
                            obj4 = obj3;
                        } else {
                            obj4 = obj2;
                        }
                        Boolean bool2 = (Boolean) obj4;
                        return Boxing.boxBoolean(bool2 != null ? bool2.booleanValue() : false);
                    } catch (Throwable th4) {
                        th = th4;
                        obj5 = null;
                        aVar2.u(obj5);
                        throw th;
                    }
                    l lVar = new l(fVar, null, bluetoothGattCharacteristic2, bArr2);
                    c0061k.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic2);
                    c0061k.L$1 = SpillingKt.nullOutSpilledVariable(bArr2);
                    c0061k.L$2 = fVar;
                    c0061k.L$3 = SpillingKt.nullOutSpilledVariable(c0061k2);
                    objNullOutSpilledVariable = SpillingKt.nullOutSpilledVariable(l0Var);
                    c0061k.L$4 = objNullOutSpilledVariable;
                    c0061k.L$5 = aVar;
                    c0061k.I$0 = i3;
                    c0061k.I$1 = i4;
                    c0061k.I$2 = i2;
                    c0061k.I$3 = 0;
                    c0061k.label = 2;
                    if (kotlinx.coroutines.i.g(l0Var, lVar, c0061k) != coroutine_suspended) {
                        i5 = i4;
                        i6 = i2;
                        i7 = 0;
                        c0061k3 = c0061k2;
                        ym0.g<ot.m> gVarE2 = fVar.callback.e();
                        c0061k.L$0 = SpillingKt.nullOutSpilledVariable(bluetoothGattCharacteristic2);
                        c0061k.L$1 = SpillingKt.nullOutSpilledVariable(bArr2);
                        c0061k.L$2 = SpillingKt.nullOutSpilledVariable(fVar);
                        c0061k.L$3 = SpillingKt.nullOutSpilledVariable(c0061k3);
                        c0061k.L$4 = SpillingKt.nullOutSpilledVariable(l0Var);
                        c0061k.L$5 = aVar;
                        c0061k.I$0 = i3;
                        c0061k.I$1 = i5;
                        c0061k.I$2 = i6;
                        c0061k.I$3 = i7;
                        c0061k.label = 3;
                        objL = gVarE2.l(c0061k);
                        if (objL != coroutine_suspended) {
                            aVar2 = aVar;
                            mVar = (ot.m) objL;
                            if (ot.h.d(mVar.getStatus(), ot.g.GattSuccess)) {
                                throw new ot.f.b(mVar.toString());
                            }
                            if (mVar instanceof ot.m.OnCharacteristicWrite) {
                                mVar2 = null;
                            } else {
                                mVar2 = mVar;
                            }
                            onCharacteristicWrite = (ot.m.OnCharacteristicWrite) mVar2;
                            if (onCharacteristicWrite != null) {
                                throw new ot.l("Unexpected response type " + mVar.getClass().getSimpleName() + " received");
                            }
                            aVar2.u((Object) null);
                            hVar = null;
                            if (onCharacteristicWrite != null) {
                                hVarA = ot.h.a(onCharacteristicWrite.getStatus());
                            } else {
                                hVarA = hVar;
                            }
                            iB = ot.h.b(0);
                            if (hVarA == null) {
                                zD = false;
                            } else {
                                zD = ot.h.d(hVarA.getValue(), iB);
                            }
                            obj2 = Result.constructor-impl(Boxing.boxBoolean(zD));
                            obj3 = hVar;
                            if (Result.isFailure-impl(obj2)) {
                                obj4 = obj3;
                            } else {
                                obj4 = obj2;
                            }
                            Boolean bool3 = (Boolean) obj4;
                            return Boxing.boxBoolean(bool3 != null ? bool3.booleanValue() : false);
                        }
                    }
                    return coroutine_suspended;
                } catch (Throwable th5) {
                    th = th5;
                    aVar2 = aVar;
                    obj5 = null;
                    aVar2.u(obj5);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                obj = c0061k;
            }
        } catch (Throwable th7) {
            th = th7;
            obj = objNullOutSpilledVariable;
        }
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @NotNull
    public h0<m> i() {
        return this.bondState;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @NotNull
    public zm0.i<OnCharacteristicChanged> j() {
        return this.callback.d();
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @NotNull
    /* JADX INFO: renamed from: k, reason: from getter */
    public String getDeviceAddress() {
        return this.deviceAddress;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v4, types: [android.bluetooth.BluetoothGatt] */
    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public <T> Object l(@NotNull Function1<? super Continuation<? super T>, ? extends Object> function1, @NotNull Continuation<? super T> continuation) {
        d dVar;
        if (continuation instanceof d) {
            dVar = (d) continuation;
            int i2 = dVar.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                dVar.label = i2 - Integer.MIN_VALUE;
            } else {
                dVar = new d(continuation);
            }
        } else {
            dVar = new d(continuation);
        }
        Object objInvoke = dVar.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = dVar.label;
        try {
            if (i3 == 0) {
                ResultKt.throwOnFailure(objInvoke);
                BluetoothGatt bluetoothGatt = this.bluetoothGatt;
                if (bluetoothGatt != null) {
                    Boxing.boxBoolean(bluetoothGatt.requestConnectionPriority(1));
                }
                dVar.L$0 = SpillingKt.nullOutSpilledVariable(function1);
                dVar.label = 1;
                objInvoke = function1.invoke(dVar);
                if (objInvoke == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(objInvoke);
            }
            this = this.bluetoothGatt;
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

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public Object m(@NotNull Continuation<? super Unit> continuation) {
        try {
            c();
        } catch (Exception unused) {
        }
        return Unit.INSTANCE;
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.h
    @Nullable
    public BluetoothGattCharacteristic n(@NotNull UUID serverUuid, @NotNull UUID charaUuid) {
        BluetoothGattService service;
        Intrinsics.checkNotNullParameter(serverUuid, "serverUuid");
        Intrinsics.checkNotNullParameter(charaUuid, "charaUuid");
        BluetoothGatt bluetoothGatt = this.bluetoothGatt;
        if (bluetoothGatt == null || (service = bluetoothGatt.getService(serverUuid)) == null) {
            return null;
        }
        return service.getCharacteristic(charaUuid);
    }
}
