package com.disney.wdpro.glimmer.widget;

import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerEntryView$requestUserStarsService$1$event$1$1$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ GlimmerEntryView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerEntryView$requestUserStarsService$1$event$1$1$1(GlimmerEntryView glimmerEntryView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerEntryView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerEntryView$requestUserStarsService$1$event$1$1$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerEntryView$requestUserStarsService$1$event$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TrafficControlAlertDialog.Companion companion = TrafficControlAlertDialog.INSTANCE;
        Object context = this.this$0.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        final GlimmerEntryView glimmerEntryView = this.this$0;
        companion.show((FragmentActivity) context, new TrafficControlAlertDialog.OnActionListener() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$requestUserStarsService$1$event$1$1$1.1
            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onLater() {
                ComponentActivity context2 = glimmerEntryView.getContext();
                Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                ((FragmentActivity) context2).finish();
            }

            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onRefresh() {
                glimmerEntryView.requestUserStarsService();
            }
        });
        return Unit.INSTANCE;
    }
}
