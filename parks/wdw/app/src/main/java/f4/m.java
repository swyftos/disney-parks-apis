package f4;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f11229h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f11232c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f11233d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f11235f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f11236g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11230a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f11231b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<p> f11234e = new ArrayList<>();

    public m(p pVar, int i6) {
        this.f11232c = null;
        this.f11233d = null;
        int i7 = f11229h;
        this.f11235f = i7;
        f11229h = i7 + 1;
        this.f11232c = pVar;
        this.f11233d = pVar;
        this.f11236g = i6;
    }

    private long c(f fVar, long j6) {
        p pVar = fVar.f11214d;
        if (pVar instanceof k) {
            return j6;
        }
        int size = fVar.f11221k.size();
        long jMin = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = fVar.f11221k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f11214d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f11216f) + j6));
                }
            }
        }
        if (fVar != pVar.f11263i) {
            return jMin;
        }
        long j7 = j6 - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.f11262h, j7)), j7 - ((long) pVar.f11262h.f11216f));
    }

    private long d(f fVar, long j6) {
        p pVar = fVar.f11214d;
        if (pVar instanceof k) {
            return j6;
        }
        int size = fVar.f11221k.size();
        long jMax = j6;
        for (int i6 = 0; i6 < size; i6++) {
            d dVar = fVar.f11221k.get(i6);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f11214d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f11216f) + j6));
                }
            }
        }
        if (fVar != pVar.f11262h) {
            return jMax;
        }
        long j7 = j6 + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.f11263i, j7)), j7 - ((long) pVar.f11263i.f11216f));
    }

    public void a(p pVar) {
        this.f11234e.add(pVar);
        this.f11233d = pVar;
    }

    public long b(e4.f fVar, int i6) {
        p pVar = this.f11232c;
        if (pVar instanceof c) {
            if (((c) pVar).f11260f != i6) {
                return 0L;
            }
        } else if (i6 == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i6 == 0 ? fVar.f10977e : fVar.f10979f).f11262h;
        f fVar3 = (i6 == 0 ? fVar.f10977e : fVar.f10979f).f11263i;
        boolean zContains = pVar.f11262h.f11222l.contains(fVar2);
        boolean zContains2 = this.f11232c.f11263i.f11222l.contains(fVar3);
        long j6 = this.f11232c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                f fVar4 = this.f11232c.f11262h;
                return Math.max(d(fVar4, fVar4.f11216f), ((long) this.f11232c.f11262h.f11216f) + j6);
            }
            if (!zContains2) {
                p pVar2 = this.f11232c;
                return (((long) pVar2.f11262h.f11216f) + pVar2.j()) - ((long) this.f11232c.f11263i.f11216f);
            }
            f fVar5 = this.f11232c.f11263i;
            return Math.max(-c(fVar5, fVar5.f11216f), ((long) (-this.f11232c.f11263i.f11216f)) + j6);
        }
        long jD = d(this.f11232c.f11262h, 0L);
        long jC = c(this.f11232c.f11263i, 0L);
        long j7 = jD - j6;
        p pVar3 = this.f11232c;
        int i7 = pVar3.f11263i.f11216f;
        if (j7 >= (-i7)) {
            j7 += (long) i7;
        }
        int i8 = pVar3.f11262h.f11216f;
        long j8 = ((-jC) - j6) - ((long) i8);
        if (j8 >= i8) {
            j8 -= (long) i8;
        }
        float fS = pVar3.f11256b.s(i6);
        float f6 = fS > 0.0f ? (long) ((j8 / fS) + (j7 / (1.0f - fS))) : 0L;
        long j9 = ((long) ((f6 * fS) + 0.5f)) + j6 + ((long) ((f6 * (1.0f - fS)) + 0.5f));
        p pVar4 = this.f11232c;
        return (((long) pVar4.f11262h.f11216f) + j9) - ((long) pVar4.f11263i.f11216f);
    }
}
