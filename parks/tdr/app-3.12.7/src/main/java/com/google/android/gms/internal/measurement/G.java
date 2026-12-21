package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class G implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final C1 f27119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f27120b;

    public G(C1 c10, String str) {
        this.f27119a = c10;
        this.f27120b = str;
    }

    @Override // com.google.android.gms.internal.measurement.H
    public final C1 a(InterfaceC2769q interfaceC2769q) {
        C1 c1A = this.f27119a.a();
        c1A.e(this.f27120b, interfaceC2769q);
        return c1A;
    }
}
