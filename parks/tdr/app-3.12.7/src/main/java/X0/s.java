package X0;

import J0.E;
import M0.C1466a;
import android.net.Uri;

/* JADX INFO: compiled from: SinglePeriodTimeline.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class s extends E {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Object f13065r = new Object();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final J0.u f13066s = new J0.u.c().c("SinglePeriodTimeline").f(Uri.EMPTY).a();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f13067e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f13068f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f13069g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f13070h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f13071i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final long f13072j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final long f13073k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final boolean f13074l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final boolean f13075m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final boolean f13076n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Object f13077o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final J0.u f13078p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final J0.u.g f13079q;

    public s(long j10, boolean z10, boolean z11, boolean z12, Object obj, J0.u uVar) {
        this(j10, j10, 0L, 0L, z10, z11, z12, obj, uVar);
    }

    @Override // J0.E
    public int b(Object obj) {
        return f13065r.equals(obj) ? 0 : -1;
    }

    @Override // J0.E
    public E.b g(int i10, E.b bVar, boolean z10) {
        C1466a.c(i10, 0, 1);
        return bVar.s(null, z10 ? f13065r : null, 0, this.f13070h, -this.f13072j);
    }

    @Override // J0.E
    public int i() {
        return 1;
    }

    @Override // J0.E
    public Object m(int i10) {
        C1466a.c(i10, 0, 1);
        return f13065r;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e A[PHI: r1
  0x002e: PHI (r1v2 long) = (r1v1 long), (r1v1 long), (r1v1 long), (r1v4 long) binds: [B:3:0x000d, B:5:0x0011, B:7:0x0017, B:12:0x002b] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // J0.E
    public E.c o(int i10, E.c cVar, long j10) {
        long j11;
        C1466a.c(i10, 0, 1);
        long j12 = this.f13073k;
        boolean z10 = this.f13075m;
        if (!z10 || this.f13076n || j10 == 0) {
            j11 = j12;
        } else {
            long j13 = this.f13071i;
            if (j13 != -9223372036854775807L) {
                j12 += j10;
                if (j12 <= j13) {
                    j11 = j12;
                }
            }
            j11 = -9223372036854775807L;
        }
        return cVar.g(E.c.f3138q, this.f13078p, this.f13077o, this.f13067e, this.f13068f, this.f13069g, this.f13074l, z10, this.f13079q, j11, this.f13071i, 0, 0, this.f13072j);
    }

    @Override // J0.E
    public int p() {
        return 1;
    }

    public s(long j10, long j11, long j12, long j13, boolean z10, boolean z11, boolean z12, Object obj, J0.u uVar) {
        this(-9223372036854775807L, -9223372036854775807L, -9223372036854775807L, j10, j11, j12, j13, z10, z11, false, obj, uVar, z12 ? uVar.f3536d : null);
    }

    public s(long j10, long j11, long j12, long j13, long j14, long j15, long j16, boolean z10, boolean z11, boolean z12, Object obj, J0.u uVar, J0.u.g gVar) {
        this.f13067e = j10;
        this.f13068f = j11;
        this.f13069g = j12;
        this.f13070h = j13;
        this.f13071i = j14;
        this.f13072j = j15;
        this.f13073k = j16;
        this.f13074l = z10;
        this.f13075m = z11;
        this.f13076n = z12;
        this.f13077o = obj;
        this.f13078p = (J0.u) C1466a.e(uVar);
        this.f13079q = gVar;
    }
}
