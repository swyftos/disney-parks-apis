package K1;

import M0.C1466a;
import M0.G;
import M0.m;
import M0.v;
import android.util.Pair;
import androidx.media3.common.ParserException;
import java.io.IOException;
import p042d1.InterfaceC3282q;

/* JADX INFO: compiled from: WavHeaderReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
final class d {

    /* JADX INFO: compiled from: WavHeaderReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f4453a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4454b;

        private a(int i10, long j10) {
            this.f4453a = i10;
            this.f4454b = j10;
        }

        public static a a(InterfaceC3282q interfaceC3282q, v vVar) throws IOException {
            interfaceC3282q.o(vVar.e(), 0, 8);
            vVar.U(0);
            return new a(vVar.q(), vVar.x());
        }
    }

    public static boolean a(InterfaceC3282q interfaceC3282q) throws IOException {
        v vVar = new v(8);
        int i10 = a.a(interfaceC3282q, vVar).f4453a;
        if (i10 != 1380533830 && i10 != 1380333108) {
            return false;
        }
        interfaceC3282q.o(vVar.e(), 0, 4);
        vVar.U(0);
        int iQ = vVar.q();
        if (iQ == 1463899717) {
            return true;
        }
        m.c("WavHeaderReader", "Unsupported form type: " + iQ);
        return false;
    }

    public static c b(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArr;
        v vVar = new v(16);
        a aVarD = d(1718449184, interfaceC3282q, vVar);
        C1466a.g(aVarD.f4454b >= 16);
        interfaceC3282q.o(vVar.e(), 0, 16);
        vVar.U(0);
        int iZ = vVar.z();
        int iZ2 = vVar.z();
        int iY = vVar.y();
        int iY2 = vVar.y();
        int iZ3 = vVar.z();
        int iZ4 = vVar.z();
        int i10 = ((int) aVarD.f4454b) - 16;
        if (i10 > 0) {
            bArr = new byte[i10];
            interfaceC3282q.o(bArr, 0, i10);
        } else {
            bArr = G.f7404f;
        }
        byte[] bArr2 = bArr;
        interfaceC3282q.m((int) (interfaceC3282q.j() - interfaceC3282q.getPosition()));
        return new c(iZ, iZ2, iY, iY2, iZ3, iZ4, bArr2);
    }

    public static long c(InterfaceC3282q interfaceC3282q) throws IOException {
        v vVar = new v(8);
        a aVarA = a.a(interfaceC3282q, vVar);
        if (aVarA.f4453a != 1685272116) {
            interfaceC3282q.f();
            return -1L;
        }
        interfaceC3282q.k(8);
        vVar.U(0);
        interfaceC3282q.o(vVar.e(), 0, 8);
        long jV = vVar.v();
        interfaceC3282q.m(((int) aVarA.f4454b) + 8);
        return jV;
    }

    private static a d(int i10, InterfaceC3282q interfaceC3282q, v vVar) throws IOException {
        a aVarA = a.a(interfaceC3282q, vVar);
        while (aVarA.f4453a != i10) {
            m.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f4453a);
            long j10 = aVarA.f4454b;
            long j11 = 8 + j10;
            if (j10 % 2 != 0) {
                j11 = 9 + j10;
            }
            if (j11 > 2147483647L) {
                throw ParserException.c("Chunk is too large (~2GB+) to skip; id: " + aVarA.f4453a);
            }
            interfaceC3282q.m((int) j11);
            aVarA = a.a(interfaceC3282q, vVar);
        }
        return aVarA;
    }

    public static Pair<Long, Long> e(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.f();
        a aVarD = d(1684108385, interfaceC3282q, new v(8));
        interfaceC3282q.m(8);
        return Pair.create(Long.valueOf(interfaceC3282q.getPosition()), Long.valueOf(aVarD.f4454b));
    }
}
