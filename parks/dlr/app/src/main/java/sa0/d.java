package sa0;

import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.p;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.s;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import na0.t;
import ya0.e0;
import ya0.v;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class d {
    private static final b0<a, na0.e> a = b0.b(new b0.b() { // from class: sa0.b
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(na0.g gVar) {
            return d.b((a) gVar);
        }
    }, a.class, na0.e.class);
    private static final na0.h<na0.e> b = com.google.crypto.tink.internal.i.e(c(), na0.e.class, e0.c.SYMMETRIC, v.V());
    private static final q.a<e> c = new oa0.i();
    private static final p.a<e> d = new p.a() { // from class: sa0.c
        @Override // com.google.crypto.tink.internal.p.a
        public final na0.g a(t tVar, Integer num) {
            return d.e((e) tVar, num);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static na0.e b(a aVar) throws GeneralSecurityException {
        g(aVar.a());
        return bb0.f.c(aVar);
    }

    static String c() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    private static Map<String, t> d() throws GeneralSecurityException {
        HashMap map = new HashMap();
        map.put("AES256_SIV", l.a);
        map.put("AES256_SIV_RAW", e.b().b(64).c(e.c.d).a());
        return Collections.unmodifiableMap(map);
    }

    static a e(e eVar, Integer num) throws GeneralSecurityException {
        g(eVar);
        return a.c().e(eVar).c(num).d(cb0.b.b(eVar.c())).a();
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0025b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES SIV is not supported in FIPS mode");
        }
        ta0.e.i();
        com.google.crypto.tink.internal.t.b().c(a);
        s.b().d(d());
        q.b().a(c, e.class);
        p.f().b(d, e.class);
        com.google.crypto.tink.internal.e.d().g(b, z);
    }

    private static void g(e eVar) throws GeneralSecurityException {
        if (eVar.c() == 64) {
            return;
        }
        throw new InvalidAlgorithmParameterException("invalid key size: " + eVar.c() + ". Valid keys must have 64 bytes.");
    }
}
