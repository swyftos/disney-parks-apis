package com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time;

import com.disney.wdpro.ma.orion.domain.repositories.availability.OrionAvailabilityRepository;
import com.disney.wdpro.ma.orion.domain.repositories.availability.model.OrionAvailableTimesWithGuestStatus;
import com.disney.wdpro.ma.orion.domain.repositories.model.common.OrionProductType;
import com.disney.wdpro.ma.support.core.result.Result;
import java.util.List;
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
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", "Lcom/disney/wdpro/ma/orion/domain/repositories/availability/model/OrionAvailableTimesWithGuestStatus;", "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.domain.repositories.usecases.select_time.OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$productAvailabilityJob$1", f = "OrionGetGuestsEligibilityAndTimesUseCase.kt", i = {}, l = {38}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$productAvailabilityJob$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends OrionAvailableTimesWithGuestStatus>>, Object> {
    final /* synthetic */ List<String> $guestIds;
    final /* synthetic */ String $parkId;
    final /* synthetic */ String $productId;
    final /* synthetic */ OrionProductType $productType;
    int label;
    final /* synthetic */ OrionGetGuestsEligibilityAndTimesUseCaseImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$productAvailabilityJob$1(OrionGetGuestsEligibilityAndTimesUseCaseImpl orionGetGuestsEligibilityAndTimesUseCaseImpl, OrionProductType orionProductType, String str, List<String> list, String str2, Continuation<? super OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$productAvailabilityJob$1> continuation) {
        super(2, continuation);
        this.this$0 = orionGetGuestsEligibilityAndTimesUseCaseImpl;
        this.$productType = orionProductType;
        this.$productId = str;
        this.$guestIds = list;
        this.$parkId = str2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionGetGuestsEligibilityAndTimesUseCaseImpl$getGuestEligibilityAndAvailableTimes$2$productAvailabilityJob$1(this.this$0, this.$productType, this.$productId, this.$guestIds, this.$parkId, continuation);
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
        OrionAvailabilityRepository orionAvailabilityRepository = this.this$0.productAvailabilityRepository;
        OrionProductType orionProductType = this.$productType;
        String str = this.$productId;
        List<String> list = this.$guestIds;
        String str2 = this.$parkId;
        this.label = 1;
        Object availableTimes = orionAvailabilityRepository.getAvailableTimes(orionProductType, str, list, str2, this);
        return availableTimes == coroutine_suspended ? coroutine_suspended : availableTimes;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<OrionAvailableTimesWithGuestStatus>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
