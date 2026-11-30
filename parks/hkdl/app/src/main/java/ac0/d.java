package ac0;

import com.google.crypto.tink.internal.b0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import zb0.e0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d {
    private static final b0<a, ob0.w> a = b0.b(new b0.b() { // from class: ac0.b
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return cc0.a.t((a) gVar);
        }
    }, a.class, ob0.w.class);
    private static final com.google.crypto.tink.internal.p.a<e> b = new com.google.crypto.tink.internal.p.a() { // from class: ac0.c
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return d.b((e) tVar, num);
        }
    };
    private static final ob0.h<ob0.w> c = com.google.crypto.tink.internal.i.e(c(), ob0.w.class, e0.c.SYMMETRIC, zb0.f.Y());

    /* JADX INFO: Access modifiers changed from: private */
    public static a b(e eVar, Integer num) throws GeneralSecurityException {
        return a.c(eVar, dc0.b.b(eVar.h()));
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacStreamingKey";
    }

    private static Map<String, ob0.t> d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256_4KB", t.a);
        map.put("AES128_CTR_HMAC_SHA256_1MB", t.b);
        map.put("AES256_CTR_HMAC_SHA256_4KB", t.c);
        map.put("AES256_CTR_HMAC_SHA256_1MB", t.d);
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES CTR HMAC Streaming AEAD is not supported in FIPS mode");
        }
        bc0.e.g();
        com.google.crypto.tink.internal.s.b().d(d());
        com.google.crypto.tink.internal.p.f().b(b, e.class);
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.e.d().g(c, z);
    }
}
