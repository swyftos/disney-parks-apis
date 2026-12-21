package com.google.android.gms.internal.measurement;

/* JADX INFO: renamed from: com.google.android.gms.internal.measurement.f4, reason: case insensitive filesystem */
/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.1.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
final class C2690f4 implements InterfaceC2836z4 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final InterfaceC2738l4 f27418b = new C2674d4();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InterfaceC2738l4 f27419a;

    public C2690f4() {
        InterfaceC2738l4 interfaceC2738l4;
        E3 e3C = E3.c();
        try {
            interfaceC2738l4 = (InterfaceC2738l4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            interfaceC2738l4 = f27418b;
        }
        C2682e4 c2682e4 = new C2682e4(e3C, interfaceC2738l4);
        Q3.f(c2682e4, "messageInfoFactory");
        this.f27419a = c2682e4;
    }

    private static boolean b(InterfaceC2730k4 interfaceC2730k4) {
        return interfaceC2730k4.c() == 1;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC2836z4
    public final InterfaceC2829y4 a(Class cls) {
        A4.g(cls);
        InterfaceC2730k4 interfaceC2730k4A = this.f27419a.a(cls);
        if (interfaceC2730k4A.zzb()) {
            return J3.class.isAssignableFrom(cls) ? C2780r4.j(A4.b(), C2828y3.b(), interfaceC2730k4A.zza()) : C2780r4.j(A4.b0(), C2828y3.a(), interfaceC2730k4A.zza());
        }
        if (J3.class.isAssignableFrom(cls)) {
            return b(interfaceC2730k4A) ? C2774q4.F(cls, interfaceC2730k4A, C2794t4.b(), AbstractC2650a4.d(), A4.b(), C2828y3.b(), C2722j4.b()) : C2774q4.F(cls, interfaceC2730k4A, C2794t4.b(), AbstractC2650a4.d(), A4.b(), null, C2722j4.b());
        }
        return b(interfaceC2730k4A) ? C2774q4.F(cls, interfaceC2730k4A, C2794t4.a(), AbstractC2650a4.c(), A4.b0(), C2828y3.a(), C2722j4.a()) : C2774q4.F(cls, interfaceC2730k4A, C2794t4.a(), AbstractC2650a4.c(), A4.a(), null, C2722j4.a());
    }
}
