package com.assaabloy.seos.c.b;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.domain.Oid;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class r implements z {
    private static int b = 0;
    private static int e = 1;
    private final Oid.State d;

    public static class e implements ac<r> {
        private static int c = 1;
        private static int d;

        private static /* synthetic */ Object b(Object[] objArr) {
            Oid.State state;
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[0];
            int i = c;
            int i2 = i & 105;
            int i3 = -(-((i ^ 105) | i2));
            int i4 = ((i2 | i3) << 1) - (i3 ^ i2);
            d = i4 % 128;
            if (i4 % 2 != 0) {
                bVar.a();
                throw null;
            }
            byte bA = bVar.a();
            if (bA == 0) {
                state = Oid.State.ENABLED;
                int i5 = c;
                d = ((i5 & 33) + (i5 | 33)) % 128;
            } else if (bA == 1) {
                state = Oid.State.ENABLED_ONE_USE;
                int i10 = d;
                c = (((i10 & (-8)) | ((~i10) & 7)) + ((i10 & 7) << 1)) % 128;
            } else {
                if (bA != 2) {
                    throw com.assaabloy.seos.c.j.x.b(bVar.a());
                }
                state = Oid.State.DISABLED;
                int i11 = c;
                int i12 = i11 & 93;
                int i13 = (i11 ^ 93) | i12;
                d = (((i12 | i13) << 1) - (i13 ^ i12)) % 128;
            }
            r rVar = new r(state);
            int i14 = c;
            int i15 = i14 & 1;
            int i16 = -(-((i14 ^ 1) | i15));
            int i17 = (i15 ^ i16) + ((i16 & i15) << 1);
            d = i17 % 128;
            if (i17 % 2 != 0) {
                int i18 = 11 / 0;
            }
            return rVar;
        }

        public static /* synthetic */ Object e(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
            int i11 = ~i5;
            int i12 = ~i2;
            int i13 = ~i;
            int i14 = (~(i12 | i13)) | i11;
            int i15 = ~(i12 | i5 | i);
            int i16 = (~(i | i5)) | (~(i11 | i13)) | i12;
            int i17 = i5 + i2 + i4 + ((-1422066268) * i10) + ((-2108786386) * i3);
            int i18 = i17 * i17;
            int i19 = ((-1583913924) * i5) + 967573504 + (322476998 * i2) + (i14 * 1194288187) + (1194288187 * i15) + ((-1194288187) * i16) + (1516765184 * i4) + ((-1298137088) * i10) + (1722810368 * i3) + (518782976 * i18);
            int i20 = (i5 * 793895740) + 1353643607 + (i2 * 793896262) + (i14 * (-261)) + (i15 * (-261)) + (i16 * 261) + (i4 * 793896001) + (i10 * 692483748) + (i3 * (-1016611666)) + (i18 * 166461440);
            int i21 = i19 + (i20 * i20 * 1997799424);
            if (i21 == 1) {
                return e(objArr);
            }
            if (i21 == 2) {
                return b(objArr);
            }
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            int i22 = c;
            d = ((i22 & 97) + (i22 | 97)) % 128;
            if (bVar.l()) {
                int i23 = d;
                int i24 = i23 & 13;
                int i25 = (i23 | 13) & (~i24);
                int i26 = -(-(i24 << 1));
                int i27 = ((i25 | i26) << 1) - (i25 ^ i26);
                c = i27 % 128;
                if (i27 % 2 != 0 ? bVar.c() == 21 : bVar.c() == 13) {
                    int i28 = c;
                    int i29 = i28 & 109;
                    int i30 = i28 | 109;
                    d = ((i29 ^ i30) + ((i30 & i29) << 1)) % 128;
                    if (bVar.b() == 3) {
                        int i31 = c;
                        int i32 = i31 & 77;
                        int i33 = ((i32 - (~((i31 ^ 77) | i32))) - 1) % 128;
                        d = i33;
                        c = ((i33 ^ 115) + ((i33 & 115) << 1)) % 128;
                        return Boolean.TRUE;
                    }
                }
            }
            int i34 = c;
            int i35 = i34 | 33;
            d = (((i35 << 1) - (~(-((~(i34 & 33)) & i35)))) - 1) % 128;
            return Boolean.FALSE;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {this, bVar, bArr};
            return (z) e((int) SystemClock.uptimeMillis(), objArr, -417022920, (int) SystemClock.elapsedRealtime(), (int) Process.getElapsedCpuTime(), 417022921, (int) SystemClock.uptimeMillis());
        }

        private static r c(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {bVar};
            return (r) e((int) Process.getStartElapsedRealtime(), objArr, -664007784, (int) Process.getStartElapsedRealtime(), (int) SystemClock.uptimeMillis(), 664007786, (int) Thread.currentThread().getId());
        }

        private static /* synthetic */ Object e(Object[] objArr) {
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            int i = c;
            int i2 = ((i | 55) << 1) - (i ^ 55);
            d = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 40 / 0;
                return (r) e((int) Process.getStartElapsedRealtime(), new Object[]{bVar}, -664007784, (int) Process.getStartElapsedRealtime(), (int) SystemClock.uptimeMillis(), 664007786, (int) Thread.currentThread().getId());
            }
            Object[] objArr2 = {bVar};
            return (r) e((int) Process.getStartElapsedRealtime(), objArr2, -664007784, (int) Process.getStartElapsedRealtime(), (int) SystemClock.uptimeMillis(), 664007786, (int) Thread.currentThread().getId());
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {this, bVar};
            return ((Boolean) e((int) Runtime.getRuntime().totalMemory(), objArr, -1605722449, (int) Process.getElapsedCpuTime(), new Random().nextInt(), 1605722449, (int) Process.getElapsedCpuTime())).booleanValue();
        }
    }

    public r(Oid.State state) {
        this.d = state;
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        com.assaabloy.seos.c.j.g.b(gVar, com.assaabloy.seos.c.j.g.c.b);
        com.assaabloy.seos.c.c.g gVarH = gVar.h();
        gVarH.d(gVar.p(), this.d);
        gVar.a(gVarH);
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c();
        int i = e;
        b = (((i & 37) - (~(-(-(i | 37))))) - 1) % 128;
        return cVar;
    }
}
