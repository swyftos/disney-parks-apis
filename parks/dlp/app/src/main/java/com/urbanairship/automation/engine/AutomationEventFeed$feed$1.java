package com.urbanairship.automation.engine;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class AutomationEventFeed$feed$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ AutomationEventFeed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutomationEventFeed$feed$1(AutomationEventFeed automationEventFeed, Continuation continuation) {
        super(2, continuation);
        this.this$0 = automationEventFeed;
    }

    public final Continuation create(Object obj, Continuation continuation) {
        return new AutomationEventFeed$feed$1(this.this$0, continuation);
    }

    public final Object invoke(FlowCollector flowCollector, Continuation continuation) {
        return create(flowCollector, continuation).invokeSuspend(Unit.INSTANCE);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        this.this$0.attach$urbanairship_automation_release();
        return Unit.INSTANCE;
    }
}
