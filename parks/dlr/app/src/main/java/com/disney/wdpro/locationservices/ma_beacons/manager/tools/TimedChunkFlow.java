package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zm0.i;
import zm0.k;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u00020\u0003B1\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R#\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00120\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/locationservices/ma_beacons/manager/tools/TimedChunkFlow;", "T", "K", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "Lzm0/i;", "sourceFlow", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "periodMs", "Lkotlin/Function1;", "distinct", "<init>", "(Lzm0/i;JLkotlin/jvm/functions/Function1;)V", "Ljava/util/concurrent/locks/ReentrantLock;", "chunkLock", "Ljava/util/concurrent/locks/ReentrantLock;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "chunk", "Ljava/util/List;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "resultFlow", "Lzm0/i;", "getResultFlow", "()Lzm0/i;", "ma-beacon_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class TimedChunkFlow<T, K> {

    @NotNull
    private List<T> chunk;

    @NotNull
    private final ReentrantLock chunkLock;

    @NotNull
    private final i<List<T>> resultFlow;

    public TimedChunkFlow(@NotNull i<? extends T> iVar, long j, @NotNull Function1<? super T, ? extends K> function1) {
        Intrinsics.checkNotNullParameter(iVar, "sourceFlow");
        Intrinsics.checkNotNullParameter(function1, "distinct");
        this.chunkLock = new ReentrantLock();
        this.chunk = new ArrayList();
        this.resultFlow = k.U(k.a0(k.K(new TimedChunkFlow$resultFlow$1(iVar, this, function1, null)), j), new TimedChunkFlow$resultFlow$2(this, null));
    }

    @NotNull
    public final i<List<T>> getResultFlow() {
        return this.resultFlow;
    }
}
