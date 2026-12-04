package L1;

import N0.C0574a;
import N0.G;
import N0.m;
import N0.v;
import android.util.Pair;
import androidx.media3.common.ParserException;
import java.io.IOException;
import p023e1.InterfaceC1162q;

/* JADX INFO: compiled from: WavHeaderReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
final class d {

    /* JADX INFO: compiled from: WavHeaderReader.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f2723a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f2724b;

        private a(int i5, long j5) {
            this.f2723a = i5;
            this.f2724b = j5;
        }

        public static a a(InterfaceC1162q interfaceC1162q, v vVar) throws IOException {
            interfaceC1162q.o(vVar.e(), 0, 8);
            vVar.U(0);
            return new a(vVar.q(), vVar.x());
        }
    }

    public static boolean a(InterfaceC1162q interfaceC1162q) throws IOException {
        v vVar = new v(8);
        int i5 = a.a(interfaceC1162q, vVar).f2723a;
        if (i5 != 1380533830 && i5 != 1380333108) {
            return false;
        }
        interfaceC1162q.o(vVar.e(), 0, 4);
        vVar.U(0);
        int iQ = vVar.q();
        if (iQ == 1463899717) {
            return true;
        }
        m.c("WavHeaderReader", "Unsupported form type: " + iQ);
        return false;
    }

    public static c b(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArr;
        v vVar = new v(16);
        a aVarD = d(1718449184, interfaceC1162q, vVar);
        C0574a.g(aVarD.f2724b >= 16);
        interfaceC1162q.o(vVar.e(), 0, 16);
        vVar.U(0);
        int iZ = vVar.z();
        int iZ2 = vVar.z();
        int iY = vVar.y();
        int iY2 = vVar.y();
        int iZ3 = vVar.z();
        int iZ4 = vVar.z();
        int i5 = ((int) aVarD.f2724b) - 16;
        if (i5 > 0) {
            bArr = new byte[i5];
            interfaceC1162q.o(bArr, 0, i5);
        } else {
            bArr = G.f3057f;
        }
        byte[] bArr2 = bArr;
        interfaceC1162q.m((int) (interfaceC1162q.j() - interfaceC1162q.getPosition()));
        return new c(iZ, iZ2, iY, iY2, iZ3, iZ4, bArr2);
    }

    public static long c(InterfaceC1162q interfaceC1162q) throws IOException {
        v vVar = new v(8);
        a aVarA = a.a(interfaceC1162q, vVar);
        if (aVarA.f2723a != 1685272116) {
            interfaceC1162q.g();
            return -1L;
        }
        interfaceC1162q.k(8);
        vVar.U(0);
        interfaceC1162q.o(vVar.e(), 0, 8);
        long jV = vVar.v();
        interfaceC1162q.m(((int) aVarA.f2724b) + 8);
        return jV;
    }

    private static a d(int i5, InterfaceC1162q interfaceC1162q, v vVar) throws IOException {
        a aVarA = a.a(interfaceC1162q, vVar);
        while (aVarA.f2723a != i5) {
            m.h("WavHeaderReader", "Ignoring unknown WAV chunk: " + aVarA.f2723a);
            long j5 = aVarA.f2724b;
            long j6 = 8 + j5;
            if (j5 % 2 != 0) {
                j6 = 9 + j5;
            }
            if (j6 > 2147483647L) {
                throw ParserException.c("Chunk is too large (~2GB+) to skip; id: " + aVarA.f2723a);
            }
            interfaceC1162q.m((int) j6);
            aVarA = a.a(interfaceC1162q, vVar);
        }
        return aVarA;
    }

    public static Pair<Long, Long> e(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.g();
        a aVarD = d(1684108385, interfaceC1162q, new v(8));
        interfaceC1162q.m(8);
        return Pair.create(Long.valueOf(interfaceC1162q.getPosition()), Long.valueOf(aVarD.f2724b));
    }
}
