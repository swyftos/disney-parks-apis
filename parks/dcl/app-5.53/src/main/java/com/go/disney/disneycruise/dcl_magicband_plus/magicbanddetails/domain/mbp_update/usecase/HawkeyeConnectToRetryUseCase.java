package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase;

import com.disney.wdpro.hawkeye.headless.api.HawkeyeHeadless;
import com.disney.wdpro.hawkeye.headless.api.hub.MagicBandPlusHub;
import com.disney.wdpro.hawkeye.headless.api.model.HawkeyeConnectionRetryStrategyType;
import com.disney.wdpro.hawkeye.headless.result.HawkeyeResult;
import com.disney.wdpro.ma.support.core.result.Result;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.result.ResultExtKt;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: HawkeyeConnectToRetryUseCase.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J.\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\b0\u0007j\b\u0012\u0004\u0012\u00020\b`\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0086B¢\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Lcom/go/disney/disneycruise/dcl_magicband_plus/magicbanddetails/domain/mbp_update/usecase/HawkeyeConnectToRetryUseCase;", "", "headlessApi", "Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;", "<init>", "(Lcom/disney/wdpro/hawkeye/headless/api/HawkeyeHeadless;)V", "invoke", "Lcom/disney/wdpro/ma/support/core/result/Result;", "", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "mbpHub", "Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;", "connectionTimeoutSeconds", "", "(Lcom/disney/wdpro/hawkeye/headless/api/hub/MagicBandPlusHub;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dcl-magicband-plus_release"}, k = 1, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
public final class HawkeyeConnectToRetryUseCase {
    private final HawkeyeHeadless headlessApi;

    /* JADX INFO: renamed from: com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.HawkeyeConnectToRetryUseCase$invoke$1, reason: invalid class name */
    /* JADX INFO: compiled from: HawkeyeConnectToRetryUseCase.kt */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
    @DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.domain.mbp_update.usecase.HawkeyeConnectToRetryUseCase", f = "HawkeyeConnectToRetryUseCase.kt", i = {}, l = {DelegateType.MY_PLAN_DAY_ITEM}, m = "invoke", n = {}, s = {})
    static final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return HawkeyeConnectToRetryUseCase.this.invoke(null, 0, this);
        }
    }

    @Inject
    public HawkeyeConnectToRetryUseCase(HawkeyeHeadless hawkeyeHeadless) {
        Intrinsics.checkNotNullParameter(hawkeyeHeadless, "headlessApi");
        this.headlessApi = hawkeyeHeadless;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object invoke(MagicBandPlusHub magicBandPlusHub, int i, Continuation<? super Result<Unit>> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i2 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object objConnect = anonymousClass2.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = anonymousClass2.label;
        if (i3 == 0) {
            ResultKt.throwOnFailure(objConnect);
            long millis = TimeUnit.SECONDS.toMillis(i);
            HawkeyeHeadless hawkeyeHeadless = this.headlessApi;
            HawkeyeConnectionRetryStrategyType.WithRetry withRetry = HawkeyeConnectionRetryStrategyType.WithRetry.box-impl(HawkeyeConnectionRetryStrategyType.WithRetry.constructor-impl((((int) millis) / 30000) + 1));
            anonymousClass2.label = 1;
            objConnect = hawkeyeHeadless.connect(magicBandPlusHub, millis, withRetry, anonymousClass2);
            if (objConnect == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(objConnect);
        }
        return ResultExtKt.toMAResult((HawkeyeResult) objConnect);
    }
}
