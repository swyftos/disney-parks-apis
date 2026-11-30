package com.assaabloy.seos.c;

import android.os.Process;
import android.os.SystemClock;
import com.assaabloy.seos.access.domain.AuthenticationKeysetFlags;
import com.assaabloy.seos.access.domain.KeyPermission;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class e {
    private static int c = 0;
    private static int d = 1;
    private final KeyPermission a;
    private final AuthenticationKeysetFlags e;

    public e(KeyPermission keyPermission, AuthenticationKeysetFlags authenticationKeysetFlags) {
        this.a = keyPermission;
        this.e = authenticationKeysetFlags;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = c;
        int i2 = i + 29;
        d = i2 % 128;
        int i3 = i2 % 2;
        AuthenticationKeysetFlags authenticationKeysetFlags = eVar.e;
        if (i3 == 0) {
            throw null;
        }
        int i4 = ((i ^ 59) | (i & 59)) << 1;
        int i5 = -(((~i) & 59) | (i & (-60)));
        d = (((i4 | i5) << 1) - (i5 ^ i4)) % 128;
        return authenticationKeysetFlags;
    }

    public static /* synthetic */ Object d(int i, Object[] objArr, int i2, int i3, int i4, int i5, int i10) {
        int i11 = ~i5;
        int i12 = ~i2;
        int i13 = ~i10;
        int i14 = (~(i12 | i13)) | i11;
        int i15 = ~(i12 | i5 | i10);
        int i16 = (~(i10 | i5)) | (~(i11 | i13)) | i12;
        int i17 = i2 + i5 + i3 + (62936680 * i) + ((-2032430997) * i4);
        int i18 = i17 * i17;
        int i19 = ((-476632153) * i2) + 797966336 + (1756943451 * i5) + (i14 * (-1030695846)) + ((-1030695846) * i15) + (1030695846 * i16) + ((-1507328000) * i3) + ((-264241152) * i) + ((-222822400) * i4) + (2040594432 * i18);
        int i20 = ((i2 * 1175661207) - 43826732) + (i5 * 1175659659) + (i14 * (-774)) + (i15 * (-774)) + (i16 * 774) + (i3 * 1175660433) + (i * 1188219112) + (i4 * (-816965221)) + (i18 * 1798373376);
        return i19 + ((i20 * i20) * 914292736) != 1 ? c(objArr) : d(objArr);
    }

    public final AuthenticationKeysetFlags a() {
        Object[] objArr = {this};
        int priority = Thread.currentThread().getPriority();
        return (AuthenticationKeysetFlags) d(Thread.currentThread().getPriority(), objArr, -1107864872, (int) Process.getStartUptimeMillis(), Thread.currentThread().getPriority(), 1107864872, priority);
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        e eVar = (e) objArr[0];
        int i = d;
        int i2 = i & 113;
        int i3 = -(-((i ^ 113) | i2));
        int i4 = (i2 & i3) + (i2 | i3);
        c = i4 % 128;
        int i5 = i4 % 2;
        KeyPermission keyPermission = eVar.a;
        if (i5 != 0) {
            throw null;
        }
        c = (((i | 57) << 1) - (i ^ 57)) % 128;
        return keyPermission;
    }

    public final KeyPermission d() {
        Object[] objArr = {this};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        return (KeyPermission) d((int) Thread.currentThread().getId(), objArr, -1415338325, (int) SystemClock.uptimeMillis(), (int) SystemClock.elapsedRealtime(), 1415338326, iFreeMemory);
    }
}
