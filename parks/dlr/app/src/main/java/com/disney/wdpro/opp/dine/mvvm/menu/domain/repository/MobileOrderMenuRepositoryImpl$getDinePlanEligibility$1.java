package com.disney.wdpro.opp.dine.mvvm.menu.domain.repository;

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
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.menu.domain.repository.MobileOrderMenuRepositoryImpl", f = "MobileOrderMenuRepositoryImpl.kt", i = {0}, l = {50}, m = "getDinePlanEligibility-gIAlu-s", n = {"date"}, s = {"L$0"}, v = 1)
final class MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ MobileOrderMenuRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1(MobileOrderMenuRepositoryImpl mobileOrderMenuRepositoryImpl, Continuation<? super MobileOrderMenuRepositoryImpl$getDinePlanEligibility$1> continuation) {
        super(continuation);
        this.this$0 = mobileOrderMenuRepositoryImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objMo217getDinePlanEligibilitygIAlus = this.this$0.mo217getDinePlanEligibilitygIAlus(null, this);
        return objMo217getDinePlanEligibilitygIAlus == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objMo217getDinePlanEligibilitygIAlus : Result.box-impl(objMo217getDinePlanEligibilitygIAlus);
    }
}
