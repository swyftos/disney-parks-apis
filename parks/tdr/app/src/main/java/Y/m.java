package Y;

import java.util.ArrayList;

/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f5215h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f5218c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f5219d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f5221f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f5222g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f5216a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5217b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<p> f5220e = new ArrayList<>();

    public m(p pVar, int i5) {
        this.f5218c = null;
        this.f5219d = null;
        int i6 = f5215h;
        this.f5221f = i6;
        f5215h = i6 + 1;
        this.f5218c = pVar;
        this.f5219d = pVar;
        this.f5222g = i5;
    }

    private long c(f fVar, long j5) {
        p pVar = fVar.f5191d;
        if (pVar instanceof k) {
            return j5;
        }
        int size = fVar.f5198k.size();
        long jMin = j5;
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = fVar.f5198k.get(i5);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f5191d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f5193f) + j5));
                }
            }
        }
        if (fVar != pVar.f5249i) {
            return jMin;
        }
        long j6 = j5 - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.f5248h, j6)), j6 - ((long) pVar.f5248h.f5193f));
    }

    private long d(f fVar, long j5) {
        p pVar = fVar.f5191d;
        if (pVar instanceof k) {
            return j5;
        }
        int size = fVar.f5198k.size();
        long jMax = j5;
        for (int i5 = 0; i5 < size; i5++) {
            d dVar = fVar.f5198k.get(i5);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f5191d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f5193f) + j5));
                }
            }
        }
        if (fVar != pVar.f5248h) {
            return jMax;
        }
        long j6 = j5 + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.f5249i, j6)), j6 - ((long) pVar.f5249i.f5193f));
    }

    public void a(p pVar) {
        this.f5220e.add(pVar);
        this.f5219d = pVar;
    }

    public long b(X.f fVar, int i5) {
        p pVar = this.f5218c;
        if (pVar instanceof c) {
            if (((c) pVar).f5246f != i5) {
                return 0L;
            }
        } else if (i5 == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i5 == 0 ? fVar.f4825e : fVar.f4827f).f5248h;
        f fVar3 = (i5 == 0 ? fVar.f4825e : fVar.f4827f).f5249i;
        boolean zContains = pVar.f5248h.f5199l.contains(fVar2);
        boolean zContains2 = this.f5218c.f5249i.f5199l.contains(fVar3);
        long j5 = this.f5218c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                f fVar4 = this.f5218c.f5248h;
                return Math.max(d(fVar4, fVar4.f5193f), ((long) this.f5218c.f5248h.f5193f) + j5);
            }
            if (!zContains2) {
                p pVar2 = this.f5218c;
                return (((long) pVar2.f5248h.f5193f) + pVar2.j()) - ((long) this.f5218c.f5249i.f5193f);
            }
            f fVar5 = this.f5218c.f5249i;
            return Math.max(-c(fVar5, fVar5.f5193f), ((long) (-this.f5218c.f5249i.f5193f)) + j5);
        }
        long jD = d(this.f5218c.f5248h, 0L);
        long jC = c(this.f5218c.f5249i, 0L);
        long j6 = jD - j5;
        p pVar3 = this.f5218c;
        int i6 = pVar3.f5249i.f5193f;
        if (j6 >= (-i6)) {
            j6 += (long) i6;
        }
        int i7 = pVar3.f5248h.f5193f;
        long j7 = ((-jC) - j5) - ((long) i7);
        if (j7 >= i7) {
            j7 -= (long) i7;
        }
        float fO = pVar3.f5242b.o(i5);
        float f5 = fO > 0.0f ? (long) ((j7 / fO) + (j6 / (1.0f - fO))) : 0L;
        long j8 = ((long) ((f5 * fO) + 0.5f)) + j5 + ((long) ((f5 * (1.0f - fO)) + 0.5f));
        p pVar4 = this.f5218c;
        return (((long) pVar4.f5248h.f5193f) + j8) - ((long) pVar4.f5249i.f5193f);
    }
}
