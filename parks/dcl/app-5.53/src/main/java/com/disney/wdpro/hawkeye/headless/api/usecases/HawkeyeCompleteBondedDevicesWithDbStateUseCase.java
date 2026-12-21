package com.disney.wdpro.hawkeye.headless.api.usecases;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDeviceType;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: HawkeyeCompleteBondedDevicesWithDbStateUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J%\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bH\u0087Bø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeCompleteBondedDevicesWithDbStateUseCase;", "", "deviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "removeInvalidDeviceStatesUseCase", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase;", "(Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase;)V", "invoke", "", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "bondedDevices", "Landroid/bluetooth/BluetoothDevice;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeCompleteBondedDevicesWithDbStateUseCase {
    private final HawkeyeDeviceStateDao deviceStateDao;
    private final HawkeyeRemoveInvalidDeviceStatesUseCase removeInvalidDeviceStatesUseCase;

    public HawkeyeCompleteBondedDevicesWithDbStateUseCase(HawkeyeDeviceStateDao deviceStateDao, HawkeyeRemoveInvalidDeviceStatesUseCase removeInvalidDeviceStatesUseCase) {
        Intrinsics.checkNotNullParameter(deviceStateDao, "deviceStateDao");
        Intrinsics.checkNotNullParameter(removeInvalidDeviceStatesUseCase, "removeInvalidDeviceStatesUseCase");
        this.deviceStateDao = deviceStateDao;
        this.removeInvalidDeviceStatesUseCase = removeInvalidDeviceStatesUseCase;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeCompleteBondedDevicesWithDbStateUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeCompleteBondedDevicesWithDbStateUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeCompleteBondedDevicesWithDbStateUseCase$invoke$2", f = "HawkeyeCompleteBondedDevicesWithDbStateUseCase.kt", i = {0}, l = {36}, m = "invokeSuspend", n = {"hawkeyeDevices"}, s = {"L$0"})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends HawkeyeDevice>>, Object> {
        final /* synthetic */ List<BluetoothDevice> $bondedDevices;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<BluetoothDevice> list, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$bondedDevices = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return HawkeyeCompleteBondedDevicesWithDbStateUseCase.this.new AnonymousClass2(this.$bondedDevices, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends HawkeyeDevice>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<HawkeyeDevice>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<HawkeyeDevice>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                List list = (List) this.L$0;
                ResultKt.throwOnFailure(obj);
                return list;
            }
            ResultKt.throwOnFailure(obj);
            List<HawkeyeDeviceState> all = HawkeyeCompleteBondedDevicesWithDbStateUseCase.this.deviceStateDao.getAll();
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
                arrayList.add(new HawkeyeDevice(hawkeyeDeviceState != null ? hawkeyeDeviceState.getVid() : null, HawkeyeDeviceType.BAND, new HawkeyeDevice.Properties(null, null, null, null, 15, null), new HawkeyeDevice.HardwareInfo(bluetoothDevice.getName(), bluetoothDevice.getAddress(), Boxing.boxBoolean(true), null, null, 24, null), new HawkeyeDevice.Versions(null, null)));
            }
            HawkeyeRemoveInvalidDeviceStatesUseCase hawkeyeRemoveInvalidDeviceStatesUseCase = HawkeyeCompleteBondedDevicesWithDbStateUseCase.this.removeInvalidDeviceStatesUseCase;
            this.L$0 = arrayList;
            this.label = 1;
            return hawkeyeRemoveInvalidDeviceStatesUseCase.invoke(arrayList, all, this) == coroutine_suspended ? coroutine_suspended : arrayList;
        }
    }

    @SuppressLint({"MissingPermission"})
    public final Object invoke(List<BluetoothDevice> list, Continuation<? super List<HawkeyeDevice>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list, null), continuation);
    }
}
