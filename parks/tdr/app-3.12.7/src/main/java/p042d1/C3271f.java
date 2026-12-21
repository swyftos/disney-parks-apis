package p042d1;

import M0.C1466a;
import M0.m;
import M0.v;

/* JADX INFO: renamed from: d1.f, reason: case insensitive filesystem */
/* JADX INFO: compiled from: CeaUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class C3271f {
    public static void a(long j10, v vVar, O[] oArr) {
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
                boolean z10 = iH == 181 && (iN == 49 || iN == 47) && iH2 == 3;
                if (iN == 49) {
                    z10 &= iQ == 1195456820;
                }
                if (z10) {
                    b(j10, vVar, oArr);
                }
            }
            vVar.U(iF);
        }
    }

    public static void b(long j10, v vVar, O[] oArr) {
        int iH = vVar.H();
        if ((iH & 64) != 0) {
            vVar.V(1);
            int i10 = (iH & 31) * 3;
            int iF = vVar.f();
            for (O o10 : oArr) {
                vVar.U(iF);
                o10.d(vVar, i10);
                C1466a.g(j10 != -9223372036854775807L);
                o10.c(j10, 1, i10, 0, null);
            }
        }
    }

    private static int c(v vVar) {
        int i10 = 0;
        while (vVar.a() != 0) {
            int iH = vVar.H();
            i10 += iH;
            if (iH != 255) {
                return i10;
            }
        }
        return -1;
    }
}
