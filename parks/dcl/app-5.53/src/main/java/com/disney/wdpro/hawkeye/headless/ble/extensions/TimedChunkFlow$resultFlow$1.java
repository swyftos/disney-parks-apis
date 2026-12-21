package com.disney.wdpro.hawkeye.headless.ble.extensions;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: compiled from: FlowExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u0004H\u008a@"}, d2 = {"<anonymous>", "", "T", "K", "Lkotlinx/coroutines/flow/FlowCollector;", ""}, k = 3, mv = {1, 7, 1}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.hawkeye.headless.ble.extensions.TimedChunkFlow$resultFlow$1", f = "FlowExtensions.kt", i = {}, l = {17}, m = "invokeSuspend", n = {}, s = {})
final class TimedChunkFlow$resultFlow$1<T> extends SuspendLambda implements Function2<FlowCollector<? super List<? extends T>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<T, K> $distinct;
    final /* synthetic */ Flow<T> $sourceFlow;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TimedChunkFlow<T, K> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TimedChunkFlow$resultFlow$1(Flow<? extends T> flow, TimedChunkFlow<T, K> timedChunkFlow, Function1<? super T, ? extends K> function1, Continuation<? super TimedChunkFlow$resultFlow$1> continuation) {
        super(2, continuation);
        this.$sourceFlow = flow;
        this.this$0 = timedChunkFlow;
        this.$distinct = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimedChunkFlow$resultFlow$1 timedChunkFlow$resultFlow$1 = new TimedChunkFlow$resultFlow$1(this.$sourceFlow, this.this$0, this.$distinct, continuation);
        timedChunkFlow$resultFlow$1.L$0 = obj;
        return timedChunkFlow$resultFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(FlowCollector<? super List<? extends T>> flowCollector, Continuation<? super Unit> continuation) {
        return ((TimedChunkFlow$resultFlow$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            final FlowCollector flowCollector = (FlowCollector) this.L$0;
            Flow<T> flow = this.$sourceFlow;
            final TimedChunkFlow<T, K> timedChunkFlow = this.this$0;
            final Function1<T, K> function1 = this.$distinct;
            FlowCollector flowCollector2 = new FlowCollector() { // from class: com.disney.wdpro.hawkeye.headless.ble.extensions.TimedChunkFlow$resultFlow$1.1
                public final Object emit(T t, Continuation<? super Unit> continuation) {
                    ReentrantLock reentrantLock = ((TimedChunkFlow) timedChunkFlow).chunkLock;
                    TimedChunkFlow<T, K> timedChunkFlow2 = timedChunkFlow;
                    Function1<T, K> function2 = function1;
                    reentrantLock.lock();
                    try {
                        ((TimedChunkFlow) timedChunkFlow2).chunk.add(t);
                        List list = ((TimedChunkFlow) timedChunkFlow2).chunk;
                        HashSet hashSet = new HashSet();
                        ArrayList arrayList = new ArrayList();
                        for (T t2 : list) {
                            if (hashSet.add(function2.invoke(t2))) {
                                arrayList.add(t2);
                            }
                        }
                        reentrantLock.unlock();
                        Object objEmit = flowCollector.emit(arrayList, continuation);
                        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector2, this) == coroutine_suspended) {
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
