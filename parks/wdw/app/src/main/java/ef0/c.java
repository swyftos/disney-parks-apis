package ef0;

import com.disney.wdpro.dinecheckin.checkin.view.CheckInCollapsibleSectionHeader;
import com.google.zxing.m;
import com.google.zxing.t;

/* JADX INFO: loaded from: classes36.dex */
final class c {
    private final qe0.b a;
    private final t b;
    private final t c;
    private final t d;
    private final t e;
    private final int f;
    private final int g;
    private final int h;
    private final int i;

    c(qe0.b bVar, t tVar, t tVar2, t tVar3, t tVar4) throws m {
        boolean z = tVar == null || tVar2 == null;
        boolean z2 = tVar3 == null || tVar4 == null;
        if (z && z2) {
            throw m.a();
        }
        if (z) {
            tVar = new t(CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, tVar3.d());
            tVar2 = new t(CheckInCollapsibleSectionHeader.MASK_ACTIVE_OR_COMPLETE_ALPHA, tVar4.d());
        } else if (z2) {
            tVar3 = new t(bVar.m() - 1, tVar.d());
            tVar4 = new t(bVar.m() - 1, tVar2.d());
        }
        this.a = bVar;
        this.b = tVar;
        this.c = tVar2;
        this.d = tVar3;
        this.e = tVar4;
        this.f = (int) Math.min(tVar.c(), tVar2.c());
        this.g = (int) Math.max(tVar3.c(), tVar4.c());
        this.h = (int) Math.min(tVar.d(), tVar3.d());
        this.i = (int) Math.max(tVar2.d(), tVar4.d());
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
        t tVar;
        t tVar2;
        t tVar3;
        t tVar4;
        t tVar5;
        int iD;
        t tVar6;
        t tVar7 = this.b;
        t tVar8 = this.c;
        t tVar9 = this.d;
        t tVar10 = this.e;
        if (i > 0) {
            t tVar11 = z ? tVar7 : tVar9;
            int iD2 = ((int) tVar11.d()) - i;
            if (iD2 < 0) {
                iD2 = 0;
            }
            t tVar12 = new t(tVar11.c(), iD2);
            if (z) {
                tVar = tVar12;
            } else {
                tVar2 = tVar12;
                tVar = tVar7;
            }
            if (i2 > 0) {
                if (z) {
                    tVar5 = this.c;
                } else {
                    tVar5 = this.e;
                }
                iD = ((int) tVar5.d()) + i2;
                if (iD >= this.a.i()) {
                    iD = this.a.i() - 1;
                }
                tVar6 = new t(tVar5.c(), iD);
                if (z) {
                    tVar3 = tVar6;
                } else {
                    tVar4 = tVar6;
                    tVar3 = tVar8;
                }
                return new c(this.a, tVar, tVar3, tVar2, tVar4);
            }
            tVar3 = tVar8;
            tVar4 = tVar10;
            return new c(this.a, tVar, tVar3, tVar2, tVar4);
        }
        tVar = tVar7;
        tVar2 = tVar9;
        if (i2 > 0) {
            if (z) {
                tVar5 = this.c;
            } else {
                tVar5 = this.e;
            }
            iD = ((int) tVar5.d()) + i2;
            if (iD >= this.a.i()) {
                iD = this.a.i() - 1;
            }
            tVar6 = new t(tVar5.c(), iD);
            if (z) {
                tVar3 = tVar6;
            } else {
                tVar4 = tVar6;
                tVar3 = tVar8;
            }
            return new c(this.a, tVar, tVar3, tVar2, tVar4);
        }
        tVar3 = tVar8;
        tVar4 = tVar10;
        return new c(this.a, tVar, tVar3, tVar2, tVar4);
    }

    t b() {
        return this.c;
    }

    t c() {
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

    t h() {
        return this.b;
    }

    t i() {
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
