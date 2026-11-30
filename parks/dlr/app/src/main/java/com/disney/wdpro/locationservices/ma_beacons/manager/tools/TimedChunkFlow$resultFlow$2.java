package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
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
/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0004H\n"}, d2 = {"<anonymous>", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "T", "it", ItineraryCacheAnalyticsUtils.EMPTY_FIELD}, k = 3, mv = {2, 2, 0}, xi = 48)
@DebugMetadata(c = "com.disney.wdpro.locationservices.ma_beacons.manager.tools.TimedChunkFlow$resultFlow$2", f = "TimedChunkFlow.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {}, v = 1)
final class TimedChunkFlow$resultFlow$2<T> extends SuspendLambda implements Function2<List<? extends T>, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TimedChunkFlow<T, K> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TimedChunkFlow$resultFlow$2(TimedChunkFlow<T, K> timedChunkFlow, Continuation<? super TimedChunkFlow$resultFlow$2> continuation) {
        super(2, continuation);
        this.this$0 = timedChunkFlow;
    }

    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TimedChunkFlow$resultFlow$2(this.this$0, continuation);
    }

    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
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

    public final Object invoke(List<? extends T> list, Continuation<? super Unit> continuation) {
        return create(list, continuation).invokeSuspend(Unit.INSTANCE);
    }
}
