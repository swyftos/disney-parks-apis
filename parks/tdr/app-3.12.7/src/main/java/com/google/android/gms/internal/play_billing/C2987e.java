package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2987e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r f29090a;

    static {
        r c2982d;
        try {
            SystemClock.elapsedRealtimeNanos();
            c2982d = new C2977c();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            c2982d = new C2982d();
        }
        f29090a = c2982d;
    }

    public static r a() {
        return f29090a;
    }
}
