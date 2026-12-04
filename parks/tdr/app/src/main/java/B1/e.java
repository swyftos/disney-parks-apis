package B1;

import java.util.List;

/* JADX INFO: compiled from: CuesWithTiming.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v5.t<M0.a> f160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f161b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f163d;

    public e(List<M0.a> list, long j5, long j6) {
        this.f160a = v5.t.v(list);
        this.f161b = j5;
        this.f162c = j6;
        long j7 = -9223372036854775807L;
        if (j5 != -9223372036854775807L && j6 != -9223372036854775807L) {
            j7 = j5 + j6;
        }
        this.f163d = j7;
    }
}
