package com.assaabloy.seos.c;

import android.os.Process;
import android.os.SystemClock;
import java.util.UUID;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class j {
    private static int b = 1;
    private static int c;
    private final UUID d;

    private j(UUID uuid) {
        this.d = uuid;
    }

    public static /* synthetic */ Object a(int i, int i2, int i3, int i4, int i5, int i10, Object[] objArr) {
        int i11 = ~i;
        int i12 = ~((~i10) | i11 | i2);
        int i13 = ~i2;
        int i14 = (~(i11 | i10)) | (~(i11 | i13)) | (~(i13 | i10));
        int i15 = (~(i13 | i)) | i10;
        int i16 = i + i10 + i3 + ((-946781377) * i4) + ((-59450693) * i5);
        int i17 = i16 * i16;
        int i18 = (((-143250568) * i) - 346488832) + (357422218 * i10) + (i12 * (-1897147255)) + ((-1897147255) * i14) + (1897147255 * i15) + ((-2040397824) * i3) + ((-1205993472) * i4) + ((-1651113984) * i5) + ((-884408320) * i17);
        int i19 = ((i * 358501064) - 1042343473) + (i10 * 358500518) + (i12 * (-273)) + (i14 * (-273)) + (i15 * 273) + (i3 * 358500791) + (i4 * (-249165559)) + (i5 * 1905372845) + (i17 * 573505536);
        int i20 = i18 + (i19 * i19 * (-553189376));
        if (i20 == 1) {
            return d(objArr);
        }
        if (i20 != 2) {
            return a(objArr);
        }
        j jVar = (j) objArr[0];
        Object obj = objArr[1];
        int i21 = c;
        int i22 = (i21 | 93) << 1;
        int i23 = -(i21 ^ 93);
        b = ((i22 ^ i23) + ((i22 & i23) << 1)) % 128;
        if (jVar == obj) {
            int i24 = i21 & 103;
            int i25 = ((i21 ^ 103) | i24) << 1;
            int i26 = -((~i24) & (i21 | 103));
            int i27 = ((i25 ^ i26) + ((i25 & i26) << 1)) % 128;
            b = i27;
            c = (i27 + 39) % 128;
            return Boolean.TRUE;
        }
        if (obj != null) {
            int i28 = i21 ^ 59;
            b = (((((i21 & 59) | i28) << 1) - (~(-i28))) - 1) % 128;
            if (jVar.getClass() == obj.getClass()) {
                boolean zEquals = jVar.d.equals(((j) obj).d);
                int i29 = c;
                int i30 = i29 ^ 113;
                b = (((((i29 & 113) | i30) << 1) - (~(-i30))) - 1) % 128;
                return Boolean.valueOf(zEquals);
            }
        }
        int i31 = b;
        int i32 = (i31 & (-100)) | ((~i31) & 99);
        int i33 = -(-((i31 & 99) << 1));
        c = ((i32 ^ i33) + ((i33 & i32) << 1)) % 128;
        return Boolean.FALSE;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        j jVar = (j) objArr[0];
        b = (c + 3) % 128;
        int iHashCode = jVar.d.hashCode();
        int i = b;
        int i2 = i & 29;
        int i3 = -(-((i ^ 29) | i2));
        int i4 = (i2 & i3) + (i3 | i2);
        c = i4 % 128;
        if (i4 % 2 == 0) {
            return Integer.valueOf(iHashCode);
        }
        int i5 = 92 / 0;
        return Integer.valueOf(iHashCode);
    }

    public final UUID c() {
        return (UUID) a(-325173404, (int) Process.getElapsedCpuTime(), Process.myUid(), (int) Runtime.getRuntime().freeMemory(), Thread.currentThread().getPriority(), 325173404, new Object[]{this});
    }

    public final boolean equals(Object obj) {
        return ((Boolean) a(1149651480, (int) Runtime.getRuntime().totalMemory(), (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), (int) Runtime.getRuntime().freeMemory(), -1149651478, new Object[]{this, obj})).booleanValue();
    }

    public final int hashCode() {
        return ((Integer) a(1627772388, (int) Runtime.getRuntime().totalMemory(), (int) Thread.currentThread().getId(), (int) Process.getStartElapsedRealtime(), (int) Runtime.getRuntime().maxMemory(), -1627772387, new Object[]{this})).intValue();
    }

    public j() {
        this(UUID.randomUUID());
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        j jVar = (j) objArr[0];
        int i = c;
        int i2 = i ^ 109;
        int i3 = ((i & 109) | i2) << 1;
        int i4 = -i2;
        b = (((i3 | i4) << 1) - (i4 ^ i3)) % 128;
        UUID uuid = jVar.d;
        int i5 = i & 71;
        int i10 = (i ^ 71) | i5;
        int i11 = (i5 & i10) + (i10 | i5);
        b = i11 % 128;
        if (i11 % 2 != 0) {
            return uuid;
        }
        throw null;
    }
}
