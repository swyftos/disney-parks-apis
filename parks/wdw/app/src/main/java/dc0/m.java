package dc0;

import com.google.crypto.tink.internal.b0;
import gc0.e0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes34.dex */
public final class m {
    private static final b0<i, g> a = b0.b(new b0.b() { // from class: dc0.j
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(vb0.g gVar) {
            return new ec0.h((i) gVar);
        }
    }, i.class, g.class);
    private static final b0<i, vb0.s> b = b0.b(new b0.b() { // from class: dc0.k
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(vb0.g gVar) {
            return jc0.s.d((i) gVar);
        }
    }, i.class, vb0.s.class);
    private static final vb0.h<vb0.s> c = com.google.crypto.tink.internal.i.e("type.googleapis.com/google.crypto.tink.HmacKey", vb0.s.class, e0.c.SYMMETRIC, gc0.b0.Y());
    private static final com.google.crypto.tink.internal.q.a<n> d = new wb0.i();
    private static final com.google.crypto.tink.internal.p.a<n> e = new com.google.crypto.tink.internal.p.a() { // from class: dc0.l
        @Override // com.google.crypto.tink.internal.p.a
        public final vb0.g a(vb0.t tVar, Integer num) {
            return m.a((n) tVar, num);
        }
    };
    private static final com.google.crypto.tink.config.internal.b.EnumC0030b f = com.google.crypto.tink.config.internal.b.EnumC0030b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    static i a(n nVar, Integer num) throws GeneralSecurityException {
        return i.c().e(nVar).d(kc0.b.b(nVar.e())).c(num).a();
    }

    private static Map<String, vb0.t> b() throws GeneralSecurityException {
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
        com.google.crypto.tink.config.internal.b.EnumC0030b enumC0030b = f;
        if (!enumC0030b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        ec0.m.h();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.t.b().c(b);
        com.google.crypto.tink.internal.s.b().d(b());
        com.google.crypto.tink.internal.p.f().b(e, n.class);
        com.google.crypto.tink.internal.q.b().a(d, n.class);
        com.google.crypto.tink.internal.e.d().h(c, enumC0030b, z);
    }
}
