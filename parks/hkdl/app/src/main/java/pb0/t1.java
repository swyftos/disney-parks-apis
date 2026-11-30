package pb0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class t1 {
    private static final com.google.crypto.tink.internal.b0<q1, ob0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: pb0.r1
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return t1.b((q1) gVar);
        }
    }, q1.class, ob0.a.class);
    private static final ob0.h<ob0.a> b = com.google.crypto.tink.internal.i.e(d(), ob0.a.class, zb0.e0.c.SYMMETRIC, zb0.t0.W());
    private static final com.google.crypto.tink.internal.q.a<u1> c = new i();
    private static final com.google.crypto.tink.internal.p.a<u1> d = new com.google.crypto.tink.internal.p.a() { // from class: pb0.s1
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return t1.c((u1) tVar, num);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static ob0.a b(q1 q1Var) throws GeneralSecurityException {
        return qb0.s0.e() ? qb0.s0.c(q1Var) : cc0.a0.c(q1Var);
    }

    static q1 c(u1 u1Var, Integer num) throws GeneralSecurityException {
        return q1.c(u1Var.c(), dc0.b.b(32), num);
    }

    static String d() {
        return "type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key";
    }

    private static Map<String, ob0.t> e() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("XCHACHA20_POLY1305", u1.b(u1.a.b));
        map.put("XCHACHA20_POLY1305_RAW", u1.b(u1.a.d));
        return Collections.unmodifiableMap(map);
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering XChaCha20Poly1305 is not supported in FIPS mode");
        }
        qb0.x0.g();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.s.b().d(e());
        com.google.crypto.tink.internal.p.f().b(d, u1.class);
        com.google.crypto.tink.internal.q.b().a(c, u1.class);
        com.google.crypto.tink.internal.e.d().g(b, z);
    }
}
