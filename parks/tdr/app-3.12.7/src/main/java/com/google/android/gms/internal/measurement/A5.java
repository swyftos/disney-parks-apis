package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class A5 implements InterfaceC2837z5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f26990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f26991b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f26992c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f26993d;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).b().a();
        f26990a = b2A.f("measurement.enhanced_campaign.client", true);
        f26991b = b2A.f("measurement.enhanced_campaign.service", true);
        f26992c = b2A.f("measurement.enhanced_campaign.srsltid.client", true);
        f26993d = b2A.f("measurement.enhanced_campaign.srsltid.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2837z5
    public final boolean c() {
        return ((Boolean) f26991b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2837z5
    public final boolean d() {
        return ((Boolean) f26992c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2837z5
    public final boolean e() {
        return ((Boolean) f26993d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2837z5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2837z5
    public final boolean zzb() {
        return ((Boolean) f26990a.b()).booleanValue();
    }
}
