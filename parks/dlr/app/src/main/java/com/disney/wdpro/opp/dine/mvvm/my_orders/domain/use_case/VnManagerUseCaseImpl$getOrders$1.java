package com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case;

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
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.my_orders.domain.use_case.VnManagerUseCaseImpl", f = "VnManagerUseCaseImpl.kt", i = {}, l = {37}, m = "getOrders-IoAF18A", n = {}, s = {}, v = 1)
final class VnManagerUseCaseImpl$getOrders$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ VnManagerUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VnManagerUseCaseImpl$getOrders$1(VnManagerUseCaseImpl vnManagerUseCaseImpl, Continuation<? super VnManagerUseCaseImpl$getOrders$1> continuation) {
        super(continuation);
        this.this$0 = vnManagerUseCaseImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo243getOrdersIoAF18A = this.this$0.mo243getOrdersIoAF18A(this);
        return objMo243getOrdersIoAF18A == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo243getOrdersIoAF18A : Result.box-impl(objMo243getOrdersIoAF18A);
    }
}
