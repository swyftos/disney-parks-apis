package com.go.disney.disneycruise.chat.presentation.viewmodels;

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
import org.jivesoftware.smack.SmackException;
import org.jivesoftware.smack.XMPPException;

/* JADX INFO: compiled from: InterstitialQueueViewModel.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes5.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 1, 0}, xi = DelegateType.PAST_VOYAGE_STATEROOM_DETAIL)
@DebugMetadata(c = "com.go.disney.disneycruise.chat.presentation.viewmodels.InterstitialQueueViewModel$4$2", f = "InterstitialQueueViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class InterstitialQueueViewModel$4$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InterstitialQueueViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InterstitialQueueViewModel$4$2(InterstitialQueueViewModel interstitialQueueViewModel, Continuation<? super InterstitialQueueViewModel$4$2> continuation) {
        super(2, continuation);
        this.this$0 = interstitialQueueViewModel;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InterstitialQueueViewModel$4$2(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NoResponseException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.SmackException$NotConnectedException */
    /* JADX INFO: Thrown type has an unknown type hierarchy: org.jivesoftware.smack.XMPPException$XMPPErrorException */
    public final Object invokeSuspend(Object obj) throws SmackException.NotConnectedException, SmackException.NoResponseException, InterruptedException, XMPPException.XMPPErrorException {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.workgroupManager.departQueue();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
