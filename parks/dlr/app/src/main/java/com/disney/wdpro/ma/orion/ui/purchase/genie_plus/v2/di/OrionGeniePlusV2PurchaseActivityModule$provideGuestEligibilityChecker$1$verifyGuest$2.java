package com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di;

import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionUserEligibility;
import com.disney.wdpro.ma.orion.domain.usecases.OrionGetUserEligibilityUseCase;
import com.disney.wdpro.ma.support.core.result.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.p0;

/* JADX INFO: loaded from: dlr-dex\classes12.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/model/common/OrionUserEligibility;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.ui.purchase.genie_plus.v2.di.OrionGeniePlusV2PurchaseActivityModule$provideGuestEligibilityChecker$1$verifyGuest$2", f = "OrionGeniePlusV2PurchaseActivityModule.kt", i = {}, l = {66}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionGeniePlusV2PurchaseActivityModule$provideGuestEligibilityChecker$1$verifyGuest$2 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionUserEligibility>>, Object> {
    final /* synthetic */ OrionGetUserEligibilityUseCase $getUserEligibilityUseCase;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionGeniePlusV2PurchaseActivityModule$provideGuestEligibilityChecker$1$verifyGuest$2(OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase, Continuation<? super OrionGeniePlusV2PurchaseActivityModule$provideGuestEligibilityChecker$1$verifyGuest$2> continuation) {
        super(2, continuation);
        this.$getUserEligibilityUseCase = orionGetUserEligibilityUseCase;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionGeniePlusV2PurchaseActivityModule$provideGuestEligibilityChecker$1$verifyGuest$2(this.$getUserEligibilityUseCase, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        OrionGetUserEligibilityUseCase orionGetUserEligibilityUseCase = this.$getUserEligibilityUseCase;
        this.label = 1;
        Object objInvoke = orionGetUserEligibilityUseCase.invoke(this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<OrionUserEligibility>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
