package p023e1;

import K0.x;
import N0.G;
import N0.m;
import N0.v;
import android.util.Base64;
import androidx.media3.common.ParserException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import v5.t;

/* JADX INFO: compiled from: VorbisUtil.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public final class S {

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f17026a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f17027b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17028c;

        public a(String str, String[] strArr, int i5) {
            this.f17026a = str;
            this.f17027b = strArr;
            this.f17028c = i5;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f17029a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17030b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17031c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f17032d;

        public b(boolean z4, int i5, int i6, int i7) {
            this.f17029a = z4;
            this.f17030b = i5;
            this.f17031c = i6;
            this.f17032d = i7;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f17033a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f17034b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f17035c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f17036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f17037e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f17038f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f17039g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f17040h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f17041i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f17042j;

        public c(int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, boolean z4, byte[] bArr) {
            this.f17033a = i5;
            this.f17034b = i6;
            this.f17035c = i7;
            this.f17036d = i8;
            this.f17037e = i9;
            this.f17038f = i10;
            this.f17039g = i11;
            this.f17040h = i12;
            this.f17041i = z4;
            this.f17042j = bArr;
        }
    }

    public static int[] a(int i5) {
        if (i5 == 3) {
            return new int[]{0, 2, 1};
        }
        if (i5 == 5) {
            return new int[]{0, 2, 1, 3, 4};
        }
        if (i5 == 6) {
            return new int[]{0, 2, 1, 5, 3, 4};
        }
        if (i5 == 7) {
            return new int[]{0, 2, 1, 6, 5, 3, 4};
        }
        if (i5 != 8) {
            return null;
        }
        return new int[]{0, 2, 1, 7, 5, 6, 3, 4};
    }

    public static int b(int i5) {
        int i6 = 0;
        while (i5 > 0) {
            i6++;
            i5 >>>= 1;
        }
        return i6;
    }

    private static long c(long j5, long j6) {
        return (long) Math.floor(Math.pow(j5, 1.0d / j6));
    }

    public static x d(List<String> list) {
        ArrayList arrayList = new ArrayList();
        for (int i5 = 0; i5 < list.size(); i5++) {
            String str = list.get(i5);
            String[] strArrB1 = G.b1(str, "=");
            if (strArrB1.length != 2) {
                m.h("VorbisUtil", "Failed to parse Vorbis comment: " + str);
            } else if (strArrB1[0].equals("METADATA_BLOCK_PICTURE")) {
                try {
                    arrayList.add(p081q1.a.a(new v(Base64.decode(strArrB1[1], 0))));
                } catch (RuntimeException e5) {
                    m.i("VorbisUtil", "Failed to parse vorbis picture", e5);
                }
            } else {
                arrayList.add(new p105v1.a(strArrB1[0], strArrB1[1]));
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new x(arrayList);
    }

    public static t<byte[]> e(byte[] bArr) {
        v vVar = new v(bArr);
        vVar.V(1);
        int i5 = 0;
        while (vVar.a() > 0 && vVar.j() == 255) {
            i5 += 255;
            vVar.V(1);
        }
        int iH = i5 + vVar.H();
        int i6 = 0;
        while (vVar.a() > 0 && vVar.j() == 255) {
            i6 += 255;
            vVar.V(1);
        }
        int iH2 = i6 + vVar.H();
        byte[] bArr2 = new byte[iH];
        int iF = vVar.f();
        System.arraycopy(bArr, iF, bArr2, 0, iH);
        int i7 = iF + iH + iH2;
        int length = bArr.length - i7;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, i7, bArr3, 0, length);
        return t.D(bArr2, bArr3);
    }

    private static void f(Q q5) throws ParserException {
        int iD = q5.d(6) + 1;
        for (int i5 = 0; i5 < iD; i5++) {
            int iD2 = q5.d(16);
            if (iD2 == 0) {
                q5.e(8);
                q5.e(16);
                q5.e(16);
                q5.e(6);
                q5.e(8);
                int iD3 = q5.d(4) + 1;
                for (int i6 = 0; i6 < iD3; i6++) {
                    q5.e(8);
                }
            } else {
                if (iD2 != 1) {
                    throw ParserException.a("floor type greater than 1 not decodable: " + iD2, null);
                }
                int iD4 = q5.d(5);
                int[] iArr = new int[iD4];
                int i7 = -1;
                for (int i8 = 0; i8 < iD4; i8++) {
                    int iD5 = q5.d(4);
                    iArr[i8] = iD5;
                    if (iD5 > i7) {
                        i7 = iD5;
                    }
                }
                int i9 = i7 + 1;
                int[] iArr2 = new int[i9];
                for (int i10 = 0; i10 < i9; i10++) {
                    iArr2[i10] = q5.d(3) + 1;
                    int iD6 = q5.d(2);
                    if (iD6 > 0) {
                        q5.e(8);
                    }
                    for (int i11 = 0; i11 < (1 << iD6); i11++) {
                        q5.e(8);
                    }
                }
                q5.e(2);
                int iD7 = q5.d(4);
                int i12 = 0;
                int i13 = 0;
                for (int i14 = 0; i14 < iD4; i14++) {
                    i12 += iArr2[iArr[i14]];
                    while (i13 < i12) {
                        q5.e(iD7);
                        i13++;
                    }
                }
            }
        }
    }

    private static void g(int i5, Q q5) throws ParserException {
        int iD = q5.d(6) + 1;
        for (int i6 = 0; i6 < iD; i6++) {
            int iD2 = q5.d(16);
            if (iD2 != 0) {
                m.c("VorbisUtil", "mapping type other than 0 not supported: " + iD2);
            } else {
                int iD3 = q5.c() ? q5.d(4) + 1 : 1;
                if (q5.c()) {
                    int iD4 = q5.d(8) + 1;
                    for (int i7 = 0; i7 < iD4; i7++) {
                        int i8 = i5 - 1;
                        q5.e(b(i8));
                        q5.e(b(i8));
                    }
                }
                if (q5.d(2) != 0) {
                    throw ParserException.a("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i9 = 0; i9 < i5; i9++) {
                        q5.e(4);
                    }
                }
                for (int i10 = 0; i10 < iD3; i10++) {
                    q5.e(8);
                    q5.e(8);
                    q5.e(8);
                }
            }
        }
    }

    private static b[] h(Q q5) {
        int iD = q5.d(6) + 1;
        b[] bVarArr = new b[iD];
        for (int i5 = 0; i5 < iD; i5++) {
            bVarArr[i5] = new b(q5.c(), q5.d(16), q5.d(16), q5.d(8));
        }
        return bVarArr;
    }

    private static void i(Q q5) throws ParserException {
        int iD = q5.d(6) + 1;
        for (int i5 = 0; i5 < iD; i5++) {
            if (q5.d(16) > 2) {
                throw ParserException.a("residueType greater than 2 is not decodable", null);
            }
            q5.e(24);
            q5.e(24);
            q5.e(24);
            int iD2 = q5.d(6) + 1;
            q5.e(8);
            int[] iArr = new int[iD2];
            for (int i6 = 0; i6 < iD2; i6++) {
                iArr[i6] = ((q5.c() ? q5.d(5) : 0) * 8) + q5.d(3);
            }
            for (int i7 = 0; i7 < iD2; i7++) {
                for (int i8 = 0; i8 < 8; i8++) {
                    if ((iArr[i7] & (1 << i8)) != 0) {
                        q5.e(8);
                    }
                }
            }
        }
    }

    public static a j(v vVar) throws ParserException {
        return k(vVar, true, true);
    }

    public static a k(v vVar, boolean z4, boolean z5) throws ParserException {
        if (z4) {
            o(3, vVar, false);
        }
        String strE = vVar.E((int) vVar.x());
        int length = strE.length();
        long jX = vVar.x();
        String[] strArr = new String[(int) jX];
        int length2 = length + 15;
        for (int i5 = 0; i5 < jX; i5++) {
            String strE2 = vVar.E((int) vVar.x());
            strArr[i5] = strE2;
            length2 = length2 + 4 + strE2.length();
        }
        if (z5 && (vVar.H() & 1) == 0) {
            throw ParserException.a("framing bit expected to be set", null);
        }
        return new a(strE, strArr, length2 + 1);
    }

    public static c l(v vVar) throws ParserException {
        o(1, vVar, false);
        int iY = vVar.y();
        int iH = vVar.H();
        int iY2 = vVar.y();
        int iU = vVar.u();
        if (iU <= 0) {
            iU = -1;
        }
        int iU2 = vVar.u();
        if (iU2 <= 0) {
            iU2 = -1;
        }
        int iU3 = vVar.u();
        if (iU3 <= 0) {
            iU3 = -1;
        }
        int iH2 = vVar.H();
        return new c(iY, iH, iY2, iU, iU2, iU3, (int) Math.pow(2.0d, iH2 & 15), (int) Math.pow(2.0d, (iH2 & 240) >> 4), (vVar.H() & 1) > 0, Arrays.copyOf(vVar.e(), vVar.g()));
    }

    public static b[] m(v vVar, int i5) throws ParserException {
        o(5, vVar, false);
        int iH = vVar.H() + 1;
        Q q5 = new Q(vVar.e());
        q5.e(vVar.f() * 8);
        for (int i6 = 0; i6 < iH; i6++) {
            n(q5);
        }
        int iD = q5.d(6) + 1;
        for (int i7 = 0; i7 < iD; i7++) {
            if (q5.d(16) != 0) {
                throw ParserException.a("placeholder of time domain transforms not zeroed out", null);
            }
        }
        f(q5);
        i(q5);
        g(i5, q5);
        b[] bVarArrH = h(q5);
        if (q5.c()) {
            return bVarArrH;
        }
        throw ParserException.a("framing bit after modes not set as expected", null);
    }

    private static void n(Q q5) throws ParserException {
        long jC;
        if (q5.d(24) != 5653314) {
            throw ParserException.a("expected code book to start with [0x56, 0x43, 0x42] at " + q5.b(), null);
        }
        int iD = q5.d(16);
        int iD2 = q5.d(24);
        int iD3 = 0;
        if (q5.c()) {
            q5.e(5);
            while (iD3 < iD2) {
                iD3 += q5.d(b(iD2 - iD3));
            }
        } else {
            boolean zC = q5.c();
            while (iD3 < iD2) {
                if (!zC) {
                    q5.e(5);
                } else if (q5.c()) {
                    q5.e(5);
                }
                iD3++;
            }
        }
        int iD4 = q5.d(4);
        if (iD4 > 2) {
            throw ParserException.a("lookup type greater than 2 not decodable: " + iD4, null);
        }
        if (iD4 == 1 || iD4 == 2) {
            q5.e(32);
            q5.e(32);
            int iD5 = q5.d(4) + 1;
            q5.e(1);
            if (iD4 == 1) {
                jC = iD != 0 ? c(iD2, iD) : 0L;
            } else {
                jC = ((long) iD) * ((long) iD2);
            }
            q5.e((int) (jC * ((long) iD5)));
        }
    }

    public static boolean o(int i5, v vVar, boolean z4) throws ParserException {
        if (vVar.a() < 7) {
            if (z4) {
                return false;
            }
            throw ParserException.a("too short header: " + vVar.a(), null);
        }
        if (vVar.H() != i5) {
            if (z4) {
                return false;
            }
            throw ParserException.a("expected header type " + Integer.toHexString(i5), null);
        }
        if (vVar.H() == 118 && vVar.H() == 111 && vVar.H() == 114 && vVar.H() == 98 && vVar.H() == 105 && vVar.H() == 115) {
            return true;
        }
        if (z4) {
            return false;
        }
        throw ParserException.a("expected characters 'vorbis'", null);
    }
}
