package qe0;

import vd0.m;
import vd0.s;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class c {
    private final ce0.b a;
    private final s b;
    private final s c;
    private final s d;
    private final s e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    c(ce0.b bVar, s sVar, s sVar2, s sVar3, s sVar4) throws m {
        boolean z = sVar == null || sVar2 == null;
        boolean z2 = sVar3 == null || sVar4 == null;
        if (z && z2) {
            throw m.a();
        }
        if (z) {
            sVar = new s(0.0f, sVar3.d());
            sVar2 = new s(0.0f, sVar4.d());
        } else if (z2) {
            sVar3 = new s(bVar.n() - 1, sVar.d());
            sVar4 = new s(bVar.n() - 1, sVar2.d());
        }
        this.a = bVar;
        this.b = sVar;
        this.c = sVar2;
        this.d = sVar3;
        this.e = sVar4;
        this.f = (int) Math.min(sVar.c(), sVar2.c());
        this.g = (int) Math.max(sVar3.c(), sVar4.c());
        this.h = (int) Math.min(sVar.d(), sVar3.d());
        this.i = (int) Math.max(sVar2.d(), sVar4.d());
    }

    static c j(c cVar, c cVar2) throws m {
        if (cVar == null) {
            return cVar2;
        }
        return cVar2 == null ? cVar : new c(cVar.a, cVar.b, cVar.c, cVar2.d, cVar2.e);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:22:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x0057  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    c a(int i, int i2, boolean z) throws m {
        s sVar;
        s sVar2;
        s sVar3;
        s sVar4;
        s sVar5;
        int iD;
        s sVar6;
        s sVar7 = this.b;
        s sVar8 = this.c;
        s sVar9 = this.d;
        s sVar10 = this.e;
        if (i > 0) {
            s sVar11 = z ? sVar7 : sVar9;
            int iD2 = ((int) sVar11.d()) - i;
            if (iD2 < 0) {
                iD2 = 0;
            }
            s sVar12 = new s(sVar11.c(), iD2);
            if (z) {
                sVar = sVar12;
            } else {
                sVar2 = sVar12;
                sVar = sVar7;
            }
            if (i2 > 0) {
                if (z) {
                    sVar5 = this.c;
                } else {
                    sVar5 = this.e;
                }
                iD = ((int) sVar5.d()) + i2;
                if (iD >= this.a.k()) {
                    iD = this.a.k() - 1;
                }
                sVar6 = new s(sVar5.c(), iD);
                if (z) {
                    sVar3 = sVar6;
                } else {
                    sVar4 = sVar6;
                    sVar3 = sVar8;
                }
                return new c(this.a, sVar, sVar3, sVar2, sVar4);
            }
            sVar3 = sVar8;
            sVar4 = sVar10;
            return new c(this.a, sVar, sVar3, sVar2, sVar4);
        }
        sVar = sVar7;
        sVar2 = sVar9;
        if (i2 > 0) {
            if (z) {
                sVar5 = this.c;
            } else {
                sVar5 = this.e;
            }
            iD = ((int) sVar5.d()) + i2;
            if (iD >= this.a.k()) {
                iD = this.a.k() - 1;
            }
            sVar6 = new s(sVar5.c(), iD);
            if (z) {
                sVar3 = sVar6;
            } else {
                sVar4 = sVar6;
                sVar3 = sVar8;
            }
            return new c(this.a, sVar, sVar3, sVar2, sVar4);
        }
        sVar3 = sVar8;
        sVar4 = sVar10;
        return new c(this.a, sVar, sVar3, sVar2, sVar4);
    }

    s b() {
        return this.c;
    }

    s c() {
        return this.e;
    }

    int d() {
        return this.g;
    }

    int e() {
        return this.i;
    }

    int f() {
        return this.f;
    }

    int g() {
        return this.h;
    }

    s h() {
        return this.b;
    }

    s i() {
        return this.d;
    }

    c(c cVar) {
        this.a = cVar.a;
        this.b = cVar.b;
        this.c = cVar.c;
        this.d = cVar.d;
        this.e = cVar.e;
        this.f = cVar.f;
        this.g = cVar.g;
        this.h = cVar.h;
        this.i = cVar.i;
    }
}
