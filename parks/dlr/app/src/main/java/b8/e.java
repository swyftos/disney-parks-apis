package b8;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.DrmInitData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.l;
import com.assaabloy.mobilekeys.api.ble.ReaderConnectionParams;
import com.assaabloy.mobilekeys.api.ble.ReaderScanningParams;
import com.assaabloy.seos.access.apdu.ApduCommand;
import com.assaabloy.seos.access.apdu.SeosApduFactory;
import com.contentsquare.proto.sessionreplay.v1.SessionRecordingV1$NetworkRequestMetric;
import e6.u;
import e6.w;
import g8.s;
import h6.c0;
import h6.q0;
import h6.t;
import j7.g0;
import j7.i;
import j7.m0;
import j7.n0;
import j7.o0;
import j7.p;
import j7.q;
import j7.r;
import j7.u0;
import j7.v;
import j7.v0;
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

/* JADX INFO: loaded from: classes13.dex */
public class e implements q {

    @Deprecated
    public static final v k0 = new v() { // from class: b8.d
        @Override // j7.v
        public final q[] createExtractors() {
            return e.a();
        }
    };
    private static final byte[] l0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    private static final byte[] m0 = q0.x0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");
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
    private final b8.c a;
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
    private final c0 g;
    private int g0;
    private final c0 h;
    private byte h0;
    private final c0 i;
    private boolean i0;
    private final c0 j;
    private j7.s j0;
    private final c0 k;
    private final c0 l;
    private final c0 m;
    private final c0 n;
    private final c0 o;
    private final c0 p;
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

    private final class b implements b8.b {
        private b() {
        }

        @Override // b8.b
        public void a(int i, int i2, r rVar) throws IOException {
            e.this.m(i, i2, rVar);
        }

        @Override // b8.b
        public void endMasterElement(int i) throws w {
            e.this.o(i);
        }

        @Override // b8.b
        public void floatElement(int i, double d) throws w {
            e.this.r(i, d);
        }

        @Override // b8.b
        public int getElementType(int i) {
            return e.this.u(i);
        }

        @Override // b8.b
        public void integerElement(int i, long j) throws w {
            e.this.x(i, j);
        }

        @Override // b8.b
        public boolean isLevel1Element(int i) {
            return e.this.z(i);
        }

        @Override // b8.b
        public void startMasterElement(int i, long j, long j2) throws w {
            e.this.G(i, j, j2);
        }

        @Override // b8.b
        public void stringElement(int i, String str) throws w {
            e.this.H(i, str);
        }
    }

    private static final class c implements n0, i {
        private final j7.g a;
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
            this.a = d(sparseArray, j, i, j2, j3);
        }

        private static j7.g d(SparseArray<List<a>> sparseArray, long j, int i, long j2, long j3) {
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
                t.h("MatroskaExtractor", "Discarding trailing cue points with timestamps greater than total duration.");
                int i11 = i10 + 1;
                iArrCopyOf = Arrays.copyOf(iArrCopyOf, i11);
                jArrCopyOf = Arrays.copyOf(jArrCopyOf, i11);
                jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i11);
                jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i11);
            }
            return new j7.g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
        }

        public boolean e(int i) {
            List<a> list = this.b.get(i);
            return (list == null || list.isEmpty()) ? false : true;
        }

        @Override // j7.i
        public j7.g getChunkIndex() {
            return this.a;
        }

        @Override // j7.n0
        public long getDurationUs() {
            return this.c;
        }

        @Override // j7.n0
        public n0.a getSeekPoints(long j) {
            j7.g gVar = this.a;
            return gVar != null ? gVar.getSeekPoints(j) : new n0.a(o0.c);
        }

        @Override // j7.n0
        public boolean isSeekable() {
            return e(this.d);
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
        public int D = ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT;
        public int E = l.e.DEFAULT_DRAG_ANIMATION_DURATION;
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
            com.google.common.base.s.s(this.a0);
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

        private byte[] i(String str) throws w {
            byte[] bArr = this.l;
            if (bArr != null) {
                return bArr;
            }
            throw w.a("Missing CodecPrivate for codec " + str, null);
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
                u uVar = ((androidx.media3.common.a) com.google.common.base.s.s(this.b0)).l;
                s7.e eVar = new s7.e(jH);
                this.b0 = this.b0.b().r0(uVar == null ? new u(eVar) : uVar.a(eVar)).P();
            }
        }

        private static Pair<String, List<byte[]>> n(c0 c0Var) throws w {
            try {
                c0Var.g0(16);
                long jG = c0Var.G();
                if (jG == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jG == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jG != 826496599) {
                    t.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrF = c0Var.f();
                for (int iG = c0Var.g() + 20; iG < bArrF.length - 4; iG++) {
                    if (bArrF[iG] == 0 && bArrF[iG + 1] == 0 && bArrF[iG + 2] == 1 && bArrF[iG + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrF, iG, bArrF.length)));
                    }
                }
                throw w.a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw w.a("Error parsing FourCC private data", null);
            }
        }

        private static boolean o(c0 c0Var) throws w {
            try {
                int I = c0Var.I();
                if (I == 1) {
                    return true;
                }
                if (I == 65534) {
                    c0Var.f0(24);
                    if (c0Var.J() == e.p0.getMostSignificantBits() && c0Var.J() == e.p0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw w.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> p(byte[] bArr) throws w {
            int i;
            int i2;
            try {
                if (bArr[0] != 2) {
                    throw w.a("Error parsing vorbis codec private", null);
                }
                int i3 = 0;
                int i4 = 1;
                while (true) {
                    i = bArr[i4];
                    if ((i & ApduCommand.APDU_DATA_MAX_LENGTH) != 255) {
                        break;
                    }
                    i3 += ApduCommand.APDU_DATA_MAX_LENGTH;
                    i4++;
                }
                int i5 = i4 + 1;
                int i10 = i3 + (i & ApduCommand.APDU_DATA_MAX_LENGTH);
                int i11 = 0;
                while (true) {
                    i2 = bArr[i5];
                    if ((i2 & ApduCommand.APDU_DATA_MAX_LENGTH) != 255) {
                        break;
                    }
                    i11 += ApduCommand.APDU_DATA_MAX_LENGTH;
                    i5++;
                }
                int i12 = i5 + 1;
                int i13 = i11 + (i2 & ApduCommand.APDU_DATA_MAX_LENGTH);
                if (bArr[i12] != 1) {
                    throw w.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, i12, bArr2, 0, i10);
                int i14 = i12 + i10;
                if (bArr[i14] != 3) {
                    throw w.a("Error parsing vorbis codec private", null);
                }
                int i15 = i14 + i13;
                if (bArr[i15] != 5) {
                    throw w.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i15];
                System.arraycopy(bArr, i15, bArr3, 0, bArr.length - i15);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw w.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean r(boolean z) {
            if ("A_OPUS".equals(this.c)) {
                return z;
            }
            return this.g > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:224:0x045f  */
        /* JADX WARN: Code duplicated, block: B:229:0x0479  */
        /* JADX WARN: Code duplicated, block: B:230:0x047c  */
        /* JADX WARN: Code duplicated, block: B:233:0x048b  */
        /* JADX WARN: Code duplicated, block: B:234:0x049c  */
        /* JADX WARN: Code duplicated, block: B:236:0x04a2  */
        /* JADX WARN: Code duplicated, block: B:238:0x04a6  */
        /* JADX WARN: Code duplicated, block: B:240:0x04ab  */
        /* JADX WARN: Code duplicated, block: B:243:0x04b3  */
        /* JADX WARN: Code duplicated, block: B:245:0x04b8  */
        /* JADX WARN: Code duplicated, block: B:248:0x04bd  */
        /* JADX WARN: Code duplicated, block: B:251:0x04cb  */
        /* JADX WARN: Code duplicated, block: B:254:0x04d1  */
        /* JADX WARN: Code duplicated, block: B:257:0x0504  */
        /* JADX WARN: Code duplicated, block: B:260:0x0521  */
        /* JADX WARN: Code duplicated, block: B:263:0x0526  */
        /* JADX WARN: Code duplicated, block: B:282:0x0573  */
        /* JADX WARN: Code duplicated, block: B:284:0x0598  */
        /* JADX WARN: Code duplicated, block: B:286:0x059e  */
        /* JADX WARN: Code duplicated, block: B:301:0x05c8  */
        /* JADX WARN: Code duplicated, block: B:306:0x05e3  */
        /* JADX WARN: Code duplicated, block: B:307:0x05e7  */
        /* JADX WARN: Code duplicated, block: B:4:0x0015  */
        public void k(int i) throws w {
            byte b;
            int i2;
            List<byte[]> listSingletonList;
            int i3;
            String str;
            int i4;
            List<byte[]> list;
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
            i6.a aVarA;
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
                    b = SeosApduFactory.INS_CORE_ADMINISTRATION;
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
                    if (this.P != null && (aVarA = i6.a.a(new c0(this.P))) != null) {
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
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        e6.g gVarA = this.z ? new e6.g.b().d(this.A).c(this.C).e(this.B).f(j()).g(this.p).b(this.p).a() : null;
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
                        throw w.a("Unexpected MIME type.", null);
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
                    if (o(new c0(i(this.c)))) {
                        int iK1 = q0.k0(this.R);
                        if (iK1 == 0) {
                            t.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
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
                        if (e6.v.o(str3)) {
                            bVar.T(this.Q).z0(this.S).s0(i3);
                        } else if (e6.v.t(str3)) {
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
                            throw w.a("Unexpected MIME type.", null);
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
                    t.h("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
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
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z10 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i110 = (z10 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    i4 = RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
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
                    int i111 = (z11 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    i4 = RecyclerView.n.FLAG_APPEARED_IN_PRE_LAYOUT;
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
                    int i112 = (z12 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    Pair<String, List<byte[]>> pairN = n(new c0(i(this.c)));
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
                    boolean z13 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i113 = (z13 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    listSingletonList = com.google.common.collect.v0.z(bArr2);
                    str = null;
                    str6 = "application/dvbsubs";
                    i4 = -1;
                    i3 = -1;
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
                    int i114 = (z14 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    j7.d dVarB = j7.d.b(new c0(i(this.c)));
                    list = dVarB.a;
                    this.c0 = dVarB.b;
                    str2 = dVarB.l;
                    str6 = "video/avc";
                    List<byte[]> list2 = list;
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
                    boolean z15 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i115 = (z15 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    listSingletonList = com.google.common.collect.v0.z(i(this.c));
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
                    boolean z16 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i116 = (z16 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z17 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i117 = (z17 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    j7.a.b bVarF = j7.a.f(this.l);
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
                    boolean z18 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i118 = (z18 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z19 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i119 = (z19 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z110 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1110 = (z110 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    listSingletonList = bArr3 == null ? null : com.google.common.collect.v0.z(bArr3);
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
                    boolean z111 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1111 = (z111 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z112 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1112 = (z112 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    listSingletonList = bArr4 == null ? null : com.google.common.collect.v0.z(bArr4);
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
                    boolean z113 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1113 = (z113 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z114 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1114 = (z114 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z115 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1115 = (z115 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                        t.h("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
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
                    boolean z116 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1116 = (z116 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                case SessionRecordingV1$NetworkRequestMetric.RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER /* 23 */:
                    int i20 = this.R;
                    if (i20 != 8) {
                        if (i20 == 16) {
                            iK0 = 268435456;
                        } else if (i20 == 24) {
                            iK0 = 1342177280;
                        } else {
                            if (i20 != 32) {
                                t.h("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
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
                                boolean z117 = this.Y;
                                if (this.X) {
                                    i5 = 2;
                                } else {
                                    i5 = i2;
                                }
                                int i1117 = (z117 ? 1 : 0) | i5;
                                bVar = new androidx.media3.common.a.b();
                                if (e6.v.o(str3)) {
                                    bVar.T(this.Q).z0(this.S).s0(i3);
                                } else if (e6.v.t(str3)) {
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
                                    throw w.a("Unexpected MIME type.", null);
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
                    boolean z118 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1118 = (z118 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    iK0 = q0.k0(this.R);
                    if (iK0 == 0) {
                        t.h("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.R + ". Setting mimeType to audio/x-unknown");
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
                    boolean z119 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i1119 = (z119 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    listSingletonList = com.google.common.collect.v0.A(e.m0, i(this.c));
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
                    boolean z1110 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11110 = (z1110 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    g0 g0VarA = g0.a(new c0(i(this.c)));
                    list = g0VarA.a;
                    this.c0 = g0VarA.b;
                    str2 = g0VarA.p;
                    str6 = "video/hevc";
                    List<byte[]> list3 = list;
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
                    boolean z1111 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11111 = (z1111 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                case 28:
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
                    boolean z1112 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11112 = (z1112 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                case 29:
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
                    boolean z1113 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11113 = (z1113 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                case 30:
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
                    boolean z1114 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11114 = (z1114 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z1115 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11115 = (z1115 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    boolean z1116 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11116 = (z1116 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    listSingletonList = new ArrayList<>(3);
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
                    boolean z1117 = this.Y;
                    if (this.X) {
                        i5 = 2;
                    } else {
                        i5 = i2;
                    }
                    int i11117 = (z1117 ? 1 : 0) | i5;
                    bVar = new androidx.media3.common.a.b();
                    if (e6.v.o(str3)) {
                        bVar.T(this.Q).z0(this.S).s0(i3);
                    } else if (e6.v.t(str3)) {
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
                        throw w.a("Unexpected MIME type.", null);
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
                    throw w.a("Unrecognized codec identifier.", null);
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
        this(new b8.a(), i, aVar);
    }

    private void A() {
        if (this.x) {
            for (int i = 0; i < this.c.size(); i++) {
                if (this.c.valueAt(i).W) {
                    return;
                }
            }
            ((j7.s) com.google.common.base.s.s(this.j0)).endTracks();
            this.x = false;
        }
    }

    private boolean B(m0 m0Var, long j) {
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

    private void C(r rVar, int i) throws IOException {
        if (this.i.j() >= i) {
            return;
        }
        if (this.i.b() < i) {
            c0 c0Var = this.i;
            c0Var.d(Math.max(c0Var.b() * 2, i));
        }
        rVar.readFully(this.i.f(), this.i.j(), i - this.i.j());
        this.i.e0(i);
    }

    private void D() {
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

    private long E(long j) throws w {
        long j2 = this.t;
        if (j2 != -9223372036854775807L) {
            return q0.j1(j, j2, 1000L);
        }
        throw w.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void F(String str, long j, byte[] bArr) {
        byte[] bArrS;
        int i;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
            case "S_TEXT/SSA":
                bArrS = s(j, "%01d:%02d:%02d:%02d", ReaderScanningParams.DEFAULT_READER_SCAN_TIMEOUT);
                i = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrS = s(j, "%02d:%02d:%02d.%03d", 1000L);
                i = 25;
                break;
            case "S_TEXT/UTF8":
                bArrS = s(j, "%02d:%02d:%02d,%03d", 1000L);
                i = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrS, 0, bArr, i, bArrS.length);
    }

    private int I(r rVar, d dVar, int i, boolean z) throws IOException {
        int i2;
        if ("S_TEXT/UTF8".equals(dVar.c)) {
            J(rVar, l0, i);
            return q();
        }
        if ("S_TEXT/ASS".equals(dVar.c) || "S_TEXT/SSA".equals(dVar.c)) {
            J(rVar, n0, i);
            return q();
        }
        if ("S_TEXT/WEBVTT".equals(dVar.c)) {
            J(rVar, o0, i);
            return q();
        }
        if (dVar.W) {
            com.google.common.base.s.s(dVar.b0);
            if (p.f(rVar, i)) {
                dVar.b0 = dVar.b0.b().y0("audio/vnd.dts.hd").P();
            }
            dVar.a0.d(dVar.b0);
            dVar.W = false;
            A();
        }
        u0 u0Var = dVar.a0;
        if (!this.d0) {
            if (dVar.i) {
                this.W &= -1073741825;
                if (!this.e0) {
                    rVar.readFully(this.i.f(), 0, 1);
                    this.a0++;
                    if ((this.i.f()[0] & 128) == 128) {
                        throw w.a("Extension bit is set in signal byte", null);
                    }
                    this.h0 = this.i.f()[0];
                    this.e0 = true;
                }
                byte b2 = this.h0;
                if ((b2 & 1) == 1) {
                    boolean z2 = (b2 & 2) == 2;
                    this.W |= 1073741824;
                    if (!this.i0) {
                        rVar.readFully(this.n.f(), 0, 8);
                        this.a0 += 8;
                        this.i0 = true;
                        this.i.f()[0] = (byte) ((z2 ? 128 : 0) | 8);
                        this.i.f0(0);
                        u0Var.a(this.i, 1, 1);
                        this.b0++;
                        this.n.f0(0);
                        u0Var.a(this.n, 8, 1);
                        this.b0 += 8;
                    }
                    if (z2) {
                        if (!this.f0) {
                            rVar.readFully(this.i.f(), 0, 1);
                            this.a0++;
                            this.i.f0(0);
                            this.g0 = this.i.Q();
                            this.f0 = true;
                        }
                        int i3 = this.g0 * 4;
                        this.i.b0(i3);
                        rVar.readFully(this.i.f(), 0, i3);
                        this.a0 += i3;
                        short s = (short) ((this.g0 / 2) + 1);
                        int i4 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.q;
                        if (byteBuffer == null || byteBuffer.capacity() < i4) {
                            this.q = ByteBuffer.allocate(i4);
                        }
                        this.q.position(0);
                        this.q.putShort(s);
                        int i5 = 0;
                        int i10 = 0;
                        while (true) {
                            i2 = this.g0;
                            if (i5 >= i2) {
                                break;
                            }
                            int iU = this.i.U();
                            if (i5 % 2 == 0) {
                                this.q.putShort((short) (iU - i10));
                            } else {
                                this.q.putInt(iU - i10);
                            }
                            i5++;
                            i10 = iU;
                        }
                        int i11 = (i - this.a0) - i10;
                        if (i2 % 2 == 1) {
                            this.q.putInt(i11);
                        } else {
                            this.q.putShort((short) i11);
                            this.q.putInt(0);
                        }
                        this.o.d0(this.q.array(), i4);
                        u0Var.a(this.o, i4, 1);
                        this.b0 += i4;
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
                this.i.f()[0] = (byte) ((iJ >> 24) & ApduCommand.APDU_DATA_MAX_LENGTH);
                this.i.f()[1] = (byte) ((iJ >> 16) & ApduCommand.APDU_DATA_MAX_LENGTH);
                this.i.f()[2] = (byte) ((iJ >> 8) & ApduCommand.APDU_DATA_MAX_LENGTH);
                this.i.f()[3] = (byte) (iJ & ApduCommand.APDU_DATA_MAX_LENGTH);
                u0Var.a(this.i, 4, 2);
                this.b0 += 4;
            }
            this.d0 = true;
        }
        int iJ2 = i + this.l.j();
        if (!"V_MPEG4/ISO/AVC".equals(dVar.c) && !"V_MPEGH/ISO/HEVC".equals(dVar.c)) {
            if (dVar.V != null) {
                com.google.common.base.s.y(this.l.j() == 0);
                dVar.V.d(rVar);
            }
            while (true) {
                int i12 = this.a0;
                if (i12 >= iJ2) {
                    break;
                }
                int iK = K(rVar, u0Var, iJ2 - i12);
                this.a0 += iK;
                this.b0 += iK;
            }
        } else {
            byte[] bArrF = this.h.f();
            bArrF[0] = 0;
            bArrF[1] = 0;
            bArrF[2] = 0;
            int i13 = dVar.c0;
            int i14 = 4 - i13;
            while (this.a0 < iJ2) {
                int i15 = this.c0;
                if (i15 == 0) {
                    L(rVar, bArrF, i14, i13);
                    this.a0 += i13;
                    this.h.f0(0);
                    this.c0 = this.h.U();
                    this.g.f0(0);
                    u0Var.e(this.g, 4);
                    this.b0 += 4;
                } else {
                    int iK2 = K(rVar, u0Var, i15);
                    this.a0 += iK2;
                    this.b0 += iK2;
                    this.c0 -= iK2;
                }
            }
        }
        if ("A_VORBIS".equals(dVar.c)) {
            this.j.f0(0);
            u0Var.e(this.j, 4);
            this.b0 += 4;
        }
        return q();
    }

    private void J(r rVar, byte[] bArr, int i) throws IOException {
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

    private int K(r rVar, u0 u0Var, int i) throws IOException {
        int iA = this.l.a();
        if (iA <= 0) {
            return u0Var.g(rVar, i, false);
        }
        int iMin = Math.min(i, iA);
        u0Var.e(this.l, iMin);
        return iMin;
    }

    private void L(r rVar, byte[] bArr, int i, int i2) throws IOException {
        int iMin = Math.min(i2, this.l.a());
        rVar.readFully(bArr, i + iMin, i2 - iMin);
        if (iMin > 0) {
            this.l.u(bArr, i, iMin);
        }
    }

    public static /* synthetic */ q[] a() {
        return new q[]{new e(s.a.a, 2)};
    }

    private void j(int i) throws w {
        if (this.D) {
            return;
        }
        throw w.a("Element " + i + " must be in a Cues", null);
    }

    private void k(int i) throws w {
        if (this.y != null) {
            return;
        }
        throw w.a("Element " + i + " must be in a TrackEntry", null);
    }

    private void l() {
        com.google.common.base.s.s(this.j0);
    }

    private void n(d dVar, long j, int i, int i2, int i3) {
        int iJ;
        v0 v0Var = dVar.V;
        if (v0Var != null) {
            v0Var.c(dVar.a0, j, i, i2, i3, dVar.k);
        } else {
            if ("S_TEXT/UTF8".equals(dVar.c) || "S_TEXT/ASS".equals(dVar.c) || "S_TEXT/SSA".equals(dVar.c) || "S_TEXT/WEBVTT".equals(dVar.c)) {
                if (this.S > 1) {
                    t.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j2 = this.Q;
                    if (j2 == -9223372036854775807L) {
                        t.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        F(dVar.c, j2, this.m.f());
                        for (int iG = this.m.g(); iG < this.m.j(); iG++) {
                            if (this.m.f()[iG] == 0) {
                                this.m.e0(iG);
                                break;
                            }
                        }
                        u0 u0Var = dVar.a0;
                        c0 c0Var = this.m;
                        u0Var.e(c0Var, c0Var.j());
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
                    dVar.a0.a(this.p, iJ2, 2);
                    iJ += iJ2;
                }
            }
            dVar.a0.c(j, i, iJ, i3, dVar.k);
        }
        this.N = true;
    }

    private static int[] p(int[] iArr, int i) {
        if (iArr == null) {
            return new int[i];
        }
        return iArr.length >= i ? iArr : new int[Math.max(iArr.length * 2, i)];
    }

    private int q() {
        int i = this.b0;
        D();
        return i;
    }

    private static byte[] s(long j, String str, long j2) {
        com.google.common.base.s.d(j != -9223372036854775807L);
        int i = (int) (j / 3600000000L);
        long j3 = j - (((long) i) * 3600000000L);
        int i2 = (int) (j3 / 60000000);
        long j4 = j3 - (((long) i2) * 60000000);
        int i3 = (int) (j4 / 1000000);
        return q0.x0(String.format(Locale.US, str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf((int) ((j4 - (((long) i3) * 1000000)) / j2))));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static boolean y(String str) {
        str.getClass();
        byte b2 = -1;
        switch (str.hashCode()) {
            case -2095576542:
                if (str.equals("V_MPEG4/ISO/AP")) {
                    b2 = 0;
                }
                break;
            case -2095575984:
                if (str.equals("V_MPEG4/ISO/SP")) {
                    b2 = 1;
                }
                break;
            case -1985379776:
                if (str.equals("A_MS/ACM")) {
                    b2 = 2;
                }
                break;
            case -1784763192:
                if (str.equals("A_TRUEHD")) {
                    b2 = 3;
                }
                break;
            case -1730367663:
                if (str.equals("A_VORBIS")) {
                    b2 = 4;
                }
                break;
            case -1482641358:
                if (str.equals("A_MPEG/L2")) {
                    b2 = 5;
                }
                break;
            case -1482641357:
                if (str.equals("A_MPEG/L3")) {
                    b2 = 6;
                }
                break;
            case -1373388978:
                if (str.equals("V_MS/VFW/FOURCC")) {
                    b2 = 7;
                }
                break;
            case -933872740:
                if (str.equals("S_DVBSUB")) {
                    b2 = 8;
                }
                break;
            case -538363189:
                if (str.equals("V_MPEG4/ISO/ASP")) {
                    b2 = 9;
                }
                break;
            case -538363109:
                if (str.equals("V_MPEG4/ISO/AVC")) {
                    b2 = 10;
                }
                break;
            case -425012669:
                if (str.equals("S_VOBSUB")) {
                    b2 = 11;
                }
                break;
            case -356037306:
                if (str.equals("A_DTS/LOSSLESS")) {
                    b2 = 12;
                }
                break;
            case 62923557:
                if (str.equals("A_AAC")) {
                    b2 = 13;
                }
                break;
            case 62923603:
                if (str.equals("A_AC3")) {
                    b2 = 14;
                }
                break;
            case 62927045:
                if (str.equals("A_DTS")) {
                    b2 = 15;
                }
                break;
            case 82318131:
                if (str.equals("V_AV1")) {
                    b2 = 16;
                }
                break;
            case 82338133:
                if (str.equals("V_VP8")) {
                    b2 = 17;
                }
                break;
            case 82338134:
                if (str.equals("V_VP9")) {
                    b2 = 18;
                }
                break;
            case 99146302:
                if (str.equals("S_HDMV/PGS")) {
                    b2 = 19;
                }
                break;
            case 444813526:
                if (str.equals("V_THEORA")) {
                    b2 = 20;
                }
                break;
            case 542569478:
                if (str.equals("A_DTS/EXPRESS")) {
                    b2 = SeosApduFactory.INS_CORE_ADMINISTRATION;
                }
                break;
            case 635596514:
                if (str.equals("A_PCM/FLOAT/IEEE")) {
                    b2 = 22;
                }
                break;
            case 725948237:
                if (str.equals("A_PCM/INT/BIG")) {
                    b2 = 23;
                }
                break;
            case 725957860:
                if (str.equals("A_PCM/INT/LIT")) {
                    b2 = 24;
                }
                break;
            case 738597099:
                if (str.equals("S_TEXT/ASS")) {
                    b2 = 25;
                }
                break;
            case 738614379:
                if (str.equals("S_TEXT/SSA")) {
                    b2 = 26;
                }
                break;
            case 855502857:
                if (str.equals("V_MPEGH/ISO/HEVC")) {
                    b2 = 27;
                }
                break;
            case 1045209816:
                if (str.equals("S_TEXT/WEBVTT")) {
                    b2 = 28;
                }
                break;
            case 1422270023:
                if (str.equals("S_TEXT/UTF8")) {
                    b2 = 29;
                }
                break;
            case 1809237540:
                if (str.equals("V_MPEG2")) {
                    b2 = 30;
                }
                break;
            case 1950749482:
                if (str.equals("A_EAC3")) {
                    b2 = 31;
                }
                break;
            case 1950789798:
                if (str.equals("A_FLAC")) {
                    b2 = 32;
                }
                break;
            case 1951062397:
                if (str.equals("A_OPUS")) {
                    b2 = 33;
                }
                break;
        }
        switch (b2) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 19:
            case 20:
            case 21:
            case 22:
            case SessionRecordingV1$NetworkRequestMetric.RESPONSE_BODY_ATTRIBUTES_FIELD_NUMBER /* 23 */:
            case 24:
            case 25:
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
            case 31:
            case 32:
            case 33:
                return true;
            default:
                return false;
        }
    }

    protected void G(int i, long j, long j2) throws w {
        l();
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
            j(i);
            this.F = -1;
            this.G = -1L;
            this.H = -1L;
            return;
        }
        if (i == 187) {
            if (this.z) {
                return;
            }
            j(i);
            this.E = -9223372036854775807L;
            return;
        }
        if (i == 19899) {
            this.A = -1;
            this.B = -1L;
            return;
        }
        if (i == 20533) {
            t(i).i = true;
            return;
        }
        if (i == 21968) {
            t(i).z = true;
            return;
        }
        if (i == 408125543) {
            long j3 = this.s;
            if (j3 != -1 && j3 != j) {
                throw w.a("Multiple Segment elements not supported", null);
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
                this.j0.e(new n0.b(this.v));
                this.z = true;
            }
        }
    }

    protected void H(int i, String str) throws w {
        if (i == 134) {
            t(i).c = str;
            return;
        }
        if (i != 17026) {
            if (i == 21358) {
                t(i).b = str;
                return;
            } else {
                if (i != 2274716) {
                    return;
                }
                t(i).Z = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            this.w = Objects.equals(str, "webm");
            return;
        }
        throw w.a("DocType " + str + " not supported", null);
    }

    @Override // j7.q
    public final void b(j7.s sVar) {
        if (this.e) {
            sVar = new g8.t(sVar, this.f);
        }
        this.j0 = sVar;
    }

    @Override // j7.q
    public final int e(r rVar, m0 m0Var) throws IOException {
        this.N = false;
        boolean zA = true;
        while (zA && !this.N) {
            zA = this.a.a(rVar);
            if (zA && B(m0Var, rVar.getPosition())) {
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

    @Override // j7.q
    public final boolean f(r rVar) throws IOException {
        return new f().b(rVar);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0299  */
    protected void m(int i, int i2, r rVar) throws IOException {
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
                w(this.c.get(this.U), this.X, rVar, i2);
                return;
            }
            if (i == 16877) {
                v(t(i), rVar, i2);
                return;
            }
            if (i == 16981) {
                k(i);
                byte[] bArr = new byte[i2];
                this.y.j = bArr;
                rVar.readFully(bArr, 0, i2);
                return;
            }
            if (i == 18402) {
                byte[] bArr2 = new byte[i2];
                rVar.readFully(bArr2, 0, i2);
                t(i).k = new u0.a(1, bArr2, 0, 0);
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
                k(i);
                byte[] bArr3 = new byte[i2];
                this.y.l = bArr3;
                rVar.readFully(bArr3, 0, i2);
                return;
            }
            if (i != 30322) {
                throw w.a("Unexpected id: " + i, null);
            }
            k(i);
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
            rVar.skipFully(i2 - this.V);
            this.O = 0;
            return;
        }
        dVar.g();
        if (this.O == 1) {
            C(rVar, 3);
            int i21 = (this.i.f()[2] & 6) >> 1;
            byte b2 = 255;
            if (i21 == 0) {
                this.S = 1;
                int[] iArrP = p(this.T, 1);
                this.T = iArrP;
                iArrP[0] = (i2 - this.V) - 3;
            } else {
                C(rVar, 4);
                int i22 = (this.i.f()[3] & 255) + 1;
                this.S = i22;
                int[] iArrP2 = p(this.T, i22);
                this.T = iArrP2;
                if (i21 == 2) {
                    int i23 = (i2 - this.V) - 4;
                    int i24 = this.S;
                    Arrays.fill(iArrP2, 0, i24, i23 / i24);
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
                                C(rVar, i14);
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
                            throw w.a("Unexpected lacing value: " + i21, null);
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
                            C(rVar, i33);
                            if (this.i.f()[i31] == 0) {
                                throw w.a("No valid varint length mask found", null);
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
                                    C(rVar, i33);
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
                                throw w.a("EBML lacing sample size out of range.", null);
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
                    this.P = this.M + E((this.i.f()[i3] << 8) | (this.i.f()[i5] & 255));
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
            this.P = this.M + E((this.i.f()[i3] << 8) | (this.i.f()[i5] & 255));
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
                int I = I(rVar, dVar, this.T[i39], false);
                d dVar2 = dVar;
                n(dVar2, this.P + ((long) ((this.R * dVar.f) / ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT)), this.W, I, 0);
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
                iArr3[i40] = I(rVar, dVar, iArr3[i40], true);
                this.R++;
            }
        }
    }

    protected void o(int i) throws w {
        int i2;
        l();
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
                long j = this.P + ((long) ((dVar.f * i5) / ReaderConnectionParams.DEFAULT_DISCONNECTION_TIMEOUT));
                int i10 = this.W;
                if (i5 == 0 && !this.Y) {
                    i10 |= 1;
                }
                int i11 = this.T[i5];
                int i12 = i3 - i11;
                n(dVar, j, i10, i11, i12);
                i5++;
                i3 = i12;
            }
            this.O = 0;
            return;
        }
        if (i == 174) {
            d dVar2 = (d) com.google.common.base.s.s(this.y);
            String str = dVar2.c;
            if (str == null) {
                throw w.a("CodecId is missing in TrackEntry element", null);
            }
            if (y(str)) {
                dVar2.k(dVar2.d);
                dVar2.a0 = this.j0.track(dVar2.d, dVar2.e);
                this.c.put(dVar2.d, dVar2);
            }
            this.y = null;
            return;
        }
        if (i == 183) {
            if (this.z) {
                return;
            }
            j(i);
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
            throw w.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i == 25152) {
            k(i);
            d dVar3 = this.y;
            if (dVar3.i) {
                if (dVar3.k == null) {
                    throw w.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                dVar3.m = new DrmInitData(new DrmInitData.SchemeData(e6.f.a, "video/webm", this.y.k.b));
                return;
            }
            return;
        }
        if (i == 28032) {
            k(i);
            d dVar4 = this.y;
            if (dVar4.i && dVar4.j != null) {
                throw w.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i == 357149030) {
            if (this.t == -9223372036854775807L) {
                this.t = 1000000L;
            }
            long j3 = this.u;
            if (j3 != -9223372036854775807L) {
                this.v = E(j3);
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
                                this.j0.e(new c(this.C, this.v, this.I, this.s, this.r));
                                break;
                            }
                            break;
                        }
                        i14++;
                    }
                    this.j0.e(new n0.b(this.v));
                    break;
                }
                this.z = true;
                this.D = false;
                for (int i16 = 0; i16 < this.c.size(); i16++) {
                    d dVarValueAt = this.c.valueAt(i16);
                    dVarValueAt.l(this.C, this.v, this.s, this.r);
                    if (!dVarValueAt.W) {
                        dVarValueAt.g();
                        dVarValueAt.a0.d((androidx.media3.common.a) com.google.common.base.s.s(dVarValueAt.b0));
                    }
                }
                A();
                return;
            }
            return;
        }
        if (this.c.size() == 0) {
            throw w.a("No valid tracks were found", null);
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
                    dVarValueAt2.a0.d((androidx.media3.common.a) com.google.common.base.s.s(dVarValueAt2.b0));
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
            A();
        }
    }

    protected void r(int i, double d2) throws w {
        if (i == 181) {
            t(i).S = (int) d2;
            return;
        }
        if (i == 17545) {
            this.u = (long) d2;
            return;
        }
        switch (i) {
            case 21969:
                t(i).F = (float) d2;
                break;
            case 21970:
                t(i).G = (float) d2;
                break;
            case 21971:
                t(i).H = (float) d2;
                break;
            case 21972:
                t(i).I = (float) d2;
                break;
            case 21973:
                t(i).J = (float) d2;
                break;
            case 21974:
                t(i).K = (float) d2;
                break;
            case 21975:
                t(i).L = (float) d2;
                break;
            case 21976:
                t(i).M = (float) d2;
                break;
            case 21977:
                t(i).N = (float) d2;
                break;
            case 21978:
                t(i).O = (float) d2;
                break;
            default:
                switch (i) {
                    case 30323:
                        t(i).u = (float) d2;
                        break;
                    case 30324:
                        t(i).v = (float) d2;
                        break;
                    case 30325:
                        t(i).w = (float) d2;
                        break;
                }
                break;
        }
    }

    @Override // j7.q
    public final void release() {
    }

    @Override // j7.q
    public void seek(long j, long j2) {
        this.M = -9223372036854775807L;
        this.O = 0;
        this.a.reset();
        this.b.e();
        D();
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

    protected d t(int i) throws w {
        k(i);
        return this.y;
    }

    protected int u(int i) {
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

    protected void v(d dVar, r rVar, int i) throws IOException {
        if (dVar.h != 1685485123 && dVar.h != 1685480259) {
            rVar.skipFully(i);
            return;
        }
        byte[] bArr = new byte[i];
        dVar.P = bArr;
        rVar.readFully(bArr, 0, i);
    }

    protected void w(d dVar, int i, r rVar, int i2) throws IOException {
        if (i != 4 || !"V_VP9".equals(dVar.c)) {
            rVar.skipFully(i2);
        } else {
            this.p.b0(i2);
            rVar.readFully(this.p.f(), 0, i2);
        }
    }

    protected void x(int i, long j) throws w {
        if (i == 240) {
            if (this.z) {
                return;
            }
            j(i);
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
            j(i);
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
            throw w.a("ContentEncodingOrder " + j + " not supported", null);
        }
        if (i == 20530) {
            if (j == 1) {
                return;
            }
            throw w.a("ContentEncodingScope " + j + " not supported", null);
        }
        switch (i) {
            case 131:
                int i2 = (int) j;
                if (i2 == 1) {
                    t(i).e = 2;
                    return;
                }
                if (i2 == 2) {
                    t(i).e = 1;
                    return;
                }
                if (i2 == 17) {
                    t(i).e = 3;
                    return;
                } else if (i2 != 33) {
                    t(i).e = -1;
                    return;
                } else {
                    t(i).e = 5;
                    return;
                }
            case 136:
                t(i).Y = j == 1;
                return;
            case 155:
                this.Q = E(j);
                return;
            case 159:
                t(i).Q = (int) j;
                return;
            case 176:
                t(i).n = (int) j;
                return;
            case 179:
                if (this.z) {
                    return;
                }
                j(i);
                this.E = E(j);
                return;
            case 186:
                t(i).o = (int) j;
                return;
            case 215:
                t(i).d = (int) j;
                return;
            case 231:
                this.M = E(j);
                return;
            case 238:
                this.X = (int) j;
                return;
            case 247:
                if (this.z) {
                    return;
                }
                j(i);
                this.F = (int) j;
                return;
            case 251:
                this.Y = true;
                return;
            case 16871:
                t(i).h = (int) j;
                return;
            case 16980:
                if (j == 3) {
                    return;
                }
                throw w.a("ContentCompAlgo " + j + " not supported", null);
            case 17029:
                if (j < 1 || j > 2) {
                    throw w.a("DocTypeReadVersion " + j + " not supported", null);
                }
                return;
            case 17143:
                if (j == 1) {
                    return;
                }
                throw w.a("EBMLReadVersion " + j + " not supported", null);
            case 18401:
                if (j == 5) {
                    return;
                }
                throw w.a("ContentEncAlgo " + j + " not supported", null);
            case 18408:
                if (j == 1) {
                    return;
                }
                throw w.a("AESSettingsCipherMode " + j + " not supported", null);
            case 21420:
                this.B = j + this.s;
                return;
            case 21432:
                int i3 = (int) j;
                k(i);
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
                t(i).q = (int) j;
                return;
            case 21682:
                t(i).s = (int) j;
                return;
            case 21690:
                t(i).r = (int) j;
                return;
            case 21930:
                t(i).X = j == 1;
                return;
            case 21938:
                k(i);
                d dVar = this.y;
                dVar.z = true;
                dVar.p = (int) j;
                return;
            case 21998:
                t(i).g = (int) j;
                return;
            case 22186:
                t(i).T = j;
                return;
            case 22203:
                t(i).U = j;
                return;
            case 25188:
                t(i).R = (int) j;
                return;
            case 30114:
                this.Z = j;
                return;
            case 30321:
                k(i);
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
                t(i).f = (int) j;
                return;
            case 2807729:
                this.t = j;
                return;
            default:
                switch (i) {
                    case 21945:
                        k(i);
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
                        k(i);
                        int iK = e6.g.k((int) j);
                        if (iK != -1) {
                            this.y.B = iK;
                            return;
                        }
                        return;
                    case 21947:
                        k(i);
                        this.y.z = true;
                        int iJ = e6.g.j((int) j);
                        if (iJ != -1) {
                            this.y.A = iJ;
                            return;
                        }
                        return;
                    case 21948:
                        t(i).D = (int) j;
                        return;
                    case 21949:
                        t(i).E = (int) j;
                        return;
                    default:
                        return;
                }
        }
    }

    protected boolean z(int i) {
        return i == 357149030 || i == 524531317 || i == 475249515 || i == 374648427;
    }

    e(b8.c cVar, int i, s.a aVar) {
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
        this.i = new c0(4);
        this.j = new c0(ByteBuffer.allocate(4).putInt(-1).array());
        this.k = new c0(4);
        this.g = new c0(i6.g.a);
        this.h = new c0(4);
        this.l = new c0();
        this.m = new c0();
        this.n = new c0(8);
        this.o = new c0();
        this.p = new c0();
        this.T = new int[1];
        this.x = true;
    }
}
