package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0899f2 extends C2 {
    private final Context a;
    private final M2 b;

    C0899f2(Context context, M2 m2) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.a = context;
        this.b = m2;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    final Context a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    final M2 b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        M2 m2;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2) {
            C2 c2 = (C2) obj;
            if (this.a.equals(c2.a()) && ((m2 = this.b) != null ? m2.equals(c2.b()) : c2.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.a.hashCode() ^ 1000003) * 1000003;
        M2 m2 = this.b;
        return (m2 == null ? 0 : m2.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "FlagsContext{context=" + this.a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.b) + "}";
    }
}
