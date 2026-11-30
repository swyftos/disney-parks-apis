package l7;

import e7.r;
import java.io.IOException;
import z5.e0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class c {
    public static boolean a(r rVar, boolean z) throws IOException {
        int i;
        e0 e0Var = new e0(16);
        boolean z2 = true;
        while (true) {
            e0Var.b0(8);
            if (!rVar.h(e0Var.f(), 0, 8, true)) {
                return false;
            }
            long jS = e0Var.S();
            int iZ = e0Var.z();
            if (jS != 1) {
                i = 8;
            } else {
                if (!rVar.h(e0Var.f(), 8, 8, true)) {
                    return false;
                }
                jS = e0Var.X();
                i = 16;
            }
            long j = i;
            if (jS < j) {
                return false;
            }
            int i2 = (int) (jS - j);
            if (z2) {
                if (iZ != 1718909296 || i2 < 8) {
                    return false;
                }
                e0Var.b0(4);
                rVar.f(e0Var.f(), 0, 4);
                if (e0Var.z() != 1751476579) {
                    return false;
                }
                if (!z) {
                    return true;
                }
                rVar.n(i2 - 4);
                z2 = false;
            } else {
                if (iZ == 1836086884) {
                    return true;
                }
                if (i2 != 0) {
                    rVar.n(i2);
                }
            }
        }
    }
}
