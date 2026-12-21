package com.go.disney.disneycruise.athome.viewmodel;

import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AtHomePreferenceCenterViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.viewmodel.AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1", f = "AtHomePreferenceCenterViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.BooleanRef $isSubscriptionEnabled;
    int label;
    final /* synthetic */ AtHomePreferenceCenterViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1(AtHomePreferenceCenterViewModel atHomePreferenceCenterViewModel, Ref.BooleanRef booleanRef, Continuation<? super AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1> continuation) {
        super(2, continuation);
        this.this$0 = atHomePreferenceCenterViewModel;
        this.$isSubscriptionEnabled = booleanRef;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AtHomePreferenceCenterViewModel$getUMSubscriptionState$1$2$1(this.this$0, this.$isSubscriptionEnabled, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: kotlin.NoWhenBranchMatchedException */
    public final Object invokeSuspend(Object obj) throws NoWhenBranchMatchedException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.setLoadedState(this.$isSubscriptionEnabled.element);
        return Unit.INSTANCE;
    }
}
