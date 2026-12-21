package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class W5 implements V5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final F2 f27307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final F2 f27308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final F2 f27309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final F2 f27310d;

    static {
        B2 b2A = new B2(C2792t2.a("com.google.android.gms.measurement")).a();
        f27307a = b2A.d("measurement.id.lifecycle.app_in_background_parameter", 0L);
        f27308b = b2A.f("measurement.lifecycle.app_backgrounded_tracking", true);
        f27309c = b2A.f("measurement.lifecycle.app_in_background_parameter", false);
        f27310d = b2A.d("measurement.id.lifecycle.app_backgrounded_tracking", 0L);
    }

    @Override // com.google.android.gms.internal.measurement.V5
    public final boolean zza() {
        return ((Boolean) f27309c.b()).booleanValue();
    }
}
