package ud0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
abstract class f extends i {
    f(id0.a aVar) {
        super(aVar);
    }

    @Override // ud0.j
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
