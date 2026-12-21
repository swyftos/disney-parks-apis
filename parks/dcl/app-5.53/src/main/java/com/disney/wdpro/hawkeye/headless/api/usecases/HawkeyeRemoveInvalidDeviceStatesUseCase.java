package com.disney.wdpro.hawkeye.headless.api.usecases;

import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeDevice;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: HawkeyeRemoveInvalidDeviceStatesUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J3\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0086Bø\u0001\u0000¢\u0006\u0002\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase;", "", "deviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "(Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;)V", "invoke", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceState;", "pairedDevices", "Lcom/disney/wdpro/hawkeye/headless/api/model/HawkeyeDevice;", "deviceStates", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeRemoveInvalidDeviceStatesUseCase {
    private final HawkeyeDeviceStateDao deviceStateDao;

    public HawkeyeRemoveInvalidDeviceStatesUseCase(HawkeyeDeviceStateDao deviceStateDao) {
        Intrinsics.checkNotNullParameter(deviceStateDao, "deviceStateDao");
        this.deviceStateDao = deviceStateDao;
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeRemoveInvalidDeviceStatesUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeRemoveInvalidDeviceStatesUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceState;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeRemoveInvalidDeviceStatesUseCase$invoke$2", f = "HawkeyeRemoveInvalidDeviceStatesUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends HawkeyeDeviceState>>, Object> {
        final /* synthetic */ List<HawkeyeDeviceState> $deviceStates;
        final /* synthetic */ List<HawkeyeDevice> $pairedDevices;
        int label;
        final /* synthetic */ HawkeyeRemoveInvalidDeviceStatesUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(List<HawkeyeDeviceState> list, List<HawkeyeDevice> list2, HawkeyeRemoveInvalidDeviceStatesUseCase hawkeyeRemoveInvalidDeviceStatesUseCase, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$deviceStates = list;
            this.$pairedDevices = list2;
            this.this$0 = hawkeyeRemoveInvalidDeviceStatesUseCase;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$deviceStates, this.$pairedDevices, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends HawkeyeDeviceState>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super List<HawkeyeDeviceState>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<HawkeyeDeviceState>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            List<HawkeyeDeviceState> list = this.$deviceStates;
            List<HawkeyeDevice> list2 = this.$pairedDevices;
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list) {
                HawkeyeDeviceState hawkeyeDeviceState = (HawkeyeDeviceState) obj2;
                List<HawkeyeDevice> list3 = list2;
                if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                    Iterator<T> it = list3.iterator();
                    do {
                        if (it.hasNext()) {
                        }
                    } while (!Intrinsics.areEqual(hawkeyeDeviceState.getDeviceAddress(), ((HawkeyeDevice) it.next()).getHardwareInfo().getDeviceAddress()));
                }
                arrayList.add(obj2);
            }
            ArrayList arrayList2 = !arrayList.isEmpty() ? arrayList : null;
            if (arrayList2 != null) {
                this.this$0.deviceStateDao.deleteList(arrayList2);
            }
            return arrayList;
        }
    }

    public final Object invoke(List<HawkeyeDevice> list, List<HawkeyeDeviceState> list2, Continuation<? super List<HawkeyeDeviceState>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(list2, list, this, null), continuation);
    }
}
