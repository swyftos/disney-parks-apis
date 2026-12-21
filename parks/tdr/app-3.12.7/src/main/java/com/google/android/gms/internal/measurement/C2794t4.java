package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2794t4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2787s4 f27626a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2787s4 f27627b;

    static {
        C2787s4 c2787s4;
        try {
            c2787s4 = (C2787s4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c2787s4 = null;
        }
        f27626a = c2787s4;
        f27627b = new C2787s4();
    }

    static C2787s4 a() {
        return f27626a;
    }

    static C2787s4 b() {
        return f27627b;
    }
}
