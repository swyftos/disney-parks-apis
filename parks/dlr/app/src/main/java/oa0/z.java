package oa0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class z {
    private static final com.google.crypto.tink.internal.b0<w, na0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: oa0.x
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return qa0.b.e((w) gVar);
        }
    }, w.class, na0.a.class);
    private static final com.google.crypto.tink.internal.p.a<a0> b = new com.google.crypto.tink.internal.p.a() { // from class: oa0.y
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return z.b((a0) tVar, num);
        }
    };
    private static final com.google.crypto.tink.internal.q.a<a0> c = new i();
    private static final na0.h<na0.a> d = com.google.crypto.tink.internal.i.e("type.googleapis.com/google.crypto.tink.AesGcmSivKey", na0.a.class, ya0.e0.c.SYMMETRIC, ya0.t.V());

    /* JADX INFO: Access modifiers changed from: private */
    public static w b(a0 a0Var, Integer num) throws GeneralSecurityException {
        return w.c().e(a0Var).c(num).d(cb0.b.b(a0Var.c())).a();
    }

    private static Map<String, na0.t> c() throws GeneralSecurityException {
        HashMap map = new HashMap();
        a0.b bVarB = a0.b().b(16);
        a0.c cVar = a0.c.b;
        map.put("AES128_GCM_SIV", bVarB.c(cVar).a());
        a0.b bVarB2 = a0.b().b(16);
        a0.c cVar2 = a0.c.d;
        map.put("AES128_GCM_SIV_RAW", bVarB2.c(cVar2).a());
        map.put("AES256_GCM_SIV", a0.b().b(32).c(cVar).a());
        map.put("AES256_GCM_SIV_RAW", a0.b().b(32).c(cVar2).a());
        return Collections.unmodifiableMap(map);
    }

    public static void d(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES GCM SIV is not supported in FIPS mode");
        }
        pa0.v.g();
        com.google.crypto.tink.internal.s.b().d(c());
        com.google.crypto.tink.internal.q.b().a(c, a0.class);
        com.google.crypto.tink.internal.p.f().b(b, a0.class);
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.e.d().g(d, z);
    }
}
