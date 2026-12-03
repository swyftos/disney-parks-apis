package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class W1 implements InterfaceC1196d2 {
    private final InterfaceC1196d2[] a;

    W1(InterfaceC1196d2... interfaceC1196d2Arr) {
        this.a = interfaceC1196d2Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1196d2
    public final InterfaceC1191c2 a(Class cls) {
        for (int i = 0; i < 2; i++) {
            InterfaceC1196d2 interfaceC1196d2 = this.a[i];
            if (interfaceC1196d2.b(cls)) {
                return interfaceC1196d2.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1196d2
    public final boolean b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.a[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
