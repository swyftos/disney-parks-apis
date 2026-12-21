package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class L2 extends K2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f27152a;

    L2(Object obj) {
        this.f27152a = obj;
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final Object a() {
        return this.f27152a;
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof L2) {
            return this.f27152a.equals(((L2) obj).f27152a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f27152a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.f27152a + ")";
    }
}
