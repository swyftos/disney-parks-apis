package oa0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class u {
    private static final com.google.crypto.tink.internal.b0<r, na0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: oa0.s
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return bb0.e.c((r) gVar);
        }
    }, r.class, na0.a.class);
    private static final na0.h<na0.a> b = com.google.crypto.tink.internal.i.e(c(), na0.a.class, ya0.e0.c.SYMMETRIC, ya0.r.V());
    private static final com.google.crypto.tink.internal.q.a<v> c = new i();
    private static final com.google.crypto.tink.internal.p.a<v> d = new com.google.crypto.tink.internal.p.a() { // from class: oa0.t
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return u.b((v) tVar, num);
        }
    };
    private static final com.google.crypto.tink.config.internal.b.EnumC0025b e = com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_REQUIRES_BORINGCRYPTO;

    /* JADX INFO: Access modifiers changed from: private */
    public static r b(v vVar, Integer num) throws GeneralSecurityException {
        f(vVar);
        return r.c().e(vVar).c(num).d(cb0.b.b(vVar.d())).a();
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    private static Map<String, na0.t> d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_GCM", k1.a);
        v.b bVarD = v.b().b(12).c(16).d(16);
        v.c cVar = v.c.d;
        map.put("AES128_GCM_RAW", bVarD.e(cVar).a());
        map.put("AES256_GCM", k1.b);
        map.put("AES256_GCM_RAW", v.b().b(12).c(32).d(16).e(cVar).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        com.google.crypto.tink.config.internal.b.EnumC0025b enumC0025b = e;
        if (!enumC0025b.isCompatible()) {
            throw new GeneralSecurityException("Can not use AES-GCM in FIPS-mode, as BoringCrypto module is not available.");
        }
        pa0.p.g();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.s.b().d(d());
        com.google.crypto.tink.internal.q.b().a(c, v.class);
        com.google.crypto.tink.internal.p.f().b(d, v.class);
        com.google.crypto.tink.internal.e.d().h(b, enumC0025b, z);
    }

    private static final void f(v vVar) throws GeneralSecurityException {
        if (vVar.d() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
    }
}
