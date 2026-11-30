package le0;

import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class t extends y {
    private final y i = new i();

    private static vd0.q s(vd0.q qVar) throws vd0.h {
        String strF = qVar.f();
        if (strF.charAt(0) != '0') {
            throw vd0.h.a();
        }
        vd0.q qVar2 = new vd0.q(strF.substring(1), null, qVar.e(), vd0.a.UPC_A);
        if (qVar.d() != null) {
            qVar2.g(qVar.d());
        }
        return qVar2;
    }

    @Override // le0.r, vd0.o
    public vd0.q a(vd0.c cVar, Map<vd0.e, ?> map) throws vd0.h, vd0.m {
        return s(this.i.a(cVar, map));
    }

    @Override // le0.r, vd0.o
    public vd0.q b(vd0.c cVar) throws vd0.h, vd0.m {
        return s(this.i.b(cVar));
    }

    @Override // le0.y, le0.r
    public vd0.q c(int i, ce0.a aVar, Map<vd0.e, ?> map) throws vd0.h, vd0.d, vd0.m {
        return s(this.i.c(i, aVar, map));
    }

    @Override // le0.y
    protected int l(ce0.a aVar, int[] iArr, StringBuilder sb) throws vd0.m {
        return this.i.l(aVar, iArr, sb);
    }

    @Override // le0.y
    public vd0.q m(int i, ce0.a aVar, int[] iArr, Map<vd0.e, ?> map) throws vd0.h, vd0.d, vd0.m {
        return s(this.i.m(i, aVar, iArr, map));
    }

    @Override // le0.y
    vd0.a q() {
        return vd0.a.UPC_A;
    }
}
