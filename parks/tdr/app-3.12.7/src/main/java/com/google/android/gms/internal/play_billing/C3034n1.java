package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.n1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3034n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f29165a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f29166b;

    C3034n1(Object obj, int i10) {
        this.f29165a = obj;
        this.f29166b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C3034n1)) {
            return false;
        }
        C3034n1 c3034n1 = (C3034n1) obj;
        return this.f29165a == c3034n1.f29165a && this.f29166b == c3034n1.f29166b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f29165a) * 65535) + this.f29166b;
    }
}
