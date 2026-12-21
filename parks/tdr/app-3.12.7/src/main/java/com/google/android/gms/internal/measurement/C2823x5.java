package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.x5, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class C2823x5 implements InterfaceC2816w5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27709a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27710b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27711c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27712d;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27709a = b2A.f("measurement.client.consent_state_v1", true);
        f27710b = b2A.f("measurement.client.3p_consent_state_v1", true);
        f27711c = b2A.f("measurement.service.consent_state_v1_W36", true);
        f27712d = b2A.d("measurement.service.storage_consent_support_version", 203600L);
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2816w5
    public final long zza() {
        return ((Long) f27712d.b()).longValue();
    }
}
