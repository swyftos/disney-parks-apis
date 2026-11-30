package wb0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public final class e0 {
    private static final com.google.crypto.tink.internal.b0<b0, vb0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: wb0.c0
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(vb0.g gVar) {
            return e0.b((b0) gVar);
        }
    }, b0.class, vb0.a.class);
    private static final com.google.crypto.tink.internal.p.a<f0> b = new com.google.crypto.tink.internal.p.a() { // from class: wb0.d0
        @Override // com.google.crypto.tink.internal.p.a
        public final vb0.g a(vb0.t tVar, Integer num) {
            return e0.c((f0) tVar, num);
        }
    };
    private static final vb0.h<vb0.a> c = com.google.crypto.tink.internal.i.e(d(), vb0.a.class, gc0.e0.c.SYMMETRIC, gc0.x.V());

    /* JADX INFO: Access modifiers changed from: private */
    public static vb0.a b(b0 b0Var) throws GeneralSecurityException {
        return xb0.w.f() ? xb0.w.d(b0Var) : jc0.i.c(b0Var);
    }

    static b0 c(f0 f0Var, Integer num) throws GeneralSecurityException {
        return b0.c(f0Var.c(), kc0.b.b(32), num);
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    private static Map<String, vb0.t> e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", f0.b(f0.a.b));
        map.put("CHACHA20_POLY1305_RAW", f0.b(f0.a.d));
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0030b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        xb0.b0.g();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.p.f().b(b, f0.class);
        com.google.crypto.tink.internal.s.b().d(e());
        com.google.crypto.tink.internal.e.d().g(c, z);
    }
}
