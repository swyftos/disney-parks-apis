package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class p6 implements o6 {
    public static final F2 a;
    public static final F2 b;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).b().a();
        a = b2A.f("measurement.collection.enable_session_stitching_token.client.dev", false);
        b = b2A.f("measurement.collection.enable_session_stitching_token.service", false);
    }

    @Override // com.google.android.gms.internal.measurement.o6
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.o6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.o6
    public final boolean zzb() {
        return ((Boolean) a.b()).booleanValue();
    }
}
