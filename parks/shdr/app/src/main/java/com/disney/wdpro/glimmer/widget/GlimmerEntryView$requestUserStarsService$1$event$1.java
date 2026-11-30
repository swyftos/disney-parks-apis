package com.disney.wdpro.glimmer.widget;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.disney.wdpro.glimmer.service.GlimmerService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes3.dex */
final class GlimmerEntryView$requestUserStarsService$1$event$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ GlimmerEntryView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GlimmerEntryView$requestUserStarsService$1$event$1(GlimmerEntryView glimmerEntryView, Continuation continuation) {
        super(2, continuation);
        this.this$0 = glimmerEntryView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$0(GlimmerEntryView glimmerEntryView) {
        Object context = glimmerEntryView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((FragmentActivity) context), Dispatchers.getMain(), null, new GlimmerEntryView$requestUserStarsService$1$event$1$1$1(glimmerEntryView, null), 2, null);
        return Unit.INSTANCE;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new GlimmerEntryView$requestUserStarsService$1$event$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((GlimmerEntryView$requestUserStarsService$1$event$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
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
        Context context = this.this$0.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        final GlimmerEntryView glimmerEntryView = this.this$0;
        Function0 function0 = new Function0() { // from class: com.disney.wdpro.glimmer.widget.GlimmerEntryView$requestUserStarsService$1$event$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: invoke */
            public final Object mo3339invoke() {
                return GlimmerEntryView$requestUserStarsService$1$event$1.invokeSuspend$lambda$0(glimmerEntryView);
            }
        };
        this.label = 1;
        Object userStarStatus = glimmerService.getUserStarStatus(context, function0, this);
        return userStarStatus == coroutine_suspended ? coroutine_suspended : userStarStatus;
    }
}
