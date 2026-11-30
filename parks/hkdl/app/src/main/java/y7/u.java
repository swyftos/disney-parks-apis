package y7;

import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class u {
    private static int a(int i, e0 e0Var, int i2) {
        if (i == 12) {
            return 240;
        }
        if (i == 13) {
            return 120;
        }
        if (i == 21 && e0Var.a() >= 8 && e0Var.g() + 8 <= i2) {
            int iZ = e0Var.z();
            int iZ2 = e0Var.z();
            if (iZ >= 12 && iZ2 == 1936877170) {
                return e0Var.R();
            }
        }
        return -2147483647;
    }

    public static x5.u b(e0 e0Var, int i) {
        e0Var.g0(12);
        while (e0Var.g() < i) {
            int iG = e0Var.g();
            int iZ = e0Var.z();
            if (e0Var.z() == 1935766900) {
                if (iZ < 16) {
                    return null;
                }
                e0Var.g0(4);
                int i2 = -1;
                int i3 = 0;
                for (int i4 = 0; i4 < 2; i4++) {
                    int iQ = e0Var.Q();
                    int iQ2 = e0Var.Q();
                    if (iQ == 0) {
                        i2 = iQ2;
                    } else if (iQ == 1) {
                        i3 = iQ2;
                    }
                }
                int iA = a(i2, e0Var, i);
                if (iA == -2147483647) {
                    return null;
                }
                return new x5.u(new x5.u.a[]{new t7.d(iA, i3)});
            }
            e0Var.f0(iG + iZ);
        }
        return null;
    }
}
