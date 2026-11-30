package com.assaabloy.seos.c.b;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.domain.Oid;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j implements z {
    private static int d = 1;
    private static int e;
    private final Oid.State a;
    private final List<Oid> b;

    public static class b implements ac<j> {
        private static int a = 1;
        private static int e;

        private static j b(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {bVar, bArr};
            int iMyUid = Process.myUid();
            return (j) c(objArr, (int) Thread.currentThread().getId(), Process.myTid(), 1671925020, -1671925018, iMyUid, (int) Runtime.getRuntime().freeMemory());
        }

        public static /* synthetic */ Object c(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i10) {
            int i11 = ~i3;
            int i12 = ~i5;
            int i13 = ~(i11 | i12);
            int i14 = i4 | i13;
            int i15 = ~i4;
            int i16 = i13 | (~(i15 | i3));
            int i17 = (~(i5 | i11 | i4)) | (~(i12 | i15 | i11));
            int i18 = i3 + i4 + i2 + ((-619979367) * i10) + (68302741 * i);
            int i19 = i18 * i18;
            int i20 = (i3 * 561304900) + 382271488 + (561304900 * i4) + ((-1585293958) * i14) + (792646979 * i16) + ((-792646979) * i17) + ((-231342080) * i2) + (1615200256 * i10) + ((-1821507584) * i) + (428933120 * i19);
            int i21 = ((i3 * (-96142684)) - 56799437) + (i4 * (-96142684)) + (i14 * 1642) + (i16 * (-821)) + (i17 * 821) + (i2 * (-96141863)) + (i10 * (-1380774991)) + (i * (-1175232947)) + (i19 * (-118947840));
            int i22 = i20 + (i21 * i21 * (-1369505792));
            if (i22 != 1) {
                return i22 != 2 ? e(objArr) : c(objArr);
            }
            return d(objArr);
        }

        private static /* synthetic */ Object d(Object[] objArr) {
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            byte[] bArr = (byte[]) objArr[2];
            int i = a;
            int i2 = (i & (-32)) | ((~i) & 31);
            int i3 = -(-((i & 31) << 1));
            e = ((i2 & i3) + (i3 | i2)) % 128;
            int iMyUid = Process.myUid();
            j jVar = (j) c(new Object[]{bVar, bArr}, (int) Thread.currentThread().getId(), Process.myTid(), 1671925020, -1671925018, iMyUid, (int) Runtime.getRuntime().freeMemory());
            int i4 = a;
            int i5 = i4 & 65;
            int i10 = i5 + ((i4 ^ 65) | i5);
            e = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 94 / 0;
            }
            return jVar;
        }

        /* JADX WARN: Code duplicated, block: B:11:0x0036  */
        /* JADX WARN: Code duplicated, block: B:21:0x0110  */
        /* JADX WARN: Code duplicated, block: B:9:0x002e  */
        private static /* synthetic */ Object e(Object[] objArr) {
            int i;
            int i2;
            int i3;
            b bVar = (b) objArr[0];
            com.assaabloy.seos.c.d.b bVar2 = (com.assaabloy.seos.c.d.b) objArr[1];
            int i4 = a;
            int i5 = ((i4 | 64) << 1) - (i4 ^ 64);
            int i10 = (i5 ^ (-1)) + (i5 << 1);
            e = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 62 / 0;
                if (bVar2.l()) {
                    if (bVar2.c() == 21) {
                        int iIdentityHashCode = System.identityHashCode(bVar);
                        int i12 = -(-((796973407 | iIdentityHashCode) * (-859)));
                        int i13 = 1087633260 | i12;
                        int i14 = i13 << 1;
                        int i15 = -((~(i12 & 1087633260)) & i13);
                        int i16 = (i14 & i15) + (i15 | i14);
                        int i17 = ~iIdentityHashCode;
                        int i18 = ((-796973408) & i17) | ((~i17) & 796973407);
                        int i19 = 796973407 & i17;
                        int i20 = ~((i19 & i18) | (i18 ^ i19));
                        int i21 = ((-671111245) & i17) | (671111244 & iIdentityHashCode);
                        int i22 = iIdentityHashCode & (-671111245);
                        int i23 = ~((i22 & i21) | (i21 ^ i22));
                        int i24 = i20 ^ i23;
                        int i25 = i23 & i20;
                        int i26 = ((i25 & i24) | (i24 ^ i25)) * 859;
                        int i27 = ((i16 & i26) - (~(-(-(i26 | i16))))) - 1;
                        int i28 = ~((-1748663501) | i17);
                        int i29 = ((-1077552257) & i28) | ((~i28) & 1077552256);
                        int i30 = i28 & 1077552256;
                        int i31 = ((i30 & i29) | (i29 ^ i30)) * 859;
                        int i32 = i27 & i31;
                        int i33 = (i31 ^ i27) | i32;
                        i = (i32 ^ i33) + ((i33 & i32) << 1);
                        int i34 = ~System.identityHashCode(bVar);
                        int i35 = (983223968 & i34) | ((~i34) & (-983223969)) | (i34 & (-983223969));
                        int i36 = i35 & 299251603;
                        int i37 = (i35 | 299251603) & (~i36);
                        int i38 = -(-(((~((i37 & i36) | (i37 ^ i36))) | 21246227) * (-828)));
                        i2 = ((((-77408342) ^ i38) | ((-77408342) & i38)) << 1) - ((i38 & 77408341) | ((-77408342) & (~i38)));
                        i3 = -(~(-(-(((i34 & (-705218593)) | ((-705218593) ^ i34)) * (-828)))));
                        if (i > ((i2 ^ i3) + ((i3 & i2) << 1)) - 194558081 ? bVar2.b() == 2 : bVar2.b() == 4) {
                            int i39 = a;
                            int i40 = (((i39 | 78) << 1) - (i39 ^ 78)) - 1;
                            e = i40 % 128;
                            return Boolean.valueOf(i40 % 2 == 0);
                        }
                    }
                }
            } else if (bVar2.l()) {
                if (bVar2.c() == 21) {
                    int iIdentityHashCode2 = System.identityHashCode(bVar);
                    int i110 = -(-((796973407 | iIdentityHashCode2) * (-859)));
                    int i111 = 1087633260 | i110;
                    int i112 = i111 << 1;
                    int i113 = -((~(i110 & 1087633260)) & i111);
                    int i114 = (i112 & i113) + (i113 | i112);
                    int i115 = ~iIdentityHashCode2;
                    int i116 = ((-796973408) & i115) | ((~i115) & 796973407);
                    int i117 = 796973407 & i115;
                    int i210 = ~((i117 & i116) | (i116 ^ i117));
                    int i211 = ((-671111245) & i115) | (671111244 & iIdentityHashCode2);
                    int i212 = iIdentityHashCode2 & (-671111245);
                    int i213 = ~((i212 & i211) | (i211 ^ i212));
                    int i214 = i210 ^ i213;
                    int i215 = i213 & i210;
                    int i216 = ((i215 & i214) | (i214 ^ i215)) * 859;
                    int i217 = ((i114 & i216) - (~(-(-(i216 | i114))))) - 1;
                    int i218 = ~((-1748663501) | i115);
                    int i219 = ((-1077552257) & i218) | ((~i218) & 1077552256);
                    int i310 = i218 & 1077552256;
                    int i311 = ((i310 & i219) | (i219 ^ i310)) * 859;
                    int i312 = i217 & i311;
                    int i313 = (i311 ^ i217) | i312;
                    i = (i312 ^ i313) + ((i313 & i312) << 1);
                    int i314 = ~System.identityHashCode(bVar);
                    int i315 = (983223968 & i314) | ((~i314) & (-983223969)) | (i314 & (-983223969));
                    int i316 = i315 & 299251603;
                    int i317 = (i315 | 299251603) & (~i316);
                    int i318 = -(-(((~((i317 & i316) | (i317 ^ i316))) | 21246227) * (-828)));
                    i2 = ((((-77408342) ^ i318) | ((-77408342) & i318)) << 1) - ((i318 & 77408341) | ((-77408342) & (~i318)));
                    i3 = -(~(-(-(((i314 & (-705218593)) | ((-705218593) ^ i314)) * (-828)))));
                    if (i > ((i2 ^ i3) + ((i3 & i2) << 1)) - 194558081) {
                        int i319 = a;
                        int i41 = (((i319 | 78) << 1) - (i319 ^ 78)) - 1;
                        e = i41 % 128;
                        return Boolean.valueOf(i41 % 2 == 0);
                    }
                    int i3110 = a;
                    int i42 = (((i3110 | 78) << 1) - (i3110 ^ 78)) - 1;
                    e = i42 % 128;
                    return Boolean.valueOf(i42 % 2 == 0);
                }
            }
            int i43 = e;
            int i44 = i43 & 31;
            int i45 = ((((i43 ^ 31) | i44) << 1) - (~(-((i43 | 31) & (~i44))))) - 1;
            a = i45 % 128;
            if (i45 % 2 != 0) {
                return Boolean.FALSE;
            }
            throw null;
        }

        private static /* synthetic */ Object c(Object[] objArr) {
            Oid.State state;
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[0];
            byte[] bArr = (byte[]) objArr[1];
            int i = a;
            int i2 = i & 109;
            int i3 = ((i ^ 109) | i2) << 1;
            int i4 = -((i | 109) & (~i2));
            int i5 = (i3 & i4) + (i4 | i3);
            e = i5 % 128;
            if (i5 % 2 != 0) {
                bVar.a();
                throw null;
            }
            if (bVar.a() == 0) {
                state = Oid.State.ENABLED;
                int i10 = a;
                int i11 = (i10 & (-30)) | ((~i10) & 29);
                int i12 = (i10 & 29) << 1;
                e = ((i11 ^ i12) + ((i12 & i11) << 1)) % 128;
            } else {
                state = Oid.State.DISABLED;
                int i13 = a;
                int i14 = i13 ^ 11;
                e = ((((i13 & 11) | i14) << 1) - i14) % 128;
            }
            j jVar = new j(state, com.assaabloy.seos.c.j.t.e(bArr));
            int i15 = a + 19;
            e = i15 % 128;
            if (i15 % 2 != 0) {
                int i16 = 7 / 0;
            }
            return jVar;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {this, bVar};
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            return ((Boolean) c(objArr, (int) Process.getElapsedCpuTime(), (int) Thread.currentThread().getId(), -510208371, 510208371, elapsedCpuTime, (int) Process.getStartUptimeMillis())).booleanValue();
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {this, bVar, bArr};
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            return (z) c(objArr, Thread.currentThread().getPriority(), (int) Runtime.getRuntime().totalMemory(), 831922740, -831922739, elapsedCpuTime, (int) SystemClock.uptimeMillis());
        }
    }

    public j(Oid.State state, List<Oid> list) {
        this.a = state;
        this.b = list;
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) throws Throwable {
        int i = e;
        int i2 = ((i ^ 99) | (i & 99)) << 1;
        int i3 = -(((~i) & 99) | (i & (-100)));
        int i4 = (i2 & i3) + (i3 | i2);
        d = i4 % 128;
        if (i4 % 2 == 0) {
            com.assaabloy.seos.c.j.g.b(gVar, com.assaabloy.seos.c.j.g.c.b);
            gVar.h();
            ((List) com.assaabloy.seos.c.g.e(new Random().nextInt(534482234), new Object[]{gVar}, 1061460840, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(395874858), -1061460839, (int) Runtime.getRuntime().totalMemory())).iterator();
            throw null;
        }
        com.assaabloy.seos.c.j.g.b(gVar, com.assaabloy.seos.c.j.g.c.b);
        com.assaabloy.seos.c.c.g gVarH = gVar.h();
        Iterator it = ((List) com.assaabloy.seos.c.g.e(new Random().nextInt(534482234), new Object[]{gVar}, 1061460840, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(395874858), -1061460839, (int) Runtime.getRuntime().totalMemory())).iterator();
        int i5 = d;
        int i10 = i5 & 77;
        int i11 = -(-((i5 ^ 77) | i10));
        e = ((i10 ^ i11) + ((i11 & i10) << 1)) % 128;
        while (it.hasNext()) {
            int i12 = e;
            int i13 = (i12 ^ 61) + ((i12 & 61) << 1);
            d = i13 % 128;
            if (i13 % 2 == 0) {
                ((com.assaabloy.seos.c.d.a) it.next()).d(this.b);
                throw null;
            }
            com.assaabloy.seos.c.d.a aVar = (com.assaabloy.seos.c.d.a) it.next();
            if (aVar.d(this.b)) {
                int i14 = d;
                e = (((i14 ^ 124) + ((i14 & 124) << 1)) - 1) % 128;
                Oid.State stateOidState = aVar.oid().oidState();
                Oid.State state = this.a;
                if (stateOidState != state) {
                    int i15 = d;
                    int i16 = i15 | 33;
                    int i17 = ((i16 << 1) - (~(-((~(i15 & 33)) & i16)))) - 1;
                    e = i17 % 128;
                    if (i17 % 2 != 0) {
                        gVarH.d(aVar, state);
                        int i18 = 79 / 0;
                    } else {
                        gVarH.d(aVar, state);
                    }
                }
            }
            int i19 = e;
            int i20 = ((i19 ^ 31) | (i19 & 31)) << 1;
            int i21 = -(((~i19) & 31) | (i19 & (-32)));
            d = (((i20 | i21) << 1) - (i21 ^ i20)) % 128;
        }
        gVar.a(gVarH);
        com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c();
        int i22 = d;
        int i23 = (i22 & 123) + (i22 | 123);
        e = i23 % 128;
        if (i23 % 2 == 0) {
            return cVar;
        }
        throw null;
    }
}
