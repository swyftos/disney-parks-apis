package M4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class P9 implements InterfaceC0492x9 {
    private p008d6.b a;
    private final p008d6.b b;
    private final AbstractC0514z9 c;

    public P9(Context context, AbstractC0514z9 abstractC0514z9) {
        this.c = abstractC0514z9;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.g;
        i4.t.f(context);
        final g4.i iVarG = i4.t.c().g(aVar);
        if (aVar.a().contains(g4.c.b("json"))) {
            this.a = new F5.t(new p008d6.b() { // from class: M4.M9
                @Override // p008d6.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, g4.c.b("json"), new g4.g() { // from class: M4.O9
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.b = new F5.t(new p008d6.b() { // from class: M4.N9
            @Override // p008d6.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, g4.c.b("proto"), new g4.g() { // from class: M4.L9
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static g4.d b(AbstractC0514z9 abstractC0514z9, InterfaceC0481w9 interfaceC0481w9) {
        int iA = abstractC0514z9.a();
        return interfaceC0481w9.zza() != 0 ? g4.d.e(interfaceC0481w9.f(iA, false)) : g4.d.g(interfaceC0481w9.f(iA, false));
    }

    @Override // M4.InterfaceC0492x9
    public final void a(InterfaceC0481w9 interfaceC0481w9) {
        if (this.c.a() != 0) {
            ((g4.h) this.b.get()).a(b(this.c, interfaceC0481w9));
            return;
        }
        p008d6.b bVar = this.a;
        if (bVar != null) {
            ((g4.h) bVar.get()).a(b(this.c, interfaceC0481w9));
        }
    }
}
