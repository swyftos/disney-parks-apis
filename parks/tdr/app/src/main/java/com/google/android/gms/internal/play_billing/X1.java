package com.google.android.gms.internal.play_billing;

/* JADX INFO: compiled from: com.android.billingclient:billing@@8.0.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class X1 implements InterfaceC1261q2 {
    private static final InterfaceC1196d2 b = new V1();
    private final InterfaceC1196d2 a;

    public X1() {
        C1299y1 c1299y1C = C1299y1.c();
        int i = C1241m2.d;
        W1 w1 = new W1(c1299y1C, b);
        byte[] bArr = J1.b;
        this.a = w1;
    }

    @Override // com.google.android.gms.internal.play_billing.InterfaceC1261q2
    public final InterfaceC1256p2 a(Class cls) {
        int i = C1265r2.b;
        if (!D1.class.isAssignableFrom(cls)) {
            int i2 = C1241m2.d;
        }
        InterfaceC1191c2 interfaceC1191c2A = this.a.a(cls);
        if (interfaceC1191c2A.zzb()) {
            int i3 = C1241m2.d;
            return C1226j2.j(C1265r2.r(), C1264r1.a(), interfaceC1191c2A.zza());
        }
        int i4 = C1241m2.d;
        return C1221i2.A(cls, interfaceC1191c2A, C1236l2.a(), S1.a(), C1265r2.r(), interfaceC1191c2A.c() + (-1) != 1 ? C1264r1.a() : null, C1186b2.a());
    }
}
