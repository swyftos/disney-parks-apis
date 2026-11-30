package wb0;

import com.google.crypto.tink.internal.a0;
import com.google.crypto.tink.internal.e0;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class h implements e0<g, g> {
    private static final h a = new h();

    private static class b implements g {
        private final a0<g> a;
        private final g b;

        private b(a0<g> a0Var, g gVar) {
            this.a = a0Var;
            this.b = gVar;
        }
    }

    private h() {
    }

    private static dc0.a d(ob0.g gVar) throws GeneralSecurityException {
        if (gVar instanceof p) {
            return ((p) gVar).b();
        }
        if (gVar instanceof com.google.crypto.tink.internal.j) {
            return ((com.google.crypto.tink.internal.j) gVar).d();
        }
        throw new GeneralSecurityException("Cannot get output prefix for key of class " + gVar.getClass().getName() + " with parameters " + gVar.a());
    }

    static void e() throws GeneralSecurityException {
        com.google.crypto.tink.internal.t.b().d(a);
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<g> a() {
        return g.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<g> b() {
        return g.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public g c(com.google.crypto.tink.internal.h hVar, com.google.crypto.tink.internal.l lVar, e0.a<g> aVar) throws GeneralSecurityException {
        com.google.crypto.tink.internal.h.a aVarB = hVar.b();
        if (aVarB == null) {
            throw new GeneralSecurityException("no primary in primitive set");
        }
        a0.b bVar = new a0.b();
        for (int i = 0; i < hVar.size(); i++) {
            com.google.crypto.tink.internal.h.a aVarA = hVar.a(i);
            if (aVarA.getStatus().equals(ob0.i.b)) {
                bVar.b(d(aVarA.getKey()), aVar.a(aVarA));
            }
        }
        return new b(bVar.a(), aVar.a(aVarB));
    }
}
