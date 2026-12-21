package L4;

import android.content.Context;

/* JADX INFO: compiled from: com.google.android.gms:play-services-mlkit-barcode-scanning@@18.3.1 */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes2.dex */
public final class P9 implements InterfaceC1390x9 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private p007a6.b f5695a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final p007a6.b f5696b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AbstractC1412z9 f5697c;

    public P9(Context context, AbstractC1412z9 abstractC1412z9) {
        this.f5697c = abstractC1412z9;
        com.google.android.datatransport.cct.a aVar = com.google.android.datatransport.cct.a.f26126g;
        p097h4.t.f(context);
        final p071f4.i iVarG = p097h4.t.c().g(aVar);
        if (aVar.a().contains(p071f4.c.b("json"))) {
            this.f5695a = new C5.t(new p007a6.b() { // from class: L4.M9
                @Override // p007a6.b
                public final Object get() {
                    return iVarG.a("FIREBASE_ML_SDK", byte[].class, p071f4.c.b("json"), new p071f4.g() { // from class: L4.O9
                        @Override // p071f4.g
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.f5696b = new C5.t(new p007a6.b() { // from class: L4.N9
            @Override // p007a6.b
            public final Object get() {
                return iVarG.a("FIREBASE_ML_SDK", byte[].class, p071f4.c.b("proto"), new p071f4.g() { // from class: L4.L9
                    @Override // p071f4.g
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    static p071f4.d b(AbstractC1412z9 abstractC1412z9, InterfaceC1379w9 interfaceC1379w9) {
        int iA = abstractC1412z9.a();
        return interfaceC1379w9.zza() != 0 ? p071f4.d.e(interfaceC1379w9.e(iA, false)) : p071f4.d.g(interfaceC1379w9.e(iA, false));
    }

    @Override // L4.InterfaceC1390x9
    public final void a(InterfaceC1379w9 interfaceC1379w9) {
        if (this.f5697c.a() != 0) {
            ((p071f4.h) this.f5696b.get()).b(b(this.f5697c, interfaceC1379w9));
            return;
        }
        p007a6.b bVar = this.f5695a;
        if (bVar != null) {
            ((p071f4.h) bVar.get()).b(b(this.f5697c, interfaceC1379w9));
        }
    }
}
