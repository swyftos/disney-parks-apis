package com.disney.wdpro.hawkeye.headless.api.usecases;

import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import zt.HawkeyeDevice;
import zt.HawkeyeDeviceWithTokenExpirationDate;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0086B¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/b;", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "deviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;", "removeInvalidDeviceStatesUseCase", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/b;Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;)V", "Lcom/disney/wdpro/hawkeye/headless/api/c;", "headless", "", "expirationTimestampMillis", "Lju/a;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "c", "(Lcom/disney/wdpro/hawkeye/headless/api/c;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/c;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class b {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.device_db.b deviceStateDao;

    @NotNull
    private final c removeInvalidDeviceStatesUseCase;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lju/a;", "Lcom/disney/wdpro/hawkeye/headless/api/usecases/d;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeFindDeviceTokensExpiringByUseCase$invoke$2", f = "HawkeyeFindDeviceTokensExpiringByUseCase.kt", i = {1, 1, 1}, l = {41, 51}, m = "invokeSuspend", n = {"bondedResult", "tokensExpiring", "bondedList"}, s = {"L$0", "L$1", "L$2"}, v = 1)
    @SourceDebugExtension({"SMAP\nHawkeyeFindDeviceTokensExpiringByUseCase.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HawkeyeFindDeviceTokensExpiringByUseCase.kt\ncom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeFindDeviceTokensExpiringByUseCase$invoke$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,92:1\n295#2,2:93\n1011#2,2:96\n1#3:95\n*S KotlinDebug\n*F\n+ 1 HawkeyeFindDeviceTokensExpiringByUseCase.kt\ncom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeFindDeviceTokensExpiringByUseCase$invoke$2\n*L\n60#1:93,2\n80#1:96,2\n*E\n"})
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super ju.a<? extends d>>, Object> {
        final /* synthetic */ long $expirationTimestampMillis;
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.api.c $headless;
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        final /* synthetic */ b this$0;

        /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.usecases.b$a$a, reason: collision with other inner class name */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
        @SourceDebugExtension({"SMAP\nComparisons.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Comparisons.kt\nkotlin/comparisons/ComparisonsKt__ComparisonsKt$compareBy$2\n+ 2 HawkeyeFindDeviceTokensExpiringByUseCase.kt\ncom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeFindDeviceTokensExpiringByUseCase$invoke$2\n*L\n1#1,328:1\n80#2:329\n*E\n"})
        public static final class C0065a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return ComparisonsKt.compareValues(((HawkeyeDeviceWithTokenExpirationDate) t).getTokenExpirationTimestamp(), ((HawkeyeDeviceWithTokenExpirationDate) t2).getTokenExpirationTimestamp());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.disney.wdpro.hawkeye.headless.api.c cVar, b bVar, long j, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$headless = cVar;
            this.this$0 = bVar;
            this.$expirationTimestampMillis = j;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$headless, this.this$0, this.$expirationTimestampMillis, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        /* JADX WARN: Code duplicated, block: B:29:0x008c  */
        /* JADX WARN: Code duplicated, block: B:31:0x0094  */
        /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
        /* JADX WARN: Code duplicated, block: B:37:0x00b7  */
        /* JADX WARN: Code duplicated, block: B:53:0x0123  */
        /* JADX WARN: Code duplicated, block: B:61:0x00d6 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:63:0x009d A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x00d1 A[SYNTHETIC] */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            List<HawkeyeDeviceState> listA;
            List<HawkeyeDevice> list;
            ArrayList arrayList;
            Iterator<T> it;
            Object next;
            HawkeyeDeviceState hawkeyeDeviceState;
            long deviceTokenExpirationTimestamp;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.api.c cVar = this.$headless;
                this.label = 1;
                obj = cVar.j(this);
                if (obj != coroutine_suspended) {
                }
                return coroutine_suspended;
            }
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                list = (List) this.L$2;
                listA = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            if (((List) obj).size() == listA.size()) {
                return new ju.a.Success(d.b.INSTANCE);
            }
            arrayList = new ArrayList();
            for (HawkeyeDevice hawkeyeDevice : list) {
                it = listA.iterator();
                do {
                    if (it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((HawkeyeDeviceState) next).getDeviceAddress(), hawkeyeDevice.getHardwareInfo().getDeviceAddress()));
                hawkeyeDeviceState = (HawkeyeDeviceState) next;
                if (hawkeyeDeviceState == null) {
                    Long serverTokenExpirationTimestamp = hawkeyeDeviceState.getServerTokenExpirationTimestamp();
                    deviceTokenExpirationTimestamp = (serverTokenExpirationTimestamp == null || serverTokenExpirationTimestamp.longValue() > hawkeyeDeviceState.getDeviceTokenExpirationTimestamp()) ? hawkeyeDeviceState.getDeviceTokenExpirationTimestamp() : serverTokenExpirationTimestamp.longValue();
                    Instant instantOfEpochMilli = Instant.ofEpochMilli(deviceTokenExpirationTimestamp);
                    HawkeyeDevice hawkeyeDeviceB = HawkeyeDevice.b(hawkeyeDevice, hawkeyeDeviceState.getVid(), null, null, null, null, 30, null);
                    LocalDateTime localDateTimeOfInstant = LocalDateTime.ofInstant(instantOfEpochMilli, ZoneOffset.UTC);
                    Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant, "ofInstant(...)");
                    arrayList.add(new HawkeyeDeviceWithTokenExpirationDate(hawkeyeDeviceB, localDateTimeOfInstant));
                }
            }
            if (arrayList.size() > 1) {
                CollectionsKt.sortWith(arrayList, new C0065a());
            }
            return new ju.a.Success(new d.DevicesWithTokensExpiring(CollectionsKt.toList(arrayList)));
            ju.a aVar = (ju.a) obj;
            if (aVar instanceof ju.a.Failure) {
                return aVar;
            }
            if (!(aVar instanceof ju.a.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            listA = this.this$0.deviceStateDao.a(this.$expirationTimestampMillis);
            List<HawkeyeDevice> list2 = (List) ((ju.a.Success) aVar).a();
            if (listA.isEmpty() || list2.isEmpty()) {
                return new ju.a.Success(d.b.INSTANCE);
            }
            c cVar2 = this.this$0.removeInvalidDeviceStatesUseCase;
            this.L$0 = SpillingKt.nullOutSpilledVariable(aVar);
            this.L$1 = listA;
            this.L$2 = list2;
            this.label = 2;
            obj = cVar2.b(list2, listA, this);
            if (obj != coroutine_suspended) {
                list = list2;
                if (((List) obj).size() == listA.size()) {
                    return new ju.a.Success(d.b.INSTANCE);
                }
                arrayList = new ArrayList();
                while (r14.hasNext()) {
                    it = listA.iterator();
                    do {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!Intrinsics.areEqual(((HawkeyeDeviceState) next).getDeviceAddress(), hawkeyeDevice.getHardwareInfo().getDeviceAddress()));
                    hawkeyeDeviceState = (HawkeyeDeviceState) next;
                    if (hawkeyeDeviceState == null) {
                        Long serverTokenExpirationTimestamp2 = hawkeyeDeviceState.getServerTokenExpirationTimestamp();
                        if (serverTokenExpirationTimestamp2 == null) {
                            deviceTokenExpirationTimestamp = hawkeyeDeviceState.getDeviceTokenExpirationTimestamp();
                        }
                        Instant instantOfEpochMilli2 = Instant.ofEpochMilli(deviceTokenExpirationTimestamp);
                        HawkeyeDevice hawkeyeDeviceB2 = HawkeyeDevice.b(hawkeyeDevice, hawkeyeDeviceState.getVid(), null, null, null, null, 30, null);
                        LocalDateTime localDateTimeOfInstant2 = LocalDateTime.ofInstant(instantOfEpochMilli2, ZoneOffset.UTC);
                        Intrinsics.checkNotNullExpressionValue(localDateTimeOfInstant2, "ofInstant(...)");
                        arrayList.add(new HawkeyeDeviceWithTokenExpirationDate(hawkeyeDeviceB2, localDateTimeOfInstant2));
                    }
                }
                if (arrayList.size() > 1) {
                    CollectionsKt.sortWith(arrayList, new C0065a());
                }
                return new ju.a.Success(new d.DevicesWithTokensExpiring(CollectionsKt.toList(arrayList)));
            }
            return coroutine_suspended;
        }

        public final Object invoke(p0 p0Var, Continuation<? super ju.a<? extends d>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public b(@NotNull com.disney.wdpro.hawkeye.headless.device_db.b bVar, @NotNull c cVar) {
        Intrinsics.checkNotNullParameter(bVar, "deviceStateDao");
        Intrinsics.checkNotNullParameter(cVar, "removeInvalidDeviceStatesUseCase");
        this.deviceStateDao = bVar;
        this.removeInvalidDeviceStatesUseCase = cVar;
    }

    @Nullable
    public final Object c(@NotNull com.disney.wdpro.hawkeye.headless.api.c cVar, long j, @NotNull Continuation<? super ju.a<? extends d>> continuation) {
        return i.g(g1.b(), new a(cVar, this, j, null), continuation);
    }
}
