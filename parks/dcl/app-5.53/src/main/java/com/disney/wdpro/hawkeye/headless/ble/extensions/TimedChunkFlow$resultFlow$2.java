package com.disney.wdpro.hawkeye.headless.ble.extensions;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: FlowExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u008a@"}, d2 = {"<anonymous>", "", "T", "K", "it", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.extensions.TimedChunkFlow$resultFlow$2", f = "FlowExtensions.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
final class TimedChunkFlow$resultFlow$2<T> extends SuspendLambda implements Function2<List<? extends T>, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TimedChunkFlow<T, K> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimedChunkFlow$resultFlow$2(TimedChunkFlow<T, K> timedChunkFlow, Continuation<? super TimedChunkFlow$resultFlow$2> continuation) {
        super(2, continuation);
        this.this$0 = timedChunkFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimedChunkFlow$resultFlow$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(List<? extends T> list, Continuation<? super Unit> continuation) {
        return ((TimedChunkFlow$resultFlow$2) create(list, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            ReentrantLock reentrantLock = ((TimedChunkFlow) this.this$0).chunkLock;
            TimedChunkFlow<T, K> timedChunkFlow = this.this$0;
            reentrantLock.lock();
            try {
                ((TimedChunkFlow) timedChunkFlow).chunk = new ArrayList();
                Unit unit = Unit.INSTANCE;
                return Unit.INSTANCE;
            } finally {
                reentrantLock.unlock();
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
