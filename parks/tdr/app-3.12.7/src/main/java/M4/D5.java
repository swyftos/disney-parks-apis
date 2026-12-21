package M4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class D5 implements InterfaceC1592q5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p007a6.b f7680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p007a6.b f7681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1605s5 f7682c;

    public D5(Context context, AbstractC1605s5 abstractC1605s5) {
        this.f7682c = abstractC1605s5;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f26126g;
        p097h4.t.f(context);
        final p071f4.i iVarG = p097h4.t.c().g(aVar);
        if (aVar.a().contains(p071f4.c.b("json"))) {
            this.f7680a = new C5.t(new p007a6.b() { // from class: M4.A5
                @Override // p007a6.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, p071f4.c.b("json"), new p071f4.g() { // from class: M4.C5
                        @Override // p071f4.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f7681b = new C5.t(new p007a6.b() { // from class: M4.B5
            @Override // p007a6.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, p071f4.c.b("proto"), new p071f4.g() { // from class: M4.z5
                    @Override // p071f4.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static p071f4.d b(AbstractC1605s5 abstractC1605s5, InterfaceC1585p5 interfaceC1585p5) {
        return p071f4.d.g(interfaceC1585p5.d(abstractC1605s5.a(), false));
    }

    @Override // M4.InterfaceC1592q5
    public final void a(InterfaceC1585p5 interfaceC1585p5) {
        if (this.f7682c.a() != 0) {
            ((p071f4.h) this.f7681b.get()).b(b(this.f7682c, interfaceC1585p5));
            return;
        }
        p007a6.b bVar = this.f7680a;
        if (bVar != null) {
            ((p071f4.h) bVar.get()).b(b(this.f7682c, interfaceC1585p5));
        }
    }
}
