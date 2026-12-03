package p023e1;

import K0.x;
import N0.u;
import N0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import p091s1.h;
import v5.t;

/* JADX INFO: compiled from: FlacMetadataReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class w {

    /* JADX INFO: compiled from: FlacMetadataReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y f17166a;

        public a(y yVar) {
            this.f17166a = yVar;
        }
    }

    public static boolean a(InterfaceC1162q interfaceC1162q) throws IOException {
        v vVar = new v(4);
        interfaceC1162q.o(vVar.e(), 0, 4);
        return vVar.J() == 1716281667;
    }

    public static int b(InterfaceC1162q interfaceC1162q) throws IOException {
        interfaceC1162q.g();
        v vVar = new v(2);
        interfaceC1162q.o(vVar.e(), 0, 2);
        int iN = vVar.N();
        if ((iN >> 2) == 16382) {
            interfaceC1162q.g();
            return iN;
        }
        interfaceC1162q.g();
        throw ParserException.a("First frame does not start with sync code.", null);
    }

    public static x c(InterfaceC1162q interfaceC1162q, boolean z4) throws Throwable {
        x xVarA = new D().a(interfaceC1162q, z4 ? null : h.f19778b);
        if (xVarA == null || xVarA.e() == 0) {
            return null;
        }
        return xVarA;
    }

    public static x d(InterfaceC1162q interfaceC1162q, boolean z4) throws Throwable {
        interfaceC1162q.g();
        long j5 = interfaceC1162q.j();
        x xVarC = c(interfaceC1162q, z4);
        interfaceC1162q.m((int) (interfaceC1162q.j() - j5));
        return xVarC;
    }

    public static boolean e(InterfaceC1162q interfaceC1162q, a aVar) throws IOException {
        interfaceC1162q.g();
        u uVar = new u(new byte[4]);
        interfaceC1162q.o(uVar.f3120a, 0, 4);
        boolean zG = uVar.g();
        int iH = uVar.h(7);
        int iH2 = uVar.h(24) + 4;
        if (iH == 0) {
            aVar.f17166a = h(interfaceC1162q);
            return zG;
        }
        y yVar = aVar.f17166a;
        if (yVar == null) {
            throw new IllegalArgumentException();
        }
        if (iH == 3) {
            aVar.f17166a = yVar.b(g(interfaceC1162q, iH2));
            return zG;
        }
        if (iH == 4) {
            aVar.f17166a = yVar.c(j(interfaceC1162q, iH2));
            return zG;
        }
        if (iH != 6) {
            interfaceC1162q.m(iH2);
            return zG;
        }
        v vVar = new v(iH2);
        interfaceC1162q.readFully(vVar.e(), 0, iH2);
        vVar.V(4);
        aVar.f17166a = yVar.a(t.C(p081q1.a.a(vVar)));
        return zG;
    }

    public static y.a f(v vVar) {
        vVar.V(1);
        int iK = vVar.K();
        long jF = ((long) vVar.f()) + ((long) iK);
        int i5 = iK / 18;
        long[] jArrCopyOf = new long[i5];
        long[] jArrCopyOf2 = new long[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            long jA = vVar.A();
            if (jA == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i6);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i6);
                break;
            }
            jArrCopyOf[i6] = jA;
            jArrCopyOf2[i6] = vVar.A();
            vVar.V(2);
        }
        vVar.V((int) (jF - ((long) vVar.f())));
        return new y.a(jArrCopyOf, jArrCopyOf2);
    }

    private static y.a g(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        v vVar = new v(i5);
        interfaceC1162q.readFully(vVar.e(), 0, i5);
        return f(vVar);
    }

    private static y h(InterfaceC1162q interfaceC1162q) throws IOException {
        byte[] bArr = new byte[38];
        interfaceC1162q.readFully(bArr, 0, 38);
        return new y(bArr, 4);
    }

    public static void i(InterfaceC1162q interfaceC1162q) throws IOException {
        v vVar = new v(4);
        interfaceC1162q.readFully(vVar.e(), 0, 4);
        if (vVar.J() != 1716281667) {
            throw ParserException.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> j(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        v vVar = new v(i5);
        interfaceC1162q.readFully(vVar.e(), 0, i5);
        vVar.V(4);
        return Arrays.asList(S.k(vVar, false, false).f17027b);
    }
}
