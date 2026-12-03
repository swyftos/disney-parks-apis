package N4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.mlkit:vision-common@@17.3.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class D5 implements InterfaceC0633q5 {
    private p008d6.b a;
    private final p008d6.b b;
    private final AbstractC0646s5 c;

    public D5(Context context, AbstractC0646s5 abstractC0646s5) {
        this.c = abstractC0646s5;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.g;
        i4.t.f(context);
        final g4.i iVarG = i4.t.c().g(aVar);
        if (aVar.a().contains(g4.c.b("json"))) {
            this.a = new F5.t(new p008d6.b() { // from class: N4.A5
                @Override // p008d6.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, g4.c.b("json"), new g4.g() { // from class: N4.C5
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.b = new F5.t(new p008d6.b() { // from class: N4.B5
            @Override // p008d6.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, g4.c.b("proto"), new g4.g() { // from class: N4.z5
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static g4.d b(AbstractC0646s5 abstractC0646s5, InterfaceC0626p5 interfaceC0626p5) {
        return g4.d.g(interfaceC0626p5.f(abstractC0646s5.a(), false));
    }

    @Override // N4.InterfaceC0633q5
    public final void a(InterfaceC0626p5 interfaceC0626p5) {
        if (this.c.a() != 0) {
            ((g4.h) this.b.get()).a(b(this.c, interfaceC0626p5));
            return;
        }
        p008d6.b bVar = this.a;
        if (bVar != null) {
            ((g4.h) bVar.get()).a(b(this.c, interfaceC0626p5));
        }
    }
}
