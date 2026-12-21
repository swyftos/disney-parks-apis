package Y;

import java.util.ArrayList;

/* JADX INFO: compiled from: RunGroup.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
class m {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f13510h;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    p f13513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    p f13514d;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f13516f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f13517g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f13511a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f13512b = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<p> f13515e = new ArrayList<>();

    public m(p pVar, int i10) {
        this.f13513c = null;
        this.f13514d = null;
        int i11 = f13510h;
        this.f13516f = i11;
        f13510h = i11 + 1;
        this.f13513c = pVar;
        this.f13514d = pVar;
        this.f13517g = i10;
    }

    private long c(f fVar, long j10) {
        p pVar = fVar.f13486d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f13493k.size();
        long jMin = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f13493k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f13486d != pVar) {
                    jMin = Math.min(jMin, c(fVar2, ((long) fVar2.f13488f) + j10));
                }
            }
        }
        if (fVar != pVar.f13544i) {
            return jMin;
        }
        long j11 = j10 - pVar.j();
        return Math.min(Math.min(jMin, c(pVar.f13543h, j11)), j11 - ((long) pVar.f13543h.f13488f));
    }

    private long d(f fVar, long j10) {
        p pVar = fVar.f13486d;
        if (pVar instanceof k) {
            return j10;
        }
        int size = fVar.f13493k.size();
        long jMax = j10;
        for (int i10 = 0; i10 < size; i10++) {
            d dVar = fVar.f13493k.get(i10);
            if (dVar instanceof f) {
                f fVar2 = (f) dVar;
                if (fVar2.f13486d != pVar) {
                    jMax = Math.max(jMax, d(fVar2, ((long) fVar2.f13488f) + j10));
                }
            }
        }
        if (fVar != pVar.f13543h) {
            return jMax;
        }
        long j11 = j10 + pVar.j();
        return Math.max(Math.max(jMax, d(pVar.f13544i, j11)), j11 - ((long) pVar.f13544i.f13488f));
    }

    public void a(p pVar) {
        this.f13515e.add(pVar);
        this.f13514d = pVar;
    }

    public long b(X.f fVar, int i10) {
        p pVar = this.f13513c;
        if (pVar instanceof c) {
            if (((c) pVar).f13541f != i10) {
                return 0L;
            }
        } else if (i10 == 0) {
            if (!(pVar instanceof l)) {
                return 0L;
            }
        } else if (!(pVar instanceof n)) {
            return 0L;
        }
        f fVar2 = (i10 == 0 ? fVar.f12907e : fVar.f12909f).f13543h;
        f fVar3 = (i10 == 0 ? fVar.f12907e : fVar.f12909f).f13544i;
        boolean zContains = pVar.f13543h.f13494l.contains(fVar2);
        boolean zContains2 = this.f13513c.f13544i.f13494l.contains(fVar3);
        long j10 = this.f13513c.j();
        if (!zContains || !zContains2) {
            if (zContains) {
                f fVar4 = this.f13513c.f13543h;
                return Math.max(d(fVar4, fVar4.f13488f), ((long) this.f13513c.f13543h.f13488f) + j10);
            }
            if (!zContains2) {
                p pVar2 = this.f13513c;
                return (((long) pVar2.f13543h.f13488f) + pVar2.j()) - ((long) this.f13513c.f13544i.f13488f);
            }
            f fVar5 = this.f13513c.f13544i;
            return Math.max(-c(fVar5, fVar5.f13488f), ((long) (-this.f13513c.f13544i.f13488f)) + j10);
        }
        long jD = d(this.f13513c.f13543h, 0L);
        long jC = c(this.f13513c.f13544i, 0L);
        long j11 = jD - j10;
        p pVar3 = this.f13513c;
        int i11 = pVar3.f13544i.f13488f;
        if (j11 >= (-i11)) {
            j11 += (long) i11;
        }
        int i12 = pVar3.f13543h.f13488f;
        long j12 = ((-jC) - j10) - ((long) i12);
        if (j12 >= i12) {
            j12 -= (long) i12;
        }
        float fO = pVar3.f13537b.o(i10);
        float f10 = fO > 0.0f ? (long) ((j12 / fO) + (j11 / (1.0f - fO))) : 0L;
        long j13 = ((long) ((f10 * fO) + 0.5f)) + j10 + ((long) ((f10 * (1.0f - fO)) + 0.5f));
        p pVar4 = this.f13513c;
        return (((long) pVar4.f13543h.f13488f) + j13) - ((long) pVar4.f13544i.f13488f);
    }
}
