package com.disney.id.android;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.id.android.Identity", f = "Identity.kt", i = {0}, l = {2290}, m = "attemptRecovery$IdentitySDK_release", n = {"eventKey"}, s = {"L$0"})
final class Identity$attemptRecovery$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ Identity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Identity$attemptRecovery$1(Identity identity, Continuation<? super Identity$attemptRecovery$1> continuation) {
        super(continuation);
        this.this$0 = identity;
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.attemptRecovery$IdentitySDK_release(null, this);
    }
}
