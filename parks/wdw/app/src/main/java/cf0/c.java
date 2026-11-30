package cf0;

/* JADX INFO: loaded from: classes36.dex */
final class c extends h {
    c(qe0.a aVar) {
        super(aVar);
    }

    @Override // cf0.j
    public String d() throws com.google.zxing.m, com.google.zxing.h {
        if (c().k() < 48) {
            throw com.google.zxing.m.a();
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
