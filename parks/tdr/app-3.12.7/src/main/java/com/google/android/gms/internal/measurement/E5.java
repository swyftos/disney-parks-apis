package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class E5 implements C5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27083a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27084b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27085c;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).b().a();
        f27083a = b2A.f("measurement.collection.event_safelist", true);
        f27084b = b2A.f("measurement.service.store_null_safelist", true);
        f27085c = b2A.f("measurement.service.store_safelist", true);
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean c() {
        return ((Boolean) f27085c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.C5
    public final boolean zzb() {
        return ((Boolean) f27084b.b()).booleanValue();
    }
}
