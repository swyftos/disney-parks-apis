package oa0;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class p {
    private static final com.google.crypto.tink.internal.b0<m, na0.a> a = com.google.crypto.tink.internal.b0.b(new com.google.crypto.tink.internal.b0.b() { // from class: oa0.n
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return bb0.c.c((m) gVar);
        }
    }, m.class, na0.a.class);
    private static final na0.h<na0.a> b = com.google.crypto.tink.internal.i.e(c(), na0.a.class, ya0.e0.c.SYMMETRIC, ya0.l.X());
    private static final com.google.crypto.tink.internal.p.a<q> c = new com.google.crypto.tink.internal.p.a() { // from class: oa0.o
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(na0.t tVar, Integer num) {
            return p.b((q) tVar, num);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static m b(q qVar, Integer num) throws GeneralSecurityException {
        f(qVar);
        return m.c().e(qVar).c(num).d(cb0.b.b(qVar.d())).a();
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    private static Map<String, na0.t> d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES128_EAX", k1.c);
        q.b bVarD = q.b().b(16).c(16).d(16);
        q.c cVar = q.c.d;
        map.put("AES128_EAX_RAW", bVarD.e(cVar).a());
        map.put("AES256_EAX", k1.d);
        map.put("AES256_EAX_RAW", q.b().b(16).c(32).d(16).e(cVar).a());
        return Collections.unmodifiableMap(map);
    }

    public static void e(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES EAX is not supported in FIPS mode");
        }
        pa0.j.h();
        com.google.crypto.tink.internal.t.b().c(a);
        com.google.crypto.tink.internal.s.b().d(d());
        com.google.crypto.tink.internal.p.f().b(c, q.class);
        com.google.crypto.tink.internal.e.d().g(b, z);
    }

    private static final void f(q qVar) throws GeneralSecurityException {
        if (qVar.d() == 24) {
            throw new GeneralSecurityException("192 bit AES GCM Parameters are not valid");
        }
    }
}
