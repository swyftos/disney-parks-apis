package bc0;

import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.g;
import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.shaded.protobuf.b0;
import com.google.crypto.tink.shaded.protobuf.h;
import com.google.crypto.tink.shaded.protobuf.p;
import gc0.e0;
import gc0.o0;
import gc0.w;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import vb0.t;
import vb0.v;

/* JADX INFO: loaded from: classes34.dex */
public final class e {
    private static final kc0.a a;
    private static final z<ac0.e, g0> b;
    private static final y<g0> c;
    private static final g<ac0.a, f0> d;
    private static final com.google.crypto.tink.internal.f<f0> e;
    private static final Map<ac0.e.c, o0> f;
    private static final Map<o0, ac0.e.c> g;

    static {
        kc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesSivKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: bc0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return e.l((ac0.e) tVar);
            }
        }, ac0.e.class, g0.class);
        c = y.a(new y.b() { // from class: bc0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return e.h((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = g.a(new g.b() { // from class: bc0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(vb0.g gVar, v vVar) {
                return e.k((ac0.a) gVar, vVar);
            }
        }, ac0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: bc0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final vb0.g a(j0 j0Var, v vVar) {
                return e.g((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
        f = f();
        g = e();
    }

    private static Map<o0, ac0.e.c> e() {
        EnumMap enumMap = new EnumMap(o0.class);
        enumMap.put(o0.RAW, ac0.e.c.d);
        enumMap.put(o0.TINK, ac0.e.c.b);
        o0 o0Var = o0.CRUNCHY;
        ac0.e.c cVar = ac0.e.c.c;
        enumMap.put(o0Var, cVar);
        enumMap.put(o0.LEGACY, cVar);
        return Collections.unmodifiableMap(enumMap);
    }

    private static Map<ac0.e.c, o0> f() {
        HashMap map = new HashMap();
        map.put(ac0.e.c.d, o0.RAW);
        map.put(ac0.e.c.b, o0.TINK);
        map.put(ac0.e.c.c, o0.CRUNCHY);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static ac0.a g(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            gc0.v vVarU = gc0.v.U(f0Var.g(), p.b());
            if (vVarU.S() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return ac0.a.c().e(ac0.e.b().b(vVarU.R().size()).c(n(f0Var.e())).a()).d(kc0.b.a(vVarU.R().t(), v.b(vVar))).c(f0Var.c()).a();
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: Thrown type has an unknown type hierarchy: com.google.crypto.tink.shaded.protobuf.b0 */
    public static ac0.e h(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters: " + g0Var.d().V());
        }
        try {
            w wVarU = w.U(g0Var.d().W(), p.b());
            if (wVarU.S() == 0) {
                return ac0.e.b().b(wVarU.R()).c(n(g0Var.d().U())).a();
            }
            throw new GeneralSecurityException("Only version 0 keys are accepted");
        } catch (b0 e2) {
            throw new GeneralSecurityException("Parsing AesSivParameters failed: ", e2);
        }
    }

    public static void i() throws GeneralSecurityException {
        j(com.google.crypto.tink.internal.w.c());
    }

    public static void j(com.google.crypto.tink.internal.w wVar) throws GeneralSecurityException {
        wVar.m(b);
        wVar.l(c);
        wVar.k(d);
        wVar.j(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0 k(ac0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesSivKey", ((gc0.v) gc0.v.T().r(h.g(aVar.e().d(v.b(vVar)))).e()).toByteString(), e0.c.SYMMETRIC, m(aVar.a().d()), aVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 l(ac0.e eVar) throws GeneralSecurityException {
        return g0.c((gc0.g0) gc0.g0.X().s("type.googleapis.com/google.crypto.tink.AesSivKey").t(((w) w.T().r(eVar.c()).e()).toByteString()).r(m(eVar.d())).e());
    }

    private static o0 m(ac0.e.c cVar) throws GeneralSecurityException {
        Map<ac0.e.c, o0> map = f;
        if (map.containsKey(cVar)) {
            return map.get(cVar);
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static ac0.e.c n(o0 o0Var) throws GeneralSecurityException {
        Map<o0, ac0.e.c> map = g;
        if (map.containsKey(o0Var)) {
            return map.get(o0Var);
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
