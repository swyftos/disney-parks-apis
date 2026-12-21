package K4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.mlkit:common@@18.11.0 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class S implements F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p007a6.b f4521a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p007a6.b f4522b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final I f4523c;

    public S(Context context, I i10) {
        this.f4523c = i10;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f26126g;
        p097h4.t.f(context);
        final p071f4.i iVarG = p097h4.t.c().g(aVar);
        if (aVar.a().contains(p071f4.c.b("json"))) {
            this.f4521a = new C5.t(new p007a6.b() { // from class: K4.O
                @Override // p007a6.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, p071f4.c.b("json"), new p071f4.g() { // from class: K4.Q
                        @Override // p071f4.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f4522b = new C5.t(new p007a6.b() { // from class: K4.P
            @Override // p007a6.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, p071f4.c.b("proto"), new p071f4.g() { // from class: K4.N
                    @Override // p071f4.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }
}
