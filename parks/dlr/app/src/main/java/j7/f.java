package j7;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class f {
    public static void a(long j, h6.c0 c0Var, u0[] u0VarArr) {
        while (true) {
            if (c0Var.a() <= 1) {
                return;
            }
            int iC = c(c0Var);
            int iC2 = c(c0Var);
            int iG = c0Var.g() + iC2;
            if (iC2 == -1 || iC2 > c0Var.a()) {
                h6.t.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iG = c0Var.j();
            } else if (iC == 4 && iC2 >= 8) {
                int iQ = c0Var.Q();
                int iY = c0Var.Y();
                int iZ = iY == 49 ? c0Var.z() : 0;
                int iQ2 = c0Var.Q();
                if (iY == 47) {
                    c0Var.g0(1);
                }
                boolean z = iQ == 181 && (iY == 49 || iY == 47) && iQ2 == 3;
                if (iY == 49) {
                    z &= iZ == 1195456820;
                }
                if (z) {
                    b(j, c0Var, u0VarArr);
                }
            }
            c0Var.f0(iG);
        }
    }

    public static void b(long j, h6.c0 c0Var, u0[] u0VarArr) {
        int iQ = c0Var.Q();
        if ((iQ & 64) != 0) {
            c0Var.g0(1);
            int i = (iQ & 31) * 3;
            int iG = c0Var.g();
            for (u0 u0Var : u0VarArr) {
                c0Var.f0(iG);
                u0Var.e(c0Var, i);
                com.google.common.base.s.y(j != -9223372036854775807L);
                u0Var.c(j, 1, i, 0, null);
            }
        }
    }

    private static int c(h6.c0 c0Var) {
        int i = 0;
        while (c0Var.a() != 0) {
            int iQ = c0Var.Q();
            i += iQ;
            if (iQ != 255) {
                return i;
            }
        }
        return -1;
    }
}
