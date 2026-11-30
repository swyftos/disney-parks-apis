package ac0;

import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.e0;
import java.security.GeneralSecurityException;
import java.util.ArrayList;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public class z implements e0<ob0.w, ob0.w> {
    private static final z a = new z();
    private static final b0<com.google.crypto.tink.internal.j, ob0.w> b = b0.b(new b0.b() { // from class: ac0.y
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return bc0.k.c((com.google.crypto.tink.internal.j) gVar);
        }
    }, com.google.crypto.tink.internal.j.class, ob0.w.class);

    z() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.t.b().d(a);
        com.google.crypto.tink.internal.t.b().c(b);
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.w> a() {
        return ob0.w.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    public Class<ob0.w> b() {
        return ob0.w.class;
    }

    @Override // com.google.crypto.tink.internal.e0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public ob0.w c(com.google.crypto.tink.internal.h hVar, com.google.crypto.tink.internal.l lVar, e0.a<ob0.w> aVar) throws GeneralSecurityException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < hVar.size(); i++) {
            com.google.crypto.tink.internal.h.a aVarA = hVar.a(i);
            if (aVarA.getStatus().equals(ob0.i.b)) {
                arrayList.add(aVar.a(aVarA));
            }
        }
        com.google.crypto.tink.internal.h.a aVarB = hVar.b();
        if (aVarB == null) {
            throw new GeneralSecurityException("No primary set");
        }
        ob0.w wVarA = aVar.a(aVarB);
        if (wVarA != null) {
            return new v(arrayList, wVarA);
        }
        throw new GeneralSecurityException("No primary set");
    }
}
