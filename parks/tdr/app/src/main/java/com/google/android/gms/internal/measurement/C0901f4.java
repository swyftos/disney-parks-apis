package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
final class C0901f4 implements InterfaceC1047z4 {
    private static final InterfaceC0949l4 b = new C0885d4();
    private final InterfaceC0949l4 a;

    public C0901f4() {
        InterfaceC0949l4 interfaceC0949l4;
        E3 e3C = E3.c();
        try {
            interfaceC0949l4 = (InterfaceC0949l4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            interfaceC0949l4 = b;
        }
        C0893e4 c0893e4 = new C0893e4(e3C, interfaceC0949l4);
        Q3.f(c0893e4, "messageInfoFactory");
        this.a = c0893e4;
    }

    private static boolean b(InterfaceC0941k4 interfaceC0941k4) {
        return interfaceC0941k4.c() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC1047z4
    public final InterfaceC1040y4 a(Class cls) {
        A4.g(cls);
        InterfaceC0941k4 interfaceC0941k4A = this.a.a(cls);
        if (interfaceC0941k4A.zzb()) {
            return J3.class.isAssignableFrom(cls) ? C0991r4.j(A4.b(), C1039y3.b(), interfaceC0941k4A.zza()) : C0991r4.j(A4.b0(), C1039y3.a(), interfaceC0941k4A.zza());
        }
        if (J3.class.isAssignableFrom(cls)) {
            return b(interfaceC0941k4A) ? C0985q4.F(cls, interfaceC0941k4A, C1005t4.b(), AbstractC0861a4.d(), A4.b(), C1039y3.b(), C0933j4.b()) : C0985q4.F(cls, interfaceC0941k4A, C1005t4.b(), AbstractC0861a4.d(), A4.b(), null, C0933j4.b());
        }
        return b(interfaceC0941k4A) ? C0985q4.F(cls, interfaceC0941k4A, C1005t4.a(), AbstractC0861a4.c(), A4.b0(), C1039y3.a(), C0933j4.a()) : C0985q4.F(cls, interfaceC0941k4A, C1005t4.a(), AbstractC0861a4.c(), A4.a(), null, C0933j4.a());
    }
}
