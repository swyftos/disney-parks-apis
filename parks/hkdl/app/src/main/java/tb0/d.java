package tb0;

import com.google.crypto.tink.internal.b0;
import com.google.crypto.tink.internal.p;
import com.google.crypto.tink.internal.q;
import com.google.crypto.tink.internal.s;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import ob0.t;
import zb0.e0;
import zb0.v;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class d {
    private static final b0<a, ob0.e> a = b0.b(new b0.b() { // from class: tb0.b
        @Override // com.google.crypto.tink.internal.b0.b
        public final Object a(ob0.g gVar) {
            return d.b((a) gVar);
        }
    }, a.class, ob0.e.class);
    private static final ob0.h<ob0.e> b = com.google.crypto.tink.internal.i.e(c(), ob0.e.class, e0.c.SYMMETRIC, v.W());
    private static final q.a<e> c = new pb0.i();
    private static final p.a<e> d = new p.a() { // from class: tb0.c
        @Override // com.google.crypto.tink.internal.p.a
        public final ob0.g a(t tVar, Integer num) {
            return d.e((e) tVar, num);
        }
    };

    /* JADX INFO: Access modifiers changed from: private */
    public static ob0.e b(a aVar) throws GeneralSecurityException {
        g(aVar.a());
        return cc0.f.c(aVar);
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
        return a.c().e(eVar).c(num).d(dc0.b.b(eVar.c())).a();
    }

    public static void f(boolean z) throws GeneralSecurityException {
        if (!com.google.crypto.tink.config.internal.b.EnumC0027b.ALGORITHM_NOT_FIPS.isCompatible()) {
            throw new GeneralSecurityException("Registering AES SIV is not supported in FIPS mode");
        }
        ub0.e.i();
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
