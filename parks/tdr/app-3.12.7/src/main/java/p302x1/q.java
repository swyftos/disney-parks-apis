package p302x1;

import J0.x;
import M0.v;
import p237s1.d;

/* JADX INFO: compiled from: SmtaAtomUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class q {
    private static int a(int i10, v vVar, int i11) {
        if (i10 == 12) {
            return 240;
        }
        if (i10 == 13) {
            return 120;
        }
        if (i10 == 21 && vVar.a() >= 8 && vVar.f() + 8 <= i11) {
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            if (iQ >= 12 && iQ2 == 1936877170) {
                return vVar.I();
            }
        }
        return -2147483647;
    }

    public static x b(v vVar, int i10) {
        vVar.V(12);
        while (vVar.f() < i10) {
            int iF = vVar.f();
            int iQ = vVar.q();
            if (vVar.q() == 1935766900) {
                if (iQ < 16) {
                    return null;
                }
                vVar.V(4);
                int i11 = -1;
                int i12 = 0;
                for (int i13 = 0; i13 < 2; i13++) {
                    int iH = vVar.H();
                    int iH2 = vVar.H();
                    if (iH == 0) {
                        i11 = iH2;
                    } else if (iH == 1) {
                        i12 = iH2;
                    }
                }
                int iA = a(i11, vVar, i10);
                if (iA == -2147483647) {
                    return null;
                }
                return new x(new d(iA, i12));
            }
            vVar.U(iF + iQ);
        }
        return null;
    }
}
