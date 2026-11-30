package z6;

import android.net.Uri;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class e1 extends x5.d0 {
    private static final Object r = new Object();
    private static final x5.r s = new x5.r.c().d("SinglePeriodTimeline").i(Uri.EMPTY).a();
    private final long e;
    private final long f;
    private final long g;
    private final long h;
    private final long i;
    private final long j;
    private final long k;
    private final boolean l;
    private final boolean m;
    private final boolean n;
    private final Object o;
    private final x5.r p;
    private final x5.r.g q;

    public e1(long j, boolean z, boolean z2, boolean z3, Object obj, x5.r rVar) {
        this(j, j, 0L, 0L, z, z2, z3, obj, rVar);
    }

    public int b(Object obj) {
        return r.equals(obj) ? 0 : -1;
    }

    public x5.d0.b g(int i, x5.d0.b bVar, boolean z) {
        com.google.common.base.p.q(i, 1);
        return bVar.t((Object) null, z ? r : null, 0, this.h, -this.j);
    }

    public int i() {
        return 1;
    }

    public Object m(int i) {
        com.google.common.base.p.q(i, 1);
        return r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d A[PHI: r1
  0x002d: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:3:0x000c, B:5:0x0010, B:7:0x0016, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    public x5.d0.c o(int i, x5.d0.c cVar, long j) {
        long j2;
        com.google.common.base.p.q(i, 1);
        long j3 = this.k;
        boolean z = this.m;
        if (!z || this.n || j == 0) {
            j2 = j3;
        } else {
            long j4 = this.i;
            if (j4 != -9223372036854775807L) {
                j3 += j;
                if (j3 <= j4) {
                    j2 = j3;
                }
            }
            j2 = -9223372036854775807L;
        }
        return cVar.g(x5.d0.c.q, this.p, this.o, this.e, this.f, this.g, this.l, z, this.q, j2, this.i, 0, 0, this.j);
    }

    public int p() {
        return 1;
    }

    public e1(long j, long j2, long j3, long j4, boolean z, boolean z2, boolean z3, Object obj, x5.r rVar) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j, j2, j3, j4, z, z2, false, obj, rVar, z3 ? rVar.d : null);
    }

    public e1(long j, long j2, long j3, long j4, long j5, long j10, long j11, boolean z, boolean z2, boolean z3, Object obj, x5.r rVar, x5.r.g gVar) {
        this.e = j;
        this.f = j2;
        this.g = j3;
        this.h = j4;
        this.i = j5;
        this.j = j10;
        this.k = j11;
        this.l = z;
        this.m = z2;
        this.n = z3;
        this.o = obj;
        this.p = (x5.r) com.google.common.base.p.s(rVar);
        this.q = gVar;
    }
}
