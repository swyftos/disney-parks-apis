package ta0;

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
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import na0.t;
import na0.v;
import ya0.e0;
import ya0.o0;
import ya0.w;

/* JADX INFO: loaded from: dlr-dex\classes6.dex */
public final class e {
    private static final cb0.a a;
    private static final z<sa0.e, g0> b;
    private static final y<g0> c;
    private static final g<sa0.a, f0> d;
    private static final com.google.crypto.tink.internal.f<f0> e;
    private static final Map<sa0.e.c, o0> f;
    private static final Map<o0, sa0.e.c> g;

    static {
        cb0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesSivKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: ta0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return e.l((sa0.e) tVar);
            }
        }, sa0.e.class, g0.class);
        c = y.a(new y.b() { // from class: ta0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return e.h((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = g.a(new g.b() { // from class: ta0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(na0.g gVar, v vVar) {
                return e.k((sa0.a) gVar, vVar);
            }
        }, sa0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: ta0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final na0.g a(j0 j0Var, v vVar) {
                return e.g((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
        f = f();
        g = e();
    }

    private static Map<o0, sa0.e.c> e() {
        EnumMap enumMap = new EnumMap(o0.class);
        enumMap.put(o0.RAW, sa0.e.c.d);
        enumMap.put(o0.TINK, sa0.e.c.b);
        o0 o0Var = o0.CRUNCHY;
        sa0.e.c cVar = sa0.e.c.c;
        enumMap.put(o0Var, cVar);
        enumMap.put(o0.LEGACY, cVar);
        return Collections.unmodifiableMap(enumMap);
    }

    private static Map<sa0.e.c, o0> f() {
        HashMap map = new HashMap();
        map.put(sa0.e.c.d, o0.RAW);
        map.put(sa0.e.c.b, o0.TINK);
        map.put(sa0.e.c.c, o0.CRUNCHY);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static sa0.a g(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            ya0.v vVarU = ya0.v.U(f0Var.g(), p.b());
            if (vVarU.S() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return sa0.a.c().e(sa0.e.b().b(vVarU.R().size()).c(n(f0Var.e())).a()).d(cb0.b.a(vVarU.R().s(), v.b(vVar))).c(f0Var.c()).a();
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static sa0.e h(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().V().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters: " + g0Var.d().V());
        }
        try {
            w wVarU = w.U(g0Var.d().W(), p.b());
            if (wVarU.S() == 0) {
                return sa0.e.b().b(wVarU.R()).c(n(g0Var.d().U())).a();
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
    public static f0 k(sa0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesSivKey", ya0.v.T().r(h.g(aVar.e().d(v.b(vVar)))).e().toByteString(), e0.c.SYMMETRIC, m(aVar.a().d()), aVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 l(sa0.e eVar) throws GeneralSecurityException {
        return g0.c(ya0.g0.X().s("type.googleapis.com/google.crypto.tink.AesSivKey").t(w.T().r(eVar.c()).e().toByteString()).r(m(eVar.d())).e());
    }

    private static o0 m(sa0.e.c cVar) throws GeneralSecurityException {
        Map<sa0.e.c, o0> map = f;
        if (map.containsKey(cVar)) {
            return map.get(cVar);
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static sa0.e.c n(o0 o0Var) throws GeneralSecurityException {
        Map<o0, sa0.e.c> map = g;
        if (map.containsKey(o0Var)) {
            return map.get(o0Var);
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
