package z6;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class y {
    private static final AtomicLong h = new AtomicLong();
    public final long a;
    public final c6.k b;
    public final Uri c;
    public final Map<String, List<String>> d;
    public final long e;
    public final long f;
    public final long g;

    public y(long j, c6.k kVar, long j2) {
        this(j, kVar, kVar.a, Collections.EMPTY_MAP, j2, 0L, 0L);
    }

    public static long b() {
        return h.getAndIncrement();
    }

    public y a(long j, long j2) {
        return new y(j, this.b, this.c, this.d, this.e, j2, this.g);
    }

    public y(long j, c6.k kVar, Uri uri, Map<String, List<String>> map, long j2, long j3, long j4) {
        this.a = j;
        this.b = kVar;
        this.c = uri;
        this.d = map;
        this.e = j2;
        this.f = j3;
        this.g = j4;
    }
}
