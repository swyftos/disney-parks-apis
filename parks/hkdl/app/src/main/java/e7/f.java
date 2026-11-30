package e7;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class f {
    public static void a(long j, z5.e0 e0Var, u0[] u0VarArr) {
        while (true) {
            if (e0Var.a() <= 1) {
                return;
            }
            int iC = c(e0Var);
            int iC2 = c(e0Var);
            int iG = e0Var.g() + iC2;
            if (iC2 == -1 || iC2 > e0Var.a()) {
                z5.v.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iG = e0Var.j();
            } else if (iC == 4 && iC2 >= 8) {
                int iQ = e0Var.Q();
                int iY = e0Var.Y();
                int iZ = iY == 49 ? e0Var.z() : 0;
                int iQ2 = e0Var.Q();
                if (iY == 47) {
                    e0Var.g0(1);
                }
                boolean z = iQ == 181 && (iY == 49 || iY == 47) && iQ2 == 3;
                if (iY == 49) {
                    z &= iZ == 1195456820;
                }
                if (z) {
                    b(j, e0Var, u0VarArr);
                }
            }
            e0Var.f0(iG);
        }
    }

    public static void b(long j, z5.e0 e0Var, u0[] u0VarArr) {
        int iQ = e0Var.Q();
        if ((iQ & 64) != 0) {
            e0Var.g0(1);
            int i = (iQ & 31) * 3;
            int iG = e0Var.g();
            for (u0 u0Var : u0VarArr) {
                e0Var.f0(iG);
                u0Var.a(e0Var, i);
                com.google.common.base.p.y(j != -9223372036854775807L);
                u0Var.b(j, 1, i, 0, null);
            }
        }
    }

    private static int c(z5.e0 e0Var) {
        int i = 0;
        while (e0Var.a() != 0) {
            int iQ = e0Var.Q();
            i += iQ;
            if (iQ != 255) {
                return i;
            }
        }
        return -1;
    }
}
