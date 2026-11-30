package com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case;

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
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.promo.domain.use_case.FetchPromotionsUseCaseImpl", f = "FetchPromotionsUseCaseImpl.kt", i = {}, l = {13}, m = "invoke-IoAF18A", n = {}, s = {}, v = 1)
final class FetchPromotionsUseCaseImpl$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FetchPromotionsUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FetchPromotionsUseCaseImpl$invoke$1(FetchPromotionsUseCaseImpl fetchPromotionsUseCaseImpl, Continuation<? super FetchPromotionsUseCaseImpl$invoke$1> continuation) {
        super(continuation);
        this.this$0 = fetchPromotionsUseCaseImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo288invokeIoAF18A = this.this$0.mo288invokeIoAF18A(this);
        return objMo288invokeIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo288invokeIoAF18A : Result.box-impl(objMo288invokeIoAF18A);
    }
}
