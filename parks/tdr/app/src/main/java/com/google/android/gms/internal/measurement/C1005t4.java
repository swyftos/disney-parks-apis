package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.t4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1005t4 {
    private static final C0998s4 a;
    private static final C0998s4 b;

    static {
        C0998s4 c0998s4;
        try {
            c0998s4 = (C0998s4) Class.forName("com.google.protobuf.NewInstanceSchemaFull").getDeclaredConstructor(new Class[0]).newInstance(new Object[0]);
        } catch (Exception unused) {
            c0998s4 = null;
        }
        a = c0998s4;
        b = new C0998s4();
    }

    static C0998s4 a() {
        return a;
    }

    static C0998s4 b() {
        return b;
    }
}
