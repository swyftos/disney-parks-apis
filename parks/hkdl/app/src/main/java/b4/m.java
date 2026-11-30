package b4;

import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f9994h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f9997c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f9998d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f10000f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f10001g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9995a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f9996b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<p> f9999e = new ArrayList<>();

    public m(p pVar, int i6) {
        this.f9997c = null;
        this.f9998d = null;
        int i7 = f9994h;
        this.f10000f = i7;
        f9994h = i7 + 1;
        this.f9997c = pVar;
        this.f9998d = pVar;
        this.f10001g = i6;
    }

    private long c(f fVar, long j6) {
        p pVar = fVar.f9979d;
        if (pVar instanceof k) {
            return j6;
        }
        int size = fVar.f9986k.size();
        long jMin = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = fVar.f9986k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f9979d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f9981f) + j6));
                }
            }
        }
        if (fVar != pVar.f10028i) {
            return jMin;
        }
        long j7 = j6 - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.f10027h, j7)), j7 - ((long) pVar.f10027h.f9981f));
    }

    private long d(f fVar, long j6) {
        p pVar = fVar.f9979d;
        if (pVar instanceof k) {
            return j6;
        }
        int size = fVar.f9986k.size();
        long jMax = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = fVar.f9986k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f9979d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f9981f) + j6));
                }
            }
        }
        if (fVar != pVar.f10027h) {
            return jMax;
        }
        long j7 = j6 + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.f10028i, j7)), j7 - ((long) pVar.f10028i.f9981f));
    }

    public void a(p pVar) {
        this.f9999e.add(pVar);
        this.f9998d = pVar;
    }

    public long b(a4.f fVar, int i6) {
        p pVar = this.f9997c;
        if (pVar instanceof c) {
            if (((c) pVar).f10025f != i6) {
                return 0L;
            }
        } else if (i6 == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i6 == 0 ? fVar.f428e : fVar.f430f).f10027h;
        f fVar3 = (i6 == 0 ? fVar.f428e : fVar.f430f).f10028i;
        boolean zContains = pVar.f10027h.f9987l.contains(fVar2);
        boolean zContains2 = this.f9997c.f10028i.f9987l.contains(fVar3);
        long j6 = this.f9997c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                f fVar4 = this.f9997c.f10027h;
                return Math.max(d(fVar4, fVar4.f9981f), ((long) this.f9997c.f10027h.f9981f) + j6);
            }
            if (!zContains2) {
                p pVar2 = this.f9997c;
                return (((long) pVar2.f10027h.f9981f) + pVar2.j()) - ((long) this.f9997c.f10028i.f9981f);
            }
            f fVar5 = this.f9997c.f10028i;
            return Math.max(-c(fVar5, fVar5.f9981f), ((long) (-this.f9997c.f10028i.f9981f)) + j6);
        }
        long jD = d(this.f9997c.f10027h, 0L);
        long jC = c(this.f9997c.f10028i, 0L);
        long j7 = jD - j6;
        p pVar3 = this.f9997c;
        int i7 = pVar3.f10028i.f9981f;
        if (j7 >= (-i7)) {
            j7 += (long) i7;
        }
        int i8 = pVar3.f10027h.f9981f;
        long j8 = ((-jC) - j6) - ((long) i8);
        if (j8 >= i8) {
            j8 -= (long) i8;
        }
        float fS = pVar3.f10021b.s(i6);
        float f6 = fS > 0.0f ? (long) ((j8 / fS) + (j7 / (1.0f - fS))) : 0L;
        long j9 = ((long) ((f6 * fS) + 0.5f)) + j6 + ((long) ((f6 * (1.0f - fS)) + 0.5f));
        p pVar4 = this.f9997c;
        return (((long) pVar4.f10027h.f9981f) + j9) - ((long) pVar4.f10028i.f9981f);
    }
}
