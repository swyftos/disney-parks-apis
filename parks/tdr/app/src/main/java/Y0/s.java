package Y0;

import K0.E;
import N0.C0574a;
import android.net.Uri;

/* JADX INFO: compiled from: SinglePeriodTimeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class s extends E {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f5308r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final K0.u f5309s = new K0.u.c().c("SinglePeriodTimeline").f(Uri.EMPTY).a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f5310e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f5311f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f5312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f5313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f5314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f5315j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f5316k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f5317l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f5318m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f5319n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f5320o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final K0.u f5321p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final K0.u.g f5322q;

    public s(long j5, boolean z4, boolean z5, boolean z6, Object obj, K0.u uVar) {
        this(j5, j5, 0L, 0L, z4, z5, z6, obj, uVar);
    }

    @Override // K0.E
    public int b(Object obj) {
        return f5308r.equals(obj) ? 0 : -1;
    }

    @Override // K0.E
    public E.b g(int i5, E.b bVar, boolean z4) {
        C0574a.c(i5, 0, 1);
        return bVar.s(null, z4 ? f5308r : null, 0, this.f5313h, -this.f5315j);
    }

    @Override // K0.E
    public int i() {
        return 1;
    }

    @Override // K0.E
    public Object m(int i5) {
        C0574a.c(i5, 0, 1);
        return f5308r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
  0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // K0.E
    public E.c o(int i5, E.c cVar, long j5) {
        long j6;
        C0574a.c(i5, 0, 1);
        long j7 = this.f5316k;
        boolean z4 = this.f5318m;
        if (!z4 || this.f5319n || j5 == 0) {
            j6 = j7;
        } else {
            long j8 = this.f5314i;
            if (j8 != -9223372036854775807L) {
                j7 += j5;
                if (j7 <= j8) {
                    j6 = j7;
                }
            }
            j6 = -9223372036854775807L;
        }
        return cVar.g(E.c.f1583q, this.f5321p, this.f5320o, this.f5310e, this.f5311f, this.f5312g, this.f5317l, z4, this.f5322q, j6, this.f5314i, 0, 0, this.f5315j);
    }

    @Override // K0.E
    public int p() {
        return 1;
    }

    public s(long j5, long j6, long j7, long j8, boolean z4, boolean z5, boolean z6, Object obj, K0.u uVar) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j5, j6, j7, j8, z4, z5, false, obj, uVar, z6 ? uVar.f1981d : null);
    }

    public s(long j5, long j6, long j7, long j8, long j9, long j10, long j11, boolean z4, boolean z5, boolean z6, Object obj, K0.u uVar, K0.u.g gVar) {
        this.f5310e = j5;
        this.f5311f = j6;
        this.f5312g = j7;
        this.f5313h = j8;
        this.f5314i = j9;
        this.f5315j = j10;
        this.f5316k = j11;
        this.f5317l = z4;
        this.f5318m = z5;
        this.f5319n = z6;
        this.f5320o = obj;
        this.f5321p = (K0.u) C0574a.e(uVar);
        this.f5322q = gVar;
    }
}
