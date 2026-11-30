package oa0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class o1 {
    private static final com.google.crypto.tink.internal.p.a<p1> a = new com.google.crypto.tink.internal.p.a() { // from class: oa0.m1
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return o1.b((p1) tVar, num);
        }
    };
    private static final com.google.crypto.tink.internal.b0<l1, na0.a> b = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: oa0.n1
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return pa0.m0.c((l1) gVar);
        }
    }, l1.class, na0.a.class);

    /* JADX INFO: Access modifiers changed from: private */
    public static l1 b(p1 p1Var, Integer num) throws GeneralSecurityException {
        return l1.c(p1Var, cb0.b.b(32), num);
    }

    private static Map<String, na0.t> c() {
        HashMap map = new HashMap();
        map.put("XAES_256_GCM_192_BIT_NONCE", k1.i);
        map.put("XAES_256_GCM_192_BIT_NONCE_NO_PREFIX", k1.j);
        map.put("XAES_256_GCM_160_BIT_NONCE_NO_PREFIX", k1.k);
        map.put("X_AES_GCM_8_BYTE_SALT_NO_PREFIX", k1.l);
        return Collections.unmodifiableMap(map);
    }

    public static void d(boolean z) throws GeneralSecurityException {
        pa0.r0.g();
        com.google.crypto.tink.internal.s.b().d(c());
        com.google.crypto.tink.internal.t.b().c(b);
        com.google.crypto.tink.internal.p.f().b(a, p1.class);
    }
}
