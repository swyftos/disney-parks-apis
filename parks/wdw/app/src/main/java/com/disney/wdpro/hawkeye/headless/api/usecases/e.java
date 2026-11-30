package com.disney.wdpro.hawkeye.headless.api.usecases;

import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.g1;
import kotlinx.coroutines.i;
import kotlinx.coroutines.p0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qt.HawkeyePeripheralDeviceStatus;

/* JADX INFO: loaded from: classes33.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J*\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0086B¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/e;", "", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "deviceStateDao", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/device_db/b;)V", "Lcom/disney/wdpro/hawkeye/headless/agt/e;", "peripheral", "", "serverExpirationTimestamp", "Lju/a;", "", "b", "(Lcom/disney/wdpro/hawkeye/headless/agt/e;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/disney/wdpro/hawkeye/headless/device_db/b;", "hawkeye-headless-api_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class e {

    @NotNull
    private final com.disney.wdpro.hawkeye.headless.device_db.b deviceStateDao;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lju/a;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lju/a;"}, k = 3, mv = {2, 2, 0})
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeUpdateTokenStateForMbpUseCase$invoke$2", f = "HawkeyeUpdateTokenStateForMbpUseCase.kt", i = {}, l = {Alexa.ErrorResponse.Type.TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE}, m = "invokeSuspend", n = {}, s = {}, v = 1)
    static final class a extends SuspendLambda implements Function2<p0, Continuation<? super ju.a<? extends Unit>>, Object> {
        final /* synthetic */ com.disney.wdpro.hawkeye.headless.agt.e $peripheral;
        final /* synthetic */ Long $serverExpirationTimestamp;
        int label;
        final /* synthetic */ e this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.disney.wdpro.hawkeye.headless.agt.e eVar, e eVar2, Long l, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$peripheral = eVar;
            this.this$0 = eVar2;
            this.$serverExpirationTimestamp = l;
        }

        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$peripheral, this.this$0, this.$serverExpirationTimestamp, continuation);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                com.disney.wdpro.hawkeye.headless.agt.e eVar = this.$peripheral;
                this.label = 1;
                obj = eVar.G(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            ju.a aVar = (ju.a) obj;
            if (aVar instanceof ju.a.Failure) {
                return aVar;
            }
            if (!(aVar instanceof ju.a.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            ju.a.Success success = (ju.a.Success) aVar;
            HawkeyeDeviceState hawkeyeDeviceState = this.this$0.deviceStateDao.get(((HawkeyePeripheralDeviceStatus) success.a()).getVid());
            long epochMilli = Instant.now().toEpochMilli() + ((HawkeyePeripheralDeviceStatus) success.a()).getTokenState().getTimeToExpirationInMillis();
            if (hawkeyeDeviceState == null) {
                this.this$0.deviceStateDao.d(new HawkeyeDeviceState(((HawkeyePeripheralDeviceStatus) success.a()).getVid(), this.$peripheral.getAddress(), epochMilli, ((HawkeyePeripheralDeviceStatus) success.a()).getTokenState().getNeedsRefresh(), this.$serverExpirationTimestamp));
                return new ju.a.Success(Unit.INSTANCE);
            }
            boolean needsRefresh = ((HawkeyePeripheralDeviceStatus) success.a()).getTokenState().getNeedsRefresh();
            Long serverTokenExpirationTimestamp = this.$serverExpirationTimestamp;
            if (serverTokenExpirationTimestamp == null) {
                serverTokenExpirationTimestamp = hawkeyeDeviceState.getServerTokenExpirationTimestamp();
            }
            this.this$0.deviceStateDao.c(HawkeyeDeviceState.b(hawkeyeDeviceState, null, null, epochMilli, needsRefresh, serverTokenExpirationTimestamp, 3, null));
            return new ju.a.Success(Unit.INSTANCE);
        }

        public final Object invoke(p0 p0Var, Continuation<? super ju.a<Unit>> continuation) {
            return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
        }
    }

    public e(@NotNull com.disney.wdpro.hawkeye.headless.device_db.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "deviceStateDao");
        this.deviceStateDao = bVar;
    }

    public static /* synthetic */ Object c(e eVar, com.disney.wdpro.hawkeye.headless.agt.e eVar2, Long l, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        return eVar.b(eVar2, l, continuation);
    }

    @Nullable
    public final Object b(@NotNull com.disney.wdpro.hawkeye.headless.agt.e eVar, @Nullable Long l, @NotNull Continuation<? super ju.a<Unit>> continuation) {
        return i.g(g1.b(), new a(eVar, this, l, null), continuation);
    }
}
