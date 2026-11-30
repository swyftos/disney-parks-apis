package com.disney.wdpro.ma.orion.payments.ui.one_click;

import com.disney.wdpro.ma.orion.domain.usecases.OrionGetGuestPhoneNumberUseCase;
import com.disney.wdpro.ma.support.analytics.slist.MAAnalyticsSList;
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

/* JADX INFO: loaded from: dlr-dex\classes10.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003*\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/p0;", "Lcom/disney/wdpro/ma/support/core/result/Result;", MAAnalyticsSList.EMPTY, "Lcom/disney/wdpro/ma/support/core/result/MAResult;", "<anonymous>", "(Lkotlinx/coroutines/p0;)Lcom/disney/wdpro/ma/support/core/result/Result;"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.ma.orion.payments.ui.one_click.OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1", f = "OrionOneClickViewModel.kt", i = {}, l = {501}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1 extends SuspendLambda implements Function2<p0, Continuation<? super Result<? extends String>>, Object> {
    int label;
    final /* synthetic */ OrionOneClickViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(OrionOneClickViewModel orionOneClickViewModel, Continuation<? super OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1> continuation) {
        super(2, continuation);
        this.this$0 = orionOneClickViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OrionOneClickViewModel$cardsReadyToProcess$1$3$1$phoneNumber$1(this.this$0, continuation);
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
        OrionGetGuestPhoneNumberUseCase orionGetGuestPhoneNumberUseCase = this.this$0.getGuestPhone;
        this.label = 1;
        Object objInvoke = orionGetGuestPhoneNumberUseCase.invoke(this);
        return objInvoke == coroutine_suspended ? coroutine_suspended : objInvoke;
    }

    public final Object invoke(p0 p0Var, Continuation<? super Result<String>> continuation) {
        return create(p0Var, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
