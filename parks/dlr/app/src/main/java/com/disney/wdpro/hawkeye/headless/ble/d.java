package com.disney.wdpro.hawkeye.headless.ble;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.p0;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J1\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001f0\u001e0\u001d0\u00102\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b \u0010!J\u001c\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\"0\u0010H\u0096@¢\u0006\u0004\b#\u0010$J.\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010&\u001a\u00020%2\u0006\u0010\u000f\u001a\u00020\u000eH\u0096@¢\u0006\u0004\b'\u0010(R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010)R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010*R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010+¨\u0006,"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/d;", "Lcom/disney/wdpro/hawkeye/headless/ble/b;", "Lpt/c;", "bleLogger", "Lcom/disney/wdpro/hawkeye/headless/ble/e;", "bleScanner", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "permissionsAndFeaturesChecker", "<init>", "(Lpt/c;Lcom/disney/wdpro/hawkeye/headless/ble/e;Lcom/disney/wdpro/hawkeye/headless/ble/n;)V", "Landroid/content/Context;", "context", "Landroid/bluetooth/BluetoothDevice;", "bluetoothDevice", "Lkotlinx/coroutines/p0;", "coroutineScope", "Lwt/a;", "Lcom/disney/wdpro/hawkeye/headless/ble/h;", "f", "(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Lkotlinx/coroutines/p0;)Lwt/a;", StringUtils.EMPTY, "throwable", StringUtils.EMPTY, "g", "(Landroid/content/Context;Landroid/bluetooth/BluetoothDevice;Ljava/lang/Throwable;)V", StringUtils.EMPTY, "period", "Ljava/util/UUID;", "serviceDataFilter", "Lzm0/i;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/ble/a;", "d", "(JLjava/util/UUID;)Lwt/a;", StringUtils.EMPTY, "a", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", StringUtils.EMPTY, "address", "b", "(Landroid/content/Context;Ljava/lang/String;Lkotlinx/coroutines/p0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lpt/c;", "Lcom/disney/wdpro/hawkeye/headless/ble/e;", "Lcom/disney/wdpro/hawkeye/headless/ble/n;", "hawkeye-headless-ble_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nBleCentralManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BleCentralManager.kt\ncom/disney/wdpro/hawkeye/headless/ble/BleCentralManagerImpl\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n+ 4 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt\n*L\n1#1,115:1\n17#2:116\n19#2:120\n46#3:117\n51#3:119\n105#4:118\n*S KotlinDebug\n*F\n+ 1 BleCentralManager.kt\ncom/disney/wdpro/hawkeye/headless/ble/BleCentralManagerImpl\n*L\n52#1:116\n52#1:120\n52#1:117\n52#1:119\n52#1:118\n*E\n"})
public final class d implements b {

    @NotNull
    private final pt.c bleLogger;

    @NotNull
    private final e bleScanner;

    @NotNull
    private final n permissionsAndFeaturesChecker;

    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Lzm0/i;", "Lzm0/j;", "collector", StringUtils.EMPTY, "collect", "(Lzm0/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nSafeCollector.common.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SafeCollector.common.kt\nkotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1\n+ 2 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt\n*L\n1#1,108:1\n47#2,5:109\n*E\n"})
    public static final class a implements zm0.i<Advertisement> {
        final /* synthetic */ UUID $serviceDataFilter$inlined;
        final /* synthetic */ zm0.i $this_unsafeTransform$inlined;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.d$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1\n+ 2 Transform.kt\nkotlinx/coroutines/flow/FlowKt__TransformKt\n+ 3 BleCentralManager.kt\ncom/disney/wdpro/hawkeye/headless/ble/BleCentralManagerImpl\n*L\n1#1,49:1\n18#2:50\n19#2:52\n53#3:51\n*E\n"})
        public static final class C0055a<T> implements zm0.j {
            final /* synthetic */ UUID $serviceDataFilter$inlined;
            final /* synthetic */ zm0.j $this_unsafeFlow;

            /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.ble.d$a$a$a, reason: collision with other inner class name */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
            @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.BleCentralManagerImpl$scan$$inlined$filter$1$2", f = "BleCentralManager.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$filter_u24lambda_u240", "$i$a$-unsafeTransform-FlowKt__TransformKt$filter$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"}, v = 1)
            public static final class C0056a extends ContinuationImpl {
                int I$0;
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                /* synthetic */ Object result;

                public C0056a(Continuation continuation) {
                    super(continuation);
                }

                public final Object invokeSuspend(Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return C0055a.this.emit(null, this);
                }
            }

            public C0055a(zm0.j jVar, UUID uuid) {
                this.$this_unsafeFlow = jVar;
                this.$serviceDataFilter$inlined = uuid;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object emit(Object obj, Continuation continuation) {
                C0056a c0056a;
                String strC;
                if (continuation instanceof C0056a) {
                    c0056a = (C0056a) continuation;
                    int i = c0056a.label;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        c0056a.label = i - Integer.MIN_VALUE;
                    } else {
                        c0056a = new C0056a(continuation);
                    }
                } else {
                    c0056a = new C0056a(continuation);
                }
                Object obj2 = c0056a.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i2 = c0056a.label;
                if (i2 == 0) {
                    ResultKt.throwOnFailure(obj2);
                    zm0.j jVar = this.$this_unsafeFlow;
                    Advertisement advertisement = (Advertisement) obj;
                    if (advertisement.g(this.$serviceDataFilter$inlined) != null && (strC = advertisement.c()) != null && strC.length() != 0) {
                        c0056a.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                        c0056a.L$1 = SpillingKt.nullOutSpilledVariable(c0056a);
                        c0056a.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                        c0056a.L$3 = SpillingKt.nullOutSpilledVariable(jVar);
                        c0056a.I$0 = 0;
                        c0056a.label = 1;
                        if (jVar.emit(obj, c0056a) == coroutine_suspended) {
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

        public a(zm0.i iVar, UUID uuid) {
            this.$this_unsafeTransform$inlined = iVar;
            this.$serviceDataFilter$inlined = uuid;
        }

        public Object collect(zm0.j jVar, Continuation continuation) {
            Object objCollect = this.$this_unsafeTransform$inlined.collect(new C0055a(jVar, this.$serviceDataFilter$inlined), continuation);
            return objCollect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCollect : Unit.INSTANCE;
        }
    }

    public d(@NotNull pt.c cVar, @NotNull e eVar, @NotNull n nVar) {
        Intrinsics.checkNotNullParameter(cVar, "bleLogger");
        Intrinsics.checkNotNullParameter(eVar, "bleScanner");
        Intrinsics.checkNotNullParameter(nVar, "permissionsAndFeaturesChecker");
        this.bleLogger = cVar;
        this.bleScanner = eVar;
        this.permissionsAndFeaturesChecker = nVar;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    private final wt.a<h> f(Context context, BluetoothDevice bluetoothDevice, p0 coroutineScope) throws NoWhenBranchMatchedException {
        Object obj;
        wt.a<h> failure;
        pt.c cVar = this.bleLogger;
        String address = bluetoothDevice.getAddress();
        Intrinsics.checkNotNullExpressionValue(address, "getAddress(...)");
        cVar.a(new pt.b.ConnectingToDeviceEvent(address));
        k kVar = new k(coroutineScope, bluetoothDevice, this.permissionsAndFeaturesChecker, this.bleLogger, context);
        try {
            Result.Companion companion = Result.Companion;
            obj = Result.constructor-impl(kVar.F());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.constructor-impl(ResultKt.createFailure(th));
        }
        if (Result.isSuccess-impl(obj)) {
            failure = (wt.a) obj;
            if (failure instanceof wt.a.Success) {
                failure = new wt.a.Success<>(kVar);
            } else if (!(failure instanceof wt.a.Failure)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            failure = null;
        }
        Throwable th2 = Result.exceptionOrNull-impl(obj);
        if (th2 != null) {
            g(context, bluetoothDevice, th2);
            failure = new wt.a.Failure(new Exception(th2));
        }
        if (failure != null) {
            return failure;
        }
        Intrinsics.throwUninitializedPropertyAccessException("connectResult");
        return null;
    }

    private final void g(Context context, BluetoothDevice bluetoothDevice, Throwable throwable) {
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
        this.bleLogger.a(new pt.b.DeviceConnectionFailureEvent("An exception occurred when trying to connect to " + name + ": " + message));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String h(Advertisement advertisement) {
        Intrinsics.checkNotNullParameter(advertisement, "it");
        return advertisement.a();
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.b
    @Nullable
    public Object a(@NotNull Continuation<? super wt.a<? extends Set<BluetoothDevice>>> continuation) {
        return this.bleScanner.b();
    }

    @Override // com.disney.wdpro.hawkeye.headless.ble.b
    @Nullable
    public Object b(@NotNull Context context, @NotNull String str, @NotNull p0 p0Var, @NotNull Continuation<? super wt.a<? extends h>> continuation) {
        Object systemService = context.getSystemService("bluetooth");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
        BluetoothDevice remoteDevice = ((BluetoothManager) systemService).getAdapter().getRemoteDevice(str);
        Intrinsics.checkNotNull(remoteDevice);
        return f(context, remoteDevice, p0Var);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    @Override // com.disney.wdpro.hawkeye.headless.ble.b
    @NotNull
    public wt.a<zm0.i<List<Advertisement>>> d(long period, @NotNull UUID serviceDataFilter) throws NoWhenBranchMatchedException {
        Intrinsics.checkNotNullParameter(serviceDataFilter, "serviceDataFilter");
        wt.a aVarA = this.bleScanner.a();
        if (aVarA instanceof wt.a.Success) {
            return new wt.a.Success(com.disney.wdpro.hawkeye.headless.ble.extensions.a.a(new a((zm0.i) ((wt.a.Success) aVarA).a(), serviceDataFilter), period, new Function1() { // from class: com.disney.wdpro.hawkeye.headless.ble.c
                public final Object invoke(Object obj) {
                    return d.h((Advertisement) obj);
                }
            }));
        }
        if (aVarA instanceof wt.a.Failure) {
            return aVarA;
        }
        throw new NoWhenBranchMatchedException();
    }
}
