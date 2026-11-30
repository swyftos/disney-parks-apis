package com.assaabloy.seos.c.b;

import android.os.Process;
import android.os.SystemClock;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements z {
    private static int b = 1;
    private static int e;

    /* JADX INFO: renamed from: com.assaabloy.seos.c.b.e$e, reason: collision with other inner class name */
    public static final class C0109e implements ac<e> {
        private static int c = 1;
        private static int e;

        private static /* synthetic */ Object b(Object[] objArr) {
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[0];
            int i = e;
            int i2 = i & 109;
            int i3 = (i | 109) & (~i2);
            int i4 = i2 << 1;
            int i5 = (i3 ^ i4) + ((i3 & i4) << 1);
            c = i5 % 128;
            if (i5 % 2 == 0) {
                bVar.a();
                throw null;
            }
            if (bVar.a() != 0) {
                throw com.assaabloy.seos.c.j.x.b(bVar.a());
            }
            e eVar = new e();
            e = (c + 69) % 128;
            return eVar;
        }

        public static /* synthetic */ Object c(int i, int i2, Object[] objArr, int i3, int i4, int i5, int i10) {
            int i11 = ~i10;
            int i12 = ~i3;
            int i13 = ~(i11 | i12);
            int i14 = (~((~i4) | i11)) | i13;
            int i15 = (~(i4 | i11)) | i13;
            int i16 = ~(i12 | i10);
            int i17 = i10 + i3 + i + (104229478 * i5) + ((-1414784667) * i2);
            int i18 = i17 * i17;
            int i19 = ((i10 * (-393484327)) - 513802240) + ((-393484327) * i3) + (i14 * 23337000) + (i15 * 23337000) + (23337000 * i16) + ((-370147328) * i) + ((-1784676352) * i5) + ((-1146093568) * i2) + ((-1043988480) * i18);
            int i20 = ((i10 * 256725217) - 1927268364) + (i3 * 256725217) + (i14 * 872) + (i15 * 872) + (i16 * 872) + (i * 256726089) + (i5 * (-1692676330)) + (i2 * (-87465523)) + (i18 * 964034560);
            int i21 = i19 + (i20 * i20 * (-1055260672));
            if (i21 != 1) {
                return i21 != 2 ? d(objArr) : b(objArr);
            }
            return c(objArr);
        }

        private static /* synthetic */ Object d(Object[] objArr) {
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            int i = c;
            int i2 = ((i ^ 29) | (i & 29)) << 1;
            int i3 = -(((~i) & 29) | (i & (-30)));
            int i4 = (i2 ^ i3) + ((i3 & i2) << 1);
            e = i4 % 128;
            if (i4 % 2 != 0) {
                bVar.l();
                throw null;
            }
            if (bVar.l()) {
                int i5 = e;
                int i10 = i5 & 15;
                int i11 = (i5 ^ 15) | i10;
                int i12 = (i10 ^ i11) + ((i11 & i10) << 1);
                c = i12 % 128;
                if (i12 % 2 != 0 ? bVar.c() == -26 : bVar.c() == 12) {
                    if (bVar.b() == 1) {
                        int i13 = e;
                        int i14 = i13 ^ 39;
                        int i15 = -(-((i13 & 39) << 1));
                        int i16 = ((i14 ^ i15) + ((i15 & i14) << 1)) % 128;
                        c = i16;
                        e = ((((i16 ^ 117) | (i16 & 117)) << 1) - ((i16 & (-118)) | ((~i16) & 117))) % 128;
                        return Boolean.TRUE;
                    }
                }
            }
            int i17 = c;
            e = ((((i17 & (-6)) | ((~i17) & 5)) - (~((i17 & 5) << 1))) - 1) % 128;
            return Boolean.FALSE;
        }

        private static /* synthetic */ Object c(Object[] objArr) {
            e eVar;
            C0109e c0109e = (C0109e) objArr[0];
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            int iIdentityHashCode = System.identityHashCode(c0109e);
            int i = ~iIdentityHashCode;
            int i2 = (iIdentityHashCode & 1877737307) | ((-1877737308) & i);
            int i3 = iIdentityHashCode & (-1877737308);
            int i4 = 2007622685 - (~(((i2 & i3) | (i2 ^ i3)) * 988));
            int i5 = (i4 ^ (-1)) + (i4 << 1);
            int i10 = ~iIdentityHashCode;
            int i11 = (i | iIdentityHashCode) & i10;
            int i12 = i11 ^ (-1851912786);
            int i13 = i11 & (-1851912786);
            int i14 = ~((i13 & i12) | (i12 ^ i13));
            int i15 = ((~i14) & 1176605185) | ((-1176605186) & i14);
            int i16 = i14 & 1176605185;
            int i17 = -(~(-(-(((i16 & i15) | (i15 ^ i16)) * (-1976)))));
            int i18 = ((i5 ^ i17) + ((i5 & i17) << 1)) - 1;
            int i19 = (-1202429708) ^ iIdentityHashCode;
            int i20 = iIdentityHashCode & (-1202429708);
            int i21 = ~((i20 & i19) | (i19 ^ i20));
            int i22 = (1877737307 & i21) | ((~i21) & (-1877737308));
            int i23 = i21 & (-1877737308);
            int i24 = (i23 & i22) | (i22 ^ i23);
            int i25 = i10 ^ 1202429707;
            int i26 = 1202429707 & i10;
            int i27 = (i24 | (~((i26 & i25) | (i25 ^ i26)))) * 988;
            int i28 = i18 & i27;
            int i29 = i28 + ((i27 ^ i18) | i28);
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i30 = ~iMaxMemory;
            int i31 = (-1297072715) ^ i30;
            int i32 = (-1297072715) & i30;
            int i33 = ~((i31 & i32) | (i31 ^ i32));
            int i34 = (i33 & 1158381570) | ((~i33) & 1158381570) | ((-1158381571) & i33);
            int i35 = (-270533637) & iMaxMemory;
            int i36 = (~i35) & ((-270533637) | iMaxMemory);
            int i37 = ~((i35 & i36) | (i36 ^ i35));
            int i38 = -(~(((i34 & i37) | (i34 ^ i37)) * (-502)));
            int i39 = (((-1720156183) & i38) + (i38 | (-1720156183))) - 1;
            int i40 = (~iMaxMemory) & (i30 | iMaxMemory);
            int i41 = (-1297072715) & i40;
            int i42 = ((-1297072715) | i40) & (~i41);
            int i43 = (i42 & i41) | (i42 ^ i41);
            int i44 = i43 & (-409224781);
            int i45 = ~(((i43 | (-409224781)) & (~i44)) | i44);
            int i46 = (i30 & (-270533637)) | (270533636 & iMaxMemory);
            int i47 = iMaxMemory & (-270533637);
            int i48 = ~((i47 & i46) | (i46 ^ i47));
            int i49 = i45 & i48;
            int i50 = (i48 | i45) & (~i49);
            int i51 = -(-(((i50 & i49) | (i50 ^ i49)) * 502));
            int i52 = (i39 & i51) + (i51 | i39);
            Object[] objArr2 = {bVar};
            Runtime runtime = Runtime.getRuntime();
            if (i29 > i52) {
                eVar = (e) c((int) Runtime.getRuntime().freeMemory(), (int) SystemClock.elapsedRealtime(), objArr2, 803011205, (int) runtime.maxMemory(), new Random().nextInt(), -803011203);
                int i53 = 22 / 0;
            } else {
                eVar = (e) c((int) Runtime.getRuntime().freeMemory(), (int) SystemClock.elapsedRealtime(), objArr2, 803011205, (int) runtime.maxMemory(), new Random().nextInt(), -803011203);
            }
            int i54 = e;
            int i55 = (i54 & 5) + (i54 | 5);
            c = i55 % 128;
            if (i55 % 2 == 0) {
                int i56 = 0 / 0;
            }
            return eVar;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {this, bVar, bArr};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            return (z) c((int) Process.getStartUptimeMillis(), (int) Process.getStartUptimeMillis(), objArr, -1044915196, iMaxMemory, (int) Process.getElapsedCpuTime(), 1044915197);
        }

        private static e c(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {bVar};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            return (e) c((int) Runtime.getRuntime().freeMemory(), (int) SystemClock.elapsedRealtime(), objArr, 803011205, iMaxMemory, new Random().nextInt(), -803011203);
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {this, bVar};
            int iNextInt = new Random().nextInt(464602349);
            return ((Boolean) c(Thread.activeCount(), Thread.activeCount(), objArr, 227427312, iNextInt, Process.myTid(), -227427312)).booleanValue();
        }
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) {
        int id = (int) Thread.currentThread().getId();
        com.assaabloy.seos.c.g.e(new Random().nextInt(340857123), new Object[]{gVar}, -813129747, Process.myPid(), id, 813129751, new Random().nextInt());
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c();
        int i = e + 93;
        b = i % 128;
        if (i % 2 != 0) {
            return cVar;
        }
        throw null;
    }
}
