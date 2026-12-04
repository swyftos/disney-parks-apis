package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class E3 implements InterfaceC0949l4 {
    private static final E3 a = new E3();

    private E3() {
    }

    public static E3 c() {
        return a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0949l4
    public final InterfaceC0941k4 a(Class cls) {
        if (!J3.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC0941k4) J3.u(cls.asSubclass(J3.class)).v(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC0949l4
    public final boolean b(Class cls) {
        return J3.class.isAssignableFrom(cls);
    }
}
