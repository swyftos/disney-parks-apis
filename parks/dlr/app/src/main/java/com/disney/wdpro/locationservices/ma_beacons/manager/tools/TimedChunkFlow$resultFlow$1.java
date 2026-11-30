package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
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
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import zm0.i;
import zm0.j;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lzm0/j;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "<anonymous>", "(Lzm0/j;)V"}, k = 3, mv = {2, 2, 0})
@DebugMetadata(c = "com.disney.wdpro.locationservices.ma_beacons.manager.tools.TimedChunkFlow$resultFlow$1", f = "TimedChunkFlow.kt", i = {0}, l = {18}, m = "invokeSuspend", n = {"$this$flow"}, s = {"L$0"}, v = 1)
final class TimedChunkFlow$resultFlow$1<T> extends SuspendLambda implements Function2<j<? super List<? extends T>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<T, K> $distinct;
    final /* synthetic */ i<T> $sourceFlow;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ TimedChunkFlow<T, K> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    TimedChunkFlow$resultFlow$1(i<? extends T> iVar, TimedChunkFlow<T, K> timedChunkFlow, Function1<? super T, ? extends K> function1, Continuation<? super TimedChunkFlow$resultFlow$1> continuation) {
        super(2, continuation);
        this.$sourceFlow = iVar;
        this.this$0 = timedChunkFlow;
        this.$distinct = function1;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TimedChunkFlow$resultFlow$1 timedChunkFlow$resultFlow$1 = new TimedChunkFlow$resultFlow$1(this.$sourceFlow, this.this$0, this.$distinct, continuation);
        timedChunkFlow$resultFlow$1.L$0 = obj;
        return timedChunkFlow$resultFlow$1;
    }

    public final Object invokeSuspend(Object obj) {
        final j jVar = (j) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            i<T> iVar = this.$sourceFlow;
            final TimedChunkFlow<T, K> timedChunkFlow = this.this$0;
            final Function1<T, K> function1 = this.$distinct;
            j jVar2 = new j() { // from class: com.disney.wdpro.locationservices.ma_beacons.manager.tools.TimedChunkFlow$resultFlow$1.1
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
                        Object objEmit = jVar.emit(arrayList, continuation);
                        return objEmit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
                    } catch (Throwable th) {
                        reentrantLock.unlock();
                        throw th;
                    }
                }
            };
            this.L$0 = SpillingKt.nullOutSpilledVariable(jVar);
            this.label = 1;
            if (iVar.collect(jVar2, this) == coroutine_suspended) {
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

    public final Object invoke(j<? super List<? extends T>> jVar, Continuation<? super Unit> continuation) {
        return create(jVar, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
