package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class W1 implements InterfaceC2985d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2985d2[] f28902a;

    W1(InterfaceC2985d2... interfaceC2985d2Arr) {
        this.f28902a = interfaceC2985d2Arr;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2985d2
    public final InterfaceC2980c2 a(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            InterfaceC2985d2 interfaceC2985d2 = this.f28902a[i10];
            if (interfaceC2985d2.b(cls)) {
                return interfaceC2985d2.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2985d2
    public final boolean b(Class cls) {
        for (int i10 = 0; i10 < 2; i10++) {
            if (this.f28902a[i10].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
