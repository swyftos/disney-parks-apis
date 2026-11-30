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
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.change_arrival_window.domain.use_case.UpdateArrivalWindowsUseCaseImpl", f = "UpdateArrivalWindowsUseCaseImpl.kt", i = {0, 0, 0}, l = {19}, m = "invoke-0E7RQCE", n = {"order", "newOfferId", "builder"}, s = {"L$0", "L$1", "L$2"}, v = 1)
final class UpdateArrivalWindowsUseCaseImpl$invoke$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ UpdateArrivalWindowsUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdateArrivalWindowsUseCaseImpl$invoke$1(UpdateArrivalWindowsUseCaseImpl updateArrivalWindowsUseCaseImpl, Continuation<? super UpdateArrivalWindowsUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = updateArrivalWindowsUseCaseImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo82invoke0E7RQCE = this.this$0.mo82invoke0E7RQCE(null, null, this);
        return objMo82invoke0E7RQCE == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo82invoke0E7RQCE : Result.box-impl(objMo82invoke0E7RQCE);
    }
}
