package com.google.android.gms.internal.play_billing;

import android.os.SystemClock;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.d, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1193d extends r {
    C1193d() {
    }

    @Override // com.google.android.gms.internal.play_billing.r
    public final long a() {
        return SystemClock.elapsedRealtime() * 1000000;
    }
}
