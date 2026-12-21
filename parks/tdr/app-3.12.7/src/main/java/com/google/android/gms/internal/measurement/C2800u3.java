package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.u3, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2800u3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f27638b;

    C2800u3(Object obj, int i10) {
        this.f27637a = obj;
        this.f27638b = i10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2800u3)) {
            return false;
        }
        C2800u3 c2800u3 = (C2800u3) obj;
        return this.f27637a == c2800u3.f27637a && this.f27638b == c2800u3.f27638b;
    }

    public final int hashCode() {
        return (System.identityHashCode(this.f27637a) * 65535) + this.f27638b;
    }
}
