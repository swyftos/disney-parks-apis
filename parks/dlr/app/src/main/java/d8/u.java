package d8;

import h6.c0;

/* JADX INFO: loaded from: classes13.dex */
public final class u {
    private static int a(int i, c0 c0Var, int i2) {
        if (i == 12) {
            return 240;
        }
        if (i == 13) {
            return 120;
        }
        if (i == 21 && c0Var.a() >= 8 && c0Var.g() + 8 <= i2) {
            int iZ = c0Var.z();
            int iZ2 = c0Var.z();
            if (iZ >= 12 && iZ2 == 1936877170) {
                return c0Var.R();
            }
        }
        return -2147483647;
    }

    public static e6.u b(c0 c0Var, int i) {
        c0Var.g0(12);
        while (c0Var.g() < i) {
            int iG = c0Var.g();
            int iZ = c0Var.z();
            if (c0Var.z() == 1935766900) {
                if (iZ < 16) {
                    return null;
                }
                c0Var.g0(4);
                int i2 = -1;
                int i3 = 0;
                for (int i4 = 0; i4 < 2; i4++) {
                    int iQ = c0Var.Q();
                    int iQ2 = c0Var.Q();
                    if (iQ == 0) {
                        i2 = iQ2;
                    } else if (iQ == 1) {
                        i3 = iQ2;
                    }
                }
                int iA = a(i2, c0Var, i);
                if (iA == -2147483647) {
                    return null;
                }
                return new e6.u(new y7.d(iA, i3));
            }
            c0Var.f0(iG + iZ);
        }
        return null;
    }
}
