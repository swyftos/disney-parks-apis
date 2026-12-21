package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.c6, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2668c6 implements InterfaceC2660b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27393b;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27392a = b2A.f("measurement.module.pixie.ees", true);
        f27393b = b2A.f("measurement.module.pixie.fix_array", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2660b6
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2660b6
    public final boolean zzb() {
        return ((Boolean) f27393b.b()).booleanValue();
    }
}
