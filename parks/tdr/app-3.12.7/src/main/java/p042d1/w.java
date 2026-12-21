package p042d1;

import J0.x;
import M0.u;
import M0.v;
import androidx.media3.common.ParserException;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
import p224r1.h;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: FlacMetadataReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class w {

    /* JADX INFO: compiled from: FlacMetadataReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public y f32673a;

        public a(y yVar) {
            this.f32673a = yVar;
        }
    }

    public static boolean a(InterfaceC3282q interfaceC3282q) throws IOException {
        v vVar = new v(4);
        interfaceC3282q.o(vVar.e(), 0, 4);
        return vVar.J() == 1716281667;
    }

    public static int b(InterfaceC3282q interfaceC3282q) throws IOException {
        interfaceC3282q.f();
        v vVar = new v(2);
        interfaceC3282q.o(vVar.e(), 0, 2);
        int iN = vVar.N();
        if ((iN >> 2) == 16382) {
            interfaceC3282q.f();
            return iN;
        }
        interfaceC3282q.f();
        throw ParserException.a("First frame does not start with sync code.", null);
    }

    public static x c(InterfaceC3282q interfaceC3282q, boolean z10) throws Throwable {
        x xVarA = new D().a(interfaceC3282q, z10 ? null : h.f50967b);
        if (xVarA == null || xVarA.e() == 0) {
            return null;
        }
        return xVarA;
    }

    public static x d(InterfaceC3282q interfaceC3282q, boolean z10) throws Throwable {
        interfaceC3282q.f();
        long j10 = interfaceC3282q.j();
        x xVarC = c(interfaceC3282q, z10);
        interfaceC3282q.m((int) (interfaceC3282q.j() - j10));
        return xVarC;
    }

    public static boolean e(InterfaceC3282q interfaceC3282q, a aVar) throws IOException {
        interfaceC3282q.f();
        u uVar = new u(new byte[4]);
        interfaceC3282q.o(uVar.f7467a, 0, 4);
        boolean zG = uVar.g();
        int iH = uVar.h(7);
        int iH2 = uVar.h(24) + 4;
        if (iH == 0) {
            aVar.f32673a = h(interfaceC3282q);
            return zG;
        }
        y yVar = aVar.f32673a;
        if (yVar == null) {
            throw new IllegalArgumentException();
        }
        if (iH == 3) {
            aVar.f32673a = yVar.b(g(interfaceC3282q, iH2));
            return zG;
        }
        if (iH == 4) {
            aVar.f32673a = yVar.c(j(interfaceC3282q, iH2));
            return zG;
        }
        if (iH != 6) {
            interfaceC3282q.m(iH2);
            return zG;
        }
        v vVar = new v(iH2);
        interfaceC3282q.readFully(vVar.e(), 0, iH2);
        vVar.V(4);
        aVar.f32673a = yVar.a(AbstractC5173t.C(p198p1.a.a(vVar)));
        return zG;
    }

    public static y.a f(v vVar) {
        vVar.V(1);
        int iK = vVar.K();
        long jF = ((long) vVar.f()) + ((long) iK);
        int i10 = iK / 18;
        long[] jArrCopyOf = new long[i10];
        long[] jArrCopyOf2 = new long[i10];
        for (int i11 = 0; i11 < i10; i11++) {
            long jA = vVar.A();
            if (jA == -1) {
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                break;
            }
            jArrCopyOf[i11] = jA;
            jArrCopyOf2[i11] = vVar.A();
            vVar.V(2);
        }
        vVar.V((int) (jF - ((long) vVar.f())));
        return new y.a(jArrCopyOf, jArrCopyOf2);
    }

    private static y.a g(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        v vVar = new v(i10);
        interfaceC3282q.readFully(vVar.e(), 0, i10);
        return f(vVar);
    }

    private static y h(InterfaceC3282q interfaceC3282q) throws IOException {
        byte[] bArr = new byte[38];
        interfaceC3282q.readFully(bArr, 0, 38);
        return new y(bArr, 4);
    }

    public static void i(InterfaceC3282q interfaceC3282q) throws IOException {
        v vVar = new v(4);
        interfaceC3282q.readFully(vVar.e(), 0, 4);
        if (vVar.J() != 1716281667) {
            throw ParserException.a("Failed to read FLAC stream marker.", null);
        }
    }

    private static List<String> j(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        v vVar = new v(i10);
        interfaceC3282q.readFully(vVar.e(), 0, i10);
        vVar.V(4);
        return Arrays.asList(S.k(vVar, false, false).f32534b);
    }
}
