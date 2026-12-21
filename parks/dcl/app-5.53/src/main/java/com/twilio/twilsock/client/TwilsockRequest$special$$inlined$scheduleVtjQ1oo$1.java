package com.twilio.twilsock.client;

import com.twilio.util.ErrorInfo;
import com.twilio.util.ErrorReason;
import com.twilio.util.Timer;
import com.twilio.util.TwilioException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: renamed from: com.twilio.twilsock.client.TwilsockRequest$special$$inlined$schedule-VtjQ1oo$1, reason: invalid class name */
/* JADX INFO: compiled from: Timer.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@¨\u0006\u0003"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/twilio/util/Timer$schedule$1"}, k = 3, mv = {1, 9, 0}, xi = 48)
@DebugMetadata(c = "com.twilio.twilsock.client.TwilsockRequest$special$$inlined$schedule-VtjQ1oo$1", f = "TwilsockRequest.kt", i = {}, l = {26}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nTimer.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Timer.kt\ncom/twilio/util/Timer$schedule$1\n+ 2 TwilsockRequest.kt\ncom/twilio/twilsock/client/TwilsockRequest\n*L\n1#1,37:1\n30#2,6:38\n*E\n"})
public final class TwilsockRequest$special$$inlined$scheduleVtjQ1oo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ long $duration;
    int label;
    final /* synthetic */ TwilsockRequest this$0;
    final /* synthetic */ Timer this$0$inline_fun;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TwilsockRequest$special$$inlined$scheduleVtjQ1oo$1(long j, Timer timer, Continuation continuation, TwilsockRequest twilsockRequest) {
        super(2, continuation);
        this.$duration = j;
        this.this$0$inline_fun = timer;
        this.this$0 = twilsockRequest;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TwilsockRequest$special$$inlined$scheduleVtjQ1oo$1(this.$duration, this.this$0$inline_fun, continuation, this.this$0);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.$duration;
            this.label = 1;
            if (DelayKt.delay-VtjQ1oo(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0$inline_fun.setJob(null);
        if (this.this$0.deferredResponse.isActive()) {
            this.this$0.deferredResponse.completeExceptionally(new TwilioException(new ErrorInfo(ErrorReason.Timeout, 0, 0, "TwilsockRequest timeout: " + this.this$0.getMessage().getRequestId(), (String) null, 22, (DefaultConstructorMarker) null), null, 2, null));
            this.this$0.getOnFinished().invoke(this.this$0);
        }
        return Unit.INSTANCE;
    }
}
