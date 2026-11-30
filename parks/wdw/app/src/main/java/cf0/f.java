package cf0;

/* JADX INFO: loaded from: classes36.dex */
abstract class f extends i {
    f(qe0.a aVar) {
        super(aVar);
    }

    @Override // cf0.j
    public String d() throws com.google.zxing.m {
        if (c().k() != 60) {
            throw com.google.zxing.m.a();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 5);
        j(sb, 45, 15);
        return sb.toString();
    }
}
