package com.disney.wdpro.glimmer.ui.main;

import android.view.View;
import com.disney.wdpro.glimmer.action.model.ShareGlimmerDataModel;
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
final class GlimmerMainActivity$prepareShareActivities$1$event$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ShareGlimmerDataModel $model;
    int label;
    final /* synthetic */ GlimmerMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerMainActivity$prepareShareActivities$1$event$1$1$1(GlimmerMainActivity glimmerMainActivity, ShareGlimmerDataModel shareGlimmerDataModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerMainActivity;
        this.$model = shareGlimmerDataModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerMainActivity$prepareShareActivities$1$event$1$1$1(this.this$0, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerMainActivity$prepareShareActivities$1$event$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        View view = this.this$0.loadingLayout;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingLayout");
            view = null;
        }
        view.setVisibility(8);
        TrafficControlAlertDialog.Companion companion = TrafficControlAlertDialog.INSTANCE;
        final GlimmerMainActivity glimmerMainActivity = this.this$0;
        final ShareGlimmerDataModel shareGlimmerDataModel = this.$model;
        companion.show(glimmerMainActivity, new TrafficControlAlertDialog.OnActionListener() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$prepareShareActivities$1$event$1$1$1.1
            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onLater() {
                glimmerMainActivity.finish();
            }

            @Override // com.disney.wdpro.mstemplate.view.TrafficControlAlertDialog.OnActionListener
            public void onRefresh() {
                glimmerMainActivity.prepareShareActivities(shareGlimmerDataModel);
            }
        });
        return Unit.INSTANCE;
    }
}
