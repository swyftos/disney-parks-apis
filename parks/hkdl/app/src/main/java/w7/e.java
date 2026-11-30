package w7;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import b8.s;
import b8.t;
import com.baidu.platform.comapi.bmsdk.animation.BmTrackAnimation;
import com.baidu.platform.comapi.license.LicenseCode;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.common.base.p;
import com.google.common.collect.j0;
import e7.g0;
import e7.i;
import e7.m0;
import e7.n0;
import e7.o0;
import e7.q;
import e7.r;
import e7.u0;
import e7.v;
import e7.v0;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import x5.u;
import x5.w;
import z5.e0;
import z5.t0;

/* JADX INFO: loaded from: hkdl-dex\classes11.dex */
public class e implements q {

    @Deprecated
    public static final v k0 = new v() { // from class: w7.d
        @Override // e7.v
        public final q[] e() {
            return e.g();
        }
    };
    private static final byte[] l0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] m0 = t0.x0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
    private static final byte[] n0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
    private static final byte[] o0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};
    private static final UUID p0 = new UUID(72057594037932032L, -9223371306706625679L);
    private static final Map<String, Integer> q0;
    private int A;
    private long B;
    private final SparseArray<List<c.a>> C;
    private boolean D;
    private long E;
    private int F;
    private long G;
    private long H;
    private int I;
    private boolean J;
    private long K;
    private long L;
    private long M;
    private boolean N;
    private int O;
    private long P;
    private long Q;
    private int R;
    private int S;
    private int[] T;
    private int U;
    private int V;
    private int W;
    private int X;
    private boolean Y;
    private long Z;
    private final w7.c a;
    private int a0;
    private final g b;
    private int b0;
    private final SparseArray<d> c;
    private int c0;
    private final boolean d;
    private boolean d0;
    private final boolean e;
    private boolean e0;
    private final s.a f;
    private boolean f0;
    private final e0 g;
    private int g0;
    private final e0 h;
    private byte h0;
    private final e0 i;
    private boolean i0;
    private final e0 j;
    private e7.s j0;
    private final e0 k;
    private final e0 l;
    private final e0 m;
    private final e0 n;
    private final e0 o;
    private final e0 p;
    private ByteBuffer q;
    private long r;
    private long s;
    private long t;
    private long u;
    private long v;
    private boolean w;
    private boolean x;
    private d y;
    private boolean z;

    private final class b implements w7.b {
        private b() {
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // w7.b
        public void a(int i) throws w {
            e.this.p(i);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // w7.b
        public void b(int i, double d) throws w {
            e.this.s(i, d);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // w7.b
        public void c(int i, long j) throws w {
            e.this.y(i, j);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // w7.b
        public void d(int i, String str) throws w {
            e.this.I(i, str);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // w7.b
        public void e(int i, long j, long j2) throws w {
            e.this.H(i, j, j2);
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        @Override // w7.b
        public void f(int i, int i2, r rVar) throws w, IOException {
            e.this.n(i, i2, rVar);
        }

        @Override // w7.b
        public int g(int i) {
            return e.this.v(i);
        }

        @Override // w7.b
        public boolean h(int i) {
            return e.this.A(i);
        }
    }

    private static final class c implements n0, i {
        private final e7.g a;
        private final SparseArray<List<a>> b;
        private final long c;
        private final int d;

        private static final class a implements Comparable<a> {
            private final long a;
            private final long b;
            private final long c;

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
            public int compareTo(a aVar) {
                return Long.compare(this.a, aVar.a);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.a == aVar.a && this.b == aVar.b && this.c == aVar.c;
            }

            public int hashCode() {
                return Objects.hash(Long.valueOf(this.a), Long.valueOf(this.b), Long.valueOf(this.c));
            }

            private a(long j, long j2, long j3) {
                this.a = j;
                this.b = j2;
                this.c = j3;
            }
        }

        public c(SparseArray<List<a>> sparseArray, long j, int i, long j2, long j3) {
            this.b = sparseArray;
            this.c = j;
            this.d = i;
            this.a = j(sparseArray, j, i, j2, j3);
        }

        private static e7.g j(SparseArray<List<a>> sparseArray, long j, int i, long j2, long j3) {
            int i2;
            List<a> list = sparseArray.get(i);
            if (list == null || list.isEmpty()) {
                return null;
            }
            int size = list.size();
            int[] iArrCopyOf = new int[size];
            long[] jArrCopyOf = new long[size];
            long[] jArrCopyOf2 = new long[size];
            long[] jArrCopyOf3 = new long[size];
            int i3 = 0;
            for (int i4 = 0; i4 < size; i4++) {
                a aVar = list.get(i4);
                jArrCopyOf3[i4] = aVar.a;
                jArrCopyOf[i4] = aVar.b;
            }
            while (true) {
                i2 = size - 1;
                if (i3 >= i2) {
                    break;
                }
                int i5 = i3 + 1;
                iArrCopyOf[i3] = (int) (jArrCopyOf[i5] - jArrCopyOf[i3]);
                jArrCopyOf2[i3] = jArrCopyOf3[i5] - jArrCopyOf3[i3];
                i3 = i5;
            }
            int i10 = i2;
            while (i10 > 0 && jArrCopyOf3[i10] >= j) {
                i10--;
            }
            iArrCopyOf[i10] = (int) ((j2 + j3) - jArrCopyOf[i10]);
            jArrCopyOf2[i10] = j - jArrCopyOf3[i10];
            if (i10 < i2) {
                z5.v.h("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i11 = i10 + 1;
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i11);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i11);
            }
            return new e7.g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }

        @Override // e7.i
        public e7.g b() {
            return this.a;
        }

        @Override // e7.n0
        public n0.a c(long j) {
            e7.g gVar = this.a;
            return gVar != null ? gVar.c(j) : new n0.a(o0.c);
        }

        @Override // e7.n0
        public boolean d() {
            return k(this.d);
        }

        @Override // e7.n0
        public long i() {
            return this.c;
        }

        public boolean k(int i) {
            List<a> list = this.b.get(i);
            return (list == null || list.isEmpty()) ? false : true;
        }
    }

    protected static final class d {
        public byte[] P;
        public v0 V;
        public boolean X;
        public boolean a;
        public u0 a0;
        public String b;
        public androidx.media3.common.a b0;
        public String c;
        public int c0;
        public int d;
        public int e;
        public int f;
        public int g;
        private int h;
        public boolean i;
        public byte[] j;
        public u0.a k;
        public byte[] l;
        public DrmInitData m;
        public int n = -1;
        public int o = -1;
        public int p = -1;
        public int q = -1;
        public int r = -1;
        public int s = 0;
        public int t = -1;
        public float u = 0.0f;
        public float v = 0.0f;
        public float w = 0.0f;
        public byte[] x = null;
        public int y = -1;
        public boolean z = false;
        public int A = -1;
        public int B = -1;
        public int C = -1;
        public int D = 1000;
        public int E = LicenseCode.CODE_LICENSE_SERVICE_NO_PERMISSION;
        public float F = -1.0f;
        public float G = -1.0f;
        public float H = -1.0f;
        public float I = -1.0f;
        public float J = -1.0f;
        public float K = -1.0f;
        public float L = -1.0f;
        public float M = -1.0f;
        public float N = -1.0f;
        public float O = -1.0f;
        public int Q = 1;
        public int R = -1;
        public int S = 8000;
        public long T = 0;
        public long U = 0;
        public boolean W = false;
        public boolean Y = true;
        private String Z = "eng";

        protected d() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void g() {
            p.s(this.a0);
        }

        private static long h(List<c.a> list, long j, long j2, long j3) {
            long j4;
            long j5;
            if (list.isEmpty()) {
                return -9223372036854775807L;
            }
            int iMin = Math.min(list.size(), 20);
            double d = 0.0d;
            int i = -1;
            for (int i2 = 0; i2 < iMin; i2++) {
                c.a aVar = list.get(i2);
                if (aVar.a > 10000000) {
                    break;
                }
                if (i2 < list.size() - 1) {
                    c.a aVar2 = list.get(i2 + 1);
                    j4 = (aVar2.b + aVar2.c) - (aVar.b + aVar.c);
                    j5 = aVar2.a - aVar.a;
                } else {
                    j4 = (j2 + j3) - (aVar.b + aVar.c);
                    j5 = j - aVar.a;
                }
                if (j5 > 0) {
                    double d2 = j4 / j5;
                    if (d2 > d) {
                        i = i2;
                        d = d2;
                    }
                }
            }
            if (i == -1) {
                return -9223372036854775807L;
            }
            return list.get(i).a;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private byte[] i(String str) throws w {
            byte[] bArr = this.l;
            if (bArr != null) {
                return bArr;
            }
            throw w.a("Missing CodecPrivate for codec " + str, (Throwable) null);
        }

        private byte[] j() {
            if (this.F == -1.0f || this.G == -1.0f || this.H == -1.0f || this.I == -1.0f || this.J == -1.0f || this.K == -1.0f || this.L == -1.0f || this.M == -1.0f || this.N == -1.0f || this.O == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.M * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.N + 0.5f));
            byteBufferOrder.putShort((short) (this.O + 0.5f));
            byteBufferOrder.putShort((short) this.D);
            byteBufferOrder.putShort((short) this.E);
            return bArr;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l(SparseArray<List<c.a>> sparseArray, long j, long j2, long j3) {
            List<c.a> list;
            if (this.e != 2 || (list = sparseArray.get(this.d)) == null || list.isEmpty()) {
                return;
            }
            long jH = h(list, j, j2, j3);
            if (jH != -9223372036854775807L) {
                u uVar = ((androidx.media3.common.a) p.s(this.b0)).l;
                n7.e eVar = new n7.e(jH);
                this.b0 = this.b0.b().r0(uVar == null ? new u(new u.a[]{eVar}) : uVar.a(new u.a[]{eVar})).P();
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private static Pair<String, List<byte[]>> n(e0 e0Var) throws w {
            try {
                e0Var.g0(16);
                long jG = e0Var.G();
                if (jG == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jG == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jG != 826496599) {
                    z5.v.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrF = e0Var.f();
                for (int iG = e0Var.g() + 20; iG < bArrF.length - 4; iG++) {
                    if (bArrF[iG] == 0 && bArrF[iG + 1] == 0 && bArrF[iG + 2] == 1 && bArrF[iG + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrF, iG, bArrF.length)));
                    }
                }
                throw w.a("Failed to find FourCC VC1 initialization data", (Throwable) null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw w.a("Error parsing FourCC private data", (Throwable) null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private static boolean o(e0 e0Var) throws w {
            try {
                int I = e0Var.I();
                if (I == 1) {
                    return true;
                }
                if (I == 65534) {
                    e0Var.f0(24);
                    if (e0Var.J() == e.p0.getMostSignificantBits() && e0Var.J() == e.p0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw w.a("Error parsing MS/ACM codec private", (Throwable) null);
            }
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        private static List<byte[]> p(byte[] bArr) throws w {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw w.a("Error parsing vorbis codec private", (Throwable) null);
                }
                int i3 = 0;
                int i4 = 1;
                while (true) {
                    i = bArr[i4];
                    if ((i & 255) != 255) {
                        break;
                    }
                    i3 += 255;
                    i4++;
                }
                int i5 = i4 + 1;
                int i10 = i3 + (i & 255);
                int i11 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if ((i2 & 255) != 255) {
                        break;
                    }
                    i11 += 255;
                    i5++;
                }
                int i12 = i5 + 1;
                int i13 = i11 + (i2 & 255);
                if (bArr[i12] != 1) {
                    throw w.a("Error parsing vorbis codec private", (Throwable) null);
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, i12, bArr2, 0, i10);
                int i14 = i12 + i10;
                if (bArr[i14] != 3) {
                    throw w.a("Error parsing vorbis codec private", (Throwable) null);
                }
                int i15 = i14 + i13;
                if (bArr[i15] != 5) {
                    throw w.a("Error parsing vorbis codec private", (Throwable) null);
                }
                byte[] bArr3 = new byte[bArr.length - i15];
                System.arraycopy(bArr, i15, bArr3, 0, bArr.length - i15);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw w.a("Error parsing vorbis codec private", (Throwable) null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean r(boolean z) {
            if ("A_OPUS".equals(this.c)) {
                return z;
            }
            return this.g > 0;
        }

        /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:224:0x0455  */
        /* JADX WARN: Code duplicated, block: B:229:0x046e  */
        /* JADX WARN: Code duplicated, block: B:230:0x0471  */
        /* JADX WARN: Code duplicated, block: B:233:0x0480  */
        /* JADX WARN: Code duplicated, block: B:234:0x0491  */
        /* JADX WARN: Code duplicated, block: B:236:0x0497  */
        /* JADX WARN: Code duplicated, block: B:238:0x049b  */
        /* JADX WARN: Code duplicated, block: B:240:0x04a0  */
        /* JADX WARN: Code duplicated, block: B:243:0x04a8  */
        /* JADX WARN: Code duplicated, block: B:245:0x04ad  */
        /* JADX WARN: Code duplicated, block: B:248:0x04b2  */
        /* JADX WARN: Code duplicated, block: B:251:0x04c0  */
        /* JADX WARN: Code duplicated, block: B:254:0x04c6  */
        /* JADX WARN: Code duplicated, block: B:257:0x04f9  */
        /* JADX WARN: Code duplicated, block: B:260:0x0516  */
        /* JADX WARN: Code duplicated, block: B:263:0x051b  */
        /* JADX WARN: Code duplicated, block: B:282:0x0568  */
        /* JADX WARN: Code duplicated, block: B:284:0x058d  */
        /* JADX WARN: Code duplicated, block: B:286:0x0593  */
        /* JADX WARN: Code duplicated, block: B:301:0x05bd  */
        /* JADX WARN: Code duplicated, block: B:306:0x05d8  */
        /* JADX WARN: Code duplicated, block: B:307:0x05db  */
        /* JADX WARN: Code duplicated, block: B:4:0x0015  */
        public void k(int i) throws w {
            byte b;
            int i2;
            List listSingletonList;
            int i3;
            String str;
            int i4;
            List list;
            String str2;
            String str3;
            int i5;
            androidx.media3.common.a.b bVar;
            int i10;
            int i11;
            float f;
            int iIntValue;
            int i12;
            int i13;
            int i14;
            int i15;
            String str4;
            a6.a aVarA;
            String str5 = this.c;
            str5.getClass();
            int iK0 = 3;
            switch (str5) {
                case "V_MPEG4/ISO/AP":
                    b = 0;
                    break;
                case "V_MPEG4/ISO/SP":
                    b = 1;
                    break;
                case "A_MS/ACM":
                    b = 2;
                    break;
                case "A_TRUEHD":
                    b = 3;
                    break;
                case "A_VORBIS":
                    b = 4;
                    break;
                case "A_MPEG/L2":
                    b = 5;
                    break;
                case "A_MPEG/L3":
                    b = 6;
                    break;
                case "V_MS/VFW/FOURCC":
                    b = 7;
                    break;
                case "S_DVBSUB":
                    b = 8;
                    break;
                case "V_MPEG4/ISO/ASP":
                    b = 9;
                    break;
                case "V_MPEG4/ISO/AVC":
                    b = 10;
                    break;
                case "S_VOBSUB":
                    b = 11;
                    break;
                case "A_DTS/LOSSLESS":
                    b = 12;
                    break;
                case "A_AAC":
                    b = 13;
                    break;
                case "A_AC3":
                    b = 14;
                    break;
                case "A_DTS":
                    b = 15;
                    break;
                case "V_AV1":
                    b = 16;
                    break;
                case "V_VP8":
                    b = 17;
                    break;
                case "V_VP9":
                    b = 18;
                    break;
                case "S_HDMV/PGS":
                    b = 19;
                    break;
                case "V_THEORA":
                    b = 20;
                    break;
                case "A_DTS/EXPRESS":
                    b = 21;
                    break;
                case "A_PCM/FLOAT/IEEE":
                    b = 22;
                    break;
                case "A_PCM/INT/BIG":
                    b = 23;
                    break;
                case "A_PCM/INT/LIT":
                    b = 24;
                    break;
                case "S_TEXT/ASS":
                    b = 25;
                    break;
                case "S_TEXT/SSA":
                    b = 26;
                    break;
                case "V_MPEGH/ISO/HEVC":
                    b = 27;
                    break;
                case "S_TEXT/WEBVTT":
                    b = 28;
                    break;
                case "S_TEXT/UTF8":
                    b = 29;
                    break;
                case "V_MPEG2":
                    b = 30;
                    break;
                case "A_EAC3":
                    b = 31;
                    break;
                case "A_FLAC":
                    b = 32;
                    break;
                case "A_OPUS":
                    b = 33;
                    break;
                default:
                    b = -1;
                    break;
            }
            String str6 = "audio/raw";
            switch (b) {
                case 0:
                case 1:
                case 9:
                    i2 = 0;
                    byte[] bArr = this.l;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str6 = "video/mp4v-es";
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null && (aVarA = a6.a.a(new e0(this.P))) != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i16 = (z ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10 || (i13 = this.r) == i10) {
                            f = -1.0f;
                        } else {
                            f = (this.o * i11) / (this.n * i13);
                        }
                        x5.g gVarA = this.z ? new x5.g.b().d(this.A).c(this.C).e(this.B).f(j()).g(this.p).b(this.p).a() : null;
                        if (this.b == null && e.q0.containsKey(this.b)) {
                            iIntValue = ((Integer) e.q0.get(this.b)).intValue();
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0 || Float.compare(this.u, 0.0f) != 0 || Float.compare(this.v, 0.0f) != 0) {
                            i12 = iIntValue;
                        } else if (Float.compare(this.w, 0.0f) == 0) {
                            i12 = i2;
                        } else if (Float.compare(this.w, 90.0f) == 0) {
                            i12 = 90;
                        } else if (Float.compare(this.w, -180.0f) == 0 || Float.compare(this.w, 180.0f) == 0) {
                            i12 = 180;
                        } else if (Float.compare(this.w, -90.0f) == 0) {
                            i12 = 270;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null && !e.q0.containsKey(this.b)) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI0 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI0.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i16).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 2:
                    i2 = 0;
                    if (o(new e0(i(this.c)))) {
                        int iK1 = t0.k0(this.R);
                        if (iK1 == 0) {
                            z5.v.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                        } else {
                            i3 = iK1;
                            listSingletonList = null;
                            str = null;
                            i4 = -1;
                        }
                        if (this.P != null) {
                            str = aVarA.c;
                            str6 = "video/dolby-vision";
                        }
                        str3 = str6;
                        boolean z2 = this.Y;
                        if (this.X) {
                            i5 = 2;
                        } else {
                            i5 = i2;
                        }
                        int i17 = (z2 ? 1 : 0) | i5;
                        bVar = new androidx.media3.common.a.b();
                        if (x5.v.o(str3)) {
                            bVar.T(this.Q).z0(this.S).s0(i3);
                        } else if (x5.v.t(str3)) {
                            if (this.s == 0) {
                                i14 = this.q;
                                i10 = -1;
                                if (i14 == -1) {
                                    i14 = this.n;
                                }
                                this.q = i14;
                                i15 = this.r;
                                if (i15 == -1) {
                                    i15 = this.o;
                                }
                                this.r = i15;
                            } else {
                                i10 = -1;
                            }
                            i11 = this.q;
                            if (i11 != i10) {
                                f = -1.0f;
                            } else {
                                f = -1.0f;
                            }
                            if (this.z) {
                            }
                            if (this.b == null) {
                                iIntValue = i10;
                            } else {
                                iIntValue = i10;
                            }
                            if (this.t == 0) {
                                i12 = iIntValue;
                            } else {
                                i12 = iIntValue;
                            }
                            bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                        } else if (!"application/x-subrip".equals(str3)) {
                            throw w.a("Unexpected MIME type.", (Throwable) null);
                        }
                        if (this.b != null) {
                            bVar.l0(this.b);
                        }
                        androidx.media3.common.a.b bVarI1 = bVar.i0(i);
                        if (this.a) {
                            str4 = "video/webm";
                        } else {
                            str4 = "video/x-matroska";
                        }
                        this.b0 = bVarI1.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i17).k0(listSingletonList).U(str).c0(this.m).P();
                        return;
                    }
                    z5.v.h("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    str6 = "audio/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z3 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i18 = (z3 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI2 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI2.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i18).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 3:
                    i2 = 0;
                    this.V = new v0();
                    str6 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z4 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i19 = (z4 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI3 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI3.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i19).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 4:
                    i2 = 0;
                    listSingletonList = p(i(this.c));
                    str6 = "audio/vorbis";
                    i4 = 8192;
                    str = null;
                    i3 = -1;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z5 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i110 = (z5 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI4 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI4.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i110).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 5:
                    i2 = 0;
                    str6 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i4 = 4096;
                    i3 = -1;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z10 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i111 = (z10 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI5 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI5.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i111).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 6:
                    i2 = 0;
                    str6 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i4 = 4096;
                    i3 = -1;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z11 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i112 = (z11 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI6 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI6.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i112).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 7:
                    i2 = 0;
                    Pair<String, List<byte[]>> pairN = n(new e0(i(this.c)));
                    str6 = (String) pairN.first;
                    listSingletonList = (List) pairN.second;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z12 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i113 = (z12 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI7 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI7.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i113).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 8:
                    byte[] bArr2 = new byte[4];
                    i2 = 0;
                    System.arraycopy(i(this.c), 0, bArr2, 0, 4);
                    listSingletonList = j0.x(bArr2);
                    str = null;
                    str6 = "application/dvbsubs";
                    i4 = -1;
                    i3 = -1;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z13 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i114 = (z13 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI8 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI8.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i114).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 10:
                    e7.d dVarB = e7.d.b(new e0(i(this.c)));
                    list = dVarB.a;
                    this.c0 = dVarB.b;
                    str2 = dVarB.l;
                    str6 = "video/avc";
                    List list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z14 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i115 = (z14 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI9 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI9.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i115).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 11:
                    listSingletonList = j0.x(i(this.c));
                    str = null;
                    str6 = "application/vobsub";
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z15 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i116 = (z15 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI10 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI10.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i116).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 12:
                    str6 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z16 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i117 = (z16 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI11 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI11.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i117).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 13:
                    listSingletonList = Collections.singletonList(i(this.c));
                    e7.a.b bVarF = e7.a.f(this.l);
                    this.S = bVarF.a;
                    this.Q = bVarF.b;
                    str = bVarF.c;
                    str6 = "audio/mp4a-latm";
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z17 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i118 = (z17 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI12 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI12.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i118).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 14:
                    str6 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z18 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i119 = (z18 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI13 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI13.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i119).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 15:
                case 21:
                    this.W = true;
                    str6 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z19 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1110 = (z19 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI14 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI14.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1110).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 16:
                    byte[] bArr3 = this.l;
                    listSingletonList = bArr3 == null ? null : j0.x(bArr3);
                    str6 = "video/av01";
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z110 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1111 = (z110 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI15 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI15.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1111).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 17:
                    str6 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z111 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1112 = (z111 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI16 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI16.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1112).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 18:
                    byte[] bArr4 = this.l;
                    listSingletonList = bArr4 == null ? null : j0.x(bArr4);
                    str6 = "video/x-vnd.on2.vp9";
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z112 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1113 = (z112 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI17 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI17.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1113).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 19:
                    listSingletonList = null;
                    str = null;
                    str6 = "application/pgs";
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z113 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1114 = (z113 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI18 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI18.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1114).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 20:
                    str6 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z114 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1115 = (z114 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI19 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI19.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1115).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 22:
                    if (this.R == 32) {
                        listSingletonList = null;
                        str = null;
                        i4 = -1;
                        i3 = 4;
                    } else {
                        z5.v.h("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                        str6 = "audio/x-unknown";
                        listSingletonList = null;
                        str = null;
                        i4 = -1;
                        i3 = -1;
                    }
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z115 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1116 = (z115 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI110 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI110.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1116).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 23:
                    int i20 = this.R;
                    if (i20 != 8) {
                        if (i20 == 16) {
                            iK0 = 268435456;
                        } else if (i20 == 24) {
                            iK0 = 1342177280;
                        } else {
                            if (i20 != 32) {
                                z5.v.h("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                                str6 = "audio/x-unknown";
                                listSingletonList = null;
                                str = null;
                                i4 = -1;
                                i3 = -1;
                                i2 = 0;
                                if (this.P != null) {
                                    str = aVarA.c;
                                    str6 = "video/dolby-vision";
                                }
                                str3 = str6;
                                boolean z116 = this.Y;
                                if (this.X) {
                                    i5 = 2;
                                } else {
                                    i5 = i2;
                                }
                                int i1117 = (z116 ? 1 : 0) | i5;
                                bVar = new androidx.media3.common.a.b();
                                if (x5.v.o(str3)) {
                                    bVar.T(this.Q).z0(this.S).s0(i3);
                                } else if (x5.v.t(str3)) {
                                    if (this.s == 0) {
                                        i14 = this.q;
                                        i10 = -1;
                                        if (i14 == -1) {
                                            i14 = this.n;
                                        }
                                        this.q = i14;
                                        i15 = this.r;
                                        if (i15 == -1) {
                                            i15 = this.o;
                                        }
                                        this.r = i15;
                                    } else {
                                        i10 = -1;
                                    }
                                    i11 = this.q;
                                    if (i11 != i10) {
                                        f = -1.0f;
                                    } else {
                                        f = -1.0f;
                                    }
                                    if (this.z) {
                                    }
                                    if (this.b == null) {
                                        iIntValue = i10;
                                    } else {
                                        iIntValue = i10;
                                    }
                                    if (this.t == 0) {
                                        i12 = iIntValue;
                                    } else {
                                        i12 = iIntValue;
                                    }
                                    bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                                } else if (!"application/x-subrip".equals(str3)) {
                                    throw w.a("Unexpected MIME type.", (Throwable) null);
                                }
                                if (this.b != null) {
                                    bVar.l0(this.b);
                                }
                                androidx.media3.common.a.b bVarI111 = bVar.i0(i);
                                if (this.a) {
                                    str4 = "video/webm";
                                } else {
                                    str4 = "video/x-matroska";
                                }
                                this.b0 = bVarI111.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1117).k0(listSingletonList).U(str).c0(this.m).P();
                                return;
                            }
                            iK0 = 1610612736;
                        }
                    }
                    listSingletonList = null;
                    str = null;
                    i3 = iK0;
                    i4 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z117 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1118 = (z117 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI112 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI112.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1118).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 24:
                    iK0 = t0.k0(this.R);
                    if (iK0 == 0) {
                        z5.v.h("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
                        str6 = "audio/x-unknown";
                        listSingletonList = null;
                        str = null;
                        i4 = -1;
                        i3 = -1;
                    } else {
                        listSingletonList = null;
                        str = null;
                        i3 = iK0;
                        i4 = -1;
                    }
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z118 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1119 = (z118 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI113 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI113.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i1119).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 25:
                case 26:
                    listSingletonList = j0.z(e.m0, i(this.c));
                    str6 = "text/x-ssa";
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z119 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11110 = (z119 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI114 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI114.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11110).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 27:
                    g0 g0VarA = g0.a(new e0(i(this.c)));
                    list = g0VarA.a;
                    this.c0 = g0VarA.b;
                    str2 = g0VarA.p;
                    str6 = "video/hevc";
                    List list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1110 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11111 = (z1110 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI115 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI115.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11111).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case MapBundleKey.MapLayerType.EMAP_COMPPOI /* 28 */:
                    str6 = "text/vtt";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1111 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11112 = (z1111 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI116 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI116.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11112).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case MapBundleKey.MapLayerType.EMAP_SHARELOCATIONBUBBLE /* 29 */:
                    listSingletonList = null;
                    str = null;
                    str6 = "application/x-subrip";
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1112 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11113 = (z1112 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI117 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI117.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11113).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case MapBundleKey.MapLayerType.EMAP_STREET_POPUP /* 30 */:
                    str6 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1113 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11114 = (z1113 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI118 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI118.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11114).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 31:
                    str6 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1114 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11115 = (z1114 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI119 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI119.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11115).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 32:
                    listSingletonList = Collections.singletonList(i(this.c));
                    str6 = "audio/flac";
                    str = null;
                    i4 = -1;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1115 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11116 = (z1115 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI1110 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI1110.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11116).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                case 33:
                    listSingletonList = new ArrayList(3);
                    listSingletonList.add(i(this.c));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.T).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.U).array());
                    str6 = "audio/opus";
                    i4 = 5760;
                    str = null;
                    i3 = -1;
                    i2 = 0;
                    if (this.P != null) {
                        str = aVarA.c;
                        str6 = "video/dolby-vision";
                    }
                    str3 = str6;
                    boolean z1116 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11117 = (z1116 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (x5.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (x5.v.t(str3)) {
                        if (this.s == 0) {
                            i14 = this.q;
                            i10 = -1;
                            if (i14 == -1) {
                                i14 = this.n;
                            }
                            this.q = i14;
                            i15 = this.r;
                            if (i15 == -1) {
                                i15 = this.o;
                            }
                            this.r = i15;
                        } else {
                            i10 = -1;
                        }
                        i11 = this.q;
                        if (i11 != i10) {
                            f = -1.0f;
                        } else {
                            f = -1.0f;
                        }
                        if (this.z) {
                        }
                        if (this.b == null) {
                            iIntValue = i10;
                        } else {
                            iIntValue = i10;
                        }
                        if (this.t == 0) {
                            i12 = iIntValue;
                        } else {
                            i12 = iIntValue;
                        }
                        bVar.F0(this.n).h0(this.o).u0(f).x0(i12).v0(this.x).B0(this.y).V(gVarA);
                    } else if (!"application/x-subrip".equals(str3)) {
                        throw w.a("Unexpected MIME type.", (Throwable) null);
                    }
                    if (this.b != null) {
                        bVar.l0(this.b);
                    }
                    androidx.media3.common.a.b bVarI1111 = bVar.i0(i);
                    if (this.a) {
                        str4 = "video/webm";
                    } else {
                        str4 = "video/x-matroska";
                    }
                    this.b0 = bVarI1111.W(str4).y0(str3).o0(i4).n0(this.Z).A0(i11117).k0(listSingletonList).U(str).c0(this.m).P();
                    return;
                default:
                    throw w.a("Unrecognized codec identifier.", (Throwable) null);
            }
        }

        public void m() {
            v0 v0Var = this.V;
            if (v0Var != null) {
                v0Var.a(this.a0, this.k);
            }
        }

        public void q() {
            v0 v0Var = this.V;
            if (v0Var != null) {
                v0Var.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        q0 = Collections.unmodifiableMap(map);
    }

    public e(s.a aVar, int i) {
        this(new w7.a(), i, aVar);
    }

    private void B() {
        if (this.x) {
            for (int i = 0; i < this.c.size(); i++) {
                if (this.c.valueAt(i).W) {
                    return;
                }
            }
            ((e7.s) p.s(this.j0)).p();
            this.x = false;
        }
    }

    private boolean C(m0 m0Var, long j) {
        if (this.J) {
            this.L = j;
            m0Var.a = this.K;
            this.J = false;
            return true;
        }
        if (this.z) {
            long j2 = this.L;
            if (j2 != -1) {
                m0Var.a = j2;
                this.L = -1L;
                return true;
            }
        }
        return false;
    }

    private void D(r rVar, int i) throws IOException {
        if (this.i.j() >= i) {
            return;
        }
        if (this.i.b() < i) {
            e0 e0Var = this.i;
            e0Var.d(Math.max(e0Var.b() * 2, i));
        }
        rVar.readFully(this.i.f(), this.i.j(), i - this.i.j());
        this.i.e0(i);
    }

    private void E() {
        this.a0 = 0;
        this.b0 = 0;
        this.c0 = 0;
        this.d0 = false;
        this.e0 = false;
        this.f0 = false;
        this.g0 = 0;
        this.h0 = (byte) 0;
        this.i0 = false;
        this.l.b0(0);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private long F(long j) throws w {
        long j2 = this.t;
        if (j2 != -9223372036854775807L) {
            return t0.k1(j, j2, 1000L);
        }
        throw w.a("Can't scale timecode prior to timecodeScale being set.", (Throwable) null);
    }

    private static void G(String str, long j, byte[] bArr) {
        byte[] bArrT;
        int i;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
                bArrT = t(j, "%01d:%02d:%02d:%02d", 10000L);
                i = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrT = t(j, "%02d:%02d:%02d.%03d", 1000L);
                i = 25;
                break;
            case "S_TEXT/UTF8":
                bArrT = t(j, "%02d:%02d:%02d,%03d", 1000L);
                i = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrT, 0, bArr, i, bArrT.length);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private int J(r rVar, d dVar, int i, boolean z) throws w, IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(dVar.c)) {
            K(rVar, l0, i);
            return r();
        }
        if ("S_TEXT/ASS".equals(dVar.c) || "S_TEXT/SSA".equals(dVar.c)) {
            K(rVar, n0, i);
            return r();
        }
        if ("S_TEXT/WEBVTT".equals(dVar.c)) {
            K(rVar, o0, i);
            return r();
        }
        if (dVar.W) {
            p.s(dVar.b0);
            if (e7.p.f(rVar, i)) {
                dVar.b0 = dVar.b0.b().y0("audio/vnd.dts.hd").P();
            }
            dVar.a0.g(dVar.b0);
            dVar.W = false;
            B();
        }
        u0 u0Var = dVar.a0;
        if (!this.d0) {
            if (dVar.i) {
                this.W &= -1073741825;
                boolean z2 = this.e0;
                int i3 = BmTrackAnimation.TRACK_MOVE_FORWARD;
                if (!z2) {
                    rVar.readFully(this.i.f(), 0, 1);
                    this.a0++;
                    if ((this.i.f()[0] & 128) == 128) {
                        throw w.a("Extension bit is set in signal byte", (Throwable) null);
                    }
                    this.h0 = this.i.f()[0];
                    this.e0 = true;
                }
                byte b2 = this.h0;
                if ((b2 & 1) == 1) {
                    boolean z3 = (b2 & 2) == 2;
                    this.W |= 1073741824;
                    if (!this.i0) {
                        rVar.readFully(this.n.f(), 0, 8);
                        this.a0 += 8;
                        this.i0 = true;
                        byte[] bArrF = this.i.f();
                        if (!z3) {
                            i3 = 0;
                        }
                        bArrF[0] = (byte) (i3 | 8);
                        this.i.f0(0);
                        u0Var.c(this.i, 1, 1);
                        this.b0++;
                        this.n.f0(0);
                        u0Var.c(this.n, 8, 1);
                        this.b0 += 8;
                    }
                    if (z3) {
                        if (!this.f0) {
                            rVar.readFully(this.i.f(), 0, 1);
                            this.a0++;
                            this.i.f0(0);
                            this.g0 = this.i.Q();
                            this.f0 = true;
                        }
                        int i4 = this.g0 * 4;
                        this.i.b0(i4);
                        rVar.readFully(this.i.f(), 0, i4);
                        this.a0 += i4;
                        short s = (short) ((this.g0 / 2) + 1);
                        int i5 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.q;
                        if (byteBuffer == null || byteBuffer.capacity() < i5) {
                            this.q = ByteBuffer.allocate(i5);
                        }
                        this.q.position(0);
                        this.q.putShort(s);
                        int i10 = 0;
                        int i11 = 0;
                        while (true) {
                            i2 = this.g0;
                            if (i10 >= i2) {
                                break;
                            }
                            int iU = this.i.U();
                            if (i10 % 2 == 0) {
                                this.q.putShort((short) (iU - i11));
                            } else {
                                this.q.putInt(iU - i11);
                            }
                            i10++;
                            i11 = iU;
                        }
                        int i12 = (i - this.a0) - i11;
                        if (i2 % 2 == 1) {
                            this.q.putInt(i12);
                        } else {
                            this.q.putShort((short) i12);
                            this.q.putInt(0);
                        }
                        this.o.d0(this.q.array(), i5);
                        u0Var.c(this.o, i5, 1);
                        this.b0 += i5;
                    }
                }
            } else {
                byte[] bArr = dVar.j;
                if (bArr != null) {
                    this.l.d0(bArr, bArr.length);
                }
            }
            if (dVar.r(z)) {
                this.W |= 268435456;
                this.p.b0(0);
                int iJ = (this.l.j() + i) - this.a0;
                this.i.b0(4);
                this.i.f()[0] = (byte) ((iJ >> 24) & 255);
                this.i.f()[1] = (byte) ((iJ >> 16) & 255);
                this.i.f()[2] = (byte) ((iJ >> 8) & 255);
                this.i.f()[3] = (byte) (iJ & 255);
                u0Var.c(this.i, 4, 2);
                this.b0 += 4;
            }
            this.d0 = true;
        }
        int iJ2 = i + this.l.j();
        if (!"V_MPEG4/ISO/AVC".equals(dVar.c) && !"V_MPEGH/ISO/HEVC".equals(dVar.c)) {
            if (dVar.V != null) {
                p.y(this.l.j() == 0);
                dVar.V.d(rVar);
            }
            while (true) {
                int i13 = this.a0;
                if (i13 >= iJ2) {
                    break;
                }
                int iL = L(rVar, u0Var, iJ2 - i13);
                this.a0 += iL;
                this.b0 += iL;
            }
        } else {
            byte[] bArrF2 = this.h.f();
            bArrF2[0] = 0;
            bArrF2[1] = 0;
            bArrF2[2] = 0;
            int i14 = dVar.c0;
            int i15 = 4 - i14;
            while (this.a0 < iJ2) {
                int i16 = this.c0;
                if (i16 == 0) {
                    M(rVar, bArrF2, i15, i14);
                    this.a0 += i14;
                    this.h.f0(0);
                    this.c0 = this.h.U();
                    this.g.f0(0);
                    u0Var.a(this.g, 4);
                    this.b0 += 4;
                } else {
                    int iL2 = L(rVar, u0Var, i16);
                    this.a0 += iL2;
                    this.b0 += iL2;
                    this.c0 -= iL2;
                }
            }
        }
        if ("A_VORBIS".equals(dVar.c)) {
            this.j.f0(0);
            u0Var.a(this.j, 4);
            this.b0 += 4;
        }
        return r();
    }

    private void K(r rVar, byte[] bArr, int i) throws IOException {
        int length = bArr.length + i;
        if (this.m.b() < length) {
            this.m.c0(Arrays.copyOf(bArr, length + i));
        } else {
            System.arraycopy(bArr, 0, this.m.f(), 0, bArr.length);
        }
        rVar.readFully(this.m.f(), bArr.length, i);
        this.m.f0(0);
        this.m.e0(length);
    }

    private int L(r rVar, u0 u0Var, int i) throws IOException {
        int iA = this.l.a();
        if (iA <= 0) {
            return u0Var.d(rVar, i, false);
        }
        int iMin = Math.min(i, iA);
        u0Var.a(this.l, iMin);
        return iMin;
    }

    private void M(r rVar, byte[] bArr, int i, int i2) throws IOException {
        int iMin = Math.min(i2, this.l.a());
        rVar.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.l.u(bArr, i, iMin);
        }
    }

    public static /* synthetic */ q[] g() {
        return new q[]{new e(s.a.a, 2)};
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void k(int i) throws w {
        if (this.D) {
            return;
        }
        throw w.a("Element " + i + " must be in a Cues", (Throwable) null);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    private void l(int i) throws w {
        if (this.y != null) {
            return;
        }
        throw w.a("Element " + i + " must be in a TrackEntry", (Throwable) null);
    }

    private void m() {
        p.s(this.j0);
    }

    private void o(d dVar, long j, int i, int i2, int i3) {
        int iJ;
        v0 v0Var = dVar.V;
        if (v0Var != null) {
            v0Var.c(dVar.a0, j, i, i2, i3, dVar.k);
        } else {
            if ("S_TEXT/UTF8".equals(dVar.c) || "S_TEXT/ASS".equals(dVar.c) || "S_TEXT/SSA".equals(dVar.c) || "S_TEXT/WEBVTT".equals(dVar.c)) {
                if (this.S > 1) {
                    z5.v.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.Q;
                    if (j2 == -9223372036854775807L) {
                        z5.v.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        G(dVar.c, j2, this.m.f());
                        for (int iG = this.m.g(); iG < this.m.j(); iG++) {
                            if (this.m.f()[iG] == 0) {
                                this.m.e0(iG);
                                break;
                            }
                        }
                        u0 u0Var = dVar.a0;
                        e0 e0Var = this.m;
                        u0Var.a(e0Var, e0Var.j());
                        iJ = i2 + this.m.j();
                    }
                }
                iJ = i2;
            } else {
                iJ = i2;
            }
            if ((i & 268435456) != 0) {
                if (this.S > 1) {
                    this.p.b0(0);
                } else {
                    int iJ2 = this.p.j();
                    dVar.a0.c(this.p, iJ2, 2);
                    iJ += iJ2;
                }
            }
            dVar.a0.b(j, i, iJ, i3, dVar.k);
        }
        this.N = true;
    }

    private static int[] q(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private int r() {
        int i = this.b0;
        E();
        return i;
    }

    private static byte[] t(long j, String str, long j2) {
        p.d(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        return t0.x0(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    private static boolean z(String str) {
        str.getClass();
        switch (str) {
            case "V_MPEG4/ISO/AP":
            case "V_MPEG4/ISO/SP":
            case "A_MS/ACM":
            case "A_TRUEHD":
            case "A_VORBIS":
            case "A_MPEG/L2":
            case "A_MPEG/L3":
            case "V_MS/VFW/FOURCC":
            case "S_DVBSUB":
            case "V_MPEG4/ISO/ASP":
            case "V_MPEG4/ISO/AVC":
            case "S_VOBSUB":
            case "A_DTS/LOSSLESS":
            case "A_AAC":
            case "A_AC3":
            case "A_DTS":
            case "V_AV1":
            case "V_VP8":
            case "V_VP9":
            case "S_HDMV/PGS":
            case "V_THEORA":
            case "A_DTS/EXPRESS":
            case "A_PCM/FLOAT/IEEE":
            case "A_PCM/INT/BIG":
            case "A_PCM/INT/LIT":
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
            case "V_MPEGH/ISO/HEVC":
            case "S_TEXT/WEBVTT":
            case "S_TEXT/UTF8":
            case "V_MPEG2":
            case "A_EAC3":
            case "A_FLAC":
            case "A_OPUS":
                return true;
            default:
                return false;
        }
    }

    protected boolean A(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    protected void H(int i, long j, long j2) throws w {
        m();
        if (i == 160) {
            this.Y = false;
            this.Z = 0L;
            return;
        }
        if (i == 174) {
            d dVar = new d();
            this.y = dVar;
            dVar.a = this.w;
            return;
        }
        if (i == 183) {
            if (this.z) {
                return;
            }
            k(i);
            this.F = -1;
            this.G = -1L;
            this.H = -1L;
            return;
        }
        if (i == 187) {
            if (this.z) {
                return;
            }
            k(i);
            this.E = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            this.A = -1;
            this.B = -1L;
            return;
        }
        if (i == 20533) {
            u(i).i = true;
            return;
        }
        if (i == 21968) {
            u(i).z = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.s;
            if (j3 != -1 && j3 != j) {
                throw w.a("Multiple Segment elements not supported", (Throwable) null);
            }
            this.s = j;
            this.r = j2;
            return;
        }
        if (i == 475249515) {
            if (this.z) {
                return;
            }
            this.D = true;
        } else if (i == 524531317 && !this.z) {
            if (this.d && this.K != -1) {
                this.J = true;
            } else {
                this.j0.k(new n0.b(this.v));
                this.z = true;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    protected void I(int i, String str) throws w {
        if (i == 134) {
            u(i).c = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                u(i).b = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                u(i).Z = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.w = Objects.equals(str, "webm");
            return;
        }
        throw w.a("DocType " + str + " not supported", (Throwable) null);
    }

    @Override // e7.q
    public void a(long j, long j2) {
        this.M = -9223372036854775807L;
        this.O = 0;
        this.a.reset();
        this.b.e();
        E();
        this.D = false;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        if (!this.z) {
            this.C.clear();
        }
        for (int i = 0; i < this.c.size(); i++) {
            this.c.valueAt(i).q();
        }
    }

    @Override // e7.q
    public final void b(e7.s sVar) {
        if (this.e) {
            sVar = new t(sVar, this.f);
        }
        this.j0 = sVar;
    }

    @Override // e7.q
    public final int c(r rVar, m0 m0Var) throws IOException {
        this.N = false;
        boolean zA = true;
        while (zA && !this.N) {
            zA = this.a.a(rVar);
            if (zA && C(m0Var, rVar.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i = 0; i < this.c.size(); i++) {
            d dVarValueAt = this.c.valueAt(i);
            dVarValueAt.g();
            dVarValueAt.m();
        }
        return -1;
    }

    @Override // e7.q
    public final boolean f(r rVar) throws IOException {
        return new f().b(rVar);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    /* JADX WARN: Code duplicated, block: B:104:0x0299  */
    protected void n(int i, int i2, r rVar) throws w, IOException {
        int i3;
        int i4;
        int i5;
        int i10;
        int i11;
        int i12;
        long j;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17 = 2;
        int i18 = 0;
        int i19 = 1;
        if (i != 161 && i != 163) {
            if (i == 165) {
                if (this.O != 2) {
                    return;
                }
                x(this.c.get(this.U), this.X, rVar, i2);
                return;
            }
            if (i == 16877) {
                w(u(i), rVar, i2);
                return;
            }
            if (i == 16981) {
                l(i);
                byte[] bArr = new byte[i2];
                this.y.j = bArr;
                rVar.readFully(bArr, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                rVar.readFully(bArr2, 0, i2);
                u(i).k = new u0.a(1, bArr2, 0, 0);
                return;
            }
            if (i == 21419) {
                Arrays.fill(this.k.f(), (byte) 0);
                rVar.readFully(this.k.f(), 4 - i2, i2);
                this.k.f0(0);
                this.A = (int) this.k.S();
                return;
            }
            if (i == 25506) {
                l(i);
                byte[] bArr3 = new byte[i2];
                this.y.l = bArr3;
                rVar.readFully(bArr3, 0, i2);
                return;
            }
            if (i != 30322) {
                throw w.a("Unexpected id: " + i, (Throwable) null);
            }
            l(i);
            byte[] bArr4 = new byte[i2];
            this.y.x = bArr4;
            rVar.readFully(bArr4, 0, i2);
            return;
        }
        int i20 = 8;
        if (this.O == 0) {
            this.U = (int) this.b.d(rVar, false, true, 8);
            this.V = this.b.b();
            this.Q = -9223372036854775807L;
            this.O = 1;
            this.i.b0(0);
        }
        d dVar = this.c.get(this.U);
        if (dVar == null) {
            rVar.o(i2 - this.V);
            this.O = 0;
            return;
        }
        dVar.g();
        if (this.O == 1) {
            D(rVar, 3);
            int i21 = (this.i.f()[2] & 6) >> 1;
            byte b2 = 255;
            if (i21 == 0) {
                this.S = 1;
                int[] iArrQ = q(this.T, 1);
                this.T = iArrQ;
                iArrQ[0] = (i2 - this.V) - 3;
            } else {
                D(rVar, 4);
                int i22 = (this.i.f()[3] & 255) + 1;
                this.S = i22;
                int[] iArrQ2 = q(this.T, i22);
                this.T = iArrQ2;
                if (i21 == 2) {
                    int i23 = (i2 - this.V) - 4;
                    int i24 = this.S;
                    Arrays.fill(iArrQ2, 0, i24, i23 / i24);
                } else {
                    if (i21 == 1) {
                        int i25 = 0;
                        int i26 = 0;
                        int i27 = 4;
                        while (true) {
                            i13 = this.S;
                            if (i25 >= i13 - 1) {
                                break;
                            }
                            this.T[i25] = 0;
                            while (true) {
                                i14 = i27 + 1;
                                D(rVar, i14);
                                int i28 = this.i.f()[i27] & 255;
                                int[] iArr = this.T;
                                i15 = iArr[i25] + i28;
                                iArr[i25] = i15;
                                if (i28 != 255) {
                                    break;
                                } else {
                                    i27 = i14;
                                }
                            }
                            i26 += i15;
                            i25++;
                            i27 = i14;
                        }
                        this.T[i13 - 1] = ((i2 - this.V) - i27) - i26;
                    } else {
                        if (i21 != 3) {
                            throw w.a("Unexpected lacing value: " + i21, (Throwable) null);
                        }
                        int i29 = 0;
                        int i30 = 0;
                        int i31 = 4;
                        while (true) {
                            int i32 = this.S;
                            i3 = i18;
                            if (i29 >= i32 - 1) {
                                i4 = i17;
                                i5 = i19;
                                this.T[i32 - 1] = ((i2 - this.V) - i31) - i30;
                                break;
                            }
                            this.T[i29] = i3;
                            int i33 = i31 + 1;
                            D(rVar, i33);
                            if (this.i.f()[i31] == 0) {
                                throw w.a("No valid varint length mask found", (Throwable) null);
                            }
                            int i34 = i3;
                            while (true) {
                                if (i34 >= i20) {
                                    i10 = i17;
                                    i11 = i19;
                                    i12 = i20;
                                    j = 0;
                                    break;
                                }
                                i12 = i20;
                                int i35 = i19 << (7 - i34);
                                i10 = i17;
                                if ((this.i.f()[i31] & i35) != 0) {
                                    i33 += i34;
                                    D(rVar, i33);
                                    int i36 = i31 + 1;
                                    i11 = i19;
                                    j = this.i.f()[i31] & b2 & (~i35);
                                    while (true) {
                                        int i37 = i36;
                                        if (i37 >= i33) {
                                            break;
                                        }
                                        i36 = i37 + 1;
                                        j = (j << i12) | ((long) (this.i.f()[i37] & b2));
                                        b2 = 255;
                                    }
                                    if (i29 <= 0) {
                                        break;
                                    }
                                    j -= (1 << ((i34 * 7) + 6)) - 1;
                                    break;
                                }
                                i34++;
                                i17 = i10;
                                i20 = i12;
                                b2 = 255;
                            }
                            i31 = i33;
                            if (j < -2147483648L || j > 2147483647L) {
                                throw w.a("EBML lacing sample size out of range.", (Throwable) null);
                            }
                            int i38 = (int) j;
                            int[] iArr2 = this.T;
                            if (i29 != 0) {
                                i38 += iArr2[i29 - 1];
                            }
                            iArr2[i29] = i38;
                            i30 += i38;
                            i29++;
                            i18 = i3;
                            i17 = i10;
                            i20 = i12;
                            i19 = i11;
                            b2 = 255;
                        }
                    }
                    this.P = this.M + F((this.i.f()[i3] << 8) | (this.i.f()[i5] & 255));
                    if (dVar.e != i5 || (i == 163 && (this.i.f()[i4] & 128) == 128)) {
                        i16 = 1;
                    } else {
                        i16 = i3;
                    }
                    this.W = i16;
                    this.O = i4;
                    this.R = i3;
                }
            }
            i4 = 2;
            i3 = 0;
            i5 = 1;
            this.P = this.M + F((this.i.f()[i3] << 8) | (this.i.f()[i5] & 255));
            if (dVar.e != i5) {
                i16 = 1;
            } else {
                i16 = 1;
            }
            this.W = i16;
            this.O = i4;
            this.R = i3;
        }
        if (i == 163) {
            while (true) {
                int i39 = this.R;
                if (i39 >= this.S) {
                    this.O = 0;
                    return;
                }
                int iJ = J(rVar, dVar, this.T[i39], false);
                d dVar2 = dVar;
                o(dVar2, this.P + ((long) ((this.R * dVar.f) / 1000)), this.W, iJ, 0);
                this.R++;
                dVar = dVar2;
            }
        } else {
            while (true) {
                int i40 = this.R;
                if (i40 >= this.S) {
                    return;
                }
                int[] iArr3 = this.T;
                iArr3[i40] = J(rVar, dVar, iArr3[i40], true);
                this.R++;
            }
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    protected void p(int i) throws w {
        int i2;
        m();
        if (i == 160) {
            if (this.O != 2) {
                return;
            }
            d dVar = this.c.get(this.U);
            dVar.g();
            if (this.Z > 0 && "A_OPUS".equals(dVar.c)) {
                this.p.c0(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.Z).array());
            }
            int i3 = 0;
            for (int i4 = 0; i4 < this.S; i4++) {
                i3 += this.T[i4];
            }
            int i5 = 0;
            while (i5 < this.S) {
                long j = this.P + ((long) ((dVar.f * i5) / 1000));
                int i10 = this.W;
                if (i5 == 0 && !this.Y) {
                    i10 |= 1;
                }
                int i11 = this.T[i5];
                int i12 = i3 - i11;
                o(dVar, j, i10, i11, i12);
                i5++;
                i3 = i12;
            }
            this.O = 0;
            return;
        }
        if (i == 174) {
            d dVar2 = (d) p.s(this.y);
            String str = dVar2.c;
            if (str == null) {
                throw w.a("CodecId is missing in TrackEntry element", (Throwable) null);
            }
            if (z(str)) {
                dVar2.k(dVar2.d);
                dVar2.a0 = this.j0.d(dVar2.d, dVar2.e);
                this.c.put(dVar2.d, dVar2);
            }
            this.y = null;
            return;
        }
        if (i == 183) {
            if (this.z) {
                return;
            }
            k(i);
            if (this.E == -9223372036854775807L || (i2 = this.F) == -1 || this.G == -1) {
                return;
            }
            List<c.a> arrayList = this.C.get(i2);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                this.C.put(this.F, arrayList);
            }
            arrayList.add(new c.a(this.E, this.s + this.G, this.H));
            return;
        }
        if (i == 19899) {
            int i13 = this.A;
            if (i13 != -1) {
                long j2 = this.B;
                if (j2 != -1) {
                    if (i13 == 475249515) {
                        this.K = j2;
                        return;
                    }
                    return;
                }
            }
            throw w.a("Mandatory element SeekID or SeekPosition not found", (Throwable) null);
        }
        if (i == 25152) {
            l(i);
            d dVar3 = this.y;
            if (dVar3.i) {
                if (dVar3.k == null) {
                    throw w.a("Encrypted Track found but ContentEncKeyID was not found", (Throwable) null);
                }
                dVar3.m = new DrmInitData(new DrmInitData.SchemeData[]{new DrmInitData.SchemeData(x5.f.a, "video/webm", this.y.k.b)});
                return;
            }
            return;
        }
        if (i == 28032) {
            l(i);
            d dVar4 = this.y;
            if (dVar4.i && dVar4.j != null) {
                throw w.a("Combining encryption and compression is not supported", (Throwable) null);
            }
            return;
        }
        if (i == 357149030) {
            if (this.t == -9223372036854775807L) {
                this.t = 1000000L;
            }
            long j3 = this.u;
            if (j3 != -9223372036854775807L) {
                this.v = F(j3);
                return;
            }
            return;
        }
        if (i != 374648427) {
            if (i == 475249515 && !this.z) {
                int i14 = 0;
                while (true) {
                    if (i14 < this.C.size()) {
                        if (!this.C.valueAt(i14).isEmpty()) {
                            if (this.v != -9223372036854775807L) {
                                for (int i15 = 0; i15 < this.C.size(); i15++) {
                                    Collections.sort(this.C.valueAt(i15));
                                }
                                this.j0.k(new c(this.C, this.v, this.I, this.s, this.r));
                                break;
                            }
                            break;
                        }
                        i14++;
                    }
                    this.j0.k(new n0.b(this.v));
                    break;
                }
                this.z = true;
                this.D = false;
                for (int i16 = 0; i16 < this.c.size(); i16++) {
                    d dVarValueAt = this.c.valueAt(i16);
                    dVarValueAt.l(this.C, this.v, this.s, this.r);
                    if (!dVarValueAt.W) {
                        dVarValueAt.g();
                        dVarValueAt.a0.g((androidx.media3.common.a) p.s(dVarValueAt.b0));
                    }
                }
                B();
                return;
            }
            return;
        }
        if (this.c.size() == 0) {
            throw w.a("No valid tracks were found", (Throwable) null);
        }
        boolean z = !this.d || this.K == -1;
        int i17 = -1;
        int i18 = -1;
        int i19 = -1;
        int i20 = -1;
        for (int i21 = 0; i21 < this.c.size(); i21++) {
            d dVarValueAt2 = this.c.valueAt(i21);
            int i22 = dVarValueAt2.e;
            if (i22 == 2) {
                if (dVarValueAt2.Y) {
                    i17 = dVarValueAt2.d;
                }
                if (i18 == -1) {
                    i18 = dVarValueAt2.d;
                }
            } else if (i22 == 1) {
                if (dVarValueAt2.Y) {
                    i19 = dVarValueAt2.d;
                }
                if (i20 == -1) {
                    i20 = dVarValueAt2.d;
                }
            }
            if (z) {
                dVarValueAt2.g();
                if (!dVarValueAt2.W) {
                    dVarValueAt2.a0.g((androidx.media3.common.a) p.s(dVarValueAt2.b0));
                }
            }
        }
        if (i17 != -1) {
            this.I = i17;
        } else if (i18 != -1) {
            this.I = i18;
        } else if (i19 != -1) {
            this.I = i19;
        } else if (i20 != -1) {
            this.I = i20;
        } else {
            this.I = this.c.size() > 0 ? this.c.valueAt(0).d : -1;
        }
        if (z) {
            B();
        }
    }

    @Override // e7.q
    public final void release() {
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    protected void s(int i, double d2) throws w {
        if (i == 181) {
            u(i).S = (int) d2;
            return;
        }
        if (i == 17545) {
            this.u = (long) d2;
            return;
        }
        switch (i) {
            case 21969:
                u(i).F = (float) d2;
                break;
            case 21970:
                u(i).G = (float) d2;
                break;
            case 21971:
                u(i).H = (float) d2;
                break;
            case 21972:
                u(i).I = (float) d2;
                break;
            case 21973:
                u(i).J = (float) d2;
                break;
            case 21974:
                u(i).K = (float) d2;
                break;
            case 21975:
                u(i).L = (float) d2;
                break;
            case 21976:
                u(i).M = (float) d2;
                break;
            case 21977:
                u(i).N = (float) d2;
                break;
            case 21978:
                u(i).O = (float) d2;
                break;
            default:
                switch (i) {
                    case 30323:
                        u(i).u = (float) d2;
                        break;
                    case 30324:
                        u(i).v = (float) d2;
                        break;
                    case 30325:
                        u(i).w = (float) d2;
                        break;
                }
                break;
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    protected d u(int i) throws w {
        l(i);
        return this.y;
    }

    protected int v(int i) {
        switch (i) {
            case 131:
            case 136:
            case 155:
            case 159:
            case 176:
            case 179:
            case 186:
            case 215:
            case 231:
            case 238:
            case 240:
            case 241:
            case 247:
            case 251:
            case 16871:
            case 16980:
            case 17029:
            case 17143:
            case 18401:
            case 18408:
            case 20529:
            case 20530:
            case 21420:
            case 21432:
            case 21680:
            case 21682:
            case 21690:
            case 21930:
            case 21938:
            case 21945:
            case 21946:
            case 21947:
            case 21948:
            case 21949:
            case 21998:
            case 22186:
            case 22203:
            case 25188:
            case 30114:
            case 30321:
            case 2352003:
            case 2807729:
                return 2;
            case 134:
            case 17026:
            case 21358:
            case 2274716:
                return 3;
            case 160:
            case 166:
            case 174:
            case 183:
            case 187:
            case 224:
            case 225:
            case 16868:
            case 18407:
            case 19899:
            case 20532:
            case 20533:
            case 21936:
            case 21968:
            case 25152:
            case 28032:
            case 30113:
            case 30320:
            case 290298740:
            case 357149030:
            case 374648427:
            case 408125543:
            case 440786851:
            case 475249515:
            case 524531317:
                return 1;
            case 161:
            case 163:
            case 165:
            case 16877:
            case 16981:
            case 18402:
            case 21419:
            case 25506:
            case 30322:
                return 4;
            case 181:
            case 17545:
            case 21969:
            case 21970:
            case 21971:
            case 21972:
            case 21973:
            case 21974:
            case 21975:
            case 21976:
            case 21977:
            case 21978:
            case 30323:
            case 30324:
            case 30325:
                return 5;
            default:
                return 0;
        }
    }

    protected void w(d dVar, r rVar, int i) throws IOException {
        if (dVar.h != 1685485123 && dVar.h != 1685480259) {
            rVar.o(i);
            return;
        }
        byte[] bArr = new byte[i];
        dVar.P = bArr;
        rVar.readFully(bArr, 0, i);
    }

    protected void x(d dVar, int i, r rVar, int i2) throws IOException {
        if (i != 4 || !"V_VP9".equals(dVar.c)) {
            rVar.o(i2);
        } else {
            this.p.b0(i2);
            rVar.readFully(this.p.f(), 0, i2);
        }
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: x5.w */
    protected void y(int i, long j) throws w {
        if (i == 240) {
            if (this.z) {
                return;
            }
            k(i);
            if (this.H == -1) {
                this.H = j;
                return;
            }
            return;
        }
        if (i == 241) {
            if (this.z) {
                return;
            }
            k(i);
            if (this.G == -1) {
                this.G = j;
                return;
            }
            return;
        }
        if (i == 20529) {
            if (j == 0) {
                return;
            }
            throw w.a("ContentEncodingOrder " + j + " not supported", (Throwable) null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw w.a("ContentEncodingScope " + j + " not supported", (Throwable) null);
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    u(i).e = 2;
                    return;
                }
                if (i2 == 2) {
                    u(i).e = 1;
                    return;
                }
                if (i2 == 17) {
                    u(i).e = 3;
                    return;
                } else if (i2 != 33) {
                    u(i).e = -1;
                    return;
                } else {
                    u(i).e = 5;
                    return;
                }
            case 136:
                u(i).Y = j == 1;
                return;
            case 155:
                this.Q = F(j);
                return;
            case 159:
                u(i).Q = (int) j;
                return;
            case 176:
                u(i).n = (int) j;
                return;
            case 179:
                if (this.z) {
                    return;
                }
                k(i);
                this.E = F(j);
                return;
            case 186:
                u(i).o = (int) j;
                return;
            case 215:
                u(i).d = (int) j;
                return;
            case 231:
                this.M = F(j);
                return;
            case 238:
                this.X = (int) j;
                return;
            case 247:
                if (this.z) {
                    return;
                }
                k(i);
                this.F = (int) j;
                return;
            case 251:
                this.Y = true;
                return;
            case 16871:
                u(i).h = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw w.a("ContentCompAlgo " + j + " not supported", (Throwable) null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw w.a("DocTypeReadVersion " + j + " not supported", (Throwable) null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw w.a("EBMLReadVersion " + j + " not supported", (Throwable) null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw w.a("ContentEncAlgo " + j + " not supported", (Throwable) null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw w.a("AESSettingsCipherMode " + j + " not supported", (Throwable) null);
            case 21420:
                this.B = j + this.s;
                return;
            case 21432:
                int i3 = (int) j;
                l(i);
                if (i3 == 0) {
                    this.y.y = 0;
                    return;
                }
                if (i3 == 1) {
                    this.y.y = 2;
                    return;
                } else if (i3 == 3) {
                    this.y.y = 1;
                    return;
                } else {
                    if (i3 != 15) {
                        return;
                    }
                    this.y.y = 3;
                    return;
                }
            case 21680:
                u(i).q = (int) j;
                return;
            case 21682:
                u(i).s = (int) j;
                return;
            case 21690:
                u(i).r = (int) j;
                return;
            case 21930:
                u(i).X = j == 1;
                return;
            case 21938:
                l(i);
                d dVar = this.y;
                dVar.z = true;
                dVar.p = (int) j;
                return;
            case 21998:
                u(i).g = (int) j;
                return;
            case 22186:
                u(i).T = j;
                return;
            case 22203:
                u(i).U = j;
                return;
            case 25188:
                u(i).R = (int) j;
                return;
            case 30114:
                this.Z = j;
                return;
            case 30321:
                l(i);
                int i4 = (int) j;
                if (i4 == 0) {
                    this.y.t = 0;
                    return;
                }
                if (i4 == 1) {
                    this.y.t = 1;
                    return;
                } else if (i4 == 2) {
                    this.y.t = 2;
                    return;
                } else {
                    if (i4 != 3) {
                        return;
                    }
                    this.y.t = 3;
                    return;
                }
            case 2352003:
                u(i).f = (int) j;
                return;
            case 2807729:
                this.t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        l(i);
                        int i5 = (int) j;
                        if (i5 == 1) {
                            this.y.C = 2;
                            return;
                        } else {
                            if (i5 != 2) {
                                return;
                            }
                            this.y.C = 1;
                            return;
                        }
                    case 21946:
                        l(i);
                        int iK = x5.g.k((int) j);
                        if (iK != -1) {
                            this.y.B = iK;
                            return;
                        }
                        return;
                    case 21947:
                        l(i);
                        this.y.z = true;
                        int iJ = x5.g.j((int) j);
                        if (iJ != -1) {
                            this.y.A = iJ;
                            return;
                        }
                        return;
                    case 21948:
                        u(i).D = (int) j;
                        return;
                    case 21949:
                        u(i).E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    e(w7.c cVar, int i, s.a aVar) {
        this.s = -1L;
        this.t = -9223372036854775807L;
        this.u = -9223372036854775807L;
        this.v = -9223372036854775807L;
        this.E = -9223372036854775807L;
        this.F = -1;
        this.G = -1L;
        this.H = -1L;
        this.I = -1;
        this.K = -1L;
        this.L = -1L;
        this.M = -9223372036854775807L;
        this.a = cVar;
        cVar.b(new b());
        this.f = aVar;
        this.C = new SparseArray<>();
        this.d = (i & 1) == 0;
        this.e = (i & 2) == 0;
        this.b = new g();
        this.c = new SparseArray<>();
        this.i = new e0(4);
        this.j = new e0(ByteBuffer.allocate(4).putInt(-1).array());
        this.k = new e0(4);
        this.g = new e0(a6.g.a);
        this.h = new e0(4);
        this.l = new e0();
        this.m = new e0();
        this.n = new e0(8);
        this.o = new e0();
        this.p = new e0();
        this.T = new int[1];
        this.x = true;
    }
}
