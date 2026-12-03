package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class C1034x5 implements InterfaceC1027w5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).a();
        a = b2A.f("measurement.client.consent_state_v1", true);
        b = b2A.f("measurement.client.3p_consent_state_v1", true);
        c = b2A.f("measurement.service.consent_state_v1_W36", true);
        d = b2A.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1027w5
    public final long zza() {
        return ((Long) d.b()).longValue();
    }
}
