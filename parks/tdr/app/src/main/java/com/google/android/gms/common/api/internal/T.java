package com.google.android.gms.common.api.internal;

import X4.AbstractC0766j;
import X4.InterfaceC0761e;
import android.os.SystemClock;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC0808b;
import com.google.android.gms.common.internal.C0811e;
import com.google.android.gms.common.internal.C0817k;
import com.google.android.gms.common.internal.C0820n;
import com.google.android.gms.common.internal.C0821o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class T implements InterfaceC0761e {
    private final C0786e a;
    private final int b;
    private final C0783b c;
    private final long d;
    private final long e;

    T(C0786e c0786e, int i, C0783b c0783b, long j, long j2, String str, String str2) {
        this.a = c0786e;
        this.b = i;
        this.c = c0783b;
        this.d = j;
        this.e = j2;
    }

    static T b(C0786e c0786e, int i, C0783b c0783b) {
        boolean Z;
        if (!c0786e.d()) {
            return null;
        }
        C0821o c0821oA = C0820n.b().a();
        if (c0821oA == null) {
            Z = true;
        } else {
            if (!c0821oA.Y()) {
                return null;
            }
            Z = c0821oA.Z();
            I iS = c0786e.s(c0783b);
            if (iS != null) {
                if (!(iS.t() instanceof AbstractC0808b)) {
                    return null;
                }
                AbstractC0808b abstractC0808b = (AbstractC0808b) iS.t();
                if (abstractC0808b.J() && !abstractC0808b.d()) {
                    C0811e c0811eC = c(iS, abstractC0808b, i);
                    if (c0811eC == null) {
                        return null;
                    }
                    iS.E();
                    Z = c0811eC.a0();
                }
            }
        }
        return new T(c0786e, i, c0783b, Z ? System.currentTimeMillis() : 0L, Z ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static C0811e c(I i, AbstractC0808b abstractC0808b, int i2) {
        int[] iArrX;
        int[] iArrY;
        C0811e c0811eH = abstractC0808b.H();
        if (c0811eH == null || !c0811eH.Z() || ((iArrX = c0811eH.X()) != null ? !B4.b.b(iArrX, i2) : !((iArrY = c0811eH.Y()) == null || !B4.b.b(iArrY, i2))) || i.q() >= c0811eH.h()) {
            return null;
        }
        return c0811eH;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
  0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X4.InterfaceC0761e
    public final void a(AbstractC0766j abstractC0766j) {
        I iS;
        int iA0;
        int i;
        int i2;
        int iH;
        long j;
        long j2;
        if (this.a.d()) {
            C0821o c0821oA = C0820n.b().a();
            if ((c0821oA == null || c0821oA.Y()) && (iS = this.a.s(this.c)) != null && (iS.t() instanceof AbstractC0808b)) {
                AbstractC0808b abstractC0808b = (AbstractC0808b) iS.t();
                int i3 = 0;
                boolean Z = this.d > 0;
                int iZ = abstractC0808b.z();
                int iY = 100;
                if (c0821oA != null) {
                    Z &= c0821oA.Z();
                    int iH2 = c0821oA.h();
                    int iX = c0821oA.X();
                    iA0 = c0821oA.a0();
                    if (abstractC0808b.J() && !abstractC0808b.d()) {
                        C0811e c0811eC = c(iS, abstractC0808b, this.b);
                        if (c0811eC == null) {
                            return;
                        }
                        boolean z = c0811eC.a0() && this.d > 0;
                        iX = c0811eC.h();
                        Z = z;
                    }
                    i2 = iH2;
                    i = iX;
                } else {
                    iA0 = 0;
                    i = 100;
                    i2 = 5000;
                }
                C0786e c0786e = this.a;
                int iElapsedRealtime = -1;
                if (abstractC0766j.r()) {
                    iH = 0;
                } else if (abstractC0766j.p()) {
                    i3 = iY;
                    iH = -1;
                } else {
                    Exception excM = abstractC0766j.m();
                    if (excM instanceof ApiException) {
                        Status statusA = ((ApiException) excM).a();
                        iY = statusA.Y();
                        com.google.android.gms.common.b bVarH = statusA.h();
                        if (bVarH == null) {
                            i3 = iY;
                            iH = -1;
                        } else {
                            iH = bVarH.h();
                            i3 = iY;
                        }
                    } else {
                        i3 = 101;
                        iH = -1;
                    }
                }
                if (Z) {
                    long j3 = this.d;
                    long j4 = this.e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j4);
                    j2 = jCurrentTimeMillis;
                    j = j3;
                } else {
                    j = 0;
                    j2 = 0;
                }
                c0786e.C(new C0817k(this.b, i3, iH, j, j2, null, null, iZ, iElapsedRealtime), iA0, i2, i);
            }
        }
    }
}
