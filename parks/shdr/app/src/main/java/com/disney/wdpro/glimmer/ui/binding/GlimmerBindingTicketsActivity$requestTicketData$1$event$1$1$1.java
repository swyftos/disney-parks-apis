package com.disney.wdpro.glimmer.ui.binding;

import com.disney.wdpro.commons.utils.ActivityManager;
import com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity;
import com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerBindingTicketsActivity$requestTicketData$1$event$1$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ GlimmerBindingTicketsActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerBindingTicketsActivity$requestTicketData$1$event$1$1$1(GlimmerBindingTicketsActivity glimmerBindingTicketsActivity, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerBindingTicketsActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerBindingTicketsActivity$requestTicketData$1$event$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerBindingTicketsActivity$requestTicketData$1$event$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TrafficControlAlertDialog.Companion companion = TrafficControlAlertDialog.INSTANCE;
        final GlimmerBindingTicketsActivity glimmerBindingTicketsActivity = this.this$0;
        companion.show(glimmerBindingTicketsActivity, new TrafficControlAlertDialog.OnActionListener() { // from class: com.disney.wdpro.glimmer.ui.binding.GlimmerBindingTicketsActivity$requestTicketData$1$event$1$1$1.1
            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onLater() {
                ActivityManager.getInstance().clearTop(GlimmerMainActivity.class, false);
            }

            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onRefresh() {
                glimmerBindingTicketsActivity.requestTicketData();
            }
        });
        return Unit.INSTANCE;
    }
}
