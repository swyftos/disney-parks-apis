package com.assaabloy.seos.c.j;

import android.os.Process;
import android.os.SystemClock;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d {
    private static int c = 1;
    private static int e;

    private static /* synthetic */ Object a(Object[] objArr) {
        int i;
        int i2;
        int iIntValue = ((Number) objArr[0]).intValue();
        int iIntValue2 = ((Number) objArr[1]).intValue();
        int iIntValue3 = ((Number) objArr[2]).intValue();
        int i3 = c;
        int i4 = (i3 ^ 96) + ((i3 & 96) << 1);
        int i5 = ((i4 ^ (-1)) + (i4 << 1)) % 128;
        e = i5;
        if (iIntValue3 == 0) {
            i = (~(1 << iIntValue2)) & iIntValue;
            int i10 = i3 & 105;
            int i11 = (~i10) & (i3 | 105);
            int i12 = -(-(i10 << 1));
            int i13 = (i11 ^ i12) + ((i12 & i11) << 1);
            e = i13 % 128;
            if (i13 % 2 == 0) {
                return Integer.valueOf(i);
            }
            i2 = 63;
        } else {
            int i14 = 1 << iIntValue2;
            int i15 = iIntValue & i14;
            i = ((i14 | iIntValue) & (~i15)) | i15;
            int i16 = (i5 & 99) + (i5 | 99);
            c = i16 % 128;
            if (i16 % 2 != 0) {
                return Integer.valueOf(i);
            }
            i2 = 23;
        }
        int i17 = i2 / 0;
        return Integer.valueOf(i);
    }

    public static /* synthetic */ Object c(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        Object objC;
        int i11 = ~i4;
        int i12 = ~(i11 | i5);
        int i13 = ~i10;
        int i14 = ~i5;
        int i15 = i12 | (~(i13 | i14 | i4));
        int i16 = (~(i5 | i13 | i4)) | (~(i14 | i11));
        int i17 = ~(i11 | i13);
        int i18 = i10 + i4 + i + (563899752 * i3) + (667302295 * i2);
        int i19 = i18 * i18;
        int i20 = ((i10 * 1426164010) - 416808960) + (1426164010 * i4) + (i15 * 480671447) + (i16 * 480671447) + (480671447 * i17) + (1906835456 * i) + ((-1270874112) * i3) + (1914175488 * i2) + ((-1995833344) * i19);
        int i21 = (i10 * (-901935710)) + 144807674 + (i4 * (-901935710)) + (i15 * 171) + (i16 * 171) + (i17 * 171) + (i * (-901935539)) + (i3 * 42244168) + (i2 * (-913566613)) + (i19 * (-1006501888));
        int i22 = i20 + (i21 * i21 * (-1006239744));
        if (i22 == 1) {
            return c(objArr);
        }
        if (i22 == 2) {
            return a(objArr);
        }
        if (i22 == 3) {
            int iIntValue = ((Number) objArr[0]).intValue();
            int i23 = e;
            int i24 = (i23 | 113) << 1;
            int i25 = -(i23 ^ 113);
            c = (((i24 | i25) << 1) - (i25 ^ i24)) % 128;
            return Byte.valueOf((byte) iIntValue);
        }
        if (i22 != 4) {
            return i22 != 5 ? e(objArr) : d(objArr);
        }
        byte bByteValue = ((Byte) objArr[0]).byteValue();
        int i26 = c;
        int i27 = ((i26 | 101) << 1) - (i26 ^ 101);
        e = i27 % 128;
        if (i27 % 2 != 0) {
            objC = c((int) SystemClock.uptimeMillis(), new Object[]{Integer.valueOf(bByteValue), 2, Integer.valueOf(((Integer) c((int) SystemClock.uptimeMillis(), new Object[]{Boolean.TRUE}, (int) Runtime.getRuntime().maxMemory(), Process.myTid(), -1856916525, new Random().nextInt(), 1856916526)).intValue())}, Process.myUid(), (int) Process.getStartElapsedRealtime(), -1375730240, Thread.activeCount(), 1375730242);
        } else {
            objC = c((int) SystemClock.uptimeMillis(), new Object[]{Integer.valueOf(bByteValue), 4, Integer.valueOf(((Integer) c((int) SystemClock.uptimeMillis(), new Object[]{Boolean.FALSE}, (int) Runtime.getRuntime().maxMemory(), Process.myTid(), -1856916525, new Random().nextInt(), 1856916526)).intValue())}, Process.myUid(), (int) Process.getStartElapsedRealtime(), -1375730240, Thread.activeCount(), 1375730242);
        }
        byte bIntValue = (byte) ((Integer) objC).intValue();
        c = ((-2) - ((e + 120) ^ (-1))) % 128;
        return Byte.valueOf(bIntValue);
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        int iIntValue2 = ((Number) objArr[1]).intValue();
        Boolean bool = (Boolean) objArr[2];
        bool.booleanValue();
        int i = e;
        int i2 = (i & 72) + (i | 72);
        int i3 = (i2 ^ (-1)) + (i2 << 1);
        c = i3 % 128;
        if (i3 % 2 == 0) {
            int iNextInt = new Random().nextInt();
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            Object[] objArr2 = {Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(((Integer) c(iUptimeMillis, new Object[]{bool}, (int) Runtime.getRuntime().maxMemory(), Process.myTid(), -1856916525, iNextInt, 1856916526)).intValue())};
            int iActiveCount = Thread.activeCount();
            ((Integer) c((int) SystemClock.uptimeMillis(), objArr2, Process.myUid(), (int) Process.getStartElapsedRealtime(), -1375730240, iActiveCount, 1375730242)).intValue();
            throw null;
        }
        int iNextInt2 = new Random().nextInt();
        int iUptimeMillis2 = (int) SystemClock.uptimeMillis();
        Object[] objArr3 = {Integer.valueOf(iIntValue), Integer.valueOf(iIntValue2), Integer.valueOf(((Integer) c(iUptimeMillis2, new Object[]{bool}, (int) Runtime.getRuntime().maxMemory(), Process.myTid(), -1856916525, iNextInt2, 1856916526)).intValue())};
        int iActiveCount2 = Thread.activeCount();
        int iIntValue3 = ((Integer) c((int) SystemClock.uptimeMillis(), objArr3, Process.myUid(), (int) Process.getStartElapsedRealtime(), -1375730240, iActiveCount2, 1375730242)).intValue();
        int i4 = e;
        c = ((((i4 & (-124)) | ((~i4) & 123)) - (~(-(-((i4 & 123) << 1))))) - 1) % 128;
        return Integer.valueOf(iIntValue3);
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        byte bByteValue = ((Byte) objArr[0]).byteValue();
        int iIntValue = ((Number) objArr[1]).intValue();
        int i = e + 19;
        int i2 = i % 128;
        c = i2;
        if (i % 2 == 0) {
            int i3 = bByteValue / iIntValue;
        } else if (((bByteValue >> iIntValue) & 1) != 0) {
            int i4 = i2 & 105;
            int i5 = (i2 ^ 105) | i4;
            int i10 = (((i4 | i5) << 1) - (i4 ^ i5)) % 128;
            e = i10;
            c = ((((i10 | 5) << 1) - (~(-(i10 ^ 5)))) - 1) % 128;
            return Boolean.TRUE;
        }
        int i11 = i2 & 1;
        int i12 = (((i2 ^ 1) | i11) << 1) - ((~i11) & (1 | i2));
        e = i12 % 128;
        if (i12 % 2 == 0) {
            return Boolean.FALSE;
        }
        throw null;
    }

    private static int d(int i, int i2, int i3) {
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)};
        int iActiveCount = Thread.activeCount();
        return ((Integer) c((int) SystemClock.uptimeMillis(), objArr, Process.myUid(), (int) Process.getStartElapsedRealtime(), -1375730240, iActiveCount, 1375730242)).intValue();
    }

    private static int e(boolean z) {
        Object[] objArr = {Boolean.valueOf(z)};
        int iNextInt = new Random().nextInt();
        return ((Integer) c((int) SystemClock.uptimeMillis(), objArr, (int) Runtime.getRuntime().maxMemory(), Process.myTid(), -1856916525, iNextInt, 1856916526)).intValue();
    }

    public static byte e(int i) {
        Object[] objArr = {Integer.valueOf(i)};
        int iMyUid = Process.myUid();
        return ((Byte) c((int) SystemClock.elapsedRealtime(), objArr, new Random().nextInt(1637793920), Thread.currentThread().getPriority(), -927426413, iMyUid, 927426416)).byteValue();
    }

    public static byte e(byte b) {
        Object[] objArr = {Byte.valueOf(b)};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return ((Byte) c((int) SystemClock.elapsedRealtime(), objArr, new Random().nextInt(), (int) Runtime.getRuntime().totalMemory(), 1917914946, iElapsedRealtime, -1917914942)).byteValue();
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        int i = c;
        int i2 = ((((i | 100) << 1) - (i ^ 100)) - 1) % 128;
        e = i2;
        if (!zBooleanValue) {
            int i3 = ((i ^ 37) | (i & 37)) << 1;
            int i4 = -(((~i) & 37) | (i & (-38)));
            e = ((i3 ^ i4) + ((i3 & i4) << 1)) % 128;
            return 0;
        }
        int i5 = ((i2 ^ 89) + ((i2 & 89) << 1)) % 128;
        c = i5;
        int i10 = i5 & 83;
        int i11 = i5 | 83;
        int i12 = (i10 ^ i11) + ((i11 & i10) << 1);
        e = i12 % 128;
        if (i12 % 2 == 0) {
            return 1;
        }
        throw null;
    }

    public static boolean c(byte b, int i) {
        Object[] objArr = {Byte.valueOf(b), Integer.valueOf(i)};
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        return ((Boolean) c((int) SystemClock.elapsedRealtime(), objArr, Process.myUid(), Thread.currentThread().getPriority(), -582689382, iUptimeMillis, 582689382)).booleanValue();
    }

    public static int c(int i, int i2, boolean z) {
        Object[] objArr = {Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z)};
        int iNextInt = new Random().nextInt(641945309);
        return ((Integer) c(new Random().nextInt(1750155806), objArr, Process.myUid(), Thread.currentThread().getPriority(), 1057416749, iNextInt, -1057416744)).intValue();
    }
}
