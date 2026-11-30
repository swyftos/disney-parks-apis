package com.assaabloy.seos.c.d;

import android.os.Process;
import android.os.SystemClock;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e implements b {
    private static int f = 0;
    private static int i = 1;
    private final byte a;
    private final byte b;
    private final byte c;
    private final byte[] d;
    private final byte e;
    private final byte[] g;
    private final int h;
    private final boolean j;

    public e(byte b, byte b2, byte b3, byte b4, byte[] bArr, int i2, byte[] bArr2, boolean z) {
        this.e = b;
        this.c = b2;
        this.b = b3;
        this.a = b4;
        this.d = bArr;
        this.h = i2;
        this.g = bArr2;
        this.j = z;
    }

    public static /* synthetic */ Object a(int i2, int i3, int i4, int i5, int i10, int i11, Object[] objArr) {
        int i12 = ~i4;
        int i13 = ~i5;
        int i14 = (~(i13 | i3)) | i12;
        int i15 = (~(i12 | (~i3) | i5)) | (~(i13 | i12 | i3));
        int i16 = (~(i3 | i5)) | (~(i4 | i5));
        int i17 = i4 + i5 + i11 + ((-1520811122) * i10) + (1880343047 * i2);
        int i18 = i17 * i17;
        int i19 = (((-88056299) * i4) - 1254686720) + (875799021 * i5) + ((-481927660) * i14) + (i15 * 481927660) + (481927660 * i16) + (393871360 * i11) + ((-206831616) * i10) + (408289280 * i2) + ((-683737088) * i18);
        int i20 = ((i4 * (-660833811)) - 1995073173) + (i5 * (-660833531)) + (i14 * (-140)) + (i15 * 140) + (i16 * 140) + (i11 * (-660833671)) + (i10 * 644061726) + (i2 * (-2012083377)) + (i18 * (-1027145728));
        switch (i19 + (i20 * i20 * 814809088)) {
            case 1:
                e eVar = (e) objArr[0];
                int i21 = f;
                int i22 = i21 & 119;
                int i23 = -(-((i21 ^ 119) | i22));
                i = ((i22 & i23) + (i22 | i23)) % 128;
                byte b = eVar.c;
                i = ((((i21 | 2) << 1) - (i21 ^ 2)) - 1) % 128;
                return Byte.valueOf(b);
            case 2:
                e eVar2 = (e) objArr[0];
                int i24 = i;
                f = ((i24 ^ 85) + ((i24 & 85) << 1)) % 128;
                boolean z = eVar2.j;
                int i25 = (i24 | 113) << 1;
                int i26 = -(((~i24) & 113) | (i24 & (-114)));
                f = (((i25 | i26) << 1) - (i26 ^ i25)) % 128;
                return Boolean.valueOf(z);
            case 3:
                return b(objArr);
            case 4:
                return d(objArr);
            case 5:
                return e(objArr);
            case 6:
                return a(objArr);
            case 7:
                return j(objArr);
            default:
                return c(objArr);
        }
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i2 = f + 67;
        i = i2 % 128;
        int i3 = i2 % 2;
        byte b = eVar.a;
        if (i3 != 0) {
            return Byte.valueOf(b);
        }
        throw null;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i2 = i;
        int i3 = i2 | 89;
        int i4 = i3 << 1;
        int i5 = -(i3 & (~(i2 & 89)));
        int i10 = (i4 ^ i5) + ((i5 & i4) << 1);
        f = i10 % 128;
        int i11 = i10 % 2;
        byte[] bArr = eVar.d;
        if (i11 != 0) {
            int i12 = 9 / 0;
        }
        int i13 = (i2 ^ 40) + ((i2 & 40) << 1);
        int i14 = (i13 ^ (-1)) + (i13 << 1);
        f = i14 % 128;
        if (i14 % 2 == 0) {
            return bArr;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i2 = i;
        int i3 = i2 + 59;
        f = i3 % 128;
        int i4 = i3 % 2;
        byte b = eVar.b;
        if (i4 != 0) {
            int i5 = 29 / 0;
        }
        f = (i2 + 57) % 128;
        return Byte.valueOf(b);
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i2 = f;
        int i3 = (i2 & (-6)) | ((~i2) & 5);
        int i4 = -(-((i2 & 5) << 1));
        int i5 = ((i3 | i4) << 1) - (i4 ^ i3);
        i = i5 % 128;
        int i10 = i5 % 2;
        int i11 = eVar.h;
        if (i10 == 0) {
            int i12 = 25 / 0;
        }
        return Integer.valueOf(i11);
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i2 = f;
        int i3 = (i2 ^ 119) + ((i2 & 119) << 1);
        i = i3 % 128;
        int i4 = i3 % 2;
        byte b = eVar.e;
        if (i4 == 0) {
            int i5 = 77 / 0;
        }
        int i10 = i2 + 75;
        i = i10 % 128;
        if (i10 % 2 != 0) {
            return Byte.valueOf(b);
        }
        int i11 = 74 / 0;
        return Byte.valueOf(b);
    }

    @Override // com.assaabloy.seos.c.d.b
    public final int h() {
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        int iActiveCount = Thread.activeCount();
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return ((Integer) a(Thread.activeCount(), startUptimeMillis, 1452847864, -1452847859, elapsedCpuTime, iActiveCount, new Object[]{this})).intValue();
    }

    @Override // com.assaabloy.seos.c.d.b
    public final boolean i() {
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        int startElapsedRealtime = (int) Process.getStartElapsedRealtime();
        int startElapsedRealtime2 = (int) Process.getStartElapsedRealtime();
        return ((Boolean) a((int) SystemClock.elapsedRealtime(), iUptimeMillis, -985672835, 985672837, startElapsedRealtime2, startElapsedRealtime, new Object[]{this})).booleanValue();
    }

    @Override // com.assaabloy.seos.c.d.b
    public final byte b() {
        Object[] objArr = {this};
        int iMyUid = Process.myUid();
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return ((Byte) a((int) Process.getStartUptimeMillis(), iMyUid, -1247593821, 1247593825, (int) Process.getStartElapsedRealtime(), iFreeMemory, objArr)).byteValue();
    }

    @Override // com.assaabloy.seos.c.d.b
    public final byte c() {
        Object[] objArr = {this};
        int iNextInt = new Random().nextInt();
        int priority = Thread.currentThread().getPriority();
        return ((Byte) a((int) Process.getStartElapsedRealtime(), iNextInt, -1241826633, 1241826634, (int) Runtime.getRuntime().totalMemory(), priority, objArr)).byteValue();
    }

    @Override // com.assaabloy.seos.c.d.b
    public final byte d() {
        Object[] objArr = {this};
        int iNextInt = new Random().nextInt(1578245945);
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return ((Byte) a(new Random().nextInt(), iNextInt, 125289034, -125289027, (int) SystemClock.uptimeMillis(), iUptimeMillis, objArr)).byteValue();
    }

    @Override // com.assaabloy.seos.c.d.b
    public final byte[] e() {
        Object[] objArr = {this};
        int iMyPid = Process.myPid();
        int iNextInt = new Random().nextInt(1636743395);
        return (byte[]) a(Thread.activeCount(), iMyPid, 1525172146, -1525172146, (int) Runtime.getRuntime().freeMemory(), iNextInt, objArr);
    }

    @Override // com.assaabloy.seos.c.d.b
    public final byte[] j() {
        Object[] objArr = {this};
        int iNextInt = new Random().nextInt(1998881132);
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        return (byte[]) a(Process.myTid(), iNextInt, -573176951, 573176957, Thread.currentThread().getPriority(), elapsedCpuTime, objArr);
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        e eVar = (e) objArr[0];
        f = (i + 7) % 128;
        byte[] bArr = (byte[]) eVar.g.clone();
        int i2 = i + 93;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            return bArr;
        }
        throw null;
    }

    @Override // com.assaabloy.seos.c.d.b
    public final byte a() {
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int iMyTid = Process.myTid();
        int elapsedCpuTime2 = (int) Process.getElapsedCpuTime();
        return ((Byte) a((int) SystemClock.uptimeMillis(), elapsedCpuTime, 449524898, -449524895, elapsedCpuTime2, iMyTid, new Object[]{this})).byteValue();
    }
}
