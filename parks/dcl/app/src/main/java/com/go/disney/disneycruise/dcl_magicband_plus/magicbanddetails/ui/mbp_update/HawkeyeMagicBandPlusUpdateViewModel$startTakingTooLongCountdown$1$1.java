package com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update;

import com.disney.wdpro.dlog.DLog;
import com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.cms.manage.magicbandplus.update.HawkeyeSoftwareUpdateType;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: HawkeyeMagicBandPlusUpdateViewModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = 48)
@DebugMetadata(c = "com.go.disney.disneycruise.dcl_magicband_plus.magicbanddetails.ui.mbp_update.HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1", f = "HawkeyeMagicBandPlusUpdateViewModel.kt", i = {}, l = {605, 607}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Continuation<? super Unit>, Object> $onTakingTooLong;
    final /* synthetic */ Map<HawkeyeSoftwareUpdateType, Integer> $takingTooLongTimes;
    final /* synthetic */ HawkeyeSoftwareUpdateType $updateType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1(Map<HawkeyeSoftwareUpdateType, Integer> map, HawkeyeSoftwareUpdateType hawkeyeSoftwareUpdateType, Function1<? super Continuation<? super Unit>, ? extends Object> function1, Continuation<? super HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1> continuation) {
        super(2, continuation);
        this.$takingTooLongTimes = map;
        this.$updateType = hawkeyeSoftwareUpdateType;
        this.$onTakingTooLong = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1(this.$takingTooLongTimes, this.$updateType, this.$onTakingTooLong, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((HawkeyeMagicBandPlusUpdateViewModel$startTakingTooLongCountdown$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0071, code lost:
    
        if (r8.invoke(r7) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Integer numBoxLong = this.$takingTooLongTimes.get(this.$updateType);
            if (numBoxLong == null) {
                numBoxLong = Boxing.boxLong(420L);
            }
            DLog.d("Waiting for " + numBoxLong + " seconds to trigger the message", new Object[0]);
            long millis = TimeUnit.SECONDS.toMillis(numBoxLong.longValue());
            this.label = 1;
            if (DelayKt.delay(millis, this) != coroutine_suspended) {
            }
            return coroutine_suspended;
        }
        if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
        DLog.d("Taking too long was triggered.", new Object[0]);
        Function1<Continuation<? super Unit>, Object> function1 = this.$onTakingTooLong;
        this.label = 2;
    }
}
