package j7;

import android.util.Base64;
import com.assaabloy.seos.access.apdu.ApduCommand;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: dlr-dex\classes13.dex */
public final class x0 {

    public static final class a {
        public final String a;
        public final String[] b;
        public final int c;

        public a(String str, String[] strArr, int i) {
            this.a = str;
            this.b = strArr;
            this.c = i;
        }
    }

    public static final class b {
        public final boolean a;
        public final int b;
        public final int c;
        public final int d;

        public b(boolean z, int i, int i2, int i3) {
            this.a = z;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public static final class c {
        public final int a;
        public final int b;
        public final int c;
        public final int d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final boolean i;
        public final byte[] j;

        public c(int i, int i2, int i3, int i4, int i5, int i10, int i11, int i12, boolean z, byte[] bArr) {
            this.a = i;
            this.b = i2;
            this.c = i3;
            this.d = i4;
            this.e = i5;
            this.f = i10;
            this.g = i11;
            this.h = i12;
            this.i = z;
            this.j = bArr;
        }
    }

    public static int[] a(int i) {
        if (i == 3) {
            return new int[]{0, 2, 1};
        }
        if (i == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int b(int i) {
        int i2 = 0;
        while (i > 0) {
            i2++;
            i >>>= 1;
        }
        return i2;
    }

    private static long c(long j, long j2) {
        return (long) Math.floor(Math.pow(j, 1.0d / j2));
    }

    public static e6.u d(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            String[] strArrT1 = h6.q0.t1(str, "=");
            if (strArrT1.length != 2) {
                h6.t.h("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrT1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(v7.a.b(new h6.c0(Base64.decode(strArrT1[1], 0))));
                } catch (RuntimeException e) {
                    h6.t.i("VorbisUtil", "Failed to parse vorbis picture", e);
                }
            } else {
                arrayList.add(new a8.a(strArrT1[0], strArrT1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new e6.u(arrayList);
    }

    public static com.google.common.collect.v0<byte[]> e(byte[] bArr) {
        h6.c0 c0Var = new h6.c0(bArr);
        c0Var.g0(1);
        int i = 0;
        while (c0Var.a() > 0 && c0Var.q() == 255) {
            i += ApduCommand.APDU_DATA_MAX_LENGTH;
            c0Var.g0(1);
        }
        int iQ = i + c0Var.Q();
        int i2 = 0;
        while (c0Var.a() > 0 && c0Var.q() == 255) {
            i2 += ApduCommand.APDU_DATA_MAX_LENGTH;
            c0Var.g0(1);
        }
        int iQ2 = i2 + c0Var.Q();
        byte[] bArr2 = new byte[iQ];
        int iG = c0Var.g();
        System.arraycopy(bArr, iG, bArr2, 0, iQ);
        int i3 = iG + iQ + iQ2;
        int length = bArr.length - i3;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i3, bArr3, 0, length);
        return com.google.common.collect.v0.A(bArr2, bArr3);
    }

    private static void f(w0 w0Var) throws e6.w {
        int iD = w0Var.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            int iD2 = w0Var.d(16);
            if (iD2 == 0) {
                w0Var.e(8);
                w0Var.e(16);
                w0Var.e(16);
                w0Var.e(6);
                w0Var.e(8);
                int iD3 = w0Var.d(4) + 1;
                for (int i2 = 0; i2 < iD3; i2++) {
                    w0Var.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw e6.w.a("floor type greater than 1 not decodable: " + iD2, null);
                }
                int iD4 = w0Var.d(5);
                int[] iArr = new int[iD4];
                int i3 = -1;
                for (int i4 = 0; i4 < iD4; i4++) {
                    int iD5 = w0Var.d(4);
                    iArr[i4] = iD5;
                    if (iD5 > i3) {
                        i3 = iD5;
                    }
                }
                int i5 = i3 + 1;
                int[] iArr2 = new int[i5];
                for (int i10 = 0; i10 < i5; i10++) {
                    iArr2[i10] = w0Var.d(3) + 1;
                    int iD6 = w0Var.d(2);
                    if (iD6 > 0) {
                        w0Var.e(8);
                    }
                    for (int i11 = 0; i11 < (1 << iD6); i11++) {
                        w0Var.e(8);
                    }
                }
                w0Var.e(2);
                int iD7 = w0Var.d(4);
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < iD4; i14++) {
                    i12 += iArr2[iArr[i14]];
                    while (i13 < i12) {
                        w0Var.e(iD7);
                        i13++;
                    }
                }
            }
        }
    }

    private static void g(int i, w0 w0Var) throws e6.w {
        int iD = w0Var.d(6) + 1;
        for (int i2 = 0; i2 < iD; i2++) {
            int iD2 = w0Var.d(16);
            if (iD2 != 0) {
                h6.t.c("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = w0Var.c() ? w0Var.d(4) + 1 : 1;
                if (w0Var.c()) {
                    int iD4 = w0Var.d(8) + 1;
                    for (int i3 = 0; i3 < iD4; i3++) {
                        int i4 = i - 1;
                        w0Var.e(b(i4));
                        w0Var.e(b(i4));
                    }
                }
                if (w0Var.d(2) != 0) {
                    throw e6.w.a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i5 = 0; i5 < i; i5++) {
                        w0Var.e(4);
                    }
                }
                for (int i10 = 0; i10 < iD3; i10++) {
                    w0Var.e(8);
                    w0Var.e(8);
                    w0Var.e(8);
                }
            }
        }
    }

    private static b[] h(w0 w0Var) {
        int iD = w0Var.d(6) + 1;
        b[] bVarArr = new b[iD];
        for (int i = 0; i < iD; i++) {
            bVarArr[i] = new b(w0Var.c(), w0Var.d(16), w0Var.d(16), w0Var.d(8));
        }
        return bVarArr;
    }

    private static void i(w0 w0Var) throws e6.w {
        int iD = w0Var.d(6) + 1;
        for (int i = 0; i < iD; i++) {
            if (w0Var.d(16) > 2) {
                throw e6.w.a("residueType greater than 2 is not decodable", null);
            }
            w0Var.e(24);
            w0Var.e(24);
            w0Var.e(24);
            int iD2 = w0Var.d(6) + 1;
            w0Var.e(8);
            int[] iArr = new int[iD2];
            for (int i2 = 0; i2 < iD2; i2++) {
                iArr[i2] = ((w0Var.c() ? w0Var.d(5) : 0) * 8) + w0Var.d(3);
            }
            for (int i3 = 0; i3 < iD2; i3++) {
                for (int i4 = 0; i4 < 8; i4++) {
                    if ((iArr[i3] & (1 << i4)) != 0) {
                        w0Var.e(8);
                    }
                }
            }
        }
    }

    public static a j(h6.c0 c0Var) throws e6.w {
        return k(c0Var, true, true);
    }

    public static a k(h6.c0 c0Var, boolean z, boolean z2) throws e6.w {
        if (z) {
            o(3, c0Var, false);
        }
        String strN = c0Var.N((int) c0Var.G());
        int length = strN.length();
        long jG = c0Var.G();
        String[] strArr = new String[(int) jG];
        int length2 = length + 15;
        for (int i = 0; i < jG; i++) {
            String strN2 = c0Var.N((int) c0Var.G());
            strArr[i] = strN2;
            length2 = length2 + 4 + strN2.length();
        }
        if (z2 && (c0Var.Q() & 1) == 0) {
            throw e6.w.a("framing bit expected to be set", null);
        }
        return new a(strN, strArr, length2 + 1);
    }

    public static c l(h6.c0 c0Var) throws e6.w {
        o(1, c0Var, false);
        int iH = c0Var.H();
        int iQ = c0Var.Q();
        int iH2 = c0Var.H();
        int iD = c0Var.D();
        if (iD <= 0) {
            iD = -1;
        }
        int iD2 = c0Var.D();
        if (iD2 <= 0) {
            iD2 = -1;
        }
        int iD3 = c0Var.D();
        if (iD3 <= 0) {
            iD3 = -1;
        }
        int iQ2 = c0Var.Q();
        return new c(iH, iQ, iH2, iD, iD2, iD3, (int) Math.pow(2.0d, iQ2 & 15), (int) Math.pow(2.0d, (iQ2 & 240) >> 4), (c0Var.Q() & 1) > 0, Arrays.copyOf(c0Var.f(), c0Var.j()));
    }

    public static b[] m(h6.c0 c0Var, int i) throws e6.w {
        o(5, c0Var, false);
        int iQ = c0Var.Q() + 1;
        w0 w0Var = new w0(c0Var.f());
        w0Var.e(c0Var.g() * 8);
        for (int i2 = 0; i2 < iQ; i2++) {
            n(w0Var);
        }
        int iD = w0Var.d(6) + 1;
        for (int i3 = 0; i3 < iD; i3++) {
            if (w0Var.d(16) != 0) {
                throw e6.w.a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        f(w0Var);
        i(w0Var);
        g(i, w0Var);
        b[] bVarArrH = h(w0Var);
        if (w0Var.c()) {
            return bVarArrH;
        }
        throw e6.w.a("framing bit after modes not set as expected", null);
    }

    private static void n(w0 w0Var) throws e6.w {
        long jC;
        if (w0Var.d(24) != 5653314) {
            throw e6.w.a("expected code book to start with [0x56, 0x43, 0x42] at " + w0Var.b(), null);
        }
        int iD = w0Var.d(16);
        int iD2 = w0Var.d(24);
        int iD3 = 0;
        if (w0Var.c()) {
            w0Var.e(5);
            while (iD3 < iD2) {
                iD3 += w0Var.d(b(iD2 - iD3));
            }
        } else {
            boolean zC = w0Var.c();
            while (iD3 < iD2) {
                if (!zC) {
                    w0Var.e(5);
                } else if (w0Var.c()) {
                    w0Var.e(5);
                }
                iD3++;
            }
        }
        int iD4 = w0Var.d(4);
        if (iD4 > 2) {
            throw e6.w.a("lookup type greater than 2 not decodable: " + iD4, null);
        }
        if (iD4 == 1 || iD4 == 2) {
            w0Var.e(32);
            w0Var.e(32);
            int iD5 = w0Var.d(4) + 1;
            w0Var.e(1);
            if (iD4 == 1) {
                jC = iD != 0 ? c(iD2, iD) : 0L;
            } else {
                jC = ((long) iD) * ((long) iD2);
            }
            w0Var.e((int) (jC * ((long) iD5)));
        }
    }

    public static boolean o(int i, h6.c0 c0Var, boolean z) throws e6.w {
        if (c0Var.a() < 7) {
            if (z) {
                return false;
            }
            throw e6.w.a("too short header: " + c0Var.a(), null);
        }
        if (c0Var.Q() != i) {
            if (z) {
                return false;
            }
            throw e6.w.a("expected header type " + Integer.toHexString(i), null);
        }
        if (c0Var.Q() == 118 && c0Var.Q() == 111 && c0Var.Q() == 114 && c0Var.Q() == 98 && c0Var.Q() == 105 && c0Var.Q() == 115) {
            return true;
        }
        if (z) {
            return false;
        }
        throw e6.w.a("expected characters 'vorbis'", null);
    }
}
