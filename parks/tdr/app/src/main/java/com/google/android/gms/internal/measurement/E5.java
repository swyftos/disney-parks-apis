package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class E5 implements C5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).b().a();
        a = b2A.f("measurement.collection.event_safelist", true);
        b = b2A.f("measurement.service.store_null_safelist", true);
        c = b2A.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean c() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean zzb() {
        return ((Boolean) b.b()).booleanValue();
    }
}
