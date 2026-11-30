package com.assaabloy.seos.c.b;

import android.os.Process;
import android.os.SystemClock;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a implements z {
    private static int b = 0;
    private static int c = 1;
    private final byte[] e;

    a(byte[] bArr) {
        this.e = bArr;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:16:0x0146  */
    /* JADX WARN: Code duplicated, block: B:17:0x0159  */
    /* JADX WARN: Code duplicated, block: B:20:0x0185  */
    /* JADX WARN: Code duplicated, block: B:9:0x002e A[PHI: r3
  0x002e: PHI (r3v4 com.assaabloy.seos.c.c) = (r3v3 com.assaabloy.seos.c.c), (r3v29 com.assaabloy.seos.c.c) binds: [B:8:0x002c, B:5:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    private static /* synthetic */ Object b(Object[] objArr) throws Throwable {
        com.assaabloy.seos.c.c cVarG;
        com.assaabloy.seos.c.d.a aVar;
        boolean z = false;
        a aVar2 = (a) objArr[0];
        com.assaabloy.seos.c.g gVar = (com.assaabloy.seos.c.g) objArr[1];
        int i = b + 25;
        c = i % 128;
        if (i % 2 != 0) {
            cVarG = gVar.g();
            if (gVar.f()) {
                if (!((List) com.assaabloy.seos.c.g.e(new Random().nextInt(534482234), new Object[]{gVar}, 1061460840, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(395874858), -1061460839, (int) Runtime.getRuntime().totalMemory())).isEmpty()) {
                }
            }
            aVar = (com.assaabloy.seos.c.d.a) ((com.assaabloy.seos.c.j.m) com.assaabloy.seos.c.h.a.c((int) Runtime.getRuntime().maxMemory(), Thread.currentThread().getPriority(), new Object[]{com.assaabloy.seos.c.h.a.a, aVar2.e, gVar.e(), gVar.b().c(), cVarG.e()}, (int) SystemClock.uptimeMillis(), Process.myPid(), 2070661125, -2070661124)).a(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.a0
                @Override // com.assaabloy.seos.c.j.n
                public final Object apply(Object obj) {
                    return a.d((com.assaabloy.seos.c.h.a.d) obj);
                }
            });
            if (!aVar.e(com.assaabloy.seos.c.j.r.e())) {
                int i2 = c;
                int i3 = i2 & 11;
                int i4 = (i2 | 11) & (~i3);
                int i5 = i3 << 1;
                b = ((i4 & i5) + (i4 | i5)) % 128;
                throw ((com.assaabloy.seos.c.a) com.assaabloy.seos.c.j.x.e(1300331398, Thread.activeCount(), new Object[0], (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Process.myUid(), -1300331397));
            }
            com.assaabloy.seos.c.c.g gVarH = gVar.h();
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            com.assaabloy.seos.c.c.g.c(1954294219, new Random().nextInt(1948554080), -1954294219, new Object[]{gVarH, aVar}, (int) Process.getStartElapsedRealtime(), Process.myPid(), iMaxMemory);
            gVar.a(gVarH);
            com.assaabloy.seos.c.d.a aVarP = gVar.p();
            if (((Boolean) com.assaabloy.seos.c.g.e(new Random().nextInt(952572419), new Object[]{gVar}, -1567719302, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().freeMemory(), 1567719302, Thread.activeCount())).booleanValue()) {
                int i10 = b;
                int i11 = i10 & 29;
                c = ((((i10 ^ 29) | i11) << 1) - ((i10 | 29) & (~i11))) % 128;
            } else {
                int i12 = c;
                int i13 = i12 & 27;
                int i14 = -(-((i12 ^ 27) | i13));
                b = ((i13 & i14) + (i14 | i13)) % 128;
                z = true;
            }
            gVar.b(aVarP, z, true);
            com.assaabloy.seos.c.g.c cVar = new com.assaabloy.seos.c.g.c();
            int i15 = b;
            int i16 = i15 ^ 39;
            int i17 = ((i15 & 39) | i16) << 1;
            int i18 = -i16;
            c = ((i17 ^ i18) + ((i17 & i18) << 1)) % 128;
            return cVar;
        }
        cVarG = gVar.g();
        int i19 = 82 / 0;
        if (gVar.f()) {
            if (!((List) com.assaabloy.seos.c.g.e(new Random().nextInt(534482234), new Object[]{gVar}, 1061460840, (int) Runtime.getRuntime().freeMemory(), new Random().nextInt(395874858), -1061460839, (int) Runtime.getRuntime().totalMemory())).isEmpty()) {
            }
        }
        aVar = (com.assaabloy.seos.c.d.a) ((com.assaabloy.seos.c.j.m) com.assaabloy.seos.c.h.a.c((int) Runtime.getRuntime().maxMemory(), Thread.currentThread().getPriority(), new Object[]{com.assaabloy.seos.c.h.a.a, aVar2.e, gVar.e(), gVar.b().c(), cVarG.e()}, (int) SystemClock.uptimeMillis(), Process.myPid(), 2070661125, -2070661124)).a(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.a0
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return a.d((com.assaabloy.seos.c.h.a.d) obj);
            }
        });
        if (!aVar.e(com.assaabloy.seos.c.j.r.e())) {
            int i20 = c;
            int i21 = i20 & 11;
            int i22 = (i20 | 11) & (~i21);
            int i23 = i21 << 1;
            b = ((i22 & i23) + (i22 | i23)) % 128;
            throw ((com.assaabloy.seos.c.a) com.assaabloy.seos.c.j.x.e(1300331398, Thread.activeCount(), new Object[0], (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Process.myUid(), -1300331397));
        }
        com.assaabloy.seos.c.c.g gVarH2 = gVar.h();
        int iMaxMemory2 = (int) Runtime.getRuntime().maxMemory();
        com.assaabloy.seos.c.c.g.c(1954294219, new Random().nextInt(1948554080), -1954294219, new Object[]{gVarH2, aVar}, (int) Process.getStartElapsedRealtime(), Process.myPid(), iMaxMemory2);
        gVar.a(gVarH2);
        com.assaabloy.seos.c.d.a aVarP2 = gVar.p();
        if (((Boolean) com.assaabloy.seos.c.g.e(new Random().nextInt(952572419), new Object[]{gVar}, -1567719302, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().freeMemory(), 1567719302, Thread.activeCount())).booleanValue()) {
            int i110 = c;
            int i111 = i110 & 27;
            int i112 = -(-((i110 ^ 27) | i111));
            b = ((i111 & i112) + (i112 | i111)) % 128;
            z = true;
        } else {
            int i113 = b;
            int i114 = i113 & 29;
            c = ((((i113 ^ 29) | i114) << 1) - ((i113 | 29) & (~i114))) % 128;
        }
        gVar.b(aVarP2, z, true);
        com.assaabloy.seos.c.g.c cVar2 = new com.assaabloy.seos.c.g.c();
        int i115 = b;
        int i116 = i115 ^ 39;
        int i117 = ((i115 & 39) | i116) << 1;
        int i118 = -i116;
        c = ((i117 ^ i118) + ((i117 & i118) << 1)) % 128;
        return cVar2;
        com.assaabloy.seos.c.j.g.b(gVar, com.assaabloy.seos.c.j.g.c.e);
        int i24 = b;
        int i25 = i24 ^ 7;
        int i26 = ((i24 & 7) | i25) << 1;
        int i27 = -i25;
        c = (((i26 | i27) << 1) - (i26 ^ i27)) % 128;
        aVar = (com.assaabloy.seos.c.d.a) ((com.assaabloy.seos.c.j.m) com.assaabloy.seos.c.h.a.c((int) Runtime.getRuntime().maxMemory(), Thread.currentThread().getPriority(), new Object[]{com.assaabloy.seos.c.h.a.a, aVar2.e, gVar.e(), gVar.b().c(), cVarG.e()}, (int) SystemClock.uptimeMillis(), Process.myPid(), 2070661125, -2070661124)).a(new com.assaabloy.seos.c.j.n() { // from class: com.assaabloy.seos.c.b.a0
            @Override // com.assaabloy.seos.c.j.n
            public final Object apply(Object obj) {
                return a.d((com.assaabloy.seos.c.h.a.d) obj);
            }
        });
        if (!aVar.e(com.assaabloy.seos.c.j.r.e())) {
            int i28 = c;
            int i29 = i28 & 11;
            int i210 = (i28 | 11) & (~i29);
            int i211 = i29 << 1;
            b = ((i210 & i211) + (i210 | i211)) % 128;
            throw ((com.assaabloy.seos.c.a) com.assaabloy.seos.c.j.x.e(1300331398, Thread.activeCount(), new Object[0], (int) Process.getElapsedCpuTime(), (int) Process.getStartUptimeMillis(), Process.myUid(), -1300331397));
        }
        com.assaabloy.seos.c.c.g gVarH3 = gVar.h();
        int iMaxMemory3 = (int) Runtime.getRuntime().maxMemory();
        com.assaabloy.seos.c.c.g.c(1954294219, new Random().nextInt(1948554080), -1954294219, new Object[]{gVarH3, aVar}, (int) Process.getStartElapsedRealtime(), Process.myPid(), iMaxMemory3);
        gVar.a(gVarH3);
        com.assaabloy.seos.c.d.a aVarP3 = gVar.p();
        if (((Boolean) com.assaabloy.seos.c.g.e(new Random().nextInt(952572419), new Object[]{gVar}, -1567719302, (int) Runtime.getRuntime().maxMemory(), (int) Runtime.getRuntime().freeMemory(), 1567719302, Thread.activeCount())).booleanValue()) {
            int i119 = c;
            int i1110 = i119 & 27;
            int i1111 = -(-((i119 ^ 27) | i1110));
            b = ((i1110 & i1111) + (i1111 | i1110)) % 128;
            z = true;
        } else {
            int i1112 = b;
            int i1113 = i1112 & 29;
            c = ((((i1112 ^ 29) | i1113) << 1) - ((i1112 | 29) & (~i1113))) % 128;
        }
        gVar.b(aVarP3, z, true);
        com.assaabloy.seos.c.g.c cVar3 = new com.assaabloy.seos.c.g.c();
        int i1114 = b;
        int i1115 = i1114 ^ 39;
        int i1116 = ((i1114 & 39) | i1115) << 1;
        int i1117 = -i1115;
        c = ((i1116 ^ i1117) + ((i1116 & i1117) << 1)) % 128;
        return cVar3;
    }

    public static /* synthetic */ Object d(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
        int i11 = (~(i | i4)) | i10;
        int i12 = i4 | i | i10;
        int i13 = ~i;
        int i14 = i + i10 + i3 + ((-421447895) * i5) + ((-859425246) * i2);
        int i15 = i14 * i14;
        int i16 = (i * (-629045104)) + 1817116672 + ((-629045104) * i10) + (i11 * (-1407420559)) + ((-1407420559) * i12) + (1407420559 * i13) + ((-2036465664) * i3) + ((-2125594624) * i5) + (888930304 * i2) + (441384960 * i15);
        int i17 = (i * 1303038832) + 2077918271 + (i10 * 1303038832) + (i11 * (-49)) + (i12 * (-49)) + (i13 * 49) + (i3 * 1303038783) + (i5 * 1583617559) + (i2 * (-1102559138)) + (i15 * 510722048);
        return i16 + ((i17 * i17) * 607191040) != 1 ? b(objArr) : e(objArr);
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        com.assaabloy.seos.c.h.a.d dVar = (com.assaabloy.seos.c.h.a.d) objArr[0];
        int i = c;
        b = ((((i & (-104)) | ((~i) & 103)) - (~(-(-((i & 103) << 1))))) - 1) % 128;
        com.assaabloy.seos.c.a aVarA = com.assaabloy.seos.c.j.x.a(dVar.j);
        int i2 = b;
        int i3 = ((i2 | 37) << 1) - (((~i2) & 37) | (i2 & (-38)));
        c = i3 % 128;
        if (i3 % 2 != 0) {
            return aVarA;
        }
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ com.assaabloy.seos.c.a d(com.assaabloy.seos.c.h.a.d dVar) {
        Object[] objArr = {dVar};
        int priority = Thread.currentThread().getPriority();
        return (com.assaabloy.seos.c.a) d(-690805754, (int) Runtime.getRuntime().maxMemory(), (int) SystemClock.uptimeMillis(), priority, (int) Process.getStartUptimeMillis(), objArr, 690805755);
    }

    @Override // com.assaabloy.seos.c.b.z
    public final com.assaabloy.seos.c.g.a a(com.assaabloy.seos.c.g gVar) {
        Object[] objArr = {this, gVar};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (com.assaabloy.seos.c.g.a) d(-2041678363, Process.myUid(), (int) Process.getElapsedCpuTime(), elapsedCpuTime, Thread.currentThread().getPriority(), objArr, 2041678363);
    }

    public static class b implements ac<a> {
        private static int a = 0;
        private static int c = 1;

        private static a a(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {bVar, bArr};
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int iNextInt = new Random().nextInt(381346382);
            return (a) c((int) SystemClock.elapsedRealtime(), -300401594, (int) Process.getStartElapsedRealtime(), elapsedCpuTime, 300401596, iNextInt, objArr);
        }

        public static /* synthetic */ Object c(int i, int i2, int i3, int i4, int i5, int i10, Object[] objArr) {
            int i11 = ~i2;
            int i12 = ~(i11 | i4);
            int i13 = ~(i5 | i4);
            int i14 = ~i5;
            int i15 = ~i4;
            int i16 = i12 | i13 | (~(i14 | i15 | i2));
            int i17 = i12 | (~(i11 | i5)) | i13;
            int i18 = (~(i4 | i2)) | (~(i14 | i4)) | (~(i11 | i15 | i5));
            int i19 = i2 + i5 + i10 + (1880080305 * i3) + (458392769 * i);
            int i20 = i19 * i19;
            int i21 = ((766573918 * i2) - Integer.MIN_VALUE) + (1582236324 * i5) + (i16 * (-407831203)) + (815662406 * i17) + ((-407831203) * i18) + (1174405120 * i10) + (1711276032 * i3) + ((-973078528) * i) + (68288512 * i20);
            int i22 = ((i2 * 319678698) - 2002258816) + (i5 * 319678284) + (i16 * 207) + (i17 * (-414)) + (i18 * 207) + (i10 * 319678491) + (i3 * (-161570901)) + (i * (-1160779685)) + (i20 * (-1109000192));
            int i23 = i21 + (i22 * i22 * (-1432485888));
            if (i23 == 1) {
                return c(objArr);
            }
            if (i23 == 2) {
                return d(objArr);
            }
            if (i23 != 3) {
                int i24 = c;
                int i25 = (((i24 & (-38)) | ((~i24) & 37)) + ((i24 & 37) << 1)) % 128;
                a = i25;
                c = (((i25 ^ 106) + ((i25 & 106) << 1)) - 1) % 128;
                return true;
            }
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            byte[] bArr = (byte[]) objArr[2];
            int i26 = c;
            int i27 = i26 & 47;
            int i28 = (i26 ^ 47) | i27;
            a = ((i27 & i28) + (i28 | i27)) % 128;
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            int iNextInt = new Random().nextInt(381346382);
            a aVar = (a) c((int) SystemClock.elapsedRealtime(), -300401594, (int) Process.getStartElapsedRealtime(), elapsedCpuTime, 300401596, iNextInt, new Object[]{bVar, bArr});
            int i29 = c;
            int i30 = i29 & 3;
            a = (((((i29 ^ 3) | i30) << 1) - (~(-((i29 | 3) & (~i30))))) - 1) % 128;
            return aVar;
        }

        private static /* synthetic */ Object d(Object[] objArr) {
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[0];
            byte[] bArr = (byte[]) objArr[1];
            int i = a;
            int i2 = i & 95;
            int i3 = (((i ^ 95) | i2) << 1) - ((i | 95) & (~i2));
            c = i3 % 128;
            if (i3 % 2 != 0 ? bVar.b() == 12 : bVar.b() == 75) {
                int i4 = c;
                int i5 = i4 & 63;
                int i10 = ((i4 ^ 63) | i5) << 1;
                int i11 = -((i4 | 63) & (~i5));
                int i12 = (i10 & i11) + (i10 | i11);
                a = i12 % 128;
                if (i12 % 2 == 0 ? bVar.a() == 3 : bVar.a() == 2) {
                    a aVar = new a(bArr);
                    int i13 = c;
                    int i14 = i13 & 95;
                    int i15 = i14 + ((i13 ^ 95) | i14);
                    a = i15 % 128;
                    if (i15 % 2 != 0) {
                        int i16 = 87 / 0;
                    }
                    return aVar;
                }
            }
            throw com.assaabloy.seos.c.j.x.a(bVar.b(), bVar.a());
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean b(com.assaabloy.seos.c.d.b bVar) {
            Object[] objArr = {this, bVar};
            int priority = Thread.currentThread().getPriority();
            int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
            return ((Boolean) c((int) SystemClock.uptimeMillis(), 1054995071, new Random().nextInt(), priority, -1054995070, iFreeMemory, objArr)).booleanValue();
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final boolean e() {
            Object[] objArr = {this};
            int iActiveCount = Thread.activeCount();
            int iMyUid = Process.myUid();
            return ((Boolean) c((int) SystemClock.uptimeMillis(), 518868362, new Random().nextInt(2053246381), iActiveCount, -518868362, iMyUid, objArr)).booleanValue();
        }

        /* JADX WARN: Code duplicated, block: B:10:0x0063  */
        /* JADX WARN: Code duplicated, block: B:12:0x0066  */
        /* JADX WARN: Code duplicated, block: B:6:0x0038  */
        /* JADX WARN: Code duplicated, block: B:8:0x0040  */
        private static /* synthetic */ Object c(Object[] objArr) {
            int i;
            com.assaabloy.seos.c.d.b bVar = (com.assaabloy.seos.c.d.b) objArr[1];
            c = (a + 117) % 128;
            if (!bVar.n()) {
                int i2 = c;
                int i3 = ((i2 ^ 125) | (i2 & 125)) << 1;
                int i4 = -(((~i2) & 125) | (i2 & (-126)));
                a = ((i3 ^ i4) + ((i4 & i3) << 1)) % 128;
                if (com.assaabloy.seos.c.j.i.e(16, 0, true)) {
                    if (bVar.c() == 65) {
                        int i5 = c;
                        int i10 = i5 & 7;
                        int i11 = -(-((i5 ^ 7) | i10));
                        int i12 = ((i10 & i11) + (i11 | i10)) % 128;
                        a = i12;
                        i = ((i12 & (-84)) | ((~i12) & 83)) + ((i12 & 83) << 1);
                        c = i % 128;
                        if (i % 2 != 0) {
                            return Boolean.TRUE;
                        }
                        throw null;
                    }
                }
            } else if (bVar.c() == 65) {
                int i13 = c;
                int i14 = i13 & 7;
                int i15 = -(-((i13 ^ 7) | i14));
                int i16 = ((i14 & i15) + (i15 | i14)) % 128;
                a = i16;
                i = ((i16 & (-84)) | ((~i16) & 83)) + ((i16 & 83) << 1);
                c = i % 128;
                if (i % 2 != 0) {
                    return Boolean.TRUE;
                }
                throw null;
            }
            a = (c + 89) % 128;
            return Boolean.FALSE;
        }

        @Override // com.assaabloy.seos.c.b.ac
        public final /* synthetic */ z c(com.assaabloy.seos.c.d.b bVar, byte[] bArr) {
            Object[] objArr = {this, bVar, bArr};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int elapsedCpuTime = (int) Process.getElapsedCpuTime();
            return (z) c(new Random().nextInt(), -1882534658, Process.myTid(), iMaxMemory, 1882534661, elapsedCpuTime, objArr);
        }
    }
}
