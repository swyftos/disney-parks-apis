package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class Q5 implements P5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).a();
        a = b2A.f("measurement.client.sessions.check_on_reset_and_enable2", true);
        b = b2A.f("measurement.client.sessions.check_on_startup", true);
        c = b2A.f("measurement.client.sessions.start_session_before_view_screen", true);
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean zza() {
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.P5
    public final boolean zzb() {
        return ((Boolean) a.b()).booleanValue();
    }
}
