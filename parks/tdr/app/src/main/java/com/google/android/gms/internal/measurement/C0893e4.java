package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.e4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0893e4 implements InterfaceC0949l4 {
    private final InterfaceC0949l4[] a;

    C0893e4(InterfaceC0949l4... interfaceC0949l4Arr) {
        this.a = interfaceC0949l4Arr;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0949l4
    public final InterfaceC0941k4 a(Class cls) {
        InterfaceC0949l4[] interfaceC0949l4Arr = this.a;
        for (int i = 0; i < 2; i++) {
            InterfaceC0949l4 interfaceC0949l4 = interfaceC0949l4Arr[i];
            if (interfaceC0949l4.b(cls)) {
                return interfaceC0949l4.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0949l4
    public final boolean b(Class cls) {
        InterfaceC0949l4[] interfaceC0949l4Arr = this.a;
        for (int i = 0; i < 2; i++) {
            if (interfaceC0949l4Arr[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
