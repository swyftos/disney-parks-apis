package com.disney.wdpro.hawkeye.headless.ble.extensions;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: FlowExtensions.kt */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\dcl-5.53\dex\classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aD\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00012\u0006\u0010\u0005\u001a\u00020\u00062\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u00040\b¨\u0006\t"}, d2 = {"timedChunk", "Lkotlinx/coroutines/flow/Flow;", "", "T", "K", "periodMs", "", "distinct", "Lkotlin/Function1;", "hawkeye-headless-ble_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class FlowExtensionsKt {
    public static final <T, K> Flow<List<T>> timedChunk(Flow<? extends T> flow, long j, Function1<? super T, ? extends K> distinct) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(distinct, "distinct");
        return new TimedChunkFlow(flow, j, distinct).getResultFlow();
    }
}
