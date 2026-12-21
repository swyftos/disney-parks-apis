package com.amplitude.core.platform.plugins;

import com.amplitude.core.events.BaseEvent;
import com.amplitude.core.platform.intercept.IdentifyInterceptor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dlp-7.18\dex\classes2.dex */
final class AmplitudeDestination$enqueue$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ BaseEvent $event;
    int label;
    final /* synthetic */ AmplitudeDestination this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AmplitudeDestination$enqueue$1$1(AmplitudeDestination amplitudeDestination, BaseEvent baseEvent, Continuation continuation) {
        super(2, continuation);
        this.this$0 = amplitudeDestination;
        this.$event = baseEvent;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new AmplitudeDestination$enqueue$1$1(this.this$0, this.$event, continuation);
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return create(coroutineScope, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            IdentifyInterceptor identifyInterceptor = this.this$0.identifyInterceptor;
            if (identifyInterceptor == null) {
                Intrinsics.throwUninitializedPropertyAccessException("identifyInterceptor");
                identifyInterceptor = null;
            }
            BaseEvent baseEvent = this.$event;
            this.label = 1;
            obj = identifyInterceptor.intercept(baseEvent, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        BaseEvent baseEvent2 = (BaseEvent) obj;
        if (baseEvent2 != null) {
            this.this$0.enqueuePipeline(baseEvent2);
        }
        return Unit.INSTANCE;
    }
}
