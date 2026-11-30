package ub0;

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
import ob0.t;
import ob0.v;
import zb0.e0;
import zb0.o0;
import zb0.w;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private static final dc0.a a;
    private static final z<tb0.e, g0> b;
    private static final y<g0> c;
    private static final g<tb0.a, f0> d;
    private static final com.google.crypto.tink.internal.f<f0> e;
    private static final Map<tb0.e.c, o0> f;
    private static final Map<o0, tb0.e.c> g;

    static {
        dc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesSivKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: ub0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return e.l((tb0.e) tVar);
            }
        }, tb0.e.class, g0.class);
        c = y.a(new y.b() { // from class: ub0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return e.h((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = g.a(new g.b() { // from class: ub0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(ob0.g gVar, v vVar) {
                return e.k((tb0.a) gVar, vVar);
            }
        }, tb0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: ub0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(j0 j0Var, v vVar) {
                return e.g((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
        f = f();
        g = e();
    }

    private static Map<o0, tb0.e.c> e() {
        EnumMap enumMap = new EnumMap(o0.class);
        enumMap.put(o0.RAW, tb0.e.c.d);
        enumMap.put(o0.TINK, tb0.e.c.b);
        o0 o0Var = o0.CRUNCHY;
        tb0.e.c cVar = tb0.e.c.c;
        enumMap.put(o0Var, cVar);
        enumMap.put(o0.LEGACY, cVar);
        return Collections.unmodifiableMap(enumMap);
    }

    private static Map<tb0.e.c, o0> f() {
        HashMap map = new HashMap();
        map.put(tb0.e.c.d, o0.RAW);
        map.put(tb0.e.c.b, o0.TINK);
        map.put(tb0.e.c.c, o0.CRUNCHY);
        return Collections.unmodifiableMap(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static tb0.a g(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            zb0.v vVarV = zb0.v.V(f0Var.g(), p.b());
            if (vVarV.T() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return tb0.a.c().e(tb0.e.b().b(vVarV.S().size()).c(n(f0Var.e())).a()).d(dc0.b.a(vVarV.S().t(), v.b(vVar))).c(f0Var.c()).a();
        } catch (b0 unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static tb0.e h(g0 g0Var) throws GeneralSecurityException {
        if (!g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters: " + g0Var.d().W());
        }
        try {
            w wVarV = w.V(g0Var.d().X(), p.b());
            if (wVarV.T() == 0) {
                return tb0.e.b().b(wVarV.S()).c(n(g0Var.d().V())).a();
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
    public static f0 k(tb0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesSivKey", zb0.v.U().s(h.f(aVar.e().d(v.b(vVar)))).build().toByteString(), e0.c.SYMMETRIC, m(aVar.a().d()), aVar.d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 l(tb0.e eVar) throws GeneralSecurityException {
        return g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesSivKey").u(w.U().s(eVar.c()).build().toByteString()).s(m(eVar.d())).build());
    }

    private static o0 m(tb0.e.c cVar) throws GeneralSecurityException {
        Map<tb0.e.c, o0> map = f;
        if (map.containsKey(cVar)) {
            return map.get(cVar);
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static tb0.e.c n(o0 o0Var) throws GeneralSecurityException {
        Map<o0, tb0.e.c> map = g;
        if (map.containsKey(o0Var)) {
            return map.get(o0Var);
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
