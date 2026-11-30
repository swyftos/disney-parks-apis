package za0;

import com.google.crypto.tink.internal.b0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ya0.e0;

/* JADX INFO: loaded from: dlr-dex\classes7.dex */
public final class d {
    private static final b0<a, na0.w> a = b0.b(new b0.b() { // from class: za0.b
        public final Object a(na0.g gVar) {
            return bb0.a.t((a) gVar);
        }
    }, a.class, na0.w.class);
    private static final com.google.crypto.tink.internal.p.a<e> b = new com.google.crypto.tink.internal.p.a() { // from class: za0.c
        public final na0.g a(na0.t tVar, Integer num) {
            return d.b((e) tVar, num);
        }
    };
    private static final na0.h<na0.w> c = com.google.crypto.tink.internal.i.e(c(), na0.w.class, e0.c.SYMMETRIC, ya0.f.X());

    /* JADX INFO: Access modifiers changed from: private */
    public static a b(e eVar, Integer num) throws GeneralSecurityException {
        return a.c(eVar, cb0.b.b(eVar.h()));
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
    }

    private static Map<String, na0.t> d() throws GeneralSecurityException {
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
        ab0.e.g();
        com.google.crypto.tink.internal.s.b().d(d());
        com.google.crypto.tink.internal.p.f().b(b, e.class);
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.e.d().g(c, z);
    }
}
