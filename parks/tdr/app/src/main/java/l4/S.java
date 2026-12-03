package L4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes2.dex */
public final class S implements F {
    private p008d6.b a;
    private final p008d6.b b;
    private final I c;

    public S(Context context, I i) {
        this.c = i;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.g;
        i4.t.f(context);
        final g4.i iVarG = i4.t.c().g(aVar);
        if (aVar.a().contains(g4.c.b("json"))) {
            this.a = new F5.t(new p008d6.b() { // from class: L4.O
                @Override // p008d6.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, g4.c.b("json"), new g4.g() { // from class: L4.Q
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.b = new F5.t(new p008d6.b() { // from class: L4.P
            @Override // p008d6.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, g4.c.b("proto"), new g4.g() { // from class: L4.N
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
