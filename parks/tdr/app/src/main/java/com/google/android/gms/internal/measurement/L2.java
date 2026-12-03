package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class L2 extends K2 {
    private final Object a;

    L2(Object obj) {
        this.a = obj;
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final Object a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.K2
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof L2) {
            return this.a.equals(((L2) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.a + ")";
    }
}
