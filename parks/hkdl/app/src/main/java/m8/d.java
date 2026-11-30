package m8;

import android.util.Pair;
import com.google.common.base.p;
import e7.r;
import java.io.IOException;
import java.util.Arrays;
import x5.w;
import z5.e0;
import z5.t0;
import z5.v;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
final class d {
    private static final byte[] a = {0, 0, 0, 0, 16, 0, -128, 0, 0, -86, 0, 56, -101, 113};
    private static final byte[] b = {0, 0, 33, 7, -45, 17, -122, 68, -56, -63, -54, 0, 0, 0};

    private static final class a {
        public final int a;
        public final long b;

        private a(int i, long j) {
            this.a = i;
            this.b = j;
        }

        public static a a(r rVar, e0 e0Var) throws IOException {
            rVar.f(e0Var.f(), 0, 8);
            e0Var.f0(0);
            return new a(e0Var.z(), e0Var.G());
        }
    }

    public static boolean a(r rVar) throws IOException {
        e0 e0Var = new e0(8);
        int i = a.a(rVar, e0Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        rVar.f(e0Var.f(), 0, 4);
        e0Var.f0(0);
        int iZ = e0Var.z();
        if (iZ == 1463899717) {
            return true;
        }
        v.c("WavHeaderReader", "Unsupported form type: " + iZ);
        return false;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static c b(r rVar) throws w, IOException {
        byte[] bArr;
        e0 e0Var = new e0(16);
        a aVarD = d(1718449184, rVar, e0Var);
        p.y(aVarD.b >= 16);
        rVar.f(e0Var.f(), 0, 16);
        e0Var.f0(0);
        int I = e0Var.I();
        int I2 = e0Var.I();
        int iH = e0Var.H();
        int iH2 = e0Var.H();
        int I3 = e0Var.I();
        int I4 = e0Var.I();
        int i = ((int) aVarD.b) - 16;
        if (i > 0) {
            bArr = new byte[i];
            rVar.f(bArr, 0, i);
            if (I == 65534 && i == 24) {
                e0 e0Var2 = new e0(bArr);
                e0Var2.I();
                int I5 = e0Var2.I();
                if (I5 != 0 && I5 != I4) {
                    throw w.e("validBits ( " + I5 + ")  != bitsPerSample( " + I4 + ") are not supported");
                }
                int iH3 = e0Var2.H();
                if ((iH3 >> 18) != 0) {
                    throw w.e("invalid channel mask " + iH3);
                }
                if (iH3 != 0 && Integer.bitCount(iH3) != I2) {
                    throw w.e("invalid number of channels (" + Integer.bitCount(iH3) + ") in channel mask " + iH3);
                }
                I = e0Var2.I();
                byte[] bArr2 = new byte[14];
                e0Var2.u(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, a) && !Arrays.equals(bArr2, b)) {
                    throw w.e("invalid wav format extension guid");
                }
            }
        } else {
            bArr = t0.f;
        }
        byte[] bArr3 = bArr;
        int i2 = I;
        rVar.o((int) (rVar.l() - rVar.getPosition()));
        return new c(i2, I2, iH, iH2, I3, I4, bArr3);
    }

    public static long c(r rVar) throws IOException {
        e0 e0Var = new e0(8);
        a aVarA = a.a(rVar, e0Var);
        if (aVarA.a != 1685272116) {
            rVar.i();
            return -1L;
        }
        rVar.n(8);
        e0Var.f0(0);
        rVar.f(e0Var.f(), 0, 8);
        long jE = e0Var.E();
        rVar.o(((int) aVarA.b) + 8);
        return jE;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private static a d(int i, r rVar, e0 e0Var) throws w, IOException {
        a aVarA = a.a(rVar, e0Var);
        while (aVarA.a != i) {
            v.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.a);
            long j = aVarA.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw w.e("Chunk is too large (~2GB+) to skip; id: " + aVarA.a);
            }
            rVar.o((int) j2);
            aVarA = a.a(rVar, e0Var);
        }
        return aVarA;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    public static Pair<Long, Long> e(r rVar) throws w, IOException {
        rVar.i();
        a aVarD = d(1684108385, rVar, new e0(8));
        rVar.o(8);
        return Pair.create(Long.valueOf(rVar.getPosition()), Long.valueOf(aVarD.b));
    }
}
