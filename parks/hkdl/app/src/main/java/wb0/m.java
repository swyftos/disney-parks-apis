package wb0;

import com.google.crypto.tink.internal.b0;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import zb0.e0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class m {
    private static final b0<i, g> a = b0.b(new b0.b() { // from class: wb0.j
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return new xb0.h((i) gVar);
        }
    }, i.class, g.class);
    private static final b0<i, ob0.s> b = b0.b(new b0.b() { // from class: wb0.k
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return cc0.s.d((i) gVar);
        }
    }, i.class, ob0.s.class);
    private static final ob0.h<ob0.s> c = com.google.crypto.tink.internal.i.e("type.googleapis.com/google.crypto.tink.HmacKey", ob0.s.class, e0.c.SYMMETRIC, zb0.b0.Z());
    private static final com.google.crypto.tink.internal.q.a<n> d = new pb0.i();
    private static final com.google.crypto.tink.internal.p.a<n> e = new com.google.crypto.tink.internal.p.a() { // from class: wb0.l
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(ob0.t tVar, Integer num) {
            return m.a((n) tVar, num);
        }
    };
    private static final com.google.crypto.tink.config.internal.b.EnumC0027b f = com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    static i a(n nVar, Integer num) throws GeneralSecurityException {
        return i.c().e(nVar).d(dc0.b.b(nVar.e())).c(num).a();
    }

    private static Map<String, ob0.t> b() throws GeneralSecurityException {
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
        com.google.crypto.tink.config.internal.b.EnumC0027b enumC0027b = f;
        if (!enumC0027b.isCompatible()) {
            throw new GeneralSecurityException("Can not use HMAC in FIPS-mode, as BoringCrypto module is not available.");
        }
        xb0.m.h();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.t.b().c(b);
        com.google.crypto.tink.internal.s.b().d(b());
        com.google.crypto.tink.internal.p.f().b(e, n.class);
        com.google.crypto.tink.internal.q.b().a(d, n.class);
        com.google.crypto.tink.internal.e.d().h(c, enumC0027b, z);
    }
}
