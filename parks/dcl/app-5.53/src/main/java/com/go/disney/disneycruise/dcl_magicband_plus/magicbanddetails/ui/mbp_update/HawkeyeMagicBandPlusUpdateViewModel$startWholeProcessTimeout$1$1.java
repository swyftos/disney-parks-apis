package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$startWholeProcessTimeout$1$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {621, 624, 624}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeMagicBandPlusUpdateViewModel$startWholeProcessTimeout$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $timeoutInSeconds;
    Object L$0;
    int label;
    final /* synthetic */ HawkeyeMagicBandPlusUpdateViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeMagicBandPlusUpdateViewModel$startWholeProcessTimeout$1$1(int i, HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel, Continuation<? super HawkeyeMagicBandPlusUpdateViewModel$startWholeProcessTimeout$1$1> continuation) {
        super(2, continuation);
        this.$timeoutInSeconds = i;
        this.this$0 = hawkeyeMagicBandPlusUpdateViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HawkeyeMagicBandPlusUpdateViewModel$startWholeProcessTimeout$1$1(this.$timeoutInSeconds, this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0089, code lost:
    
        if (com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel.emitUpdateNotStarted$default(r6, (com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.models.InitialProblemType) r13, null, r12, 2, null) == r0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DLog.d("Whole process timeout time is: " + this.$timeoutInSeconds, new Object[0]);
            long millis = TimeUnit.SECONDS.toMillis((long) this.$timeoutInSeconds);
            this.label = 1;
            if (DelayKt.delay(millis, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else if (i == 2) {
            hawkeyeMagicBandPlusUpdateViewModel = (HawkeyeMagicBandPlusUpdateViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel2 = hawkeyeMagicBandPlusUpdateViewModel;
            this.L$0 = null;
            this.label = 3;
        } else {
            if (i != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        DLog.d("triggering timeout action", new Object[0]);
        Job job = this.this$0.updateJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        hawkeyeMagicBandPlusUpdateViewModel = this.this$0;
        this.L$0 = hawkeyeMagicBandPlusUpdateViewModel;
        this.label = 2;
        obj = hawkeyeMagicBandPlusUpdateViewModel.checkForConnectionFailure(this);
        if (obj != coroutine_suspended) {
            HawkeyeMagicBandPlusUpdateViewModel hawkeyeMagicBandPlusUpdateViewModel3 = hawkeyeMagicBandPlusUpdateViewModel;
            this.L$0 = null;
            this.label = 3;
        }
        return coroutine_suspended;
    }
}
