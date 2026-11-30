package oa0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class e0 {
    private static final com.google.crypto.tink.internal.b0<b0, na0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: oa0.c0
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return e0.b((b0) gVar);
        }
    }, b0.class, na0.a.class);
    private static final com.google.crypto.tink.internal.p.a<f0> b = new com.google.crypto.tink.internal.p.a() { // from class: oa0.d0
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return e0.c((f0) tVar, num);
        }
    };
    private static final na0.h<na0.a> c = com.google.crypto.tink.internal.i.e(d(), na0.a.class, ya0.e0.c.SYMMETRIC, ya0.x.V());

    /* JADX INFO: Access modifiers changed from: private */
    public static na0.a b(b0 b0Var) throws GeneralSecurityException {
        return pa0.w.f() ? pa0.w.d(b0Var) : bb0.i.c(b0Var);
    }

    static b0 c(f0 f0Var, Integer num) throws GeneralSecurityException {
        return b0.c(f0Var.c(), cb0.b.b(32), num);
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    private static Map<String, na0.t> e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", f0.b(f0.a.b));
        map.put("CHACHA20_POLY1305_RAW", f0.b(f0.a.d));
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        pa0.b0.g();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.p.f().b(b, f0.class);
        com.google.crypto.tink.internal.s.b().d(e());
        com.google.crypto.tink.internal.e.d().g(c, z);
    }
}
