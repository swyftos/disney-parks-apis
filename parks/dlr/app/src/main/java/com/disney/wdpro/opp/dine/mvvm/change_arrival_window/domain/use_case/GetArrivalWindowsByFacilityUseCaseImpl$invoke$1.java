package com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.GetArrivalWindowsByFacilityUseCaseImpl", f = "GetArrivalWindowsByFacilityUseCaseImpl.kt", i = {0, 0, 0}, l = {20}, m = "invoke-BWLJW6A", n = {"facilityId", "startTime", "endTime"}, s = {"L$0", "L$1", "L$2"}, v = 1)
final class GetArrivalWindowsByFacilityUseCaseImpl$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetArrivalWindowsByFacilityUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetArrivalWindowsByFacilityUseCaseImpl$invoke$1(GetArrivalWindowsByFacilityUseCaseImpl getArrivalWindowsByFacilityUseCaseImpl, Continuation<? super GetArrivalWindowsByFacilityUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = getArrivalWindowsByFacilityUseCaseImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo80invokeBWLJW6A = this.this$0.mo80invokeBWLJW6A(null, null, null, this);
        return objMo80invokeBWLJW6A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo80invokeBWLJW6A : Result.box-impl(objMo80invokeBWLJW6A);
    }
}
