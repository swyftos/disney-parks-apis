package com.disney.wdpro.hawkeye.headless.api.usecases;

import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState;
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
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import mt.HawkeyeDevice;
import org.apache.tika.utils.StringUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes3.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J2\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u0086B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\r¨\u0006\u000e"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "deviceStateDao", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/b;)V", StringUtils.EMPTY, "Lmt/b;", "pairedDevices", "Lcom/disney/wdpro/hawkeye/headless/device_db/a;", "deviceStates", "b", "(Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.device_db.b deviceStateDao;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", StringUtils.EMPTY, "Lcom/disney/wdpro/hawkeye/headless/device_db/a;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Ljava/util/List;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeRemoveInvalidDeviceStatesUseCase$invoke$2", f = "HawkeyeRemoveInvalidDeviceStatesUseCase.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeRemoveInvalidDeviceStatesUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeRemoveInvalidDeviceStatesUseCase.kt\ncom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,34:1\n827#2:35\n855#2:36\n1761#2,3:37\n856#2:40\n1#3:41\n*S KotlinDebug\n*F\n+ 1 HawkeyeRemoveInvalidDeviceStatesUseCase.kt\ncom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeRemoveInvalidDeviceStatesUseCase$invoke$2\n*L\n23#1:35\n23#1:36\n24#1:37,3\n23#1:40\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super List<? extends HawkeyeDeviceState>>, Object> {
        final /* synthetic */ List<HawkeyeDeviceState> $deviceStates;
        final /* synthetic */ List<HawkeyeDevice> $pairedDevices;
        int label;
        final /* synthetic */ c this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(List<HawkeyeDeviceState> list, List<HawkeyeDevice> list2, c cVar, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$deviceStates = list;
            this.$pairedDevices = list2;
            this.this$0 = cVar;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$deviceStates, this.$pairedDevices, this.this$0, continuation);
        }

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
                this.this$0.deviceStateDao.a(arrayList2);
            }
            return arrayList;
        }

        public final Object invoke(p0 p0Var, Continuation<? super List<HawkeyeDeviceState>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public c(@NotNull com.disney.wdpro.hawkeye.headless.device_db.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "deviceStateDao");
        this.deviceStateDao = bVar;
    }

    @Nullable
    public final Object b(@NotNull List<HawkeyeDevice> list, @NotNull List<HawkeyeDeviceState> list2, @NotNull Continuation<? super List<HawkeyeDeviceState>> continuation) {
        return i.g(g1.b(), new a(list2, list, this, null), continuation);
    }
}
