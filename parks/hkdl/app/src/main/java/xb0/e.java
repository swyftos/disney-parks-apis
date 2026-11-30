package xb0;

import com.google.crypto.tink.internal.f0;
import com.google.crypto.tink.internal.g0;
import com.google.crypto.tink.internal.j0;
import com.google.crypto.tink.internal.m0;
import com.google.crypto.tink.internal.w;
import com.google.crypto.tink.internal.y;
import com.google.crypto.tink.internal.z;
import com.google.crypto.tink.shaded.protobuf.b0;
import com.google.crypto.tink.shaded.protobuf.p;
import java.security.GeneralSecurityException;
import ob0.t;
import ob0.v;
import zb0.e0;
import zb0.o0;

/* JADX INFO: loaded from: hkdl-dex\classes3.dex */
public final class e {
    private static final dc0.a a;
    private static final z<wb0.f, g0> b;
    private static final y<g0> c;
    private static final com.google.crypto.tink.internal.g<wb0.a, f0> d;
    private static final com.google.crypto.tink.internal.f<f0> e;

    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[o0.values().length];
            a = iArr;
            try {
                iArr[o0.TINK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[o0.CRUNCHY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[o0.LEGACY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[o0.RAW.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static {
        dc0.a aVarH = m0.h("type.googleapis.com/google.crypto.tink.AesCmacKey");
        a = aVarH;
        b = z.a(new z.b() { // from class: xb0.a
            @Override // com.google.crypto.tink.internal.z.b
            public final j0 a(t tVar) {
                return e.k((wb0.f) tVar);
            }
        }, wb0.f.class, g0.class);
        c = y.a(new y.b() { // from class: xb0.b
            @Override // com.google.crypto.tink.internal.y.b
            public final t a(j0 j0Var) {
                return e.g((g0) j0Var);
            }
        }, aVarH, g0.class);
        d = com.google.crypto.tink.internal.g.a(new com.google.crypto.tink.internal.g.b() { // from class: xb0.c
            @Override // com.google.crypto.tink.internal.g.b
            public final j0 a(ob0.g gVar, v vVar) {
                return e.j((wb0.a) gVar, vVar);
            }
        }, wb0.a.class, f0.class);
        e = com.google.crypto.tink.internal.f.a(new com.google.crypto.tink.internal.f.b() { // from class: xb0.d
            @Override // com.google.crypto.tink.internal.f.b
            public final ob0.g a(j0 j0Var, v vVar) {
                return e.f((f0) j0Var, vVar);
            }
        }, aVarH, f0.class);
    }

    private static zb0.c e(wb0.f fVar) {
        return zb0.c.U().s(fVar.c()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static wb0.a f(f0 f0Var, v vVar) throws GeneralSecurityException {
        if (!f0Var.f().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseKey");
        }
        try {
            zb0.a aVarX = zb0.a.X(f0Var.g(), p.b());
            if (aVarX.V() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            return wb0.a.c().e(wb0.f.b().b(aVarX.T().size()).c(aVarX.U().T()).d(m(f0Var.e())).a()).c(dc0.b.a(aVarX.T().t(), v.b(vVar))).d(f0Var.c()).a();
        } catch (b0 | IllegalArgumentException unused) {
            throw new GeneralSecurityException("Parsing AesCmacKey failed");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static wb0.f g(g0 g0Var) throws GeneralSecurityException {
        if (g0Var.d().W().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
            try {
                zb0.b bVarW = zb0.b.W(g0Var.d().X(), p.b());
                return wb0.f.b().b(bVarW.T()).c(bVarW.U().T()).d(m(g0Var.d().V())).a();
            } catch (b0 e2) {
                throw new GeneralSecurityException("Parsing AesCmacParameters failed: ", e2);
            }
        }
        throw new IllegalArgumentException("Wrong type URL in call to AesCmacProtoSerialization.parseParameters: " + g0Var.d().W());
    }

    public static void h() throws GeneralSecurityException {
        i(w.c());
    }

    public static void i(w wVar) throws GeneralSecurityException {
        wVar.m(b);
        wVar.l(c);
        wVar.k(d);
        wVar.j(e);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static f0 j(wb0.a aVar, v vVar) throws GeneralSecurityException {
        return f0.b("type.googleapis.com/google.crypto.tink.AesCmacKey", zb0.a.W().t(e(aVar.a())).s(com.google.crypto.tink.shaded.protobuf.h.f(aVar.d().d(v.b(vVar)))).build().toByteString(), e0.c.SYMMETRIC, l(aVar.a().f()), aVar.e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static g0 k(wb0.f fVar) throws GeneralSecurityException {
        return g0.c(zb0.g0.Y().t("type.googleapis.com/google.crypto.tink.AesCmacKey").u(zb0.b.V().t(e(fVar)).s(fVar.d()).build().toByteString()).s(l(fVar.f())).build());
    }

    private static o0 l(wb0.f.c cVar) throws GeneralSecurityException {
        if (wb0.f.c.b.equals(cVar)) {
            return o0.TINK;
        }
        if (wb0.f.c.c.equals(cVar)) {
            return o0.CRUNCHY;
        }
        if (wb0.f.c.e.equals(cVar)) {
            return o0.RAW;
        }
        if (wb0.f.c.d.equals(cVar)) {
            return o0.LEGACY;
        }
        throw new GeneralSecurityException("Unable to serialize variant: " + cVar);
    }

    private static wb0.f.c m(o0 o0Var) throws GeneralSecurityException {
        int i = a.a[o0Var.ordinal()];
        if (i == 1) {
            return wb0.f.c.b;
        }
        if (i == 2) {
            return wb0.f.c.c;
        }
        if (i == 3) {
            return wb0.f.c.d;
        }
        if (i == 4) {
            return wb0.f.c.e;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + o0Var.getNumber());
    }
}
