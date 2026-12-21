package X0;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: LoadEventInfo.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class i {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final AtomicLong f13025h = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f13026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final O0.g f13027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Uri f13028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map<String, List<String>> f13029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f13031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f13032g;

    public i(long j10, O0.g gVar, long j11) {
        this(j10, gVar, gVar.f9376a, Collections.EMPTY_MAP, j11, 0L, 0L);
    }

    public static long a() {
        return f13025h.getAndIncrement();
    }

    public i(long j10, O0.g gVar, Uri uri, Map<String, List<String>> map, long j11, long j12, long j13) {
        this.f13026a = j10;
        this.f13027b = gVar;
        this.f13028c = uri;
        this.f13029d = map;
        this.f13030e = j11;
        this.f13031f = j12;
        this.f13032g = j13;
    }
}
