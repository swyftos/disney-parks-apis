package j7;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class x {

    public static final class a {
        public z a;

        public a(z zVar) {
            this.a = zVar;
        }
    }

    public static boolean a(r rVar) throws IOException {
        h6.c0 c0Var = new h6.c0(4);
        rVar.peekFully(c0Var.f(), 0, 4);
        return c0Var.S() == 1716281667;
    }

    public static int b(r rVar) throws IOException {
        rVar.resetPeekPosition();
        h6.c0 c0Var = new h6.c0(2);
        rVar.peekFully(c0Var.f(), 0, 2);
        int iY = c0Var.Y();
        if ((iY >> 2) == 16382) {
            rVar.resetPeekPosition();
            return iY;
        }
        rVar.resetPeekPosition();
        throw e6.w.a("First frame does not start with sync code.", null);
    }

    public static e6.u c(r rVar, boolean z) throws Throwable {
        e6.u uVarA = new h0().a(rVar, z ? null : x7.h.b, 0);
        if (uVarA == null || uVarA.j() == 0) {
            return null;
        }
        return uVarA;
    }

    public static e6.u d(r rVar, boolean z) throws Throwable {
        rVar.resetPeekPosition();
        long peekPosition = rVar.getPeekPosition();
        e6.u uVarC = c(rVar, z);
        rVar.skipFully((int) (rVar.getPeekPosition() - peekPosition));
        return uVarC;
    }

    public static boolean e(r rVar, a aVar) throws IOException {
        rVar.resetPeekPosition();
        h6.b0 b0Var = new h6.b0(new byte[4]);
        rVar.peekFully(b0Var.a, 0, 4);
        boolean zG = b0Var.g();
        int iH = b0Var.h(7);
        int iH2 = b0Var.h(24) + 4;
        if (iH == 0) {
            aVar.a = h(rVar);
            return zG;
        }
        z zVar = aVar.a;
        if (zVar == null) {
            throw new IllegalArgumentException();
        }
        if (iH == 3) {
            aVar.a = zVar.b(g(rVar, iH2));
            return zG;
        }
        if (iH == 4) {
            aVar.a = zVar.c(j(rVar, iH2));
            return zG;
        }
        if (iH != 6) {
            rVar.skipFully(iH2);
            return zG;
        }
        h6.c0 c0Var = new h6.c0(iH2);
        rVar.readFully(c0Var.f(), 0, iH2);
        c0Var.g0(4);
        aVar.a = zVar.a(com.google.common.collect.v0.z(v7.a.b(c0Var)));
        return zG;
    }

    public static z.a f(h6.c0 c0Var) {
        c0Var.g0(1);
        int iT = c0Var.T();
        long jG = ((long) c0Var.g()) + ((long) iT);
        int i = iT / 18;
        long[] jArrCopyOf = new long[i];
        long[] jArrCopyOf2 = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            long J = c0Var.J();
            if (J == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i2);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i2);
                break;
            }
            jArrCopyOf[i2] = J;
            jArrCopyOf2[i2] = c0Var.J();
            c0Var.g0(2);
        }
        c0Var.g0((int) (jG - ((long) c0Var.g())));
        return new z.a(jArrCopyOf, jArrCopyOf2);
    }

    private static z.a g(r rVar, int i) throws IOException {
        h6.c0 c0Var = new h6.c0(i);
        rVar.readFully(c0Var.f(), 0, i);
        return f(c0Var);
    }

    private static z h(r rVar) throws IOException {
        byte[] bArr = new byte[38];
        rVar.readFully(bArr, 0, 38);
        return new z(bArr, 4);
    }

    public static void i(r rVar) throws IOException {
        h6.c0 c0Var = new h6.c0(4);
        rVar.readFully(c0Var.f(), 0, 4);
        if (c0Var.S() != 1716281667) {
            throw e6.w.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> j(r rVar, int i) throws IOException {
        h6.c0 c0Var = new h6.c0(i);
        rVar.readFully(c0Var.f(), 0, i);
        c0Var.g0(4);
        return Arrays.asList(x0.k(c0Var, false, false).b);
    }
}
