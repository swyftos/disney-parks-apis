package com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time;

import com.disney.wdpro.ma.orion.domain.repositories.eligibility.OrionEligibilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.eligibility.model.OrionYourGuestsModel;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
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

/* JADX INFO: loaded from: dlr-dex\classes9.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/eligibility/model/OrionYourGuestsModel;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$guestsEligibilityJob$1", f = "OrionGetGuestsEligibilityAndTimesUseCase.kt", i = {}, l = {42}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$guestsEligibilityJob$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionYourGuestsModel>>, Object> {
    final /* synthetic */ OrionProductType $productType;
    int label;
    final /* synthetic */ OrionGetGuestsEligibilityAndTimesUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$guestsEligibilityJob$1(OrionGetGuestsEligibilityAndTimesUseCaseImpl orionGetGuestsEligibilityAndTimesUseCaseImpl, OrionProductType orionProductType, Continuation<? super OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$guestsEligibilityJob$1> continuation) {
        super(2, continuation);
        this.this$0 = orionGetGuestsEligibilityAndTimesUseCaseImpl;
        this.$productType = orionProductType;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$guestsEligibilityJob$1(this.this$0, this.$productType, continuation);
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
        OrionEligibilityRepository orionEligibilityRepository = this.this$0.guestsRepository;
        OrionProductType orionProductType = this.$productType;
        this.label = 1;
        Object guestsEligibility = orionEligibilityRepository.getGuestsEligibility(orionProductType, this);
        return guestsEligibility == coroutine_suspended ? coroutine_suspended : guestsEligibility;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<OrionYourGuestsModel>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
