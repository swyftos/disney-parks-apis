package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class W5 implements V5 {
    public static final F2 a;
    public static final F2 b;
    public static final F2 c;
    public static final F2 d;

    static {
        B2 b2A = new B2(C1003t2.a("com.google.android.gms.measurement")).a();
        a = b2A.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        b = b2A.f("measurement.lifecycle.app_backgrounded_tracking", true);
        c = b2A.f("measurement.lifecycle.app_in_background_parameter", false);
        d = b2A.d("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.V5
    public final boolean zza() {
        return ((Boolean) c.b()).booleanValue();
    }
}
