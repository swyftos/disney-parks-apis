package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class A5 implements InterfaceC1048z5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).b().a();
        a = b2A.f("measurement.enhanced_campaign.client", true);
        b = b2A.f("measurement.enhanced_campaign.service", true);
        c = b2A.f("measurement.enhanced_campaign.srsltid.client", true);
        d = b2A.f("measurement.enhanced_campaign.srsltid.service", true);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048z5
    public final boolean c() {
        return ((Boolean) b.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048z5
    public final boolean d() {
        return ((Boolean) c.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048z5
    public final boolean e() {
        return ((Boolean) d.b()).booleanValue();
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048z5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1048z5
    public final boolean zzb() {
        return ((Boolean) a.b()).booleanValue();
    }
}
