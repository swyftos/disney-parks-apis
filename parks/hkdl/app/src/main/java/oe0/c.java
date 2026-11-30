package oe0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
final class c extends h {
    c(ce0.a aVar) {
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
        sb.append("(392");
        sb.append(iF);
        sb.append(')');
        sb.append(b().c(50, null).b());
        return sb.toString();
    }
}
