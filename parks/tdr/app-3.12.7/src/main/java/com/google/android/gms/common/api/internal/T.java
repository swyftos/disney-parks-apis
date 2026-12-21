package com.google.android.gms.common.api.internal;

import W4.AbstractC2002j;
import W4.InterfaceC1997e;
import android.os.SystemClock;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.AbstractC2597b;
import com.google.android.gms.common.internal.C2600e;
import com.google.android.gms.common.internal.C2606k;
import com.google.android.gms.common.internal.C2609n;
import com.google.android.gms.common.internal.C2610o;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class T implements InterfaceC1997e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C2575e f26424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26425b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final C2572b f26426c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f26427d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f26428e;

    T(C2575e c2575e, int i10, C2572b c2572b, long j10, long j11, String str, String str2) {
        this.f26424a = c2575e;
        this.f26425b = i10;
        this.f26426c = c2572b;
        this.f26427d = j10;
        this.f26428e = j11;
    }

    static T b(C2575e c2575e, int i10, C2572b c2572b) {
        boolean Z10;
        if (!c2575e.d()) {
            return null;
        }
        C2610o c2610oA = C2609n.b().a();
        if (c2610oA == null) {
            Z10 = true;
        } else {
            if (!c2610oA.Y()) {
                return null;
            }
            Z10 = c2610oA.Z();
            I iS = c2575e.s(c2572b);
            if (iS != null) {
                if (!(iS.t() instanceof AbstractC2597b)) {
                    return null;
                }
                AbstractC2597b abstractC2597b = (AbstractC2597b) iS.t();
                if (abstractC2597b.J() && !abstractC2597b.d()) {
                    C2600e c2600eC = c(iS, abstractC2597b, i10);
                    if (c2600eC == null) {
                        return null;
                    }
                    iS.E();
                    Z10 = c2600eC.a0();
                }
            }
        }
        return new T(c2575e, i10, c2572b, Z10 ? System.currentTimeMillis() : 0L, Z10 ? SystemClock.elapsedRealtime() : 0L, null, null);
    }

    private static C2600e c(I i10, AbstractC2597b abstractC2597b, int i11) {
        int[] iArrX;
        int[] iArrY;
        C2600e c2600eH = abstractC2597b.H();
        if (c2600eH == null || !c2600eH.Z() || ((iArrX = c2600eH.X()) != null ? !A4.b.b(iArrX, i11) : !((iArrY = c2600eH.Y()) == null || !A4.b.b(iArrY, i11))) || i10.q() >= c2600eH.h()) {
            return null;
        }
        return c2600eH;
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009a A[PHI: r9
  0x009a: PHI (r9v3 int) = (r9v0 int), (r9v2 int) binds: [B:38:0x0098, B:44:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // W4.InterfaceC1997e
    public final void a(AbstractC2002j abstractC2002j) {
        I iS;
        int iA0;
        int i10;
        int i11;
        int iH;
        long j10;
        long j11;
        if (this.f26424a.d()) {
            C2610o c2610oA = C2609n.b().a();
            if ((c2610oA == null || c2610oA.Y()) && (iS = this.f26424a.s(this.f26426c)) != null && (iS.t() instanceof AbstractC2597b)) {
                AbstractC2597b abstractC2597b = (AbstractC2597b) iS.t();
                int i12 = 0;
                boolean Z10 = this.f26427d > 0;
                int iZ = abstractC2597b.z();
                int iY = 100;
                if (c2610oA != null) {
                    Z10 &= c2610oA.Z();
                    int iH2 = c2610oA.h();
                    int iX = c2610oA.X();
                    iA0 = c2610oA.a0();
                    if (abstractC2597b.J() && !abstractC2597b.d()) {
                        C2600e c2600eC = c(iS, abstractC2597b, this.f26425b);
                        if (c2600eC == null) {
                            return;
                        }
                        boolean z10 = c2600eC.a0() && this.f26427d > 0;
                        iX = c2600eC.h();
                        Z10 = z10;
                    }
                    i11 = iH2;
                    i10 = iX;
                } else {
                    iA0 = 0;
                    i10 = 100;
                    i11 = 5000;
                }
                C2575e c2575e = this.f26424a;
                int iElapsedRealtime = -1;
                if (abstractC2002j.r()) {
                    iH = 0;
                } else if (abstractC2002j.p()) {
                    i12 = iY;
                    iH = -1;
                } else {
                    Exception excM = abstractC2002j.m();
                    if (excM instanceof ApiException) {
                        Status statusA = ((ApiException) excM).a();
                        iY = statusA.Y();
                        com.google.android.gms.common.b bVarH = statusA.h();
                        if (bVarH == null) {
                            i12 = iY;
                            iH = -1;
                        } else {
                            iH = bVarH.h();
                            i12 = iY;
                        }
                    } else {
                        i12 = 101;
                        iH = -1;
                    }
                }
                if (Z10) {
                    long j12 = this.f26427d;
                    long j13 = this.f26428e;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - j13);
                    j11 = jCurrentTimeMillis;
                    j10 = j12;
                } else {
                    j10 = 0;
                    j11 = 0;
                }
                c2575e.C(new C2606k(this.f26425b, i12, iH, j10, j11, null, null, iZ, iElapsedRealtime), iA0, i11, i10);
            }
        }
    }
}
