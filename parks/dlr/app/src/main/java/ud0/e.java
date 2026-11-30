package ud0;

/* JADX INFO: loaded from: dlr-dex\classes8.dex */
final class e extends i {
    private final String c;
    private final String d;

    e(id0.a aVar, String str, String str2) {
        super(aVar);
        this.c = str2;
        this.d = str;
    }

    private void k(StringBuilder sb, int i) {
        int iF = b().f(i, 16);
        if (iF == 38400) {
            return;
        }
        sb.append('(');
        sb.append(this.c);
        sb.append(')');
        int i2 = iF % 32;
        int i3 = iF / 32;
        int i4 = (i3 % 12) + 1;
        int i5 = i3 / 12;
        if (i5 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i5);
        if (i4 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i4);
        if (i2 / 10 == 0) {
            sb.append('0');
        }
        sb.append(i2);
    }

    @Override // ud0.j
    public String d() throws com.google.zxing.m {
        if (c().k() != 84) {
            throw com.google.zxing.m.a();
        }
        StringBuilder sb = new StringBuilder();
        f(sb, 8);
        j(sb, 48, 20);
        k(sb, 68);
        return sb.toString();
    }

    @Override // ud0.i
    protected void h(StringBuilder sb, int i) {
        sb.append('(');
        sb.append(this.d);
        sb.append(i / 100000);
        sb.append(')');
    }

    @Override // ud0.i
    protected int i(int i) {
        return i % 100000;
    }
}
