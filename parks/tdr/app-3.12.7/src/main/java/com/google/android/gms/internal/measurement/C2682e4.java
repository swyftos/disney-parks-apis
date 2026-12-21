package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2682e4 implements InterfaceC2738l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2738l4[] f27407a;

    C2682e4(InterfaceC2738l4... interfaceC2738l4Arr) {
        this.f27407a = interfaceC2738l4Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2738l4
    public final InterfaceC2730k4 a(Class cls) {
        InterfaceC2738l4[] interfaceC2738l4Arr = this.f27407a;
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC2738l4 interfaceC2738l4 = interfaceC2738l4Arr[i10];
            if (interfaceC2738l4.b(cls)) {
                return interfaceC2738l4.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2738l4
    public final boolean b(Class cls) {
        InterfaceC2738l4[] interfaceC2738l4Arr = this.f27407a;
        for (int i10 = 0; i10 < 2; i10++) {
            if (interfaceC2738l4Arr[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
