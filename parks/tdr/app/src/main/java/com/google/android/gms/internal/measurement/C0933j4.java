package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.j4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0933j4 {
    private static final C0925i4 a;
    private static final C0925i4 b;

    static {
        C0925i4 c0925i4;
        try {
            c0925i4 = (C0925i4) Class.forName("com.google.protobuf.MapFieldSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c0925i4 = null;
        }
        a = c0925i4;
        b = new C0925i4();
    }

    static C0925i4 a() {
        return a;
    }

    static C0925i4 b() {
        return b;
    }
}
