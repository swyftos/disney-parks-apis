package com.disney.wdpro.glimmer.ui.binding;

import com.disney.wdpro.glimmer.service.GlimmerService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerBindingTicketsActivity$linkTicket$1$event$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $vid;
    int label;
    final /* synthetic */ GlimmerBindingTicketsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerBindingTicketsActivity$linkTicket$1$event$1(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerBindingTicketsActivity;
        this.$vid = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerBindingTicketsActivity$linkTicket$1$event$1(this.this$0, this.$vid, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerBindingTicketsActivity$linkTicket$1$event$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
        GlimmerService glimmerService = this.this$0.getGlimmerService();
        String str = this.$vid;
        this.label = 1;
        Object objBindTicket = glimmerService.bindTicket(str, this);
        return objBindTicket == coroutine_suspended ? coroutine_suspended : objBindTicket;
    }
}
