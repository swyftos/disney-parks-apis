package com.google.android.gms.internal.play_billing;

/* JADX INFO: renamed from: com.google.android.gms.internal.play_billing.y1, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C1299y1 implements InterfaceC1196d2 {
    private static final C1299y1 a = new C1299y1();

    private C1299y1() {
    }

    public static C1299y1 c() {
        return a;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1196d2
    public final InterfaceC1191c2 a(Class cls) {
        if (!D1.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (InterfaceC1191c2) D1.r(cls.asSubclass(D1.class)).l(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1196d2
    public final boolean b(Class cls) {
        return D1.class.isAssignableFrom(cls);
    }
}
