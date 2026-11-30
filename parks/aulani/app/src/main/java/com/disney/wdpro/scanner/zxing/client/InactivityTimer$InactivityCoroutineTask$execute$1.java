package com.disney.wdpro.scanner.zxing.client;

import com.adobe.marketing.mobile.aepcomposeui.AepUIConstants;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: InactivityTimer.kt */
/* JADX INFO: loaded from: aulani-dex\classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = AepUIConstants.DefaultAepUIStyle.IMAGE_PROGRESS_SPINNER_SIZE)
@DebugMetadata(c = "com.disney.wdpro.scanner.zxing.client.InactivityTimer$InactivityCoroutineTask$execute$1", f = "InactivityTimer.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
final class InactivityTimer$InactivityCoroutineTask$execute$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ InactivityTimer.InactivityCoroutineTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    InactivityTimer$InactivityCoroutineTask$execute$1(InactivityTimer.InactivityCoroutineTask inactivityCoroutineTask, Continuation<? super InactivityTimer$InactivityCoroutineTask$execute$1> continuation) {
        super(2, continuation);
        this.this$0 = inactivityCoroutineTask;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InactivityTimer$InactivityCoroutineTask$execute$1(this.this$0, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            if (this.this$0.doInBackground((Continuation) this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}
