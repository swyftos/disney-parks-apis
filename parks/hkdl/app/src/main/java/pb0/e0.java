package pb0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e0 {
    private static final com.google.crypto.tink.internal.b0<b0, ob0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: pb0.c0
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return e0.b((b0) gVar);
        }
    }, b0.class, ob0.a.class);
    private static final com.google.crypto.tink.internal.p.a<f0> b = new com.google.crypto.tink.internal.p.a() { // from class: pb0.d0
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return e0.c((f0) tVar, num);
        }
    };
    private static final ob0.h<ob0.a> c = com.google.crypto.tink.internal.i.e(d(), ob0.a.class, zb0.e0.c.SYMMETRIC, zb0.x.W());

    /* JADX INFO: Access modifiers changed from: private */
    public static ob0.a b(b0 b0Var) throws GeneralSecurityException {
        return qb0.w.f() ? qb0.w.d(b0Var) : cc0.i.c(b0Var);
    }

    static b0 c(f0 f0Var, Integer num) throws GeneralSecurityException {
        return b0.c(f0Var.c(), dc0.b.b(32), num);
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key";
    }

    private static Map<String, ob0.t> e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("CHACHA20_POLY1305", f0.b(f0.a.b));
        map.put("CHACHA20_POLY1305_RAW", f0.b(f0.a.d));
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering ChaCha20Poly1305 is not supported in FIPS mode");
        }
        qb0.b0.g();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.p.f().b(b, f0.class);
        com.google.crypto.tink.internal.s.b().d(e());
        com.google.crypto.tink.internal.e.d().g(c, z);
    }
}
