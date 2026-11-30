package za0;

import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.e0;
import java.security.GeneralSecurityException;
import java.util.ArrayList;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public class z implements e0<na0.w, na0.w> {
    private static final z a = new z();
    private static final b0<com.google.crypto.tink.internal.j, na0.w> b = b0.b(new b0.b() { // from class: za0.y
        public final Object a(na0.g gVar) {
            return ab0.k.c((com.google.crypto.tink.internal.j) gVar);
        }
    }, com.google.crypto.tink.internal.j.class, na0.w.class);

    z() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.t.b().d(a);
        com.google.crypto.tink.internal.t.b().c(b);
    }

    public Class<na0.w> a() {
        return na0.w.class;
    }

    public Class<na0.w> b() {
        return na0.w.class;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public na0.w c(com.google.crypto.tink.internal.h hVar, com.google.crypto.tink.internal.l lVar, e0.a<na0.w> aVar) throws GeneralSecurityException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < hVar.size(); i++) {
            com.google.crypto.tink.internal.h.a aVarA = hVar.a(i);
            if (aVarA.getStatus().equals(na0.i.b)) {
                arrayList.add((na0.w) aVar.a(aVarA));
            }
        }
        com.google.crypto.tink.internal.h.a aVarB = hVar.b();
        if (aVarB == null) {
            throw new GeneralSecurityException("No primary set");
        }
        na0.w wVar = (na0.w) aVar.a(aVarB);
        if (wVar != null) {
            return new v(arrayList, wVar);
        }
        throw new GeneralSecurityException("No primary set");
    }
}
