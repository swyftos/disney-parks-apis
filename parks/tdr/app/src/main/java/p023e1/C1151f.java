package p023e1;

import N0.C0574a;
import N0.m;
import N0.v;

/* JADX INFO: renamed from: e1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CeaUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class C1151f {
    public static void a(long j5, v vVar, O[] oArr) {
        while (true) {
            if (vVar.a() <= 1) {
                return;
            }
            int iC = c(vVar);
            int iC2 = c(vVar);
            int iF = vVar.f() + iC2;
            if (iC2 == -1 || iC2 > vVar.a()) {
                m.h("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iF = vVar.g();
            } else if (iC == 4 && iC2 >= 8) {
                int iH = vVar.H();
                int iN = vVar.N();
                int iQ = iN == 49 ? vVar.q() : 0;
                int iH2 = vVar.H();
                if (iN == 47) {
                    vVar.V(1);
                }
                boolean z4 = iH == 181 && (iN == 49 || iN == 47) && iH2 == 3;
                if (iN == 49) {
                    z4 &= iQ == 1195456820;
                }
                if (z4) {
                    b(j5, vVar, oArr);
                }
            }
            vVar.U(iF);
        }
    }

    public static void b(long j5, v vVar, O[] oArr) {
        int iH = vVar.H();
        if ((iH & 64) != 0) {
            vVar.V(1);
            int i5 = (iH & 31) * 3;
            int iF = vVar.f();
            for (O o5 : oArr) {
                vVar.U(iF);
                o5.e(vVar, i5);
                C0574a.g(j5 != -9223372036854775807L);
                o5.b(j5, 1, i5, 0, null);
            }
        }
    }

    private static int c(v vVar) {
        int i5 = 0;
        while (vVar.a() != 0) {
            int iH = vVar.H();
            i5 += iH;
            if (iH != 255) {
                return i5;
            }
        }
        return -1;
    }
}
