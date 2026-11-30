package com.snap.camerakit.internal;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: dlr-dex\classes29.dex */
public final class hs implements ct {
    public final r8 a;
    public final long b;
    public final TimeUnit c;

    public hs(long j, TimeUnit timeUnit) {
        a aVar = a.a;
        vc0.j(timeUnit, "maxAgeTimeUnit");
        this.a = aVar;
        this.b = j;
        this.c = timeUnit;
    }

    @Override // com.snap.camerakit.internal.ct
    public final wj3 a(Iterable iterable) {
        vc0.j(iterable, "events");
        long jA = this.a.a(TimeUnit.MILLISECONDS);
        long millis = this.c.toMillis(this.b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : iterable) {
            if (jA - ((q82) obj).getTimestamp() <= millis) {
                arrayList.add(obj);
            }
        }
        List listQ = wy4.q(iterable, arrayList);
        if (!listQ.isEmpty()) {
            fu0.a.a("DroppingOutdatedEventPublisher", "Dropping [" + listQ.size() + "] outdated (maxAge=" + this.b + ' ' + this.c + ") events:\n" + wy4.i(listQ, "\n", null, null, null, 62), new Object[0]);
        }
        return wj3.m(arrayList);
    }
}
