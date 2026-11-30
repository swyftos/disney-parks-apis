package a6;

import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f592a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f594c;

    private a(int i6, int i7, String str) {
        this.f592a = i6;
        this.f593b = i7;
        this.f594c = str;
    }

    public static a a(e0 e0Var) {
        String str;
        e0Var.g0(2);
        int iQ = e0Var.Q();
        int i6 = iQ >> 1;
        int iQ2 = ((e0Var.Q() >> 3) & 31) | ((iQ & 1) << 5);
        if (i6 == 4 || i6 == 5 || i6 == 7 || i6 == 8) {
            str = "dvhe";
        } else if (i6 == 9) {
            str = "dvav";
        } else {
            if (i6 != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(i6 < 10 ? ".0" : ".");
        sb.append(i6);
        sb.append(iQ2 < 10 ? ".0" : ".");
        sb.append(iQ2);
        return new a(i6, iQ2, sb.toString());
    }
}
