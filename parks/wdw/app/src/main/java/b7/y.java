package b7;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes13.dex */
public final class y {
    private static final AtomicLong h = new AtomicLong();
    public final long a;
    public final j6.j b;
    public final Uri c;
    public final Map<String, List<String>> d;
    public final long e;
    public final long f;
    public final long g;

    public y(long j, j6.j jVar, long j2) {
        this(j, jVar, jVar.a, Collections.EMPTY_MAP, j2, 0L, 0L);
    }

    public static long b() {
        return h.getAndIncrement();
    }

    public y a(long j, long j2) {
        return new y(j, this.b, this.c, this.d, this.e, j2, this.g);
    }

    public y(long j, j6.j jVar, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.a = j;
        this.b = jVar;
        this.c = uri;
        this.d = map;
        this.e = j2;
        this.f = j3;
        this.g = j4;
    }
}
