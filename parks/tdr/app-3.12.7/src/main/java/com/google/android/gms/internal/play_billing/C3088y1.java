package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C3088y1 implements InterfaceC2985d2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final C3088y1 f29280a = new C3088y1();

    private C3088y1() {
    }

    public static C3088y1 c() {
        return f29280a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2985d2
    public final InterfaceC2980c2 a(Class cls) {
        if (!D1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC2980c2) D1.r(cls.asSubclass(D1.class)).l(3, null, null);
        } catch (Exception e10) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e10);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC2985d2
    public final boolean b(Class cls) {
        return D1.class.isAssignableFrom(cls);
    }
}
