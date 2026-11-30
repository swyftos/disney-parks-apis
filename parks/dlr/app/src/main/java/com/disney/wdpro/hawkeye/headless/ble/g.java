package com.disney.wdpro.hawkeye.headless.ble;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.os.Build;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.q0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import ym0.t;
import ym0.v;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\tR\u0016\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR \u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000f0\u000e0\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R \u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/g;", "Lcom/disney/wdpro/hawkeye/headless/ble/e;", "Lpt/c;", "bleLogger", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "permissionsAndFeaturesChecker", "<init>", "(Lpt/c;Lcom/disney/wdpro/hawkeye/headless/ble/n;)V", "Lpt/c;", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "Landroid/bluetooth/BluetoothAdapter;", "bluetoothAdapter", "Landroid/bluetooth/BluetoothAdapter;", "Lwt/a;", "Lzm0/i;", "Lcom/disney/wdpro/hawkeye/headless/ble/a;", "a", "()Lwt/a;", "advertisements", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothDevice;", "b", "bondedDevices", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SuppressLint({"MissingPermission"})
@SourceDebugExtension({"SMAP\nBleScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BleScanner.kt\ncom/disney/wdpro/hawkeye/headless/ble/BleScannerImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n774#2:124\n865#2,2:125\n*S KotlinDebug\n*F\n+ 1 BleScanner.kt\ncom/disney/wdpro/hawkeye/headless/ble/BleScannerImpl\n*L\n100#1:124\n100#1:125,2\n*E\n"})
public final class g implements e {

    @NotNull
    private final pt.c bleLogger;

    @Nullable
    private final BluetoothAdapter bluetoothAdapter;

    @NotNull
    private final n permissionsAndFeaturesChecker;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lym0/v;", "Lcom/disney/wdpro/hawkeye/headless/ble/a;", StringUtils.EMPTY, "<anonymous>", "(Lym0/v;)V"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BleScannerImpl$advertisements$1", f = "BleScanner.kt", i = {0, 0}, l = {84}, m = "invokeSuspend", n = {"$this$callbackFlow", "callback"}, s = {"L$0", "L$1"}, v = 1)
    static final class a extends SuspendLambda implements Function2<v<? super Advertisement>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.g$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\u000e\u001a\u00020\u00042\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"com/disney/wdpro/hawkeye/headless/ble/g$a$a", "Landroid/bluetooth/le/ScanCallback;", StringUtils.EMPTY, "errorCode", StringUtils.EMPTY, "onScanFailed", "(I)V", "callbackType", "Landroid/bluetooth/le/ScanResult;", "result", "onScanResult", "(ILandroid/bluetooth/le/ScanResult;)V", StringUtils.EMPTY, "results", "onBatchScanResults", "(Ljava/util/List;)V", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nBleScanner.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BleScanner.kt\ncom/disney/wdpro/hawkeye/headless/ble/BleScannerImpl$advertisements$1$callback$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n1869#2,2:124\n*S KotlinDebug\n*F\n+ 1 BleScanner.kt\ncom/disney/wdpro/hawkeye/headless/ble/BleScannerImpl$advertisements$1$callback$1\n*L\n73#1:124,2\n*E\n"})
        public static final class C0059a extends ScanCallback {
            final /* synthetic */ v<Advertisement> $$this$callbackFlow;
            final /* synthetic */ g this$0;

            /* JADX WARN: Multi-variable type inference failed */
            C0059a(g gVar, v<? super Advertisement> vVar) {
                this.this$0 = gVar;
                this.$$this$callbackFlow = vVar;
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(List<ScanResult> results) {
                Object obj;
                Intrinsics.checkNotNullParameter(results, "results");
                v<Advertisement> vVar = this.$$this$callbackFlow;
                try {
                    Result.Companion companion = Result.Companion;
                    Iterator<T> it = results.iterator();
                    while (it.hasNext()) {
                        ym0.m.b(vVar, new Advertisement((ScanResult) it.next()));
                    }
                    obj = Result.constructor-impl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                g gVar = this.this$0;
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    gVar.bleLogger.a(new pt.b.ScanFailedEvent(new Exception(th2)));
                }
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int errorCode) {
                this.this$0.bleLogger.a(new pt.b.ScanFailedEvent(new Exception("Scan Failed Error Code : " + errorCode)));
                q0.c(this.$$this$callbackFlow, "Bluetooth scan failed", new Exception(StringUtils.EMPTY));
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int callbackType, ScanResult result) {
                Object obj;
                Intrinsics.checkNotNullParameter(result, "result");
                v<Advertisement> vVar = this.$$this$callbackFlow;
                try {
                    Result.Companion companion = Result.Companion;
                    obj = Result.constructor-impl(ym0.k.b(ym0.m.b(vVar, new Advertisement(result))));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.Companion;
                    obj = Result.constructor-impl(ResultKt.createFailure(th));
                }
                g gVar = this.this$0;
                Throwable th2 = Result.exceptionOrNull-impl(obj);
                if (th2 != null) {
                    gVar.bleLogger.a(new pt.b.ScanFailedEvent(new Exception(th2)));
                }
            }
        }

        a(Continuation<? super a> continuation) {
            super(2, continuation);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit c(g gVar, C0059a c0059a) {
            gVar.bluetoothAdapter.getBluetoothLeScanner().stopScan(c0059a);
            return Unit.INSTANCE;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = g.this.new a(continuation);
            aVar.L$0 = obj;
            return aVar;
        }

        public final Object invokeSuspend(Object obj) {
            v vVar = (v) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                final C0059a c0059a = new C0059a(g.this, vVar);
                BluetoothAdapter bluetoothAdapter = g.this.bluetoothAdapter;
                if (bluetoothAdapter == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                bluetoothAdapter.getBluetoothLeScanner().startScan(c0059a);
                final g gVar = g.this;
                Function0 function0 = new Function0() { // from class: com.disney.wdpro.hawkeye.headless.ble.f
                    public final Object invoke() {
                        return g.a.c(gVar, c0059a);
                    }
                };
                this.L$0 = SpillingKt.nullOutSpilledVariable(vVar);
                this.L$1 = SpillingKt.nullOutSpilledVariable(c0059a);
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

        public final Object invoke(v<? super Advertisement> vVar, Continuation<? super Unit> continuation) {
            return create(vVar, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public g(@NotNull pt.c cVar, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(cVar, "bleLogger");
        Intrinsics.checkNotNullParameter(nVar, "permissionsAndFeaturesChecker");
        this.bleLogger = cVar;
        this.permissionsAndFeaturesChecker = nVar;
        this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.e
    @NotNull
    public wt.a<zm0.i<Advertisement>> a() throws NoWhenBranchMatchedException {
        wt.a<Unit> aVarA = this.permissionsAndFeaturesChecker.a();
        if (aVarA instanceof wt.a.Success) {
            return new wt.a.Success(zm0.k.f(new a(null)));
        }
        if (aVarA instanceof wt.a.Failure) {
            return aVarA;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.e
    @NotNull
    public wt.a<Set<BluetoothDevice>> b() throws NoWhenBranchMatchedException {
        try {
            wt.a<Unit> aVarA = this.permissionsAndFeaturesChecker.a();
            if (!(aVarA instanceof wt.a.Success)) {
                if (aVarA instanceof wt.a.Failure) {
                    return aVarA;
                }
                throw new NoWhenBranchMatchedException();
            }
            BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
            if (bluetoothAdapter == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Set<BluetoothDevice> bondedDevices = bluetoothAdapter.getBondedDevices();
            if (bondedDevices != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : bondedDevices) {
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                    if (bluetoothDevice.getName() == null) {
                        this.bleLogger.a(new pt.b.UnknownBleFailureEvent(new IllegalStateException("Bluetooth device with no name detected.Device OS Version: " + Build.VERSION.SDK_INT + StringUtils.SPACE)));
                    }
                    if (bluetoothDevice.getName() != null) {
                        arrayList.add(obj);
                    }
                }
                Set set = CollectionsKt.toSet(arrayList);
                if (set != null) {
                    return new wt.a.Success(set);
                }
            }
            throw new NullPointerException("An error happened while getting bonded devices");
        } catch (Exception e) {
            return new wt.a.Failure(e);
        }
    }
}
