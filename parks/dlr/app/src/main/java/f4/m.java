package f4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f11467h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f11470c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f11471d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f11473f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f11474g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11468a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11469b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<p> f11472e = new ArrayList<>();

    public m(p pVar, int i6) {
        this.f11470c = null;
        this.f11471d = null;
        int i7 = f11467h;
        this.f11473f = i7;
        f11467h = i7 + 1;
        this.f11470c = pVar;
        this.f11471d = pVar;
        this.f11474g = i6;
    }

    private long c(f fVar, long j6) {
        p pVar = fVar.f11452d;
        if (pVar instanceof k) {
            return j6;
        }
        int size = fVar.f11459k.size();
        long jMin = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = fVar.f11459k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f11452d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f11454f) + j6));
                }
            }
        }
        if (fVar != pVar.f11501i) {
            return jMin;
        }
        long j7 = j6 - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.f11500h, j7)), j7 - ((long) pVar.f11500h.f11454f));
    }

    private long d(f fVar, long j6) {
        p pVar = fVar.f11452d;
        if (pVar instanceof k) {
            return j6;
        }
        int size = fVar.f11459k.size();
        long jMax = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = fVar.f11459k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f11452d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f11454f) + j6));
                }
            }
        }
        if (fVar != pVar.f11500h) {
            return jMax;
        }
        long j7 = j6 + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.f11501i, j7)), j7 - ((long) pVar.f11501i.f11454f));
    }

    public void a(p pVar) {
        this.f11472e.add(pVar);
        this.f11471d = pVar;
    }

    public long b(e4.f fVar, int i6) {
        p pVar = this.f11470c;
        if (pVar instanceof c) {
            if (((c) pVar).f11498f != i6) {
                return 0L;
            }
        } else if (i6 == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i6 == 0 ? fVar.f11210e : fVar.f11212f).f11500h;
        f fVar3 = (i6 == 0 ? fVar.f11210e : fVar.f11212f).f11501i;
        boolean zContains = pVar.f11500h.f11460l.contains(fVar2);
        boolean zContains2 = this.f11470c.f11501i.f11460l.contains(fVar3);
        long j6 = this.f11470c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                f fVar4 = this.f11470c.f11500h;
                return Math.max(d(fVar4, fVar4.f11454f), ((long) this.f11470c.f11500h.f11454f) + j6);
            }
            if (!zContains2) {
                p pVar2 = this.f11470c;
                return (((long) pVar2.f11500h.f11454f) + pVar2.j()) - ((long) this.f11470c.f11501i.f11454f);
            }
            f fVar5 = this.f11470c.f11501i;
            return Math.max(-c(fVar5, fVar5.f11454f), ((long) (-this.f11470c.f11501i.f11454f)) + j6);
        }
        long jD = d(this.f11470c.f11500h, 0L);
        long jC = c(this.f11470c.f11501i, 0L);
        long j7 = jD - j6;
        p pVar3 = this.f11470c;
        int i7 = pVar3.f11501i.f11454f;
        if (j7 >= (-i7)) {
            j7 += (long) i7;
        }
        int i8 = pVar3.f11500h.f11454f;
        long j8 = ((-jC) - j6) - ((long) i8);
        if (j8 >= i8) {
            j8 -= (long) i8;
        }
        float fS = pVar3.f11494b.s(i6);
        float f6 = fS > 0.0f ? (long) ((j8 / fS) + (j7 / (1.0f - fS))) : 0L;
        long j9 = ((long) ((f6 * fS) + 0.5f)) + j6 + ((long) ((f6 * (1.0f - fS)) + 0.5f));
        p pVar4 = this.f11470c;
        return (((long) pVar4.f11500h.f11454f) + j9) - ((long) pVar4.f11501i.f11454f);
    }
}
