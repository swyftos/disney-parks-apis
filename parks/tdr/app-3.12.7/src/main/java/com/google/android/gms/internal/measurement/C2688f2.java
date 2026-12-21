package com.google.android.gms.internal.measurement;

import android.content.Context;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f2, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2688f2 extends C2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f27415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final M2 f27416b;

    C2688f2(Context context, M2 m10) {
        if (context == null) {
            throw new NullPointerException("Null context");
        }
        this.f27415a = context;
        this.f27416b = m10;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    final Context a() {
        return this.f27415a;
    }

    @Override // com.google.android.gms.internal.measurement.C2
    final M2 b() {
        return this.f27416b;
    }

    public final boolean equals(Object obj) {
        M2 m10;
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2) {
            C2 c10 = (C2) obj;
            if (this.f27415a.equals(c10.a()) && ((m10 = this.f27416b) != null ? m10.equals(c10.b()) : c10.b() == null)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f27415a.hashCode() ^ 1000003) * 1000003;
        M2 m10 = this.f27416b;
        return (m10 == null ? 0 : m10.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "FlagsContext{context=" + this.f27415a.toString() + ", hermeticFileOverrides=" + String.valueOf(this.f27416b) + "}";
    }
}
