package hc0;

import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.e0;
import java.security.GeneralSecurityException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes35.dex */
public class z implements e0<vb0.w, vb0.w> {
    private static final z a = new z();
    private static final b0<com.google.crypto.tink.internal.j, vb0.w> b = b0.b(new b0.b() { // from class: hc0.y
        public final Object a(vb0.g gVar) {
            return ic0.k.c((com.google.crypto.tink.internal.j) gVar);
        }
    }, com.google.crypto.tink.internal.j.class, vb0.w.class);

    z() {
    }

    public static void d() throws GeneralSecurityException {
        com.google.crypto.tink.internal.t.b().d(a);
        com.google.crypto.tink.internal.t.b().c(b);
    }

    public Class<vb0.w> a() {
        return vb0.w.class;
    }

    public Class<vb0.w> b() {
        return vb0.w.class;
    }

    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public vb0.w c(com.google.crypto.tink.internal.h hVar, com.google.crypto.tink.internal.l lVar, e0.a<vb0.w> aVar) throws GeneralSecurityException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < hVar.size(); i++) {
            com.google.crypto.tink.internal.h.a aVarA = hVar.a(i);
            if (aVarA.getStatus().equals(vb0.i.b)) {
                arrayList.add((vb0.w) aVar.a(aVarA));
            }
        }
        com.google.crypto.tink.internal.h.a aVarB = hVar.b();
        if (aVarB == null) {
            throw new GeneralSecurityException("No primary set");
        }
        vb0.w wVar = (vb0.w) aVar.a(aVarB);
        if (wVar != null) {
            return new v(arrayList, wVar);
        }
        throw new GeneralSecurityException("No primary set");
    }
}
