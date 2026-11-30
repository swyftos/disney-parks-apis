package com.assaabloy.seos.c.a;

import android.os.Process;
import android.os.SystemClock;
import java.util.Arrays;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class a {
    private static int c = 0;
    private static int f = 1;
    private final byte[] a;
    private final byte[] b;
    private final byte[] d;
    private final byte[] e;

    public a(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        this.b = bArr;
        this.e = bArr2;
        this.a = bArr3;
        this.d = bArr4;
    }

    public static /* synthetic */ Object a(int i, int i2, int i3, int i4, int i5, Object[] objArr, int i10) {
        int i11 = (~(i10 | i2)) | i3;
        int i12 = ~i10;
        int i13 = ~((~i3) | i12 | i2);
        int i14 = (~(i2 | i3)) | (~(i12 | (~i2)));
        int i15 = i10 + i3 + i + (1616745821 * i4) + (2077170981 * i5);
        int i16 = i15 * i15;
        int i17 = ((-162656556) * i10) + 1587019776 + (806482222 * i3) + ((-484569389) * i11) + (i13 * 484569389) + (484569389 * i14) + (321912832 * i) + ((-395313152) * i4) + (904921088 * i5) + (345505792 * i16);
        int i18 = (i10 * (-1558553916)) + 318941677 + (i3 * (-1558553002)) + (i11 * (-457)) + (i13 * 457) + (i14 * 457) + (i * (-1558553459)) + (i4 * 397062201) + (i5 * 609114465) + (i16 * (-138936320));
        int i19 = i17 + (i18 * i18 * 1630011392);
        if (i19 == 1) {
            return c(objArr);
        }
        if (i19 != 2) {
            return i19 != 3 ? d(objArr) : e(objArr);
        }
        a aVar = (a) objArr[0];
        f = (c + 11) % 128;
        byte[] bArr = aVar.d;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i20 = c;
        int i21 = i20 & 109;
        int i22 = -(-((i20 ^ 109) | i21));
        f = ((i21 & i22) + (i22 | i21)) % 128;
        return bArrCopyOf;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        a aVar = (a) objArr[0];
        int i = c;
        f = (((i & 122) + (i | 122)) - 1) % 128;
        byte[] bArr = aVar.b;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i2 = c;
        int i3 = i2 ^ 91;
        int i4 = (((i2 & 91) | i3) << 1) - i3;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            return bArrCopyOf;
        }
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        a aVar = (a) objArr[0];
        int i = f;
        int i2 = ((i ^ 110) + ((i & 110) << 1)) - 1;
        c = i2 % 128;
        int i3 = i2 % 2;
        byte[] bArr = aVar.e;
        if (i3 != 0) {
            Arrays.copyOf(bArr, bArr.length);
            throw null;
        }
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i4 = f + 77;
        c = i4 % 128;
        if (i4 % 2 == 0) {
            return bArrCopyOf;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        a aVar = (a) objArr[0];
        int i = f;
        c = (((i & 64) + (i | 64)) - 1) % 128;
        byte[] bArr = aVar.a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        int i2 = c;
        int i3 = (i2 & (-66)) | ((~i2) & 65);
        int i4 = -(-((i2 & 65) << 1));
        int i5 = ((i3 | i4) << 1) - (i4 ^ i3);
        f = i5 % 128;
        if (i5 % 2 != 0) {
            return bArrCopyOf;
        }
        throw null;
    }

    public final byte[] c() {
        Object[] objArr = {this};
        return (byte[]) a((int) Thread.currentThread().getId(), (int) SystemClock.uptimeMillis(), 510797391, Thread.currentThread().getPriority(), (int) Process.getElapsedCpuTime(), objArr, -510797391);
    }

    public final byte[] d() {
        Object[] objArr = {this};
        return (byte[]) a((int) Runtime.getRuntime().totalMemory(), (int) Runtime.getRuntime().maxMemory(), 491707336, Thread.currentThread().getPriority(), Thread.currentThread().getPriority(), objArr, -491707333);
    }

    public final byte[] e() {
        Object[] objArr = {this};
        return (byte[]) a(new Random().nextInt(776228227), (int) Process.getStartElapsedRealtime(), 841960280, new Random().nextInt(), (int) Runtime.getRuntime().freeMemory(), objArr, -841960278);
    }

    public final byte[] a() {
        Object[] objArr = {this};
        return (byte[]) a(new Random().nextInt(), (int) Process.getStartElapsedRealtime(), -150833945, (int) SystemClock.elapsedRealtime(), Thread.currentThread().getPriority(), objArr, 150833946);
    }
}
