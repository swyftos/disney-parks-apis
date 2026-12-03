package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1198e {
    private static final r a;

    static {
        r c1193d;
        try {
            SystemClock.elapsedRealtimeNanos();
            c1193d = new C1188c();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c1193d = new C1193d();
        }
        a = c1193d;
    }

    public static r a() {
        return a;
    }
}
