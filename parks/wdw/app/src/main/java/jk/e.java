package jk;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanRecord;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.os.ParcelUuid;
import android.util.SparseArray;
import com.couchbase.lite.internal.core.C4Constants;
import com.disney.dpep_database.util.objects.MethodChannelParams;
import com.disney.id.android.uxproxy.UXProxyConstants;
import com.newrelic.agent.android.instrumentation.Instrumented;
import com.newrelic.agent.android.instrumentation.LogInstrumentation;
import io.flutter.plugin.common.EventChannel;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.l0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.q0;
import kotlinx.coroutines.r0;
import lk.ScanFailure;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes32.dex */
@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\b\u0007*\u0001O\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b\u0012\b\b\u0002\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0015\u001a\u00020\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J-\u0010\u0017\u001a\u00020\n2\u0010\b\u0002\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0003¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001a\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ/\u0010\"\u001a\u001e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u00010\u001fj\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u0001`!*\u00020\u001eH\u0002¢\u0006\u0004\b\"\u0010#J\u0015\u0010$\u001a\u0004\u0018\u00010 *\u00020\u001eH\u0003¢\u0006\u0004\b$\u0010%J\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020\u001eH\u0003¢\u0006\u0004\b'\u0010(J)\u0010)\u001a\u00020\u00052\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b)\u0010*J\r\u0010+\u001a\u00020\u0005¢\u0006\u0004\b+\u0010\u001cJ\r\u0010,\u001a\u00020\n¢\u0006\u0004\b,\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00100R \u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108R\u0016\u0010<\u001a\u00020\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010@\u001a\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010D\u001a\u00020A8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR \u0010H\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u001e0E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001e\u0010K\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010MR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0011\u0010T\u001a\u00020\u00058F¢\u0006\u0006\u001a\u0004\bS\u0010\u001c¨\u0006U"}, d2 = {"Ljk/e;", C4Constants.LogDomain.DEFAULT, "Landroid/bluetooth/BluetoothAdapter;", "bluetoothAdapter", "Lkotlin/Function0;", C4Constants.LogDomain.DEFAULT, "hasScanPermission", "hasConnectPermission", "Lkotlin/Function1;", "Llk/a;", C4Constants.LogDomain.DEFAULT, "onScanFailure", C4Constants.LogDomain.DEFAULT, "scanPeriod", "<init>", "(Landroid/bluetooth/BluetoothAdapter;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;J)V", C4Constants.LogDomain.DEFAULT, "Landroid/bluetooth/le/ScanFilter;", MethodChannelParams.FILTERS, "Landroid/bluetooth/le/ScanSettings;", "settings", "w", "(Ljava/util/List;Landroid/bluetooth/le/ScanSettings;)V", "x", "y", "()V", "s", "n", "()Z", "o", "Landroid/bluetooth/le/ScanResult;", "Ljava/util/HashMap;", C4Constants.LogDomain.DEFAULT, "Lkotlin/collections/HashMap;", "A", "(Landroid/bluetooth/le/ScanResult;)Ljava/util/HashMap;", "q", "(Landroid/bluetooth/le/ScanResult;)Ljava/lang/String;", C4Constants.LogDomain.DEFAULT, "r", "(Landroid/bluetooth/le/ScanResult;)Ljava/lang/Integer;", "u", "(Ljava/util/List;Landroid/bluetooth/le/ScanSettings;)Z", "z", "t", "a", "Landroid/bluetooth/BluetoothAdapter;", "b", "Lkotlin/jvm/functions/Function0;", "c", "d", "Lkotlin/jvm/functions/Function1;", "e", "J", "Landroid/bluetooth/le/BluetoothLeScanner;", "f", "Landroid/bluetooth/le/BluetoothLeScanner;", "bluetoothLeScanner", "g", "Z", "scanning", "Lkotlinx/coroutines/p0;", "h", "Lkotlinx/coroutines/p0;", "scope", "Ljava/util/concurrent/atomic/AtomicBoolean;", "i", "Ljava/util/concurrent/atomic/AtomicBoolean;", "connectPermissionFailureEmitted", "Ljava/util/concurrent/ConcurrentHashMap;", "j", "Ljava/util/concurrent/ConcurrentHashMap;", "scanResultsMap", "k", "Ljava/util/List;", "lastScanFilters", "l", "Landroid/bluetooth/le/ScanSettings;", "lastScanSettings", "jk/e$a", "m", "Ljk/e$a;", "leScanCallback", "p", "isScanning", "chassis_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
@Instrumented
@SourceDebugExtension({"SMAP\nChassisBleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChassisBleManager.kt\ncom/disney/chassis_permissions/ChassisBleManager\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,279:1\n1#2:280\n*E\n"})
public final class e {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final BluetoothAdapter bluetoothAdapter;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Function0<Boolean> hasScanPermission;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final Function0<Boolean> hasConnectPermission;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Function1<ScanFailure, Unit> onScanFailure;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final long scanPeriod;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private BluetoothLeScanner bluetoothLeScanner;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private boolean scanning;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final p0 scope;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final AtomicBoolean connectPermissionFailureEmitted;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @NotNull
    private final ConcurrentHashMap<String, ScanResult> scanResultsMap;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    @Nullable
    private List<ScanFilter> lastScanFilters;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @Nullable
    private ScanSettings lastScanSettings;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final a leScanCallback;

    @Metadata(d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J!\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00062\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"jk/e$a", "Landroid/bluetooth/le/ScanCallback;", C4Constants.LogDomain.DEFAULT, "callbackType", "Landroid/bluetooth/le/ScanResult;", "scanResult", C4Constants.LogDomain.DEFAULT, "onScanResult", "(ILandroid/bluetooth/le/ScanResult;)V", C4Constants.LogDomain.DEFAULT, "results", "onBatchScanResults", "(Ljava/util/List;)V", UXProxyConstants.Telemetry.ERROR_CODE_KEY, "onScanFailed", "(I)V", "chassis_permissions_release"}, k = 1, mv = {2, 2, 0}, xi = C4Constants.EnumeratorFlags.DEFAULT)
    @Instrumented
    public static final class a extends ScanCallback {

        /* JADX INFO: renamed from: jk.e$a$a, reason: collision with other inner class name */
        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
        @DebugMetadata(c = "com.disney.chassis_permissions.ChassisBleManager$leScanCallback$1$onScanResult$1", f = "ChassisBleManager.kt", i = {0, 0}, l = {56}, m = "invokeSuspend", n = {UXProxyConstants.Telemetry.RESULT_KEY, "$i$a$-also-ChassisBleManager$leScanCallback$1$onScanResult$1$1"}, s = {"L$1", "I$0"}, v = 1)
        static final class C0035a extends SuspendLambda implements Function2<p0, Continuation<? super Unit>, Object> {
            Object o;
            Object p;
            int q;
            int r;
            final /* synthetic */ ScanResult s;
            final /* synthetic */ e t;

            /* JADX INFO: renamed from: jk.e$a$a$a, reason: collision with other inner class name */
            @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a$\u0012 \u0012\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004`\u00050\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lkotlinx/coroutines/p0;", C4Constants.LogDomain.DEFAULT, "Ljava/util/HashMap;", C4Constants.LogDomain.DEFAULT, C4Constants.LogDomain.DEFAULT, "Lkotlin/collections/HashMap;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
            @DebugMetadata(c = "com.disney.chassis_permissions.ChassisBleManager$leScanCallback$1$onScanResult$1$1$convertedResults$1", f = "ChassisBleManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
            @SourceDebugExtension({"SMAP\nChassisBleManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ChassisBleManager.kt\ncom/disney/chassis_permissions/ChassisBleManager$leScanCallback$1$onScanResult$1$1$convertedResults$1\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,279:1\n126#2:280\n153#2,3:281\n*S KotlinDebug\n*F\n+ 1 ChassisBleManager.kt\ncom/disney/chassis_permissions/ChassisBleManager$leScanCallback$1$onScanResult$1$1$convertedResults$1\n*L\n57#1:280\n57#1:281,3\n*E\n"})
            static final class C0036a extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends HashMap<String, Object>>>, Object> {
                int o;
                final /* synthetic */ e p;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0036a(e eVar, Continuation<? super C0036a> continuation) {
                    super(2, continuation);
                    this.p = eVar;
                }

                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C0036a(this.p, continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.o != 0) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.throwOnFailure(obj);
                    ConcurrentHashMap concurrentHashMap = this.p.scanResultsMap;
                    e eVar = this.p;
                    ArrayList arrayList = new ArrayList(concurrentHashMap.size());
                    Iterator it = concurrentHashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        arrayList.add(eVar.A((ScanResult) ((Map.Entry) it.next()).getValue()));
                    }
                    return arrayList;
                }

                public final Object invoke(p0 p0Var, Continuation<? super List<? extends HashMap<String, Object>>> continuation) {
                    return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0035a(ScanResult scanResult, e eVar, Continuation<? super C0035a> continuation) {
                super(2, continuation);
                this.s = scanResult;
                this.t = eVar;
            }

            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0035a(this.s, this.t, continuation);
            }

            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.r;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ScanResult scanResult = this.s;
                    if (scanResult != null) {
                        e eVar = this.t;
                        eVar.scanResultsMap.put(scanResult.getDevice().getAddress(), scanResult);
                        l0 l0VarA = g1.a();
                        C0036a c0036a = new C0036a(eVar, null);
                        this.o = scanResult;
                        this.p = SpillingKt.nullOutSpilledVariable(scanResult);
                        this.q = 0;
                        this.r = 1;
                        obj = kotlinx.coroutines.i.g(l0VarA, c0036a, this);
                        if (obj == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                    return Unit.INSTANCE;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                List list = (List) obj;
                EventChannel.EventSink eventSinkA = jk.a.a.a();
                if (eventSinkA != null) {
                    eventSinkA.success(list);
                }
                return Unit.INSTANCE;
            }

            public final Object invoke(p0 p0Var, Continuation<? super Unit> continuation) {
                return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
            }
        }

        a() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> results) {
            super.onBatchScanResults(results);
            LogInstrumentation.d("ChassisBleManager", "onBatchScanResults: " + (results != null ? CollectionsKt.joinToString$default(results, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 62, (Object) null) : null));
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int errorCode) {
            super.onScanFailed(errorCode);
            LogInstrumentation.w("ChassisBleManager", "onScanFailed: " + errorCode);
            e.this.scanning = false;
            e.this.lastScanFilters = null;
            e.this.lastScanSettings = null;
            e.this.onScanFailure.invoke(new ScanFailure("scanFailed", Integer.valueOf(errorCode), "BLE scan failed with error code " + errorCode));
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int callbackType, ScanResult scanResult) {
            super.onScanResult(callbackType, scanResult);
            kotlinx.coroutines.i.d(e.this.scope, (CoroutineContext) null, (r0) null, new C0035a(scanResult, e.this, null), 3, (Object) null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public e(@NotNull BluetoothAdapter bluetoothAdapter, @NotNull Function0<Boolean> function0, @NotNull Function0<Boolean> function1, @NotNull Function1<? super ScanFailure, Unit> function2, long j) {
        Intrinsics.checkNotNullParameter(bluetoothAdapter, "bluetoothAdapter");
        Intrinsics.checkNotNullParameter(function0, "hasScanPermission");
        Intrinsics.checkNotNullParameter(function1, "hasConnectPermission");
        Intrinsics.checkNotNullParameter(function2, "onScanFailure");
        this.bluetoothAdapter = bluetoothAdapter;
        this.hasScanPermission = function0;
        this.hasConnectPermission = function1;
        this.onScanFailure = function2;
        this.scanPeriod = j;
        this.scope = q0.a(g1.c());
        this.connectPermissionFailureEmitted = new AtomicBoolean(false);
        this.scanResultsMap = new ConcurrentHashMap<>();
        this.leScanCallback = new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HashMap<String, Object> A(ScanResult scanResult) {
        List<ParcelUuid> serviceUuids;
        Map<ParcelUuid, byte[]> serviceData;
        SparseArray<byte[]> manufacturerSpecificData;
        boolean zBooleanValue = ((Boolean) this.hasConnectPermission.invoke()).booleanValue();
        if (!zBooleanValue && this.connectPermissionFailureEmitted.compareAndSet(false, true)) {
            this.onScanFailure.invoke(new ScanFailure("permissionDenied", null, "BLUETOOTH_CONNECT", 2, null));
        }
        HashMap mapHashMapOf = MapsKt.hashMapOf(new Pair[]{TuplesKt.to(MethodChannelParams.ID, scanResult.getDevice().getAddress())});
        if (zBooleanValue) {
            String strQ = q(scanResult);
            if (strQ != null) {
                mapHashMapOf.put("name", strQ);
            }
            Integer numR = r(scanResult);
            if (numR != null) {
                mapHashMapOf.put("type", Integer.valueOf(numR.intValue()));
            }
        }
        ScanRecord scanRecord = scanResult.getScanRecord();
        List<String> listD = null;
        Pair pair = TuplesKt.to("name", scanRecord != null ? scanRecord.getDeviceName() : null);
        ScanRecord scanRecord2 = scanResult.getScanRecord();
        Pair pair2 = TuplesKt.to("tx_power_level", scanRecord2 != null ? Integer.valueOf(scanRecord2.getTxPowerLevel()) : null);
        ScanRecord scanRecord3 = scanResult.getScanRecord();
        Pair pair3 = TuplesKt.to("manufacturer_data", (scanRecord3 == null || (manufacturerSpecificData = scanRecord3.getManufacturerSpecificData()) == null) ? null : kk.a.a(manufacturerSpecificData));
        ScanRecord scanRecord4 = scanResult.getScanRecord();
        Pair pair4 = TuplesKt.to("service_data", (scanRecord4 == null || (serviceData = scanRecord4.getServiceData()) == null) ? null : kk.a.b(serviceData));
        ScanRecord scanRecord5 = scanResult.getScanRecord();
        if (scanRecord5 != null && (serviceUuids = scanRecord5.getServiceUuids()) != null) {
            listD = kk.a.d(serviceUuids);
        }
        return MapsKt.hashMapOf(new Pair[]{TuplesKt.to("device", mapHashMapOf), TuplesKt.to("advertisement_data", MapsKt.mutableMapOf(new Pair[]{pair, pair2, pair3, pair4, TuplesKt.to("service_uuids", listD), TuplesKt.to("connectable", Boolean.valueOf(scanResult.isConnectable()))})), TuplesKt.to("rssi", Integer.valueOf(scanResult.getRssi()))});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean d() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean e() {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f(ScanFailure scanFailure) {
        Intrinsics.checkNotNullParameter(scanFailure, "it");
        return Unit.INSTANCE;
    }

    private final boolean n() {
        return this.bluetoothLeScanner != null || o();
    }

    private final boolean o() {
        try {
            BluetoothLeScanner bluetoothLeScanner = this.bluetoothAdapter.getBluetoothLeScanner();
            this.bluetoothLeScanner = bluetoothLeScanner;
            return bluetoothLeScanner != null;
        } catch (Error e) {
            LogInstrumentation.d("ChassisBleManager", "initializeLeScanner: " + e);
            return false;
        }
    }

    private final String q(ScanResult scanResult) {
        try {
            return scanResult.getDevice().getName();
        } catch (SecurityException unused) {
            return null;
        }
    }

    private final Integer r(ScanResult scanResult) {
        try {
            return Integer.valueOf(scanResult.getDevice().getType());
        } catch (SecurityException unused) {
            return null;
        }
    }

    private final void s() {
        this.scanning = false;
        this.lastScanFilters = null;
        this.lastScanSettings = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ boolean v(e eVar, List list, ScanSettings scanSettings, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((i & 2) != 0) {
            scanSettings = null;
        }
        return eVar.u(list, scanSettings);
    }

    private final void w(List<ScanFilter> filters, ScanSettings settings) {
        if (!((Boolean) this.hasScanPermission.invoke()).booleanValue()) {
            this.scanning = false;
            this.lastScanFilters = null;
            this.lastScanSettings = null;
            this.onScanFailure.invoke(new ScanFailure("permissionDenied", null, "BLUETOOTH_SCAN permission not granted", 2, null));
            return;
        }
        try {
            x(filters, settings);
        } catch (IllegalStateException e) {
            LogInstrumentation.w("ChassisBleManager", "startScan failed (adapter off?): " + e.getMessage());
            s();
            this.onScanFailure.invoke(new ScanFailure("adapterDisabled", null, e.getMessage(), 2, null));
        } catch (SecurityException e2) {
            LogInstrumentation.w("ChassisBleManager", "startScan denied by system: " + e2.getMessage());
            s();
            this.onScanFailure.invoke(new ScanFailure("securityException", null, e2.getMessage(), 2, null));
        }
    }

    private final void x(List<ScanFilter> filters, ScanSettings settings) {
        if (filters != null) {
            BluetoothLeScanner bluetoothLeScanner = this.bluetoothLeScanner;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.startScan(filters, settings, this.leScanCallback);
                return;
            }
            return;
        }
        BluetoothLeScanner bluetoothLeScanner2 = this.bluetoothLeScanner;
        if (bluetoothLeScanner2 != null) {
            bluetoothLeScanner2.startScan(this.leScanCallback);
        }
    }

    private final void y() {
        this.scanning = false;
        BluetoothLeScanner bluetoothLeScanner = this.bluetoothLeScanner;
        if (bluetoothLeScanner != null) {
            bluetoothLeScanner.stopScan(this.leScanCallback);
        }
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final boolean getScanning() {
        return this.scanning;
    }

    public final void t() {
        if (!((Boolean) this.hasScanPermission.invoke()).booleanValue()) {
            this.onScanFailure.invoke(new ScanFailure("permissionDenied", null, "BLUETOOTH_SCAN permission not granted", 2, null));
        } else if (n()) {
            w(this.lastScanFilters, this.lastScanSettings);
        }
    }

    public final boolean u(@NotNull List<ScanFilter> filters, @Nullable ScanSettings settings) {
        Intrinsics.checkNotNullParameter(filters, MethodChannelParams.FILTERS);
        if (!((Boolean) this.hasScanPermission.invoke()).booleanValue()) {
            this.onScanFailure.invoke(new ScanFailure("permissionDenied", null, "BLUETOOTH_SCAN permission not granted", 2, null));
            return false;
        }
        if (!n()) {
            return false;
        }
        if (!this.scanning) {
            this.scanning = true;
            this.connectPermissionFailureEmitted.set(false);
            this.lastScanFilters = filters;
            this.lastScanSettings = settings;
            this.scanResultsMap.clear();
            w(filters, settings);
        }
        return true;
    }

    public final boolean z() {
        if (!((Boolean) this.hasScanPermission.invoke()).booleanValue() || !n() || !this.scanning) {
            return false;
        }
        y();
        return true;
    }

    public /* synthetic */ e(BluetoothAdapter bluetoothAdapter, Function0 function0, Function0 function1, Function1 function2, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(bluetoothAdapter, (i & 2) != 0 ? new Function0() { // from class: jk.b
            public final Object invoke() {
                return Boolean.valueOf(e.d());
            }
        } : function0, (i & 4) != 0 ? new Function0() { // from class: jk.c
            public final Object invoke() {
                return Boolean.valueOf(e.e());
            }
        } : function1, (i & 8) != 0 ? new Function1() { // from class: jk.d
            public final Object invoke(Object obj) {
                return e.f((ScanFailure) obj);
            }
        } : function2, (i & 16) != 0 ? 10000L : j);
    }
}
