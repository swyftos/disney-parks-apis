package com.disney.wdpro.tangram.config.repository;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\3adfac62-039e-4f2d-a613-938c525cee9f\scratchpad\shdr_rebuilt\classes4.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.tangram.config.repository.TangramDataRepository", f = "TangramDataRepository.kt", l = {303, 337}, m = "preload$tangram_release")
final class TangramDataRepository$preload$1 extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ TangramDataRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TangramDataRepository$preload$1(TangramDataRepository tangramDataRepository, Continuation continuation) {
        super(continuation);
        this.this$0 = tangramDataRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.preload$tangram_release(null, null, 0, this);
    }
}
