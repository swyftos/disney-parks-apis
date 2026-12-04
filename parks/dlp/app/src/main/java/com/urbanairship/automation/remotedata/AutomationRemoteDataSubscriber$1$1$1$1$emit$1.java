package com.urbanairship.automation.remotedata;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\dlp-dex\classes2.dex */
final class AutomationRemoteDataSubscriber$1$1$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ AutomationRemoteDataSubscriber.AnonymousClass1.C00591.C00601.C00611 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AutomationRemoteDataSubscriber$1$1$1$1$emit$1(AutomationRemoteDataSubscriber.AnonymousClass1.C00591.C00601.C00611 c00611, Continuation continuation) {
        super(continuation);
        this.this$0 = c00611;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit((InAppRemoteData) null, (Continuation) this);
    }
}
