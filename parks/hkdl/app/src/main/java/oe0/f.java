package oe0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
abstract class f extends i {
    f(ce0.a aVar) {
        super(aVar);
    }

    @Override // oe0.j
    public String d() throws vd0.m {
        if (c().m() != 60) {
            throw vd0.m.a();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 5);
        j(sb, 45, 15);
        return sb.toString();
    }
}
