package com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case;

import com.disney.wdpro.fnb.commons.compose.ui.components.location.FetchHomeLocationsUseCaseImpl;
import com.disney.wdpro.opp.dine.service.model.OppVnInitErrorType;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: classes15.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/p0;", "Lkotlin/Result;", FetchHomeLocationsUseCaseImpl.EMPTY_STRING, "<anonymous>", "(Lkotlinx/coroutines/p0;)Lkotlin/Result;"}, k = OppVnInitErrorType.VN_CORE_MODULE_ERROR, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.opp.dine.mvvm.wasabi.domain.use_case.CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1", f = "CancelBeingPreparedFoodPodOrderRunnerImpl.kt", i = {}, l = {24}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends Unit>>, Object> {
    final /* synthetic */ String $orderId;
    int label;
    final /* synthetic */ CancelBeingPreparedFoodPodOrderRunnerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1(CancelBeingPreparedFoodPodOrderRunnerImpl cancelBeingPreparedFoodPodOrderRunnerImpl, String str, Continuation<? super CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1> continuation) {
        super(2, continuation);
        this.this$0 = cancelBeingPreparedFoodPodOrderRunnerImpl;
        this.$orderId = str;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CancelBeingPreparedFoodPodOrderRunnerImpl$cancel$1$result$1(this.this$0, this.$orderId, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object objMo345invokegIAlus;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            CancelBeingPreparedFoodPodOrderUseCase cancelBeingPreparedFoodPodOrderUseCase = this.this$0.useCase;
            String str = this.$orderId;
            this.label = 1;
            objMo345invokegIAlus = cancelBeingPreparedFoodPodOrderUseCase.mo345invokegIAlus(str, this);
            if (objMo345invokegIAlus == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            objMo345invokegIAlus = ((Result) obj).unbox-impl();
        }
        return Result.box-impl(objMo345invokegIAlus);
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<Unit>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
