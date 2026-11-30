package ob0;

import com.google.crypto.tink.internal.l0;
import java.security.GeneralSecurityException;
import zb0.g0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class j {
    private final g0 a = null;
    private final t b;

    private j(t tVar) {
        this.b = tVar;
    }

    public static j a(t tVar) throws GeneralSecurityException {
        return new j(tVar);
    }

    g0 b() {
        try {
            return c();
        } catch (GeneralSecurityException e) {
            throw new l0("Parsing parameters failed in getProto(). You probably want to call some Tink register function for " + this.b, e);
        }
    }

    g0 c() throws GeneralSecurityException {
        g0 g0Var = this.a;
        if (g0Var != null) {
            return g0Var;
        }
        t tVar = this.b;
        return tVar instanceof com.google.crypto.tink.internal.k ? ((com.google.crypto.tink.internal.k) tVar).b().d() : ((com.google.crypto.tink.internal.g0) com.google.crypto.tink.internal.w.c().o(this.b, com.google.crypto.tink.internal.g0.class)).d();
    }

    public t d() throws GeneralSecurityException {
        t tVar = this.b;
        return tVar != null ? tVar : x.a(b().h());
    }
}
