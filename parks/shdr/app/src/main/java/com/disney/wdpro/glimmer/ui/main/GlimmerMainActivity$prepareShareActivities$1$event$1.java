package com.disney.wdpro.glimmer.ui.main;

import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.glimmer.action.model.ShareGlimmerDataModel;
import com.disney.wdpro.glimmer.service.GlimmerService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerMainActivity$prepareShareActivities$1$event$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ShareGlimmerDataModel $model;
    int label;
    final /* synthetic */ GlimmerMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerMainActivity$prepareShareActivities$1$event$1(GlimmerMainActivity glimmerMainActivity, ShareGlimmerDataModel shareGlimmerDataModel, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerMainActivity;
        this.$model = shareGlimmerDataModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(GlimmerMainActivity glimmerMainActivity, ShareGlimmerDataModel shareGlimmerDataModel) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(glimmerMainActivity), Dispatchers.getMain(), null, new GlimmerMainActivity$prepareShareActivities$1$event$1$1$1(glimmerMainActivity, shareGlimmerDataModel, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerMainActivity$prepareShareActivities$1$event$1(this.this$0, this.$model, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerMainActivity$prepareShareActivities$1$event$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        String shareType = this.$model.getShareType();
        final GlimmerMainActivity glimmerMainActivity = this.this$0;
        final ShareGlimmerDataModel shareGlimmerDataModel = this.$model;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.glimmer.ui.main.GlimmerMainActivity$prepareShareActivities$1$event$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return GlimmerMainActivity$prepareShareActivities$1$event$1.invokeSuspend$lambda$0(glimmerMainActivity, shareGlimmerDataModel);
            }
        };
        this.label = 1;
        Object objSharePosterData = glimmerService.sharePosterData(shareType, function0, this);
        return objSharePosterData == coroutine_suspended ? coroutine_suspended : objSharePosterData;
    }
}
