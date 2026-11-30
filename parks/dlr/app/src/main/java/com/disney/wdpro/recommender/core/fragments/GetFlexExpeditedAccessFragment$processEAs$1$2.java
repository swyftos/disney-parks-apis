package com.disney.wdpro.recommender.core.fragments;

import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: dlr-dex\classes23.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/p0;", "", "<anonymous>", "(Lkotlinx/coroutines/p0;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.recommender.core.fragments.GetFlexExpeditedAccessFragment$processEAs$1$2", f = "GetFlexExpeditedAccessFragment.kt", i = {}, l = {347}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class GetFlexExpeditedAccessFragment$processEAs$1$2 extends SuspendLambda implements Function2<kotlinx.coroutines.p0, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $delay;
    int label;
    final /* synthetic */ GetFlexExpeditedAccessFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GetFlexExpeditedAccessFragment$processEAs$1$2(int i, GetFlexExpeditedAccessFragment getFlexExpeditedAccessFragment, Continuation<? super GetFlexExpeditedAccessFragment$processEAs$1$2> continuation) {
        super(2, continuation);
        this.$delay = i;
        this.this$0 = getFlexExpeditedAccessFragment;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GetFlexExpeditedAccessFragment$processEAs$1$2(this.$delay, this.this$0, continuation);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$delay;
            this.label = 1;
            if (kotlinx.coroutines.z0.b(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        PrePlanningFragment prePlanningFragment = this.this$0.getPrePlanningFragment();
        if ((prePlanningFragment != null ? prePlanningFragment.getCurrentFragment() : null) instanceof GetFlexExpeditedAccessFragment) {
            this.this$0.handleContinue();
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(kotlinx.coroutines.p0 p0Var, Continuation<? super Unit> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
