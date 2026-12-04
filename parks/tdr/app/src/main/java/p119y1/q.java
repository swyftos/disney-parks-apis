package p119y1;

import K0.x;
import N0.v;
import p096t1.d;

/* JADX INFO: compiled from: SmtaAtomUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class q {
    private static int a(int i5, v vVar, int i6) {
        if (i5 == 12) {
            return 240;
        }
        if (i5 == 13) {
            return 120;
        }
        if (i5 == 21 && vVar.a() >= 8 && vVar.f() + 8 <= i6) {
            int iQ = vVar.q();
            int iQ2 = vVar.q();
            if (iQ >= 12 && iQ2 == 1936877170) {
                return vVar.I();
            }
        }
        return -2147483647;
    }

    public static x b(v vVar, int i5) {
        vVar.V(12);
        while (vVar.f() < i5) {
            int iF = vVar.f();
            int iQ = vVar.q();
            if (vVar.q() == 1935766900) {
                if (iQ < 16) {
                    return null;
                }
                vVar.V(4);
                int i6 = -1;
                int i7 = 0;
                for (int i8 = 0; i8 < 2; i8++) {
                    int iH = vVar.H();
                    int iH2 = vVar.H();
                    if (iH == 0) {
                        i6 = iH2;
                    } else if (iH == 1) {
                        i7 = iH2;
                    }
                }
                int iA = a(i6, vVar, i5);
                if (iA == -2147483647) {
                    return null;
                }
                return new x(new d(iA, i7));
            }
            vVar.U(iF + iQ);
        }
        return null;
    }
}
