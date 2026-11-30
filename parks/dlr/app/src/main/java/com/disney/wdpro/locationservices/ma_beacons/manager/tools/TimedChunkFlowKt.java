package com.disney.wdpro.locationservices.ma_beacons.manager.tools;

import com.disney.wdpro.itinerary_cache.analytics.ItineraryCacheAnalyticsUtils;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zm0.i;

/* JADX INFO: loaded from: dlr-dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\u001aK\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0002\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"T", "K", "Lzm0/i;", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "periodMs", "Lkotlin/Function1;", "distinct", ItineraryCacheAnalyticsUtils.EMPTY_FIELD, "timedChunk", "(Lzm0/i;JLkotlin/jvm/functions/Function1;)Lzm0/i;", "ma-beacon_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
public final class TimedChunkFlowKt {
    @NotNull
    public static final <T, K> i<List<T>> timedChunk(@NotNull i<? extends T> iVar, long j, @NotNull Function1<? super T, ? extends K> function1) {
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(function1, "distinct");
        return new TimedChunkFlow(iVar, j, function1).getResultFlow();
    }
}
