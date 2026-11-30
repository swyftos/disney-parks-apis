package rd0;

import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
public final class t extends y {
    private final y i = new i();

    private static com.google.zxing.r s(com.google.zxing.r rVar) throws com.google.zxing.h {
        String strF = rVar.f();
        if (strF.charAt(0) != '0') {
            throw com.google.zxing.h.a();
        }
        com.google.zxing.r rVar2 = new com.google.zxing.r(strF.substring(1), null, rVar.e(), com.google.zxing.a.UPC_A);
        if (rVar.d() != null) {
            rVar2.h(rVar.d());
        }
        return rVar2;
    }

    @Override // rd0.r, com.google.zxing.p
    public com.google.zxing.r a(com.google.zxing.c cVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m, com.google.zxing.h {
        return s(this.i.a(cVar, map));
    }

    @Override // rd0.r, com.google.zxing.p
    public com.google.zxing.r b(com.google.zxing.c cVar) throws com.google.zxing.m, com.google.zxing.h {
        return s(this.i.b(cVar));
    }

    @Override // rd0.y, rd0.r
    public com.google.zxing.r c(int i, id0.a aVar, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m, com.google.zxing.d, com.google.zxing.h {
        return s(this.i.c(i, aVar, map));
    }

    @Override // rd0.y
    protected int l(id0.a aVar, int[] iArr, StringBuilder sb) throws com.google.zxing.m {
        return this.i.l(aVar, iArr, sb);
    }

    @Override // rd0.y
    public com.google.zxing.r m(int i, id0.a aVar, int[] iArr, Map<com.google.zxing.e, ?> map) throws com.google.zxing.m, com.google.zxing.d, com.google.zxing.h {
        return s(this.i.m(i, aVar, iArr, map));
    }

    @Override // rd0.y
    com.google.zxing.a q() {
        return com.google.zxing.a.UPC_A;
    }
}
