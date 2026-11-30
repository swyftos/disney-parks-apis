package com.disney.wdpro.commons.config;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: hkdl-dex\classes14.dex */
@Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.commons.config.ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1", f = "ChainedRemoteConfiguration.kt", i = {0, 1}, l = {39, 39}, m = "emit", n = {"it", "it"}, s = {"L$0", "L$0"}, v = 1)
final class ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1.AnonymousClass1<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1(ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1.AnonymousClass1<? super T> anonymousClass1, Continuation<? super ChainedRemoteConfiguration$getAsTypeFlow$1$jobs$1$1$1$emit$1> continuation) {
        super(continuation);
        this.this$0 = anonymousClass1;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, (Continuation<? super Unit>) this);
    }
}
