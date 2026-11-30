package com.assaabloy.seos.c.d;

import android.os.Process;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class o {
    private static int a = 1;
    private static int e;
    private final byte[] b;
    private final byte[] c;

    public o(byte[] bArr, byte[] bArr2) {
        this.b = (byte[]) bArr.clone();
        this.c = (byte[]) bArr2.clone();
    }

    public static /* synthetic */ Object a(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i4;
        int i12 = ~i2;
        int i13 = ~(i11 | i12);
        int i14 = i10 | i13;
        int i15 = ~i10;
        int i16 = i13 | (~(i15 | i4));
        int i17 = (~(i2 | i11 | i10)) | (~(i12 | i15 | i11));
        int i18 = i4 + i10 + i3 + ((-619979367) * i5) + (68302741 * i);
        int i19 = i18 * i18;
        int i20 = (i4 * 561304900) + 382271488 + (561304900 * i10) + ((-1585293958) * i14) + (792646979 * i16) + ((-792646979) * i17) + ((-231342080) * i3) + (1615200256 * i5) + ((-1821507584) * i) + (428933120 * i19);
        int i21 = ((i4 * (-96142684)) - 56799437) + (i10 * (-96142684)) + (i14 * 1642) + (i16 * (-821)) + (i17 * 821) + (i3 * (-96141863)) + (i5 * (-1380774991)) + (i * (-1175232947)) + (i19 * (-118947840));
        if (i20 + (i21 * i21 * (-1369505792)) != 1) {
            return c(objArr);
        }
        o oVar = (o) objArr[0];
        a = (e + 59) % 128;
        byte[] bArr = (byte[]) oVar.b.clone();
        int i22 = e;
        a = (((i22 & (-100)) | ((~i22) & 99)) + ((i22 & 99) << 1)) % 128;
        return bArr;
    }

    private static /* synthetic */ Object c(Object[] objArr) throws CloneNotSupportedException {
        o oVar = (o) objArr[0];
        int i = a + 53;
        e = i % 128;
        int i2 = i % 2;
        byte[] bArr = oVar.c;
        if (i2 == 0) {
            return (byte[]) bArr.clone();
        }
        bArr.clone();
        throw null;
    }

    public final byte[] d() {
        return (byte[]) a(Thread.activeCount(), new Object[]{this}, Thread.activeCount(), Process.myTid(), -389672071, new Random().nextInt(674151995), 389672071);
    }

    public final byte[] c() {
        return (byte[]) a(new Random().nextInt(637957137), new Object[]{this}, (int) Runtime.getRuntime().maxMemory(), Process.myUid(), 408144245, (int) Process.getElapsedCpuTime(), -408144244);
    }
}
