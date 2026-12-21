package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class E3 implements InterfaceC2738l4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final E3 f27082a = new E3();

    private E3() {
    }

    public static E3 c() {
        return f27082a;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2738l4
    public final InterfaceC2730k4 a(Class cls) {
        if (!J3.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC2730k4) J3.u(cls.asSubclass(J3.class)).v(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2738l4
    public final boolean b(Class cls) {
        return J3.class.isAssignableFrom(cls);
    }
}
