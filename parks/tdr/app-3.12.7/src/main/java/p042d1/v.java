package p042d1;

import M0.G;
import androidx.media3.common.ParserException;
import java.io.IOException;
import p314y0.e;

/* JADX INFO: compiled from: FlacFrameReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public final class v {

    /* JADX INFO: compiled from: FlacFrameReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f32672a;
    }

    private static boolean a(M0.v vVar, y yVar, int i10) {
        int iJ = j(vVar, i10);
        return iJ != -1 && iJ <= yVar.f32677b;
    }

    private static boolean b(M0.v vVar, int i10) {
        return vVar.H() == G.x(vVar.e(), i10, vVar.f() - 1, 0);
    }

    private static boolean c(M0.v vVar, y yVar, boolean z10, a aVar) {
        try {
            long jO = vVar.O();
            if (!z10) {
                jO *= (long) yVar.f32677b;
            }
            aVar.f32672a = jO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(M0.v vVar, y yVar, int i10, a aVar) {
        int iF = vVar.f();
        long J10 = vVar.J();
        long j10 = J10 >>> 16;
        if (j10 != i10) {
            return false;
        }
        return g((int) ((J10 >> 4) & 15), yVar) && f((int) ((J10 >> 1) & 7), yVar) && !(((J10 & 1) > 1L ? 1 : ((J10 & 1) == 1L ? 0 : -1)) == 0) && c(vVar, yVar, ((j10 & 1) > 1L ? 1 : ((j10 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(vVar, yVar, (int) ((J10 >> 12) & 15)) && e(vVar, yVar, (int) ((J10 >> 8) & 15)) && b(vVar, iF);
    }

    private static boolean e(M0.v vVar, y yVar, int i10) {
        int i11 = yVar.f32680e;
        if (i10 == 0) {
            return true;
        }
        if (i10 <= 11) {
            return i10 == yVar.f32681f;
        }
        if (i10 == 12) {
            return vVar.H() * 1000 == i11;
        }
        if (i10 <= 14) {
            int iN = vVar.N();
            if (i10 == 14) {
                iN *= 10;
            }
            if (iN == i11) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(int i10, y yVar) {
        return i10 == 0 || i10 == yVar.f32684i;
    }

    private static boolean g(int i10, y yVar) {
        if (i10 <= 7) {
            return i10 == yVar.f32682g - 1;
        }
        return i10 <= 10 && yVar.f32682g == 2;
    }

    public static boolean h(InterfaceC3282q interfaceC3282q, y yVar, int i10, a aVar) throws IOException {
        long j10 = interfaceC3282q.j();
        byte[] bArr = new byte[2];
        interfaceC3282q.o(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i10) {
            interfaceC3282q.f();
            interfaceC3282q.k((int) (j10 - interfaceC3282q.getPosition()));
            return false;
        }
        M0.v vVar = new M0.v(16);
        System.arraycopy(bArr, 0, vVar.e(), 0, 2);
        vVar.T(C3283s.c(interfaceC3282q, vVar.e(), 2, 14));
        interfaceC3282q.f();
        interfaceC3282q.k((int) (j10 - interfaceC3282q.getPosition()));
        return d(vVar, yVar, i10, aVar);
    }

    public static long i(InterfaceC3282q interfaceC3282q, y yVar) throws IOException {
        interfaceC3282q.f();
        interfaceC3282q.k(1);
        byte[] bArr = new byte[1];
        interfaceC3282q.o(bArr, 0, 1);
        boolean z10 = (bArr[0] & 1) == 1;
        interfaceC3282q.k(2);
        int i10 = z10 ? 7 : 6;
        M0.v vVar = new M0.v(i10);
        vVar.T(C3283s.c(interfaceC3282q, vVar.e(), 0, i10));
        interfaceC3282q.f();
        a aVar = new a();
        if (c(vVar, yVar, z10, aVar)) {
            return aVar.f32672a;
        }
        throw ParserException.a(null, null);
    }

    public static int j(M0.v vVar, int i10) {
        switch (i10) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i10 - 2);
            case e.STRING_SET_FIELD_NUMBER /* 6 */:
                return vVar.H() + 1;
            case e.DOUBLE_FIELD_NUMBER /* 7 */:
                return vVar.N() + 1;
            case e.BYTES_FIELD_NUMBER /* 8 */:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return 256 << (i10 - 8);
            default:
                return -1;
        }
    }
}
