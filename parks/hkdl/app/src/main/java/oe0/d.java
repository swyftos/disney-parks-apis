package oe0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class d extends h {
    d(ce0.a aVar) {
        super(aVar);
    }

    @Override // oe0.j
    public String d() throws vd0.h, vd0.m {
        if (c().m() < 48) {
            throw vd0.m.a();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 8);
        int iF = b().f(48, 2);
        sb.append("(393");
        sb.append(iF);
        sb.append(')');
        int iF2 = b().f(50, 10);
        if (iF2 / 100 == 0) {
            sb.append('0');
        }
        if (iF2 / 10 == 0) {
            sb.append('0');
        }
        sb.append(iF2);
        sb.append(b().c(60, null).b());
        return sb.toString();
    }
}
