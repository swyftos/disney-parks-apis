package com.disney.wdpro.hawkeye.headless.api.usecases;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import mt.HawkeyeDevice;
import mt.e;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0087B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000eR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/a;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "deviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;", "removeInvalidDeviceStatesUseCase", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/b;Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;)V", StringUtils.EMPTY, "Landroid/bluetooth/BluetoothDevice;", "bondedDevices", "Lmt/b;", "c", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class a {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.device_db.b deviceStateDao;

    @NotNull
    private final c removeInvalidDeviceStatesUseCase;

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.usecases.a$a, reason: collision with other inner class name */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "Lmt/b;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeCompleteBondedDevicesWithDbStateUseCase$invoke$2", f = "HawkeyeCompleteBondedDevicesWithDbStateUseCase.kt", i = {0, 0}, l = {36}, m = "invokeSuspend", n = {"deviceStates", "hawkeyeDevices"}, s = {"L$0", "L$1"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeCompleteBondedDevicesWithDbStateUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeCompleteBondedDevicesWithDbStateUseCase.kt\ncom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeCompleteBondedDevicesWithDbStateUseCase$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,41:1\n1563#2:42\n1634#2,2:43\n295#2,2:45\n1636#2:47\n*S KotlinDebug\n*F\n+ 1 HawkeyeCompleteBondedDevicesWithDbStateUseCase.kt\ncom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeCompleteBondedDevicesWithDbStateUseCase$invoke$2\n*L\n20#1:42\n20#1:43,2\n21#1:45,2\n20#1:47\n*E\n"})
    static final class C0054a extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends HawkeyeDevice>>, Object> {
        final /* synthetic */ List<BluetoothDevice> $bondedDevices;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0054a(List<BluetoothDevice> list, Continuation<? super C0054a> continuation) {
            super(2, continuation);
            this.$bondedDevices = list;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return a.this.new C0054a(this.$bondedDevices, continuation);
        }

        public final Object invokeSuspend(Object obj) {
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
                return list;
            }
            ResultKt.throwOnFailure(obj);
            List<HawkeyeDeviceState> all = a.this.deviceStateDao.getAll();
            List<BluetoothDevice> list2 = this.$bondedDevices;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            for (BluetoothDevice bluetoothDevice : list2) {
                Iterator<T> it = all.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(bluetoothDevice.getAddress(), ((HawkeyeDeviceState) next).getDeviceAddress()));
                HawkeyeDeviceState hawkeyeDeviceState = (HawkeyeDeviceState) next;
                arrayList.add(new HawkeyeDevice(hawkeyeDeviceState != null ? hawkeyeDeviceState.getVid() : null, e.BAND, new HawkeyeDevice.Properties(null, null, null, null, 15, null), new HawkeyeDevice.HardwareInfo(bluetoothDevice.getName(), bluetoothDevice.getAddress(), Boxing.boxBoolean(true), null, null, 24, null), new HawkeyeDevice.Versions(null, null)));
            }
            c cVar = a.this.removeInvalidDeviceStatesUseCase;
            this.L$0 = SpillingKt.nullOutSpilledVariable(all);
            this.L$1 = arrayList;
            this.label = 1;
            return cVar.b(arrayList, all, this) == coroutine_suspended ? coroutine_suspended : arrayList;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<HawkeyeDevice>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public a(@NotNull com.disney.wdpro.hawkeye.headless.device_db.b bVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(bVar, "deviceStateDao");
        Intrinsics.checkNotNullParameter(cVar, "removeInvalidDeviceStatesUseCase");
        this.deviceStateDao = bVar;
        this.removeInvalidDeviceStatesUseCase = cVar;
    }

    @SuppressLint({"MissingPermission"})
    @Nullable
    public final Object c(@NotNull List<BluetoothDevice> list, @NotNull Continuation<? super List<HawkeyeDevice>> continuation) {
        return i.g(g1.b(), new C0054a(list, null), continuation);
    }
}
