package com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case;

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
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.restaurant.domain.use_case.FetchArrivalWindowsUseCaseImpl", f = "FetchArrivalWindowsUseCaseImpl.kt", i = {0}, l = {18}, m = "invoke-gIAlu-s", n = {"facilityId"}, s = {"L$0"}, v = 1)
final class FetchArrivalWindowsUseCaseImpl$invoke$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FetchArrivalWindowsUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FetchArrivalWindowsUseCaseImpl$invoke$1(FetchArrivalWindowsUseCaseImpl fetchArrivalWindowsUseCaseImpl, Continuation<? super FetchArrivalWindowsUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = fetchArrivalWindowsUseCaseImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo301invokegIAlus = this.this$0.mo301invokegIAlus(null, this);
        return objMo301invokegIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo301invokegIAlus : Result.box-impl(objMo301invokegIAlus);
    }
}
