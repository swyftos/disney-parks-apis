package com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case;

import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: dlr-dex\classes14.dex */
@Metadata(k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.dine_plan_cart.domain.use_case.GetUpsellProductUseCase", f = "GetUpsellProductUseCase.kt", i = {}, l = {24}, m = "invoke-CmtIpJM", n = {}, s = {}, v = 1)
final class GetUpsellProductUseCase$invoke$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GetUpsellProductUseCase this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetUpsellProductUseCase$invoke$1(GetUpsellProductUseCase getUpsellProductUseCase, Continuation<? super GetUpsellProductUseCase$invoke$1> continuation) {
        super(continuation);
        this.this$0 = getUpsellProductUseCase;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.m107invokeCmtIpJM(this);
    }
}
