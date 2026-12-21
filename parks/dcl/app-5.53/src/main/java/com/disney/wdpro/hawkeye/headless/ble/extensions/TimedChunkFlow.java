package com.disney.wdpro.hawkeye.headless.ble.extensions;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: FlowExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B/\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\t¢\u0006\u0002\u0010\nR\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/disney/wdpro/hawkeye/headless/ble/extensions/TimedChunkFlow;", "T", "K", "", "sourceFlow", "Lkotlinx/coroutines/flow/Flow;", "periodMs", "", "distinct", "Lkotlin/Function1;", "(Lkotlinx/coroutines/flow/Flow;JLkotlin/jvm/functions/Function1;)V", "chunk", "", "chunkLock", "Ljava/util/concurrent/locks/ReentrantLock;", "resultFlow", "", "getResultFlow", "()Lkotlinx/coroutines/flow/Flow;", "hawkeye-headless-ble_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
final class TimedChunkFlow<T, K> {
    private List<T> chunk;
    private final ReentrantLock chunkLock;
    private final Flow<List<T>> resultFlow;

    public TimedChunkFlow(Flow<? extends T> sourceFlow, long j, Function1<? super T, ? extends K> distinct) {
        Intrinsics.checkNotNullParameter(sourceFlow, "sourceFlow");
        Intrinsics.checkNotNullParameter(distinct, "distinct");
        this.chunkLock = new ReentrantLock();
        this.chunk = new ArrayList();
        this.resultFlow = FlowKt.onEach(FlowKt.sample(FlowKt.flow(new TimedChunkFlow$resultFlow$1(sourceFlow, this, distinct, null)), j), new TimedChunkFlow$resultFlow$2(this, null));
    }

    public final Flow<List<T>> getResultFlow() {
        return this.resultFlow;
    }
}
