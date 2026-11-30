package pb0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class o1 {
    private static final com.google.crypto.tink.internal.p.a<p1> a = new com.google.crypto.tink.internal.p.a() { // from class: pb0.m1
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return o1.b((p1) tVar, num);
        }
    };
    private static final com.google.crypto.tink.internal.b0<l1, ob0.a> b = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: pb0.n1
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return qb0.m0.c((l1) gVar);
        }
    }, l1.class, ob0.a.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static l1 b(p1 p1Var, Integer num) throws GeneralSecurityException {
        return l1.c(p1Var, dc0.b.b(32), num);
    }

    private static Map<String, ob0.t> c() {
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", k1.i);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", k1.j);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", k1.k);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", k1.l);
        return Collections.unmodifiableMap(map);
    }

    public static void d(boolean z) throws GeneralSecurityException {
        qb0.r0.g();
        com.google.crypto.tink.internal.s.b().d(c());
        com.google.crypto.tink.internal.t.b().c(b);
        com.google.crypto.tink.internal.p.f().b(a, p1.class);
    }
}
