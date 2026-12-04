package R0;

import N0.C0574a;
import N0.G;

/* JADX INFO: compiled from: SeekParameters.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class r {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final r f3818c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final r f3819d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final r f3820e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final r f3821f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final r f3822g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3823a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f3824b;

    static {
        r rVar = new r(0L, 0L);
        f3818c = rVar;
        f3819d = new r(Long.MAX_VALUE, Long.MAX_VALUE);
        f3820e = new r(Long.MAX_VALUE, 0L);
        f3821f = new r(0L, Long.MAX_VALUE);
        f3822g = rVar;
    }

    public r(long j5, long j6) {
        C0574a.a(j5 >= 0);
        C0574a.a(j6 >= 0);
        this.f3823a = j5;
        this.f3824b = j6;
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051 A[RETURN] */
    public long a(long j5, long j6, long j7) {
        long j8 = this.f3823a;
        if (j8 == 0 && this.f3824b == 0) {
            return j5;
        }
        long jD1 = G.d1(j5, j8, Long.MIN_VALUE);
        long jB = G.b(j5, this.f3824b, Long.MAX_VALUE);
        boolean z4 = false;
        boolean z5 = jD1 <= j6 && j6 <= jB;
        if (jD1 <= j7 && j7 <= jB) {
            z4 = true;
        }
        if (z5 && z4) {
            if (Math.abs(j6 - j5) <= Math.abs(j7 - j5)) {
                return j6;
            }
            return j7;
        }
        if (!z5) {
            if (z4) {
                return j7;
            }
            return jD1;
        }
        return j6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f3823a == rVar.f3823a && this.f3824b == rVar.f3824b) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.f3823a) * 31) + ((int) this.f3824b);
    }
}
