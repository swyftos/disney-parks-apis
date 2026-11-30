package com.disney.wdpro.park.monitor;

import com.disney.wdpro.park.r;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: dlr-dex\classes21.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0003J\u0015\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u0010j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r`\u0012¢\u0006\u0004\b\u0013\u0010\u0014R0\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r0\u0010j\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\r`\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/disney/wdpro/park/monitor/c;", "", "<init>", "()V", "", "e", "Lcom/disney/wdpro/park/monitor/d;", r.DLR_ENTITY_TYPE_KEY, "d", "(Lcom/disney/wdpro/park/monitor/d;)V", "sampleCallCount", "a", "(Lcom/disney/wdpro/park/monitor/c;)V", "", "c", "(Lcom/disney/wdpro/park/monitor/d;)I", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "b", "()Ljava/util/HashMap;", "callsCount", "Ljava/util/HashMap;", "park-lib_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
public final class c {
    public static final int $stable = 8;

    @NotNull
    private final HashMap<d, Integer> callsCount = new HashMap<>();

    public c() {
        e();
    }

    public final void a(@NotNull c sampleCallCount) {
        Intrinsics.checkNotNullParameter(sampleCallCount, "sampleCallCount");
        for (d dVar : d.values()) {
            HashMap<d, Integer> map = this.callsCount;
            Integer num = map.get(dVar);
            Intrinsics.checkNotNull(num);
            map.put(dVar, Integer.valueOf(num.intValue() + sampleCallCount.c(dVar)));
        }
    }

    @NotNull
    public final HashMap<String, Integer> b() {
        HashMap<String, Integer> map = new HashMap<>();
        for (d dVar : d.values()) {
            String analyticsName = dVar.getAnalyticsName();
            Integer num = this.callsCount.get(dVar);
            Intrinsics.checkNotNull(num);
            map.put(analyticsName, num);
        }
        return map;
    }

    public final int c(@NotNull d type) {
        Intrinsics.checkNotNullParameter(type, r.DLR_ENTITY_TYPE_KEY);
        Integer num = this.callsCount.get(type);
        Intrinsics.checkNotNull(num);
        return num.intValue();
    }

    public final void d(@NotNull d type) {
        Intrinsics.checkNotNullParameter(type, r.DLR_ENTITY_TYPE_KEY);
        HashMap<d, Integer> map = this.callsCount;
        Integer num = map.get(type);
        Intrinsics.checkNotNull(num);
        map.put(type, Integer.valueOf(num.intValue() + 1));
    }

    public final void e() {
        for (d dVar : d.values()) {
            this.callsCount.put(dVar, 0);
        }
    }
}
