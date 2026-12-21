package Q0;

import M0.C1466a;
import M0.G;

/* JADX INFO: compiled from: SeekParameters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f10031c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f10032d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f10033e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f10034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f10035g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f10036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10037b;

    static {
        r rVar = new r(0L, 0L);
        f10031c = rVar;
        f10032d = new r(Long.MAX_VALUE, Long.MAX_VALUE);
        f10033e = new r(Long.MAX_VALUE, 0L);
        f10034f = new r(0L, Long.MAX_VALUE);
        f10035g = rVar;
    }

    public r(long j10, long j11) {
        C1466a.a(j10 >= 0);
        C1466a.a(j11 >= 0);
        this.f10036a = j10;
        this.f10037b = j11;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long a(long j10, long j11, long j12) {
        long j13 = this.f10036a;
        if (j13 == 0 && this.f10037b == 0) {
            return j10;
        }
        long jD1 = G.d1(j10, j13, Long.MIN_VALUE);
        long jB = G.b(j10, this.f10037b, Long.MAX_VALUE);
        boolean z10 = false;
        boolean z11 = jD1 <= j11 && j11 <= jB;
        if (jD1 <= j12 && j12 <= jB) {
            z10 = true;
        }
        if (z11 && z10) {
            if (Math.abs(j11 - j10) <= Math.abs(j12 - j10)) {
                return j11;
            }
            return j12;
        }
        if (!z11) {
            if (z10) {
                return j12;
            }
            return jD1;
        }
        return j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f10036a == rVar.f10036a && this.f10037b == rVar.f10037b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f10036a) * 31) + ((int) this.f10037b);
    }
}
