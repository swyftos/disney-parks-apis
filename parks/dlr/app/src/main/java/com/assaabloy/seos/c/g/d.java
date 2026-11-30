package com.assaabloy.seos.c.g;

import android.os.Process;
import com.assaabloy.seos.access.apdu.StatusWord;
import com.assaabloy.seos.c.j.f;
import java.util.Random;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class d {
    private static int b = 0;
    private static int e = 1;
    private final byte[] a;
    private final StatusWord c;

    public d(StatusWord statusWord, byte[] bArr) {
        this.c = statusWord;
        this.a = bArr;
    }

    public static /* synthetic */ Object b(int i, int i2, int i3, int i4, int i5, int i10, Object[] objArr) {
        int i11 = ~i4;
        int i12 = ~i10;
        int i13 = ~(i11 | i12);
        int i14 = ~i2;
        int i15 = i13 | (~(i12 | i14));
        int i16 = ~(i2 | i4 | i10);
        int i17 = i15 | i16;
        int i18 = i14 | i4;
        int i19 = i4 + i10 + i5 + (112060874 * i3) + ((-1891258303) * i);
        int i20 = i19 * i19;
        int i21 = (i4 * 1286644997) + 1783103488 + (1286644997 * i10) + (i17 * (-1821943044)) + ((-651081208) * i16) + ((-1821943044) * i18) + ((-535298048) * i5) + ((-1427111936) * i3) + (1712848896 * i) + (159514624 * i20);
        int i22 = ((i4 * (-1669307009)) - 1771304782) + (i10 * (-1669307009)) + (i17 * 564) + (i16 * (-1128)) + (i18 * 564) + (i5 * (-1669306445)) + (i3 * (-1582645698)) + (i * (-198941581)) + (i20 * (-203030528));
        if (i21 + (i22 * i22 * (-2008154112)) == 1) {
            return e(objArr);
        }
        d dVar = (d) objArr[0];
        int i23 = e;
        b = (((((i23 ^ 19) | (i23 & 19)) << 1) - (~(-((i23 & (-20)) | ((~i23) & 19))))) - 1) % 128;
        StatusWord statusWord = dVar.c;
        int i24 = i23 & 41;
        int i25 = (i23 ^ 41) | i24;
        b = (((i24 | i25) << 1) - (i25 ^ i24)) % 128;
        return statusWord;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        d dVar = (d) objArr[0];
        int i = e + 13;
        b = i % 128;
        int i2 = i % 2;
        byte[] bArr = dVar.a;
        if (i2 == 0) {
            return bArr;
        }
        throw null;
    }

    public final StatusWord a() {
        Object[] objArr = {this};
        int id = (int) Thread.currentThread().getId();
        int iMyUid = Process.myUid();
        return (StatusWord) b(Process.myUid(), id, (int) Runtime.getRuntime().totalMemory(), -159042524, iMyUid, 159042524, objArr);
    }

    public final byte[] e() {
        Object[] objArr = {this};
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        int startUptimeMillis = (int) Process.getStartUptimeMillis();
        return (byte[]) b(new Random().nextInt(), elapsedCpuTime, (int) Runtime.getRuntime().totalMemory(), 760096914, startUptimeMillis, -760096913, objArr);
    }

    public d(StatusWord statusWord) {
        this(statusWord, f.c);
    }
}
