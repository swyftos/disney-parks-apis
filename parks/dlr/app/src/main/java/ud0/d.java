package ud0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class d extends h {
    d(id0.a aVar) {
        super(aVar);
    }

    @Override // ud0.j
    public String d() throws com.google.zxing.m, com.google.zxing.h {
        if (c().k() < 48) {
            throw com.google.zxing.m.a();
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
