package com.disney.wdpro.hawkeye.headless.agt.directive;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: compiled from: HawkeyeAGTDirectiveExecutor.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0001*\u00020\u0003H\u008a@"}, d2 = {"<anonymous>", "Lcom/disney/wdpro/hawkeye/headless/agt/directive/HawkeyeAGTDirectiveResponse;", "T", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.agt.directive.HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1", f = "HawkeyeAGTDirectiveExecutor.kt", i = {}, l = {148}, m = "invokeSuspend", n = {}, s = {})
final class HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super HawkeyeAGTDirectiveResponse>, Object> {
    int label;
    final /* synthetic */ HawkeyeAGTDirectiveExecutorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1(HawkeyeAGTDirectiveExecutorImpl hawkeyeAGTDirectiveExecutorImpl, Continuation<? super HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1> continuation) {
        super(2, continuation);
        this.this$0 = hawkeyeAGTDirectiveExecutorImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super HawkeyeAGTDirectiveResponse> continuation) {
        return ((HawkeyeAGTDirectiveExecutorImpl$execute$2$1$response$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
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
        Channel channel = this.this$0.responseChannel;
        this.label = 1;
        Object objReceive = channel.receive(this);
        return objReceive == coroutine_suspended ? coroutine_suspended : objReceive;
    }
}
