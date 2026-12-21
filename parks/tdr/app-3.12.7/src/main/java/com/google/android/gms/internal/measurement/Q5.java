package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class Q5 implements P5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27262c;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27260a = b2A.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        f27261b = b2A.f("measurement.client.sessions.check_on_startup", true);
        f27262c = b2A.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean zzb() {
        return ((Boolean) f27260a.b()).booleanValue();
    }
}
