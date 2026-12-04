package p023e1;

import N0.G;
import androidx.media3.common.ParserException;
import java.io.IOException;
import p123z0.e;

/* JADX INFO: compiled from: FlacFrameReader.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class v {

    /* JADX INFO: compiled from: FlacFrameReader.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f17165a;
    }

    private static boolean a(N0.v vVar, y yVar, int i5) {
        int iJ = j(vVar, i5);
        return iJ != -1 && iJ <= yVar.f17170b;
    }

    private static boolean b(N0.v vVar, int i5) {
        return vVar.H() == G.x(vVar.e(), i5, vVar.f() - 1, 0);
    }

    private static boolean c(N0.v vVar, y yVar, boolean z4, a aVar) {
        try {
            long jO = vVar.O();
            if (!z4) {
                jO *= (long) yVar.f17170b;
            }
            aVar.f17165a = jO;
            return true;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public static boolean d(N0.v vVar, y yVar, int i5, a aVar) {
        int iF = vVar.f();
        long J4 = vVar.J();
        long j5 = J4 >>> 16;
        if (j5 != i5) {
            return false;
        }
        return g((int) ((J4 >> 4) & 15), yVar) && f((int) ((J4 >> 1) & 7), yVar) && !(((J4 & 1) > 1L ? 1 : ((J4 & 1) == 1L ? 0 : -1)) == 0) && c(vVar, yVar, ((j5 & 1) > 1L ? 1 : ((j5 & 1) == 1L ? 0 : -1)) == 0, aVar) && a(vVar, yVar, (int) ((J4 >> 12) & 15)) && e(vVar, yVar, (int) ((J4 >> 8) & 15)) && b(vVar, iF);
    }

    private static boolean e(N0.v vVar, y yVar, int i5) {
        int i6 = yVar.f17173e;
        if (i5 == 0) {
            return true;
        }
        if (i5 <= 11) {
            return i5 == yVar.f17174f;
        }
        if (i5 == 12) {
            return vVar.H() * 1000 == i6;
        }
        if (i5 <= 14) {
            int iN = vVar.N();
            if (i5 == 14) {
                iN *= 10;
            }
            if (iN == i6) {
                return true;
            }
        }
        return false;
    }

    private static boolean f(int i5, y yVar) {
        return i5 == 0 || i5 == yVar.f17177i;
    }

    private static boolean g(int i5, y yVar) {
        if (i5 <= 7) {
            return i5 == yVar.f17175g - 1;
        }
        return i5 <= 10 && yVar.f17175g == 2;
    }

    public static boolean h(InterfaceC1162q interfaceC1162q, y yVar, int i5, a aVar) throws IOException {
        long j5 = interfaceC1162q.j();
        byte[] bArr = new byte[2];
        interfaceC1162q.o(bArr, 0, 2);
        if ((((bArr[0] & 255) << 8) | (bArr[1] & 255)) != i5) {
            interfaceC1162q.g();
            interfaceC1162q.k((int) (j5 - interfaceC1162q.getPosition()));
            return false;
        }
        N0.v vVar = new N0.v(16);
        System.arraycopy(bArr, 0, vVar.e(), 0, 2);
        vVar.T(C1163s.c(interfaceC1162q, vVar.e(), 2, 14));
        interfaceC1162q.g();
        interfaceC1162q.k((int) (j5 - interfaceC1162q.getPosition()));
        return d(vVar, yVar, i5, aVar);
    }

    public static long i(InterfaceC1162q interfaceC1162q, y yVar) throws IOException {
        interfaceC1162q.g();
        interfaceC1162q.k(1);
        byte[] bArr = new byte[1];
        interfaceC1162q.o(bArr, 0, 1);
        boolean z4 = (bArr[0] & 1) == 1;
        interfaceC1162q.k(2);
        int i5 = z4 ? 7 : 6;
        N0.v vVar = new N0.v(i5);
        vVar.T(C1163s.c(interfaceC1162q, vVar.e(), 0, i5));
        interfaceC1162q.g();
        a aVar = new a();
        if (c(vVar, yVar, z4, aVar)) {
            return aVar.f17165a;
        }
        throw ParserException.a(null, null);
    }

    public static int j(N0.v vVar, int i5) {
        switch (i5) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                return 576 << (i5 - 2);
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
                return 256 << (i5 - 8);
            default:
                return -1;
        }
    }
}
