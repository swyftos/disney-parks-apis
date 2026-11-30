package hc0;

import com.google.crypto.tink.internal.b0;
import gc0.e0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes35.dex */
public final class d {
    private static final b0<a, vb0.w> a = b0.b(new b0.b() { // from class: hc0.b
        public final Object a(vb0.g gVar) {
            return jc0.a.t((a) gVar);
        }
    }, a.class, vb0.w.class);
    private static final com.google.crypto.tink.internal.p.a<e> b = new com.google.crypto.tink.internal.p.a() { // from class: hc0.c
        public final vb0.g a(vb0.t tVar, Integer num) {
            return d.b((e) tVar, num);
        }
    };
    private static final vb0.h<vb0.w> c = com.google.crypto.tink.internal.i.e(c(), vb0.w.class, e0.c.SYMMETRIC, gc0.f.X());

    /* JADX INFO: Access modifiers changed from: private */
    public static a b(e eVar, Integer num) throws GeneralSecurityException {
        return a.c(eVar, kc0.b.b(eVar.h()));
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
    }

    private static Map<String, vb0.t> d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256_4KB", t.a);
        map.put("AES128_CTR_HMAC_SHA256_1MB", t.b);
        map.put("AES256_CTR_HMAC_SHA256_4KB", t.c);
        map.put("AES256_CTR_HMAC_SHA256_1MB", t.d);
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES CTR HMAC Streaming AEAD is not supported in FIPS mode");
        }
        ic0.e.g();
        com.google.crypto.tink.internal.s.b().d(d());
        com.google.crypto.tink.internal.p.f().b(b, e.class);
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.e.d().g(c, z);
    }
}
