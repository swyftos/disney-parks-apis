package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository;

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
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.repository.MobileOrderDinePlanCartRepositoryImpl", f = "MobileOrderDinePlanCartRepositoryImpl.kt", i = {}, l = {59}, m = "requestApplicability-IoAF18A", n = {}, s = {}, v = 1)
final class MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MobileOrderDinePlanCartRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1(MobileOrderDinePlanCartRepositoryImpl mobileOrderDinePlanCartRepositoryImpl, Continuation<? super MobileOrderDinePlanCartRepositoryImpl$requestApplicability$1> continuation) {
        super(continuation);
        this.this$0 = mobileOrderDinePlanCartRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo95requestApplicabilityIoAF18A = this.this$0.mo95requestApplicabilityIoAF18A(this);
        return objMo95requestApplicabilityIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo95requestApplicabilityIoAF18A : Result.box-impl(objMo95requestApplicabilityIoAF18A);
    }
}
