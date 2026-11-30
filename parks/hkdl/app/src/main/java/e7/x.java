package e7;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public final class x {

    public static final class a {
        public z a;

        public a(z zVar) {
            this.a = zVar;
        }
    }

    public static boolean a(r rVar) throws IOException {
        z5.e0 e0Var = new z5.e0(4);
        rVar.f(e0Var.f(), 0, 4);
        return e0Var.S() == 1716281667;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static int b(r rVar) throws x5.w, IOException {
        rVar.i();
        z5.e0 e0Var = new z5.e0(2);
        rVar.f(e0Var.f(), 0, 2);
        int iY = e0Var.Y();
        if ((iY >> 2) == 16382) {
            rVar.i();
            return iY;
        }
        rVar.i();
        throw x5.w.a("First frame does not start with sync code.", (Throwable) null);
    }

    public static x5.u c(r rVar, boolean z) throws Throwable {
        x5.u uVarA = new h0().a(rVar, z ? null : s7.h.b, 0);
        if (uVarA == null || uVarA.j() == 0) {
            return null;
        }
        return uVarA;
    }

    public static x5.u d(r rVar, boolean z) throws Throwable {
        rVar.i();
        long jL = rVar.l();
        x5.u uVarC = c(rVar, z);
        rVar.o((int) (rVar.l() - jL));
        return uVarC;
    }

    public static boolean e(r rVar, a aVar) throws IOException {
        rVar.i();
        z5.d0 d0Var = new z5.d0(new byte[4]);
        rVar.f(d0Var.a, 0, 4);
        boolean zG = d0Var.g();
        int iH = d0Var.h(7);
        int iH2 = d0Var.h(24) + 4;
        if (iH == 0) {
            aVar.a = h(rVar);
            return zG;
        }
        z zVar = aVar.a;
        if (zVar == null) {
            throw new IllegalArgumentException();
        }
        if (iH == 3) {
            aVar.a = zVar.b(f(rVar, iH2));
            return zG;
        }
        if (iH == 4) {
            aVar.a = zVar.c(j(rVar, iH2));
            return zG;
        }
        if (iH != 6) {
            rVar.o(iH2);
            return zG;
        }
        z5.e0 e0Var = new z5.e0(iH2);
        rVar.readFully(e0Var.f(), 0, iH2);
        e0Var.g0(4);
        aVar.a = zVar.a(com.google.common.collect.j0.x(q7.a.d(e0Var)));
        return zG;
    }

    private static z.a f(r rVar, int i) throws IOException {
        z5.e0 e0Var = new z5.e0(i);
        rVar.readFully(e0Var.f(), 0, i);
        return g(e0Var);
    }

    public static z.a g(z5.e0 e0Var) {
        e0Var.g0(1);
        int iT = e0Var.T();
        long jG = ((long) e0Var.g()) + ((long) iT);
        int i = iT / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long J = e0Var.J();
            if (J == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = J;
            jArrCopyOf2[i2] = e0Var.J();
            e0Var.g0(2);
        }
        e0Var.g0((int) (jG - ((long) e0Var.g())));
        return new z.a(jArrCopyOf, jArrCopyOf2);
    }

    private static z h(r rVar) throws IOException {
        byte[] bArr = new byte[38];
        rVar.readFully(bArr, 0, 38);
        return new z(bArr, 4);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static void i(r rVar) throws x5.w, IOException {
        z5.e0 e0Var = new z5.e0(4);
        rVar.readFully(e0Var.f(), 0, 4);
        if (e0Var.S() != 1716281667) {
            throw x5.w.a("Failed to read FLAC stream marker.", (Throwable) null);
        }
    }

    private static List<String> j(r rVar, int i) throws IOException {
        z5.e0 e0Var = new z5.e0(i);
        rVar.readFully(e0Var.f(), 0, i);
        e0Var.g0(4);
        return Arrays.asList(x0.k(e0Var, false, false).b);
    }
}
