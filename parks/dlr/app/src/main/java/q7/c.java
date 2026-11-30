package q7;

import h6.c0;
import j7.r;
import java.io.IOException;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
final class c {
    public static boolean a(r rVar, boolean z) throws IOException {
        int i;
        c0 c0Var = new c0(16);
        boolean z2 = true;
        while (true) {
            c0Var.b0(8);
            if (!rVar.peekFully(c0Var.f(), 0, 8, true)) {
                return false;
            }
            long jS = c0Var.S();
            int iZ = c0Var.z();
            if (jS != 1) {
                i = 8;
            } else {
                if (!rVar.peekFully(c0Var.f(), 8, 8, true)) {
                    return false;
                }
                jS = c0Var.X();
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
                c0Var.b0(4);
                rVar.peekFully(c0Var.f(), 0, 4);
                if (c0Var.z() != 1751476579) {
                    return false;
                }
                if (!z) {
                    return true;
                }
                rVar.advancePeekPosition(i2 - 4);
                z2 = false;
            } else {
                if (iZ == 1836086884) {
                    return true;
                }
                if (i2 != 0) {
                    rVar.advancePeekPosition(i2);
                }
            }
        }
    }
}
