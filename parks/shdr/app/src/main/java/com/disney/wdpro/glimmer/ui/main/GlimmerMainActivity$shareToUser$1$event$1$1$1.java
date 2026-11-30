package com.disney.wdpro.glimmer.ui.main;

import com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerMainActivity$shareToUser$1$event$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $savePicture;
    int label;
    final /* synthetic */ GlimmerMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerMainActivity$shareToUser$1$event$1$1$1(GlimmerMainActivity glimmerMainActivity, boolean z, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerMainActivity;
        this.$savePicture = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerMainActivity$shareToUser$1$event$1$1$1(this.this$0, this.$savePicture, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerMainActivity$shareToUser$1$event$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        TrafficControlAlertDialog.Companion companion = TrafficControlAlertDialog.INSTANCE;
        final GlimmerMainActivity glimmerMainActivity = this.this$0;
        final boolean z = this.$savePicture;
        companion.show(glimmerMainActivity, new TrafficControlAlertDialog.OnActionListener() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$shareToUser$1$event$1$1$1.1
            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onLater() {
                glimmerMainActivity.finish();
            }

            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onRefresh() {
                glimmerMainActivity.shareToUser(z);
            }
        });
        return Unit.INSTANCE;
    }
}
