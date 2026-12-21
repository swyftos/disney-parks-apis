package com.disney.wdpro.hawkeye.headless.api.usecases;

import com.disney.wdpro.hawkeye.headless.agt.HawkeyeAGTPeripheral;
import com.disney.wdpro.hawkeye.headless.agt.model.HawkeyePeripheralDeviceStatus;
import com.disney.wdpro.hawkeye.headless.agt.proto.v3.CapabilityInterfaces.Alexa;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceState;
import com.disney.wdpro.hawkeye.headless.device_db.HawkeyeDeviceStateDao;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: compiled from: HawkeyeUpdateTokenStateForMbpUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J+\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0086Bø\u0001\u0000¢\u0006\u0002\u0010\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/api/usecases/HawkeyeUpdateTokenStateForMbpUseCase;", "", "deviceStateDao", "Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;", "(Lcom/disney/wdpro/hawkeye/headless/device_db/HawkeyeDeviceStateDao;)V", "invoke", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "peripheral", "Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;", "serverExpirationTimestamp", "", "(Lcom/disney/wdpro/hawkeye/headless/agt/HawkeyeAGTPeripheral;Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hawkeye-headless-api_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final class HawkeyeUpdateTokenStateForMbpUseCase {
    private final HawkeyeDeviceStateDao deviceStateDao;

    public HawkeyeUpdateTokenStateForMbpUseCase(HawkeyeDeviceStateDao deviceStateDao) {
        Intrinsics.checkNotNullParameter(deviceStateDao, "deviceStateDao");
        this.deviceStateDao = deviceStateDao;
    }

    public static /* synthetic */ Object invoke$default(HawkeyeUpdateTokenStateForMbpUseCase hawkeyeUpdateTokenStateForMbpUseCase, HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Long l, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            l = null;
        }
        return hawkeyeUpdateTokenStateForMbpUseCase.invoke(hawkeyeAGTPeripheral, l, continuation);
    }

    /* JADX INFO: renamed from: com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeUpdateTokenStateForMbpUseCase$invoke$2, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeUpdateTokenStateForMbpUseCase.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/result/HawkeyeResult;", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
    @DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.api.usecases.HawkeyeUpdateTokenStateForMbpUseCase$invoke$2", f = "HawkeyeUpdateTokenStateForMbpUseCase.kt", i = {}, l = {Alexa.ErrorResponse.Type.TEMPERATURE_VALUE_OUT_OF_RANGE_VALUE}, m = "invokeSuspend", n = {}, s = {})
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeResult<? extends Unit>>, Object> {
        final /* synthetic */ HawkeyeAGTPeripheral $peripheral;
        final /* synthetic */ Long $serverExpirationTimestamp;
        int label;
        final /* synthetic */ HawkeyeUpdateTokenStateForMbpUseCase this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, HawkeyeUpdateTokenStateForMbpUseCase hawkeyeUpdateTokenStateForMbpUseCase, Long l, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$peripheral = hawkeyeAGTPeripheral;
            this.this$0 = hawkeyeUpdateTokenStateForMbpUseCase;
            this.$serverExpirationTimestamp = l;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$peripheral, this.this$0, this.$serverExpirationTimestamp, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<? extends Unit>> continuation) {
            return invoke2(coroutineScope, (Continuation<? super HawkeyeResult<Unit>>) continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super HawkeyeResult<Unit>> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                HawkeyeAGTPeripheral hawkeyeAGTPeripheral = this.$peripheral;
                this.label = 1;
                obj = hawkeyeAGTPeripheral.getDeviceStatus(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            HawkeyeResult hawkeyeResult = (HawkeyeResult) obj;
            if (hawkeyeResult instanceof HawkeyeResult.Failure) {
                return hawkeyeResult;
            }
            if (!(hawkeyeResult instanceof HawkeyeResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            HawkeyeResult.Success success = (HawkeyeResult.Success) hawkeyeResult;
            HawkeyeDeviceState hawkeyeDeviceState = this.this$0.deviceStateDao.get(((HawkeyePeripheralDeviceStatus) success.getData()).getVid());
            long epochMilli = Instant.now().toEpochMilli() + ((HawkeyePeripheralDeviceStatus) success.getData()).getTokenState().getTimeToExpirationInMillis();
            if (hawkeyeDeviceState != null) {
                boolean needsRefresh = ((HawkeyePeripheralDeviceStatus) success.getData()).getTokenState().getNeedsRefresh();
                Long serverTokenExpirationTimestamp = this.$serverExpirationTimestamp;
                if (serverTokenExpirationTimestamp == null) {
                    serverTokenExpirationTimestamp = hawkeyeDeviceState.getServerTokenExpirationTimestamp();
                }
                this.this$0.deviceStateDao.update(HawkeyeDeviceState.copy$default(hawkeyeDeviceState, null, null, epochMilli, needsRefresh, serverTokenExpirationTimestamp, 3, null));
                return new HawkeyeResult.Success(Unit.INSTANCE);
            }
            this.this$0.deviceStateDao.insert(new HawkeyeDeviceState(((HawkeyePeripheralDeviceStatus) success.getData()).getVid(), this.$peripheral.getAddress(), epochMilli, ((HawkeyePeripheralDeviceStatus) success.getData()).getTokenState().getNeedsRefresh(), this.$serverExpirationTimestamp));
            return new HawkeyeResult.Success(Unit.INSTANCE);
        }
    }

    public final Object invoke(HawkeyeAGTPeripheral hawkeyeAGTPeripheral, Long l, Continuation<? super HawkeyeResult<Unit>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new AnonymousClass2(hawkeyeAGTPeripheral, this, l, null), continuation);
    }
}
