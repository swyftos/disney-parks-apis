package ud0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class b extends f {
    b(id0.a aVar) {
        super(aVar);
    }

    @Override // ud0.i
    protected void h(StringBuilder sb, int i) {
        if (i < 10000) {
            sb.append("(3202)");
        } else {
            sb.append("(3203)");
        }
    }

    @Override // ud0.i
    protected int i(int i) {
        return i < 10000 ? i : i - 10000;
    }
}
