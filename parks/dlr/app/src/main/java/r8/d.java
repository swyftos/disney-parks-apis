package r8;

import android.util.Pair;
import com.google.common.base.s;
import e6.w;
import h6.c0;
import h6.q0;
import h6.t;
import j7.r;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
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

        public static a a(r rVar, c0 c0Var) throws IOException {
            rVar.peekFully(c0Var.f(), 0, 8);
            c0Var.f0(0);
            return new a(c0Var.z(), c0Var.G());
        }
    }

    public static boolean a(r rVar) throws IOException {
        c0 c0Var = new c0(8);
        int i = a.a(rVar, c0Var).a;
        if (i != 1380533830 && i != 1380333108) {
            return false;
        }
        rVar.peekFully(c0Var.f(), 0, 4);
        c0Var.f0(0);
        int iZ = c0Var.z();
        if (iZ == 1463899717) {
            return true;
        }
        t.c("WavHeaderReader", "Unsupported form type: " + iZ);
        return false;
    }

    public static c b(r rVar) throws IOException {
        byte[] bArr;
        c0 c0Var = new c0(16);
        a aVarD = d(1718449184, rVar, c0Var);
        s.y(aVarD.b >= 16);
        rVar.peekFully(c0Var.f(), 0, 16);
        c0Var.f0(0);
        int I = c0Var.I();
        int I2 = c0Var.I();
        int iH = c0Var.H();
        int iH2 = c0Var.H();
        int I3 = c0Var.I();
        int I4 = c0Var.I();
        int i = ((int) aVarD.b) - 16;
        if (i > 0) {
            bArr = new byte[i];
            rVar.peekFully(bArr, 0, i);
            if (I == 65534 && i == 24) {
                c0 c0Var2 = new c0(bArr);
                c0Var2.I();
                int I5 = c0Var2.I();
                if (I5 != 0 && I5 != I4) {
                    throw w.e("validBits ( " + I5 + ")  != bitsPerSample( " + I4 + ") are not supported");
                }
                int iH3 = c0Var2.H();
                if ((iH3 >> 18) != 0) {
                    throw w.e("invalid channel mask " + iH3);
                }
                if (iH3 != 0 && Integer.bitCount(iH3) != I2) {
                    throw w.e("invalid number of channels (" + Integer.bitCount(iH3) + ") in channel mask " + iH3);
                }
                I = c0Var2.I();
                byte[] bArr2 = new byte[14];
                c0Var2.u(bArr2, 0, 14);
                if (!Arrays.equals(bArr2, a) && !Arrays.equals(bArr2, b)) {
                    throw w.e("invalid wav format extension guid");
                }
            }
        } else {
            bArr = q0.f;
        }
        byte[] bArr3 = bArr;
        int i2 = I;
        rVar.skipFully((int) (rVar.getPeekPosition() - rVar.getPosition()));
        return new c(i2, I2, iH, iH2, I3, I4, bArr3);
    }

    public static long c(r rVar) throws IOException {
        c0 c0Var = new c0(8);
        a aVarA = a.a(rVar, c0Var);
        if (aVarA.a != 1685272116) {
            rVar.resetPeekPosition();
            return -1L;
        }
        rVar.advancePeekPosition(8);
        c0Var.f0(0);
        rVar.peekFully(c0Var.f(), 0, 8);
        long jE = c0Var.E();
        rVar.skipFully(((int) aVarA.b) + 8);
        return jE;
    }

    private static a d(int i, r rVar, c0 c0Var) throws IOException {
        a aVarA = a.a(rVar, c0Var);
        while (aVarA.a != i) {
            t.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.a);
            long j = aVarA.b;
            long j2 = 8 + j;
            if (j % 2 != 0) {
                j2 = 9 + j;
            }
            if (j2 > 2147483647L) {
                throw w.e("Chunk is too large (~2GB+) to skip; id: " + aVarA.a);
            }
            rVar.skipFully((int) j2);
            aVarA = a.a(rVar, c0Var);
        }
        return aVarA;
    }

    public static Pair<Long, Long> e(r rVar) throws IOException {
        rVar.resetPeekPosition();
        a aVarD = d(1684108385, rVar, new c0(8));
        rVar.skipFully(8);
        return Pair.create(Long.valueOf(rVar.getPosition()), Long.valueOf(aVarD.b));
    }
}
