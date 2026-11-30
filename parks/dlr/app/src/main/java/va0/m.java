package va0;

import com.google.crypto.tink.internal.b0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ya0.e0;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class m {
    private static final b0<i, g> a = b0.b(new b0.b() { // from class: va0.j
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return new wa0.h((i) gVar);
        }
    }, i.class, g.class);
    private static final b0<i, na0.s> b = b0.b(new b0.b() { // from class: va0.k
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return bb0.s.d((i) gVar);
        }
    }, i.class, na0.s.class);
    private static final na0.h<na0.s> c = com.google.crypto.tink.internal.i.e("type.googleapis.com/google.crypto.tink.HmacKey", na0.s.class, e0.c.SYMMETRIC, ya0.b0.Y());
    private static final com.google.crypto.tink.internal.q.a<n> d = new oa0.i();
    private static final com.google.crypto.tink.internal.p.a<n> e = new com.google.crypto.tink.internal.p.a() { // from class: va0.l
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return m.a((n) tVar, num);
        }
    };
    private static final com.google.crypto.tink.config.internal.b.EnumC0025b f = com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    static i a(n nVar, Integer num) throws GeneralSecurityException {
        return i.c().e(nVar).d(cb0.b.b(nVar.e())).c(num).a();
    }

    private static Map<String, na0.t> b() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("HMAC_SHA256_128BITTAG", y.a);
        n.b bVarD = n.b().c(32).d(16);
        n.d dVar = n.d.e;
        n.b bVarE = bVarD.e(dVar);
        n.c cVar = n.c.d;
        map.put("HMAC_SHA256_128BITTAG_RAW", bVarE.b(cVar).a());
        n.b bVarD2 = n.b().c(32).d(32);
        n.d dVar2 = n.d.b;
        map.put("HMAC_SHA256_256BITTAG", bVarD2.e(dVar2).b(cVar).a());
        map.put("HMAC_SHA256_256BITTAG_RAW", n.b().c(32).d(32).e(dVar).b(cVar).a());
        n.b bVarE2 = n.b().c(64).d(16).e(dVar2);
        n.c cVar2 = n.c.f;
        map.put("HMAC_SHA512_128BITTAG", bVarE2.b(cVar2).a());
        map.put("HMAC_SHA512_128BITTAG_RAW", n.b().c(64).d(16).e(dVar).b(cVar2).a());
        map.put("HMAC_SHA512_256BITTAG", n.b().c(64).d(32).e(dVar2).b(cVar2).a());
        map.put("HMAC_SHA512_256BITTAG_RAW", n.b().c(64).d(32).e(dVar).b(cVar2).a());
        map.put("HMAC_SHA512_512BITTAG", y.d);
        map.put("HMAC_SHA512_512BITTAG_RAW", n.b().c(64).d(64).e(dVar).b(cVar2).a());
        return Collections.unmodifiableMap(map);
    }

    public static void c(boolean z) throws GeneralSecurityException {
        com.google.crypto.tink.config.internal.b.EnumC0025b enumC0025b = f;
        if (!enumC0025b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        wa0.m.h();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.t.b().c(b);
        com.google.crypto.tink.internal.s.b().d(b());
        com.google.crypto.tink.internal.p.f().b(e, n.class);
        com.google.crypto.tink.internal.q.b().a(d, n.class);
        com.google.crypto.tink.internal.e.d().h(c, enumC0025b, z);
    }
}
