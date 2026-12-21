package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2722j4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C2714i4 f27487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final C2714i4 f27488b;

    static {
        C2714i4 c2714i4;
        try {
            c2714i4 = (C2714i4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c2714i4 = null;
        }
        f27487a = c2714i4;
        f27488b = new C2714i4();
    }

    static C2714i4 a() {
        return f27487a;
    }

    static C2714i4 b() {
        return f27488b;
    }
}
