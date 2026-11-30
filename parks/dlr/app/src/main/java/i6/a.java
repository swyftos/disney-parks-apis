package i6;

import h6.c0;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    public final int a;
    public final int b;
    public final String c;

    private a(int i, int i2, String str) {
        this.a = i;
        this.b = i2;
        this.c = str;
    }

    public static a a(c0 c0Var) {
        String str;
        c0Var.g0(2);
        int iQ = c0Var.Q();
        int i = iQ >> 1;
        int iQ2 = ((c0Var.Q() >> 3) & 31) | ((iQ & 1) << 5);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(iQ2 < 10 ? ".0" : ".");
        sb.append(iQ2);
        return new a(i, iQ2, sb.toString());
    }
}
