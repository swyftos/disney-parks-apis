package com.assaabloy.seos.c.j;

import android.os.Process;
import android.os.SystemClock;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    private static int a = 0;
    private static int d = 1;
    private byte[] b;
    private int c;
    private int e;

    private a(byte[] bArr, int i) {
        this.b = bArr;
        this.e = 0;
        this.c = i;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        if (r1.getClass() != r3.getClass()) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0061, code lost:
    
        if (r1.getClass() != r3.getClass()) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0065, code lost:
    
        r3 = (com.assaabloy.seos.c.j.a) r3;
        r8 = (int) java.lang.Thread.currentThread().getId();
        r4 = java.lang.Thread.currentThread().getPriority();
        r15 = (int) java.lang.Thread.currentThread().getId();
        r0 = java.nio.ByteBuffer.wrap(r1.b, r1.e, ((java.lang.Integer) d(r4, -1502138464, (int) android.os.Process.getElapsedCpuTime(), 1502138464, r8, new java.lang.Object[]{r1}, android.os.Process.myPid())).intValue()).equals(java.nio.ByteBuffer.wrap(r3.b, r3.e, ((java.lang.Integer) d(java.lang.Thread.currentThread().getPriority(), -1502138464, (int) android.os.Process.getElapsedCpuTime(), 1502138464, r15, new java.lang.Object[]{r3}, android.os.Process.myPid())).intValue()));
        com.assaabloy.seos.c.j.a.a = (com.assaabloy.seos.c.j.a.d + 93) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x00df, code lost:
    
        return java.lang.Boolean.valueOf(r0);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static /* synthetic */ Object c(Object[] objArr) {
        a aVar = (a) objArr[0];
        Object obj = objArr[1];
        int i = a;
        int i2 = (i & (-54)) | ((~i) & 53);
        int i3 = -(-((i & 53) << 1));
        int i4 = ((i2 | i3) << 1) - (i2 ^ i3);
        int i5 = i4 % 128;
        d = i5;
        if (i4 % 2 == 0) {
            throw null;
        }
        if (aVar == obj) {
            int i10 = i + 13;
            d = i10 % 128;
            if (i10 % 2 != 0) {
                return Boolean.TRUE;
            }
            throw null;
        }
        if (obj != null) {
            int i11 = i5 & 17;
            int i12 = -(-((i5 ^ 17) | i11));
            int i13 = (i11 ^ i12) + ((i11 & i12) << 1);
            a = i13 % 128;
            if (i13 % 2 != 0) {
                int i14 = 26 / 0;
            }
        }
        int i15 = a;
        d = (((i15 & 6) + (i15 | 6)) - 1) % 128;
        return Boolean.FALSE;
    }

    public static /* synthetic */ Object d(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
        int i11 = ~i2;
        int i12 = ~i4;
        int i13 = ~(i11 | i12);
        int i14 = (~(i11 | i5)) | i13 | (~(i12 | i5));
        int i15 = ~i5;
        int i16 = (~(i15 | i12 | i2)) | (~(i11 | i15 | i4));
        int i17 = i2 + i4 + i + ((-195996979) * i10) + ((-904719387) * i3);
        int i18 = i17 * i17;
        int i19 = (i2 * 1886715248) + 940376064 + (1886715248 * i4) + (i14 * (-42925423)) + (i13 * (-42925423)) + ((-42925423) * i16) + (1843789824 * i) + ((-1389494272) * i10) + (1623064576 * i3) + (1510801408 * i18);
        int i20 = (i2 * 1590984816) + 1398186415 + (i4 * 1590984816) + (i14 * 737) + (i13 * 737) + (i16 * 737) + (i * 1590985553) + (i10 * (-1025631779)) + (i3 * 1121679989) + (i18 * 622657536);
        int i21 = i19 + (i20 * i20 * (-1928134656));
        if (i21 == 1) {
            a aVar = (a) objArr[0];
            int i22 = d;
            int i23 = (i22 & (-34)) | ((~i22) & 33);
            int i24 = (i22 & 33) << 1;
            a = (((i23 | i24) << 1) - (i24 ^ i23)) % 128;
            byte[] bArrCopyOfRange = Arrays.copyOfRange(aVar.b, aVar.e, aVar.c);
            int i25 = d;
            int i26 = i25 | 87;
            int i27 = i26 << 1;
            int i28 = -((~(i25 & 87)) & i26);
            a = ((i27 & i28) + (i28 | i27)) % 128;
            return bArrCopyOfRange;
        }
        if (i21 == 2) {
            return d(objArr);
        }
        if (i21 == 3) {
            return c(objArr);
        }
        a aVar2 = (a) objArr[0];
        int i29 = a;
        d = (i29 + 85) % 128;
        int i30 = aVar2.c;
        int i31 = -aVar2.e;
        int i32 = (((i30 | i31) << 1) - (~(-((i31 & (~i30)) | ((~i31) & i30))))) - 1;
        int i33 = i29 & 121;
        int i34 = ((i29 ^ 121) | i33) << 1;
        int i35 = -((~i33) & (i29 | 121));
        d = ((i34 & i35) + (i34 | i35)) % 128;
        return Integer.valueOf(i32);
    }

    private int e() {
        Object[] objArr = {this};
        int id = (int) Thread.currentThread().getId();
        return ((Integer) d(Thread.currentThread().getPriority(), -1502138464, (int) Process.getElapsedCpuTime(), 1502138464, id, objArr, Process.myPid())).intValue();
    }

    public final boolean equals(Object obj) {
        Object[] objArr = {this, obj};
        int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
        return ((Boolean) d(Process.myPid(), 1132953164, Thread.activeCount(), -1132953161, iMaxMemory, objArr, new Random().nextInt())).booleanValue();
    }

    public final int hashCode() {
        Object[] objArr = {this};
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return ((Integer) d(Process.myPid(), -731520615, Process.myTid(), 731520617, startUptimeMillis, objArr, (int) Runtime.getRuntime().maxMemory())).intValue();
    }

    private a(byte[] bArr, byte b) {
        this(bArr, bArr.length);
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        a aVar = (a) objArr[0];
        d = (a + 85) % 128;
        int id = (int) Thread.currentThread().getId();
        int priority = Thread.currentThread().getPriority();
        int iHashCode = ByteBuffer.wrap(aVar.b, aVar.e, ((Integer) d(priority, -1502138464, (int) Process.getElapsedCpuTime(), 1502138464, id, new Object[]{aVar}, Process.myPid())).intValue()).hashCode();
        int i = a;
        int i2 = i & 73;
        int i3 = i2 + ((i ^ 73) | i2);
        d = i3 % 128;
        if (i3 % 2 != 0) {
            return Integer.valueOf(iHashCode);
        }
        throw null;
    }

    public a(byte[] bArr) {
        this(bArr, (byte) 0);
    }

    public final byte[] d() {
        Object[] objArr = {this};
        int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
        return (byte[]) d(Thread.currentThread().getPriority(), 994802333, (int) Thread.currentThread().getId(), -994802332, iElapsedRealtime, objArr, Process.myUid());
    }
}
