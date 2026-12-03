package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class G implements H {
    private final C1 a;
    private final String b;

    public G(C1 c1, String str) {
        this.a = c1;
        this.b = str;
    }

    @Override // com.google.android.gms.internal.measurement.H
    public final C1 a(InterfaceC0980q interfaceC0980q) {
        C1 c1A = this.a.a();
        c1A.e(this.b, interfaceC0980q);
        return c1A;
    }
}
