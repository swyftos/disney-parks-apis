package pb0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class k {
    private static final com.google.crypto.tink.internal.b0<g, ob0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: pb0.h
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return cc0.j.c((g) gVar);
        }
    }, g.class, ob0.a.class);
    private static final ob0.h<ob0.a> b = com.google.crypto.tink.internal.i.e(b(), ob0.a.class, zb0.e0.c.SYMMETRIC, zb0.d.Y());
    private static final com.google.crypto.tink.internal.q.a<l> c = new i();
    private static final com.google.crypto.tink.internal.p.a<l> d = new com.google.crypto.tink.internal.p.a() { // from class: pb0.j
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return k.a((l) tVar, num);
        }
    };
    private static final com.google.crypto.tink.config.internal.b.EnumC0027b e = com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    static g a(l lVar, Integer num) throws GeneralSecurityException {
        e(lVar);
        return g.c().f(lVar).e(num).c(dc0.b.b(lVar.c())).d(dc0.b.b(lVar.e())).a();
    }

    static String b() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    private static Map<String, ob0.t> c() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_CTR_HMAC_SHA256", k1.e);
        l.b bVarE = l.b().b(16).d(32).f(16).e(16);
        l.c cVar = l.c.d;
        l.b bVarC = bVarE.c(cVar);
        l.d dVar = l.d.d;
        map.put("AES128_CTR_HMAC_SHA256_RAW", bVarC.g(dVar).a());
        map.put("AES256_CTR_HMAC_SHA256", k1.f);
        map.put("AES256_CTR_HMAC_SHA256_RAW", l.b().b(32).d(32).f(32).e(16).c(cVar).g(dVar).a());
        return Collections.unmodifiableMap(map);
    }

    public static void d(boolean z) throws GeneralSecurityException {
        com.google.crypto.tink.config.internal.b.EnumC0027b enumC0027b = e;
        if (!enumC0027b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-CTR-HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        qb0.e.h();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.s.b().d(c());
        com.google.crypto.tink.internal.q.b().a(c, l.class);
        com.google.crypto.tink.internal.p.f().b(d, l.class);
        com.google.crypto.tink.internal.e.d().h(b, enumC0027b, z);
    }

    private static void e(l lVar) throws GeneralSecurityException {
        if (lVar.c() != 16 && lVar.c() != 32) {
            throw new GeneralSecurityException("AES key size must be 16 or 32 bytes");
        }
    }
}
