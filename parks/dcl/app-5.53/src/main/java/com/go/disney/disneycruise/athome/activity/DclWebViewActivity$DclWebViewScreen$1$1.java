package com.go.disney.disneycruise.athome.activity;

import androidx.compose.runtime.State;
import com.go.disney.disneycruise.R$color;
import com.go.disney.disneycruise.athome.adapter.delegate.DelegateType;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: DclWebViewActivity.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.athome.activity.DclWebViewActivity$DclWebViewScreen$1$1", f = "DclWebViewActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class DclWebViewActivity$DclWebViewScreen$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ State<Boolean> $showLoading$delegate;
    final /* synthetic */ State<Boolean> $visibleState$delegate;
    int label;
    final /* synthetic */ DclWebViewActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DclWebViewActivity$DclWebViewScreen$1$1(DclWebViewActivity dclWebViewActivity, State<Boolean> state, State<Boolean> state2, Continuation<? super DclWebViewActivity$DclWebViewScreen$1$1> continuation) {
        super(2, continuation);
        this.this$0 = dclWebViewActivity;
        this.$showLoading$delegate = state;
        this.$visibleState$delegate = state2;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DclWebViewActivity$DclWebViewScreen$1$1(this.this$0, this.$showLoading$delegate, this.$visibleState$delegate, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (DclWebViewActivity.DclWebViewScreen$lambda$2(this.$showLoading$delegate)) {
                this.this$0.applyStatusBar(R$color.white);
            } else if (DclWebViewActivity.DclWebViewScreen$lambda$1(this.$visibleState$delegate) && !this.this$0.isClosing) {
                this.this$0.applyStatusBar(R$color.snowball_blue_native);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
