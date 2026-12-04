package Y0;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: LoadEventInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f5268h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5269a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P0.g f5270b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f5271c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, List<String>> f5272d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f5273e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f5274f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f5275g;

    public i(long j5, P0.g gVar, long j6) {
        this(j5, gVar, gVar.f3635a, Collections.EMPTY_MAP, j6, 0L, 0L);
    }

    public static long a() {
        return f5268h.getAndIncrement();
    }

    public i(long j5, P0.g gVar, Uri uri, Map<String, List<String>> map, long j6, long j7, long j8) {
        this.f5269a = j5;
        this.f5270b = gVar;
        this.f5271c = uri;
        this.f5272d = map;
        this.f5273e = j6;
        this.f5274f = j7;
        this.f5275g = j8;
    }
}
