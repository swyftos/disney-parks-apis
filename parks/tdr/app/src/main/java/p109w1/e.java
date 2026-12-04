package p109w1;

import K0.C0400g;
import K0.C0401h;
import K0.m;
import K0.y;
import N0.C0574a;
import N0.G;
import N0.n;
import N0.v;
import O0.d;
import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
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
import java.util.UUID;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import p023e1.C;
import p023e1.C1146a;
import p023e1.C1149d;
import p023e1.C1152g;
import p023e1.C1159n;
import p023e1.I;
import p023e1.InterfaceC1161p;
import p023e1.InterfaceC1162q;
import p023e1.J;
import p023e1.O;
import p023e1.P;
import p023e1.r;
import p023e1.u;
import v5.t;

/* JADX INFO: compiled from: MatroskaExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\disney-parks-research\tdr-dex\classes.dex */
public class e implements InterfaceC1161p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @Deprecated
    public static final u f20845e0 = new u() { // from class: w1.d
        @Override // p023e1.u
        public final InterfaceC1161p[] e() {
            return e.d();
        }
    };

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final byte[] f20846f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte[] f20847g0 = G.q0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final byte[] f20848h0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final byte[] f20849i0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final UUID f20850j0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Map<String, Integer> f20851k0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f20852A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f20853B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f20854C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f20855D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private n f20856E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private n f20857F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f20858G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f20859H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f20860I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f20861J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f20862K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f20863L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f20864M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int[] f20865N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f20866O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f20867P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f20868Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f20869R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f20870S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f20871T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f20872U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f20873V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f20874W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f20875X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f20876Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f20877Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p109w1.c f20878a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f20879a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f20880b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private byte f20881b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<c> f20882c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f20883c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f20884d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private r f20885d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f20886e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final B1.r.a f20887f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v f20888g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f20889h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v f20890i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f20891j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f20892k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final v f20893l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f20894m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final v f20895n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final v f20896o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final v f20897p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f20898q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f20899r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f20900s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f20901t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f20902u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f20903v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f20904w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f20905x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f20906y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f20907z;

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private final class b implements p109w1.b {
        private b() {
        }

        @Override // p109w1.b
        public void a(int i5) throws ParserException {
            e.this.r(i5);
        }

        @Override // p109w1.b
        public void b(int i5, double d5) throws ParserException {
            e.this.u(i5, d5);
        }

        @Override // p109w1.b
        public void c(int i5, long j5) throws ParserException {
            e.this.A(i5, j5);
        }

        @Override // p109w1.b
        public int d(int i5) {
            return e.this.x(i5);
        }

        @Override // p109w1.b
        public boolean e(int i5) {
            return e.this.C(i5);
        }

        @Override // p109w1.b
        public void f(int i5, String str) throws ParserException {
            e.this.J(i5, str);
        }

        @Override // p109w1.b
        public void g(int i5, int i6, InterfaceC1162q interfaceC1162q) throws IOException {
            e.this.o(i5, i6, interfaceC1162q);
        }

        @Override // p109w1.b
        public void h(int i5, long j5, long j6) throws ParserException {
            e.this.I(i5, j5, j6);
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    protected static final class c {

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public byte[] f20923O;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public P f20929U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public boolean f20930V;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public O f20933Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f20934Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f20935a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f20936b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f20937c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f20938d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f20939e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f20940f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f20941g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f20942h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f20943i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public O.a f20944j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f20945k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public m f20946l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f20947m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f20948n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f20949o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f20950p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f20951q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f20952r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f20953s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f20954t = 0.0f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f20955u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f20956v = 0.0f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public byte[] f20957w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f20958x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f20959y = false;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f20960z = -1;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f20909A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f20910B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f20911C = 1000;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f20912D = 200;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f20913E = -1.0f;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f20914F = -1.0f;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f20915G = -1.0f;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f20916H = -1.0f;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f20917I = -1.0f;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public float f20918J = -1.0f;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public float f20919K = -1.0f;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f20920L = -1.0f;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f20921M = -1.0f;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public float f20922N = -1.0f;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f20924P = 1;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f20925Q = -1;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f20926R = 8000;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public long f20927S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f20928T = 0;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f20931W = true;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        private String f20932X = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @EnsuresNonNull({"output"})
        public void f() {
            C0574a.e(this.f20933Y);
        }

        @EnsuresNonNull({"codecPrivate"})
        private byte[] g(String str) throws ParserException {
            byte[] bArr = this.f20945k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.a("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.f20913E == -1.0f || this.f20914F == -1.0f || this.f20915G == -1.0f || this.f20916H == -1.0f || this.f20917I == -1.0f || this.f20918J == -1.0f || this.f20919K == -1.0f || this.f20920L == -1.0f || this.f20921M == -1.0f || this.f20922N == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f20913E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f20914F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f20915G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f20916H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f20917I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f20918J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f20919K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f20920L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f20921M + 0.5f));
            byteBufferOrder.putShort((short) (this.f20922N + 0.5f));
            byteBufferOrder.putShort((short) this.f20911C);
            byteBufferOrder.putShort((short) this.f20912D);
            return bArr;
        }

        private static Pair<String, List<byte[]>> k(v vVar) throws ParserException {
            try {
                vVar.V(16);
                long jX = vVar.x();
                if (jX == 1482049860) {
                    return new Pair<>("video/divx", null);
                }
                if (jX == 859189832) {
                    return new Pair<>("video/3gpp", null);
                }
                if (jX != 826496599) {
                    N0.m.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
                    return new Pair<>("video/x-unknown", null);
                }
                byte[] bArrE = vVar.e();
                for (int iF = vVar.f() + 20; iF < bArrE.length - 4; iF++) {
                    if (bArrE[iF] == 0 && bArrE[iF + 1] == 0 && bArrE[iF + 2] == 1 && bArrE[iF + 3] == 15) {
                        return new Pair<>("video/wvc1", Collections.singletonList(Arrays.copyOfRange(bArrE, iF, bArrE.length)));
                    }
                }
                throw ParserException.a("Failed to find FourCC VC1 initialization data", null);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing FourCC private data", null);
            }
        }

        private static boolean l(v vVar) throws ParserException {
            try {
                int iZ = vVar.z();
                if (iZ == 1) {
                    return true;
                }
                if (iZ == 65534) {
                    vVar.U(24);
                    if (vVar.A() == e.f20850j0.getMostSignificantBits() && vVar.A() == e.f20850j0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> m(byte[] bArr) throws ParserException {
            int i5;
            int i6;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                int i7 = 0;
                int i8 = 1;
                while (true) {
                    i5 = bArr[i8];
                    if ((i5 & 255) != 255) {
                        break;
                    }
                    i7 += 255;
                    i8++;
                }
                int i9 = i8 + 1;
                int i10 = i7 + (i5 & 255);
                int i11 = 0;
                while (true) {
                    i6 = bArr[i9];
                    if ((i6 & 255) != 255) {
                        break;
                    }
                    i11 += 255;
                    i9++;
                }
                int i12 = i9 + 1;
                int i13 = i11 + (i6 & 255);
                if (bArr[i12] != 1) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i10];
                System.arraycopy(bArr, i12, bArr2, 0, i10);
                int i14 = i12 + i10;
                if (bArr[i14] != 3) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                int i15 = i14 + i13;
                if (bArr[i15] != 5) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i15];
                System.arraycopy(bArr, i15, bArr3, 0, bArr.length - i15);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o(boolean z4) {
            if ("A_OPUS".equals(this.f20936b)) {
                return z4;
            }
            return this.f20940f > 0;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:211:0x0439  */
        /* JADX WARN: Code duplicated, block: B:216:0x0452  */
        /* JADX WARN: Code duplicated, block: B:217:0x0454  */
        /* JADX WARN: Code duplicated, block: B:220:0x0461  */
        /* JADX WARN: Code duplicated, block: B:221:0x0473  */
        /* JADX WARN: Code duplicated, block: B:223:0x0479  */
        /* JADX WARN: Code duplicated, block: B:225:0x047d  */
        /* JADX WARN: Code duplicated, block: B:227:0x0482  */
        /* JADX WARN: Code duplicated, block: B:230:0x048a  */
        /* JADX WARN: Code duplicated, block: B:232:0x048f  */
        /* JADX WARN: Code duplicated, block: B:235:0x0494  */
        /* JADX WARN: Code duplicated, block: B:238:0x04a2  */
        /* JADX WARN: Code duplicated, block: B:241:0x04a8  */
        /* JADX WARN: Code duplicated, block: B:244:0x04db  */
        /* JADX WARN: Code duplicated, block: B:249:0x04fb  */
        /* JADX WARN: Code duplicated, block: B:268:0x0547  */
        /* JADX WARN: Code duplicated, block: B:270:0x056d  */
        /* JADX WARN: Code duplicated, block: B:272:0x0573  */
        /* JADX WARN: Code duplicated, block: B:288:0x059e  */
        /* JADX WARN: Code duplicated, block: B:4:0x0028  */
        @EnsuresNonNull({"this.output"})
        @RequiresNonNull({"codecId"})
        public void i(r rVar, int i5) throws ParserException {
            int i6;
            List<byte[]> listSingletonList;
            String str;
            int i7;
            int i8;
            List<byte[]> list;
            String str2;
            String str3;
            int i9;
            K0.r.b bVar;
            int i10;
            int iIntValue;
            int i11;
            float f5;
            int i12;
            int i13;
            int i14;
            C1159n c1159nA;
            String str4 = this.f20936b;
            str4.getClass();
            String str5 = "audio/raw";
            switch (str4) {
                case "V_MPEG4/ISO/AP":
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                    i6 = 0;
                    byte[] bArr = this.f20945k;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = "video/mp4v-es";
                    str = null;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null && (c1159nA = C1159n.a(new v(this.f20923O))) != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z4 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i15 = i9 | (z4 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    } else if (y.o(str3)) {
                        if (this.f20952r == 0) {
                            i13 = this.f20950p;
                            iIntValue = -1;
                            if (i13 == -1) {
                                i13 = this.f20947m;
                            }
                            this.f20950p = i13;
                            i14 = this.f20951q;
                            if (i14 == -1) {
                                i14 = this.f20948n;
                            }
                            this.f20951q = i14;
                        } else {
                            iIntValue = -1;
                        }
                        i11 = this.f20950p;
                        if (i11 != iIntValue || (i12 = this.f20951q) == iIntValue) {
                            f5 = -1.0f;
                        } else {
                            f5 = (this.f20948n * i11) / (this.f20947m * i12);
                        }
                        C0401h c0401hA = this.f20959y ? new C0401h.b().d(this.f20960z).c(this.f20910B).e(this.f20909A).f(h()).g(this.f20949o).b(this.f20949o).a() : null;
                        if (this.f20935a != null && e.f20851k0.containsKey(this.f20935a)) {
                            iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                        }
                        if (this.f20953s == 0 || Float.compare(this.f20954t, 0.0f) != 0 || Float.compare(this.f20955u, 0.0f) != 0) {
                            i6 = iIntValue;
                        } else if (Float.compare(this.f20956v, 0.0f) != 0) {
                            if (Float.compare(this.f20956v, 90.0f) == 0) {
                                i6 = 90;
                            } else if (Float.compare(this.f20956v, -180.0f) == 0 || Float.compare(this.f20956v, 180.0f) == 0) {
                                i6 = 180;
                            } else if (Float.compare(this.f20956v, -90.0f) == 0) {
                                i6 = 270;
                            } else {
                                i6 = iIntValue;
                            }
                        }
                        bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                        i10 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw ParserException.a("Unexpected MIME type.", null);
                        }
                        i10 = 3;
                    }
                    if (this.f20935a != null && !e.f20851k0.containsKey(this.f20935a)) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i15 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS;
                    oS.a(rVarK);
                    return;
                case "A_MS/ACM":
                    i6 = 0;
                    if (l(new v(g(this.f20936b)))) {
                        int iD0 = G.d0(this.f20925Q);
                        if (iD0 != 0) {
                            i7 = iD0;
                            listSingletonList = null;
                            str = null;
                            i8 = -1;
                            if (this.f20923O != null) {
                                str = c1159nA.f17147c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z5 = this.f20931W;
                            if (this.f20930V) {
                                i9 = 2;
                            } else {
                                i9 = i6;
                            }
                            int i16 = i9 | (z5 ? 1 : 0);
                            bVar = new K0.r.b();
                            if (y.l(str3)) {
                                if (y.o(str3)) {
                                    if (this.f20952r == 0) {
                                        i13 = this.f20950p;
                                        iIntValue = -1;
                                        if (i13 == -1) {
                                            i13 = this.f20947m;
                                        }
                                        this.f20950p = i13;
                                        i14 = this.f20951q;
                                        if (i14 == -1) {
                                            i14 = this.f20948n;
                                        }
                                        this.f20951q = i14;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i11 = this.f20950p;
                                    if (i11 != iIntValue) {
                                        f5 = -1.0f;
                                    } else {
                                        f5 = -1.0f;
                                    }
                                    if (this.f20959y) {
                                    }
                                    if (this.f20935a != null) {
                                        iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                                    }
                                    if (this.f20953s == 0) {
                                        i6 = iIntValue;
                                    } else {
                                        i6 = iIntValue;
                                    }
                                    bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                                    i10 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i10 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                                i10 = 1;
                            }
                            if (this.f20935a != null) {
                                bVar.c0(this.f20935a);
                            }
                            K0.r rVarK2 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i16 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                            O oS2 = rVar.s(this.f20937c, i10);
                            this.f20933Y = oS2;
                            oS2.a(rVarK2);
                            return;
                        }
                        N0.m.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f20925Q + ". Setting mimeType to audio/x-unknown");
                    } else {
                        N0.m.h("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    }
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z6 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i17 = i9 | (z6 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK3 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i17 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS3 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS3;
                    oS3.a(rVarK3);
                    return;
                case "A_TRUEHD":
                    i6 = 0;
                    this.f20929U = new P();
                    str5 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z7 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i18 = i9 | (z7 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK4 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i18 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS4 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS4;
                    oS4.a(rVarK4);
                    return;
                case "A_VORBIS":
                    i6 = 0;
                    listSingletonList = m(g(this.f20936b));
                    str5 = "audio/vorbis";
                    i8 = 8192;
                    str = null;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z8 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i19 = i9 | (z8 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK5 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i19 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS5 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS5;
                    oS5.a(rVarK5);
                    return;
                case "A_MPEG/L2":
                    i6 = 0;
                    str5 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i8 = 4096;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z9 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i110 = i9 | (z9 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK6 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS6 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS6;
                    oS6.a(rVarK6);
                    return;
                case "A_MPEG/L3":
                    i6 = 0;
                    str5 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i8 = 4096;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i111 = i9 | (z10 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK7 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS7 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS7;
                    oS7.a(rVarK7);
                    return;
                case "V_MS/VFW/FOURCC":
                    i6 = 0;
                    Pair<String, List<byte[]>> pairK = k(new v(g(this.f20936b)));
                    str5 = (String) pairK.first;
                    listSingletonList = (List) pairK.second;
                    str = null;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i112 = i9 | (z11 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK8 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS8 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS8;
                    oS8.a(rVarK8);
                    return;
                case "S_DVBSUB":
                    byte[] bArr2 = new byte[4];
                    i6 = 0;
                    System.arraycopy(g(this.f20936b), 0, bArr2, 0, 4);
                    listSingletonList = t.C(bArr2);
                    str5 = "application/dvbsubs";
                    str = null;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i113 = i9 | (z12 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK9 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i113 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS9 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS9;
                    oS9.a(rVarK9);
                    return;
                case "V_MPEG4/ISO/AVC":
                    C1149d c1149dB = C1149d.b(new v(g(this.f20936b)));
                    list = c1149dB.f17067a;
                    this.f20934Z = c1149dB.f17068b;
                    str2 = c1149dB.f17078l;
                    str5 = "video/avc";
                    List<byte[]> list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i114 = i9 | (z13 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK10 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i114 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS10 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS10;
                    oS10.a(rVarK10);
                    return;
                case "S_VOBSUB":
                    listSingletonList = t.C(g(this.f20936b));
                    str5 = "application/vobsub";
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i115 = i9 | (z14 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK11 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i115 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS11 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS11;
                    oS11.a(rVarK11);
                    return;
                case "A_DTS/LOSSLESS":
                    str5 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i116 = i9 | (z15 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK12 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i116 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS12 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS12;
                    oS12.a(rVarK12);
                    return;
                case "A_AAC":
                    listSingletonList = Collections.singletonList(g(this.f20936b));
                    C1146a.b bVarE = C1146a.e(this.f20945k);
                    this.f20926R = bVarE.f17045a;
                    this.f20924P = bVarE.f17046b;
                    str = bVarE.f17047c;
                    str5 = "audio/mp4a-latm";
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i117 = i9 | (z16 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK13 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i117 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS13 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS13;
                    oS13.a(rVarK13);
                    return;
                case "A_AC3":
                    str5 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i118 = i9 | (z17 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK14 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i118 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS14 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS14;
                    oS14.a(rVarK14);
                    return;
                case "A_DTS":
                case "A_DTS/EXPRESS":
                    str5 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i119 = i9 | (z18 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK15 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i119 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS15 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS15;
                    oS15.a(rVarK15);
                    return;
                case "V_AV1":
                    str5 = "video/av01";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1110 = i9 | (z19 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK16 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS16 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS16;
                    oS16.a(rVarK16);
                    return;
                case "V_VP8":
                    str5 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1111 = i9 | (z110 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK17 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS17 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS17;
                    oS17.a(rVarK17);
                    return;
                case "V_VP9":
                    str5 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1112 = i9 | (z111 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK18 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS18 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS18;
                    oS18.a(rVarK18);
                    return;
                case "S_HDMV/PGS":
                    str5 = "application/pgs";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z112 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1113 = i9 | (z112 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK19 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1113 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS19 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS19;
                    oS19.a(rVarK19);
                    return;
                case "V_THEORA":
                    str5 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1114 = i9 | (z113 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK110 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1114 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS110 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS110;
                    oS110.a(rVarK110);
                    return;
                case "A_PCM/FLOAT/IEEE":
                    if (this.f20925Q == 32) {
                        listSingletonList = null;
                        str = null;
                        i6 = 0;
                        i8 = -1;
                        i7 = 4;
                    } else {
                        N0.m.h("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f20925Q + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i6 = 0;
                        i8 = -1;
                        i7 = -1;
                    }
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z114 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1115 = i9 | (z114 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK111 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1115 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS111 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS111;
                    oS111.a(rVarK111);
                    return;
                case "A_PCM/INT/BIG":
                    int i20 = this.f20925Q;
                    if (i20 == 8) {
                        i7 = 3;
                    } else if (i20 == 16) {
                        i7 = 268435456;
                    } else if (i20 == 24) {
                        i7 = 1342177280;
                    } else {
                        if (i20 != 32) {
                            N0.m.h("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f20925Q + ". Setting mimeType to audio/x-unknown");
                            listSingletonList = null;
                            str = null;
                            str5 = "audio/x-unknown";
                            i6 = 0;
                            i8 = -1;
                            i7 = -1;
                            if (this.f20923O != null) {
                                str = c1159nA.f17147c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z115 = this.f20931W;
                            if (this.f20930V) {
                                i9 = 2;
                            } else {
                                i9 = i6;
                            }
                            int i1116 = i9 | (z115 ? 1 : 0);
                            bVar = new K0.r.b();
                            if (y.l(str3)) {
                                if (y.o(str3)) {
                                    if (this.f20952r == 0) {
                                        i13 = this.f20950p;
                                        iIntValue = -1;
                                        if (i13 == -1) {
                                            i13 = this.f20947m;
                                        }
                                        this.f20950p = i13;
                                        i14 = this.f20951q;
                                        if (i14 == -1) {
                                            i14 = this.f20948n;
                                        }
                                        this.f20951q = i14;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i11 = this.f20950p;
                                    if (i11 != iIntValue) {
                                        f5 = -1.0f;
                                    } else {
                                        f5 = -1.0f;
                                    }
                                    if (this.f20959y) {
                                    }
                                    if (this.f20935a != null) {
                                        iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                                    }
                                    if (this.f20953s == 0) {
                                        i6 = iIntValue;
                                    } else {
                                        i6 = iIntValue;
                                    }
                                    bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                                    i10 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i10 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                                i10 = 1;
                            }
                            if (this.f20935a != null) {
                                bVar.c0(this.f20935a);
                            }
                            K0.r rVarK112 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1116 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                            O oS112 = rVar.s(this.f20937c, i10);
                            this.f20933Y = oS112;
                            oS112.a(rVarK112);
                            return;
                        }
                        i7 = 1610612736;
                    }
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1117 = i9 | (z116 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK113 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1117 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS113 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS113;
                    oS113.a(rVarK113);
                    return;
                case "A_PCM/INT/LIT":
                    int iD1 = G.d0(this.f20925Q);
                    if (iD1 != 0) {
                        i7 = iD1;
                        listSingletonList = null;
                        str = null;
                        i6 = 0;
                        i8 = -1;
                        if (this.f20923O != null) {
                            str = c1159nA.f17147c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z117 = this.f20931W;
                        if (this.f20930V) {
                            i9 = 2;
                        } else {
                            i9 = i6;
                        }
                        int i1118 = i9 | (z117 ? 1 : 0);
                        bVar = new K0.r.b();
                        if (y.l(str3)) {
                            if (y.o(str3)) {
                                if (this.f20952r == 0) {
                                    i13 = this.f20950p;
                                    iIntValue = -1;
                                    if (i13 == -1) {
                                        i13 = this.f20947m;
                                    }
                                    this.f20950p = i13;
                                    i14 = this.f20951q;
                                    if (i14 == -1) {
                                        i14 = this.f20948n;
                                    }
                                    this.f20951q = i14;
                                } else {
                                    iIntValue = -1;
                                }
                                i11 = this.f20950p;
                                if (i11 != iIntValue) {
                                    f5 = -1.0f;
                                } else {
                                    f5 = -1.0f;
                                }
                                if (this.f20959y) {
                                }
                                if (this.f20935a != null) {
                                    iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                                }
                                if (this.f20953s == 0) {
                                    i6 = iIntValue;
                                } else {
                                    i6 = iIntValue;
                                }
                                bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                                i10 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i10 = 3;
                            }
                            break;
                        } else {
                            bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                            i10 = 1;
                        }
                        if (this.f20935a != null) {
                            bVar.c0(this.f20935a);
                        }
                        K0.r rVarK114 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1118 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                        O oS114 = rVar.s(this.f20937c, i10);
                        this.f20933Y = oS114;
                        oS114.a(rVarK114);
                        return;
                    }
                    N0.m.h("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f20925Q + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i1119 = i9 | (z118 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK115 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i1119 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS115 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS115;
                    oS115.a(rVarK115);
                    return;
                case "S_TEXT/ASS":
                    listSingletonList = t.D(e.f20847g0, g(this.f20936b));
                    str = null;
                    str5 = "text/x-ssa";
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11110 = i9 | (z119 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK116 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS116 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS116;
                    oS116.a(rVarK116);
                    return;
                case "V_MPEGH/ISO/HEVC":
                    C cA = C.a(new v(g(this.f20936b)));
                    list = cA.f16963a;
                    this.f20934Z = cA.f16964b;
                    str2 = cA.f16974l;
                    str5 = "video/hevc";
                    List<byte[]> list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11111 = i9 | (z1110 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK117 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS117 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS117;
                    oS117.a(rVarK117);
                    return;
                case "S_TEXT/WEBVTT":
                    listSingletonList = null;
                    str = null;
                    str5 = "text/vtt";
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1111 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11112 = i9 | (z1111 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK118 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS118 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS118;
                    oS118.a(rVarK118);
                    return;
                case "S_TEXT/UTF8":
                    listSingletonList = null;
                    str = null;
                    str5 = "application/x-subrip";
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11113 = i9 | (z1112 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK119 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11113 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS119 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS119;
                    oS119.a(rVarK119);
                    return;
                case "V_MPEG2":
                    str5 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1113 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11114 = i9 | (z1113 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK1110 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11114 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS1110 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS1110;
                    oS1110.a(rVarK1110);
                    return;
                case "A_EAC3":
                    str5 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1114 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11115 = i9 | (z1114 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK1111 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11115 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS1111 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS1111;
                    oS1111.a(rVarK1111);
                    return;
                case "A_FLAC":
                    listSingletonList = Collections.singletonList(g(this.f20936b));
                    str5 = "audio/flac";
                    str = null;
                    i6 = 0;
                    i8 = -1;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1115 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11116 = i9 | (z1115 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK1112 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11116 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS1112 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS1112;
                    oS1112.a(rVarK1112);
                    return;
                case "A_OPUS":
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(g(this.f20936b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f20927S).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f20928T).array());
                    str5 = "audio/opus";
                    i8 = 5760;
                    str = null;
                    i6 = 0;
                    i7 = -1;
                    if (this.f20923O != null) {
                        str = c1159nA.f17147c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1116 = this.f20931W;
                    if (this.f20930V) {
                        i9 = 2;
                    } else {
                        i9 = i6;
                    }
                    int i11117 = i9 | (z1116 ? 1 : 0);
                    bVar = new K0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f20952r == 0) {
                                i13 = this.f20950p;
                                iIntValue = -1;
                                if (i13 == -1) {
                                    i13 = this.f20947m;
                                }
                                this.f20950p = i13;
                                i14 = this.f20951q;
                                if (i14 == -1) {
                                    i14 = this.f20948n;
                                }
                                this.f20951q = i14;
                            } else {
                                iIntValue = -1;
                            }
                            i11 = this.f20950p;
                            if (i11 != iIntValue) {
                                f5 = -1.0f;
                            } else {
                                f5 = -1.0f;
                            }
                            if (this.f20959y) {
                            }
                            if (this.f20935a != null) {
                                iIntValue = ((Integer) e.f20851k0.get(this.f20935a)).intValue();
                            }
                            if (this.f20953s == 0) {
                                i6 = iIntValue;
                            } else {
                                i6 = iIntValue;
                            }
                            bVar.t0(this.f20947m).Y(this.f20948n).k0(f5).n0(i6).l0(this.f20957w).r0(this.f20958x).P(c0401hA);
                            i10 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i10 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f20924P).p0(this.f20926R).i0(i7);
                        i10 = 1;
                    }
                    if (this.f20935a != null) {
                        bVar.c0(this.f20935a);
                    }
                    K0.r rVarK1113 = bVar.Z(i5).o0(str3).f0(i8).e0(this.f20932X).q0(i11117 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f20946l).K();
                    O oS1113 = rVar.s(this.f20937c, i10);
                    this.f20933Y = oS1113;
                    oS1113.a(rVarK1113);
                    return;
                default:
                    throw ParserException.a("Unrecognized codec identifier.", null);
            }
        }

        @RequiresNonNull({"output"})
        public void j() {
            P p5 = this.f20929U;
            if (p5 != null) {
                p5.a(this.f20933Y, this.f20944j);
            }
        }

        public void n() {
            P p5 = this.f20929U;
            if (p5 != null) {
                p5.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f20851k0 = Collections.unmodifiableMap(map);
    }

    public e(B1.r.a aVar, int i5) {
        this(new p109w1.a(), i5, aVar);
    }

    private static boolean B(String str) {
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

    private boolean D(I i5, long j5) {
        if (this.f20852A) {
            this.f20854C = j5;
            i5.f16994a = this.f20853B;
            this.f20852A = false;
            return true;
        }
        if (this.f20905x) {
            long j6 = this.f20854C;
            if (j6 != -1) {
                i5.f16994a = j6;
                this.f20854C = -1L;
                return true;
            }
        }
        return false;
    }

    private void E(InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        if (this.f20890i.g() >= i5) {
            return;
        }
        if (this.f20890i.b() < i5) {
            v vVar = this.f20890i;
            vVar.c(Math.max(vVar.b() * 2, i5));
        }
        interfaceC1162q.readFully(this.f20890i.e(), this.f20890i.g(), i5 - this.f20890i.g());
        this.f20890i.T(i5);
    }

    private void F() {
        this.f20872U = 0;
        this.f20873V = 0;
        this.f20874W = 0;
        this.f20875X = false;
        this.f20876Y = false;
        this.f20877Z = false;
        this.f20879a0 = 0;
        this.f20881b0 = (byte) 0;
        this.f20883c0 = false;
        this.f20893l.Q(0);
    }

    private long G(long j5) throws ParserException {
        long j6 = this.f20901t;
        if (j6 != -9223372036854775807L) {
            return G.U0(j5, j6, 1000L);
        }
        throw ParserException.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void H(String str, long j5, byte[] bArr) {
        byte[] bArrV;
        int i5;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
                bArrV = v(j5, "%01d:%02d:%02d:%02d", 10000L);
                i5 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrV = v(j5, "%02d:%02d:%02d.%03d", 1000L);
                i5 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrV = v(j5, "%02d:%02d:%02d,%03d", 1000L);
                i5 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrV, 0, bArr, i5, bArrV.length);
    }

    @RequiresNonNull({"#2.output"})
    private int K(InterfaceC1162q interfaceC1162q, c cVar, int i5, boolean z4) throws IOException {
        int i6;
        if ("S_TEXT/UTF8".equals(cVar.f20936b)) {
            L(interfaceC1162q, f20846f0, i5);
            return t();
        }
        if ("S_TEXT/ASS".equals(cVar.f20936b)) {
            L(interfaceC1162q, f20848h0, i5);
            return t();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f20936b)) {
            L(interfaceC1162q, f20849i0, i5);
            return t();
        }
        O o5 = cVar.f20933Y;
        if (!this.f20875X) {
            if (cVar.f20942h) {
                this.f20868Q &= -1073741825;
                if (!this.f20876Y) {
                    interfaceC1162q.readFully(this.f20890i.e(), 0, 1);
                    this.f20872U++;
                    if ((this.f20890i.e()[0] & 128) == 128) {
                        throw ParserException.a("Extension bit is set in signal byte", null);
                    }
                    this.f20881b0 = this.f20890i.e()[0];
                    this.f20876Y = true;
                }
                byte b5 = this.f20881b0;
                if ((b5 & 1) == 1) {
                    boolean z5 = (b5 & 2) == 2;
                    this.f20868Q |= 1073741824;
                    if (!this.f20883c0) {
                        interfaceC1162q.readFully(this.f20895n.e(), 0, 8);
                        this.f20872U += 8;
                        this.f20883c0 = true;
                        this.f20890i.e()[0] = (byte) ((z5 ? 128 : 0) | 8);
                        this.f20890i.U(0);
                        o5.c(this.f20890i, 1, 1);
                        this.f20873V++;
                        this.f20895n.U(0);
                        o5.c(this.f20895n, 8, 1);
                        this.f20873V += 8;
                    }
                    if (z5) {
                        if (!this.f20877Z) {
                            interfaceC1162q.readFully(this.f20890i.e(), 0, 1);
                            this.f20872U++;
                            this.f20890i.U(0);
                            this.f20879a0 = this.f20890i.H();
                            this.f20877Z = true;
                        }
                        int i7 = this.f20879a0 * 4;
                        this.f20890i.Q(i7);
                        interfaceC1162q.readFully(this.f20890i.e(), 0, i7);
                        this.f20872U += i7;
                        short s5 = (short) ((this.f20879a0 / 2) + 1);
                        int i8 = (s5 * 6) + 2;
                        ByteBuffer byteBuffer = this.f20898q;
                        if (byteBuffer == null || byteBuffer.capacity() < i8) {
                            this.f20898q = ByteBuffer.allocate(i8);
                        }
                        this.f20898q.position(0);
                        this.f20898q.putShort(s5);
                        int i9 = 0;
                        int i10 = 0;
                        while (true) {
                            i6 = this.f20879a0;
                            if (i9 >= i6) {
                                break;
                            }
                            int iL = this.f20890i.L();
                            if (i9 % 2 == 0) {
                                this.f20898q.putShort((short) (iL - i10));
                            } else {
                                this.f20898q.putInt(iL - i10);
                            }
                            i9++;
                            i10 = iL;
                        }
                        int i11 = (i5 - this.f20872U) - i10;
                        if (i6 % 2 == 1) {
                            this.f20898q.putInt(i11);
                        } else {
                            this.f20898q.putShort((short) i11);
                            this.f20898q.putInt(0);
                        }
                        this.f20896o.S(this.f20898q.array(), i8);
                        o5.c(this.f20896o, i8, 1);
                        this.f20873V += i8;
                    }
                }
            } else {
                byte[] bArr = cVar.f20943i;
                if (bArr != null) {
                    this.f20893l.S(bArr, bArr.length);
                }
            }
            if (cVar.o(z4)) {
                this.f20868Q |= 268435456;
                this.f20897p.Q(0);
                int iG = (this.f20893l.g() + i5) - this.f20872U;
                this.f20890i.Q(4);
                this.f20890i.e()[0] = (byte) ((iG >> 24) & 255);
                this.f20890i.e()[1] = (byte) ((iG >> 16) & 255);
                this.f20890i.e()[2] = (byte) ((iG >> 8) & 255);
                this.f20890i.e()[3] = (byte) (iG & 255);
                o5.c(this.f20890i, 4, 2);
                this.f20873V += 4;
            }
            this.f20875X = true;
        }
        int iG2 = i5 + this.f20893l.g();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f20936b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f20936b)) {
            if (cVar.f20929U != null) {
                C0574a.g(this.f20893l.g() == 0);
                cVar.f20929U.d(interfaceC1162q);
            }
            while (true) {
                int i12 = this.f20872U;
                if (i12 >= iG2) {
                    break;
                }
                int iM = M(interfaceC1162q, o5, iG2 - i12);
                this.f20872U += iM;
                this.f20873V += iM;
            }
        } else {
            byte[] bArrE = this.f20889h.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i13 = cVar.f20934Z;
            int i14 = 4 - i13;
            while (this.f20872U < iG2) {
                int i15 = this.f20874W;
                if (i15 == 0) {
                    N(interfaceC1162q, bArrE, i14, i13);
                    this.f20872U += i13;
                    this.f20889h.U(0);
                    this.f20874W = this.f20889h.L();
                    this.f20888g.U(0);
                    o5.e(this.f20888g, 4);
                    this.f20873V += 4;
                } else {
                    int iM2 = M(interfaceC1162q, o5, i15);
                    this.f20872U += iM2;
                    this.f20873V += iM2;
                    this.f20874W -= iM2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f20936b)) {
            this.f20891j.U(0);
            o5.e(this.f20891j, 4);
            this.f20873V += 4;
        }
        return t();
    }

    private void L(InterfaceC1162q interfaceC1162q, byte[] bArr, int i5) throws IOException {
        int length = bArr.length + i5;
        if (this.f20894m.b() < length) {
            this.f20894m.R(Arrays.copyOf(bArr, length + i5));
        } else {
            System.arraycopy(bArr, 0, this.f20894m.e(), 0, bArr.length);
        }
        interfaceC1162q.readFully(this.f20894m.e(), bArr.length, i5);
        this.f20894m.U(0);
        this.f20894m.T(length);
    }

    private int M(InterfaceC1162q interfaceC1162q, O o5, int i5) throws IOException {
        int iA = this.f20893l.a();
        if (iA <= 0) {
            return o5.f(interfaceC1162q, i5, false);
        }
        int iMin = Math.min(i5, iA);
        o5.e(this.f20893l, iMin);
        return iMin;
    }

    private void N(InterfaceC1162q interfaceC1162q, byte[] bArr, int i5, int i6) throws IOException {
        int iMin = Math.min(i6, this.f20893l.a());
        interfaceC1162q.readFully(bArr, i5 + iMin, i6 - iMin);
        if (iMin > 0) {
            this.f20893l.l(bArr, i5, iMin);
        }
    }

    public static /* synthetic */ InterfaceC1161p[] d() {
        return new InterfaceC1161p[]{new e(B1.r.a.f187a, 2)};
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private void l(int i5) throws ParserException {
        if (this.f20856E == null || this.f20857F == null) {
            throw ParserException.a("Element " + i5 + " must be in a Cues", null);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private void m(int i5) throws ParserException {
        if (this.f20904w != null) {
            return;
        }
        throw ParserException.a("Element " + i5 + " must be in a TrackEntry", null);
    }

    @EnsuresNonNull({"extractorOutput"})
    private void n() {
        C0574a.i(this.f20885d0);
    }

    private J p(n nVar, n nVar2) {
        int i5;
        if (this.f20900s == -1 || this.f20903v == -9223372036854775807L || nVar == null || nVar.c() == 0 || nVar2 == null || nVar2.c() != nVar.c()) {
            return new J.b(this.f20903v);
        }
        int iC = nVar.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i6 = 0;
        for (int i7 = 0; i7 < iC; i7++) {
            jArrCopyOf3[i7] = nVar.b(i7);
            jArrCopyOf[i7] = this.f20900s + nVar2.b(i7);
        }
        while (true) {
            i5 = iC - 1;
            if (i6 >= i5) {
                break;
            }
            int i8 = i6 + 1;
            iArrCopyOf[i6] = (int) (jArrCopyOf[i8] - jArrCopyOf[i6]);
            jArrCopyOf2[i6] = jArrCopyOf3[i8] - jArrCopyOf3[i6];
            i6 = i8;
        }
        iArrCopyOf[i5] = (int) ((this.f20900s + this.f20899r) - jArrCopyOf[i5]);
        long j5 = this.f20903v - jArrCopyOf3[i5];
        jArrCopyOf2[i5] = j5;
        if (j5 <= 0) {
            N0.m.h("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j5);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i5);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i5);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i5);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i5);
        }
        return new C1152g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    @RequiresNonNull({"#1.output"})
    private void q(c cVar, long j5, int i5, int i6, int i7) {
        int iG;
        P p5 = cVar.f20929U;
        if (p5 != null) {
            p5.c(cVar.f20933Y, j5, i5, i6, i7, cVar.f20944j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f20936b) || "S_TEXT/ASS".equals(cVar.f20936b) || "S_TEXT/WEBVTT".equals(cVar.f20936b)) {
                if (this.f20864M > 1) {
                    N0.m.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j6 = this.f20862K;
                    if (j6 == -9223372036854775807L) {
                        N0.m.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        H(cVar.f20936b, j6, this.f20894m.e());
                        for (int iF = this.f20894m.f(); iF < this.f20894m.g(); iF++) {
                            if (this.f20894m.e()[iF] == 0) {
                                this.f20894m.T(iF);
                                break;
                            }
                        }
                        O o5 = cVar.f20933Y;
                        v vVar = this.f20894m;
                        o5.e(vVar, vVar.g());
                        iG = i6 + this.f20894m.g();
                    }
                }
                iG = i6;
            } else {
                iG = i6;
            }
            if ((i5 & 268435456) != 0) {
                if (this.f20864M > 1) {
                    this.f20897p.Q(0);
                } else {
                    int iG2 = this.f20897p.g();
                    cVar.f20933Y.c(this.f20897p, iG2, 2);
                    iG += iG2;
                }
            }
            cVar.f20933Y.b(j5, i5, iG, i7, cVar.f20944j);
        }
        this.f20859H = true;
    }

    private static int[] s(int[] iArr, int i5) {
        if (iArr == null) {
            return new int[i5];
        }
        return iArr.length >= i5 ? iArr : new int[Math.max(iArr.length * 2, i5)];
    }

    private int t() {
        int i5 = this.f20873V;
        F();
        return i5;
    }

    private static byte[] v(long j5, String str, long j6) {
        C0574a.a(j5 != -9223372036854775807L);
        int i5 = (int) (j5 / 3600000000L);
        long j7 = j5 - (((long) i5) * 3600000000L);
        int i6 = (int) (j7 / 60000000);
        long j8 = j7 - (((long) i6) * 60000000);
        int i7 = (int) (j8 / 1000000);
        return G.q0(String.format(Locale.US, str, Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf((int) ((j8 - (((long) i7) * 1000000)) / j6))));
    }

    protected void A(int i5, long j5) throws ParserException {
        if (i5 == 20529) {
            if (j5 == 0) {
                return;
            }
            throw ParserException.a("ContentEncodingOrder " + j5 + " not supported", null);
        }
        if (i5 == 20530) {
            if (j5 == 1) {
                return;
            }
            throw ParserException.a("ContentEncodingScope " + j5 + " not supported", null);
        }
        switch (i5) {
            case 131:
                w(i5).f20938d = (int) j5;
                return;
            case 136:
                w(i5).f20931W = j5 == 1;
                return;
            case 155:
                this.f20862K = G(j5);
                return;
            case 159:
                w(i5).f20924P = (int) j5;
                return;
            case 176:
                w(i5).f20947m = (int) j5;
                return;
            case 179:
                l(i5);
                this.f20856E.a(G(j5));
                return;
            case 186:
                w(i5).f20948n = (int) j5;
                return;
            case 215:
                w(i5).f20937c = (int) j5;
                return;
            case 231:
                this.f20855D = G(j5);
                return;
            case 238:
                this.f20869R = (int) j5;
                return;
            case 241:
                if (this.f20858G) {
                    return;
                }
                l(i5);
                this.f20857F.a(j5);
                this.f20858G = true;
                return;
            case 251:
                this.f20870S = true;
                return;
            case 16871:
                w(i5).f20941g = (int) j5;
                return;
            case 16980:
                if (j5 == 3) {
                    return;
                }
                throw ParserException.a("ContentCompAlgo " + j5 + " not supported", null);
            case 17029:
                if (j5 < 1 || j5 > 2) {
                    throw ParserException.a("DocTypeReadVersion " + j5 + " not supported", null);
                }
                return;
            case 17143:
                if (j5 == 1) {
                    return;
                }
                throw ParserException.a("EBMLReadVersion " + j5 + " not supported", null);
            case 18401:
                if (j5 == 5) {
                    return;
                }
                throw ParserException.a("ContentEncAlgo " + j5 + " not supported", null);
            case 18408:
                if (j5 == 1) {
                    return;
                }
                throw ParserException.a("AESSettingsCipherMode " + j5 + " not supported", null);
            case 21420:
                this.f20907z = j5 + this.f20900s;
                return;
            case 21432:
                int i6 = (int) j5;
                m(i5);
                if (i6 == 0) {
                    this.f20904w.f20958x = 0;
                    return;
                }
                if (i6 == 1) {
                    this.f20904w.f20958x = 2;
                    return;
                } else if (i6 == 3) {
                    this.f20904w.f20958x = 1;
                    return;
                } else {
                    if (i6 != 15) {
                        return;
                    }
                    this.f20904w.f20958x = 3;
                    return;
                }
            case 21680:
                w(i5).f20950p = (int) j5;
                return;
            case 21682:
                w(i5).f20952r = (int) j5;
                return;
            case 21690:
                w(i5).f20951q = (int) j5;
                return;
            case 21930:
                w(i5).f20930V = j5 == 1;
                return;
            case 21938:
                m(i5);
                c cVar = this.f20904w;
                cVar.f20959y = true;
                cVar.f20949o = (int) j5;
                return;
            case 21998:
                w(i5).f20940f = (int) j5;
                return;
            case 22186:
                w(i5).f20927S = j5;
                return;
            case 22203:
                w(i5).f20928T = j5;
                return;
            case 25188:
                w(i5).f20925Q = (int) j5;
                return;
            case 30114:
                this.f20871T = j5;
                return;
            case 30321:
                m(i5);
                int i7 = (int) j5;
                if (i7 == 0) {
                    this.f20904w.f20953s = 0;
                    return;
                }
                if (i7 == 1) {
                    this.f20904w.f20953s = 1;
                    return;
                } else if (i7 == 2) {
                    this.f20904w.f20953s = 2;
                    return;
                } else {
                    if (i7 != 3) {
                        return;
                    }
                    this.f20904w.f20953s = 3;
                    return;
                }
            case 2352003:
                w(i5).f20939e = (int) j5;
                return;
            case 2807729:
                this.f20901t = j5;
                return;
            default:
                switch (i5) {
                    case 21945:
                        m(i5);
                        int i8 = (int) j5;
                        if (i8 == 1) {
                            this.f20904w.f20910B = 2;
                            return;
                        } else {
                            if (i8 != 2) {
                                return;
                            }
                            this.f20904w.f20910B = 1;
                            return;
                        }
                    case 21946:
                        m(i5);
                        int iK = C0401h.k((int) j5);
                        if (iK != -1) {
                            this.f20904w.f20909A = iK;
                            return;
                        }
                        return;
                    case 21947:
                        m(i5);
                        this.f20904w.f20959y = true;
                        int iJ = C0401h.j((int) j5);
                        if (iJ != -1) {
                            this.f20904w.f20960z = iJ;
                            return;
                        }
                        return;
                    case 21948:
                        w(i5).f20911C = (int) j5;
                        return;
                    case 21949:
                        w(i5).f20912D = (int) j5;
                        return;
                    default:
                        return;
                }
        }
    }

    protected boolean C(int i5) {
        return i5 == 357149030 || i5 == 524531317 || i5 == 475249515 || i5 == 374648427;
    }

    protected void I(int i5, long j5, long j6) throws ParserException {
        n();
        if (i5 == 160) {
            this.f20870S = false;
            this.f20871T = 0L;
            return;
        }
        if (i5 == 174) {
            this.f20904w = new c();
            return;
        }
        if (i5 == 187) {
            this.f20858G = false;
            return;
        }
        if (i5 == 19899) {
            this.f20906y = -1;
            this.f20907z = -1L;
            return;
        }
        if (i5 == 20533) {
            w(i5).f20942h = true;
            return;
        }
        if (i5 == 21968) {
            w(i5).f20959y = true;
            return;
        }
        if (i5 == 408125543) {
            long j7 = this.f20900s;
            if (j7 != -1 && j7 != j5) {
                throw ParserException.a("Multiple Segment elements not supported", null);
            }
            this.f20900s = j5;
            this.f20899r = j6;
            return;
        }
        if (i5 == 475249515) {
            this.f20856E = new n();
            this.f20857F = new n();
        } else if (i5 == 524531317 && !this.f20905x) {
            if (this.f20884d && this.f20853B != -1) {
                this.f20852A = true;
            } else {
                this.f20885d0.q(new J.b(this.f20903v));
                this.f20905x = true;
            }
        }
    }

    protected void J(int i5, String str) throws ParserException {
        if (i5 == 134) {
            w(i5).f20936b = str;
            return;
        }
        if (i5 != 17026) {
            if (i5 == 21358) {
                w(i5).f20935a = str;
                return;
            } else {
                if (i5 != 2274716) {
                    return;
                }
                w(i5).f20932X = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.a("DocType " + str + " not supported", null);
    }

    @Override // p023e1.InterfaceC1161p
    public void b(long j5, long j6) {
        this.f20855D = -9223372036854775807L;
        this.f20860I = 0;
        this.f20878a.c();
        this.f20880b.e();
        F();
        for (int i5 = 0; i5 < this.f20882c.size(); i5++) {
            this.f20882c.valueAt(i5).n();
        }
    }

    @Override // p023e1.InterfaceC1161p
    public final boolean c(InterfaceC1162q interfaceC1162q) throws IOException {
        return new f().b(interfaceC1162q);
    }

    @Override // p023e1.InterfaceC1161p
    public final int e(InterfaceC1162q interfaceC1162q, I i5) throws IOException {
        this.f20859H = false;
        boolean zA = true;
        while (zA && !this.f20859H) {
            zA = this.f20878a.a(interfaceC1162q);
            if (zA && D(i5, interfaceC1162q.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i6 = 0; i6 < this.f20882c.size(); i6++) {
            c cVarValueAt = this.f20882c.valueAt(i6);
            cVarValueAt.f();
            cVarValueAt.j();
        }
        return -1;
    }

    @Override // p023e1.InterfaceC1161p
    public final void h(r rVar) {
        this.f20885d0 = rVar;
        if (this.f20886e) {
            rVar = new B1.t(rVar, this.f20887f);
        }
        this.f20885d0 = rVar;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0291  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void o(int i5, int i6, InterfaceC1162q interfaceC1162q) throws IOException {
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        long j5;
        int i12;
        int i13;
        int i14;
        int i15;
        InterfaceC1162q interfaceC1162q2 = interfaceC1162q;
        int i16 = 0;
        int i17 = 1;
        if (i5 != 161 && i5 != 163) {
            if (i5 == 165) {
                if (this.f20860I != 2) {
                    return;
                }
                z(this.f20882c.get(this.f20866O), this.f20869R, interfaceC1162q2, i6);
                return;
            }
            if (i5 == 16877) {
                y(w(i5), interfaceC1162q2, i6);
                return;
            }
            if (i5 == 16981) {
                m(i5);
                byte[] bArr = new byte[i6];
                this.f20904w.f20943i = bArr;
                interfaceC1162q2.readFully(bArr, 0, i6);
                return;
            }
            if (i5 == 18402) {
                byte[] bArr2 = new byte[i6];
                interfaceC1162q2.readFully(bArr2, 0, i6);
                w(i5).f20944j = new O.a(1, bArr2, 0, 0);
                return;
            }
            if (i5 == 21419) {
                Arrays.fill(this.f20892k.e(), (byte) 0);
                interfaceC1162q2.readFully(this.f20892k.e(), 4 - i6, i6);
                this.f20892k.U(0);
                this.f20906y = (int) this.f20892k.J();
                return;
            }
            if (i5 == 25506) {
                m(i5);
                byte[] bArr3 = new byte[i6];
                this.f20904w.f20945k = bArr3;
                interfaceC1162q2.readFully(bArr3, 0, i6);
                return;
            }
            if (i5 != 30322) {
                throw ParserException.a("Unexpected id: " + i5, null);
            }
            m(i5);
            byte[] bArr4 = new byte[i6];
            this.f20904w.f20957w = bArr4;
            interfaceC1162q2.readFully(bArr4, 0, i6);
            return;
        }
        int i18 = 8;
        if (this.f20860I == 0) {
            this.f20866O = (int) this.f20880b.d(interfaceC1162q2, false, true, 8);
            this.f20867P = this.f20880b.b();
            this.f20862K = -9223372036854775807L;
            this.f20860I = 1;
            this.f20890i.Q(0);
        }
        c cVar = this.f20882c.get(this.f20866O);
        if (cVar == null) {
            interfaceC1162q2.m(i6 - this.f20867P);
            this.f20860I = 0;
            return;
        }
        cVar.f();
        if (this.f20860I == 1) {
            E(interfaceC1162q2, 3);
            int i19 = (this.f20890i.e()[2] & 6) >> 1;
            if (i19 == 0) {
                this.f20864M = 1;
                int[] iArrS = s(this.f20865N, 1);
                this.f20865N = iArrS;
                iArrS[0] = (i6 - this.f20867P) - 3;
            } else {
                E(interfaceC1162q2, 4);
                int i20 = (this.f20890i.e()[3] & 255) + 1;
                this.f20864M = i20;
                int[] iArrS2 = s(this.f20865N, i20);
                this.f20865N = iArrS2;
                if (i19 == 2) {
                    int i21 = (i6 - this.f20867P) - 4;
                    int i22 = this.f20864M;
                    Arrays.fill(iArrS2, 0, i22, i21 / i22);
                } else {
                    if (i19 == 1) {
                        int i23 = 0;
                        int i24 = 0;
                        int i25 = 4;
                        while (true) {
                            i12 = this.f20864M;
                            if (i23 >= i12 - 1) {
                                break;
                            }
                            this.f20865N[i23] = 0;
                            while (true) {
                                i13 = i25 + 1;
                                E(interfaceC1162q2, i13);
                                int i26 = this.f20890i.e()[i25] & 255;
                                int[] iArr = this.f20865N;
                                i14 = iArr[i23] + i26;
                                iArr[i23] = i14;
                                if (i26 != 255) {
                                    break;
                                } else {
                                    i25 = i13;
                                }
                            }
                            i24 += i14;
                            i23++;
                            i25 = i13;
                        }
                        this.f20865N[i12 - 1] = ((i6 - this.f20867P) - i25) - i24;
                    } else {
                        if (i19 != 3) {
                            throw ParserException.a("Unexpected lacing value: " + i19, null);
                        }
                        int i27 = 0;
                        int i28 = 0;
                        int i29 = 4;
                        while (true) {
                            int i30 = this.f20864M;
                            i7 = i17;
                            if (i27 >= i30 - 1) {
                                i8 = i16;
                                this.f20865N[i30 - 1] = ((i6 - this.f20867P) - i29) - i28;
                                break;
                            }
                            this.f20865N[i27] = i16;
                            int i31 = i29 + 1;
                            E(interfaceC1162q2, i31);
                            if (this.f20890i.e()[i29] == 0) {
                                throw ParserException.a("No valid varint length mask found", null);
                            }
                            int i32 = i16;
                            while (true) {
                                if (i32 >= i18) {
                                    i9 = i16;
                                    i10 = i18;
                                    i11 = i27;
                                    j5 = 0;
                                    break;
                                }
                                i10 = i18;
                                int i33 = i7 << (7 - i32);
                                i9 = i16;
                                if ((this.f20890i.e()[i29] & i33) != 0) {
                                    i31 += i32;
                                    E(interfaceC1162q2, i31);
                                    int i34 = i29 + 1;
                                    j5 = this.f20890i.e()[i29] & 255 & (~i33);
                                    while (true) {
                                        int i35 = i34;
                                        if (i35 >= i31) {
                                            break;
                                        }
                                        i34 = i35 + 1;
                                        j5 = (j5 << i10) | ((long) (this.f20890i.e()[i35] & 255));
                                        i27 = i27;
                                    }
                                    i11 = i27;
                                    if (i11 <= 0) {
                                        break;
                                    }
                                    j5 -= (1 << ((i32 * 7) + 6)) - 1;
                                    break;
                                }
                                i32++;
                                interfaceC1162q2 = interfaceC1162q;
                                i16 = i9;
                                i18 = i10;
                            }
                            i29 = i31;
                            if (j5 < -2147483648L || j5 > 2147483647L) {
                                throw ParserException.a("EBML lacing sample size out of range.", null);
                            }
                            int i36 = (int) j5;
                            int[] iArr2 = this.f20865N;
                            if (i11 != 0) {
                                i36 += iArr2[i11 - 1];
                            }
                            iArr2[i11] = i36;
                            i28 += i36;
                            i27 = i11 + 1;
                            interfaceC1162q2 = interfaceC1162q;
                            i17 = i7;
                            i16 = i9;
                            i18 = i10;
                        }
                    }
                    this.f20861J = this.f20855D + G((this.f20890i.e()[i8] << 8) | (this.f20890i.e()[i7] & 255));
                    if (cVar.f20938d != 2 || (i5 == 163 && (this.f20890i.e()[2] & 128) == 128)) {
                        i15 = i7;
                    } else {
                        i15 = i8;
                    }
                    this.f20868Q = i15;
                    this.f20860I = 2;
                    this.f20863L = i8;
                }
            }
            i8 = 0;
            i7 = 1;
            this.f20861J = this.f20855D + G((this.f20890i.e()[i8] << 8) | (this.f20890i.e()[i7] & 255));
            if (cVar.f20938d != 2) {
                i15 = i7;
            } else {
                i15 = i7;
            }
            this.f20868Q = i15;
            this.f20860I = 2;
            this.f20863L = i8;
        } else {
            i7 = 1;
        }
        if (i5 == 163) {
            while (true) {
                int i37 = this.f20863L;
                if (i37 >= this.f20864M) {
                    this.f20860I = 0;
                    return;
                }
                int iK = K(interfaceC1162q, cVar, this.f20865N[i37], false);
                c cVar2 = cVar;
                q(cVar2, this.f20861J + ((long) ((this.f20863L * cVar.f20939e) / 1000)), this.f20868Q, iK, 0);
                this.f20863L++;
                cVar = cVar2;
            }
        } else {
            while (true) {
                int i38 = this.f20863L;
                if (i38 >= this.f20864M) {
                    return;
                }
                int[] iArr3 = this.f20865N;
                boolean z4 = i7;
                iArr3[i38] = K(interfaceC1162q, cVar, iArr3[i38], z4);
                this.f20863L += z4 ? 1 : 0;
            }
        }
    }

    protected void r(int i5) throws ParserException {
        n();
        if (i5 == 160) {
            if (this.f20860I != 2) {
                return;
            }
            c cVar = this.f20882c.get(this.f20866O);
            cVar.f();
            if (this.f20871T > 0 && "A_OPUS".equals(cVar.f20936b)) {
                this.f20897p.R(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f20871T).array());
            }
            int i6 = 0;
            for (int i7 = 0; i7 < this.f20864M; i7++) {
                i6 += this.f20865N[i7];
            }
            int i8 = 0;
            while (i8 < this.f20864M) {
                long j5 = this.f20861J + ((long) ((cVar.f20939e * i8) / 1000));
                int i9 = this.f20868Q;
                if (i8 == 0 && !this.f20870S) {
                    i9 |= 1;
                }
                int i10 = this.f20865N[i8];
                int i11 = i6 - i10;
                q(cVar, j5, i9, i10, i11);
                i8++;
                i6 = i11;
            }
            this.f20860I = 0;
            return;
        }
        if (i5 == 174) {
            c cVar2 = (c) C0574a.i(this.f20904w);
            String str = cVar2.f20936b;
            if (str == null) {
                throw ParserException.a("CodecId is missing in TrackEntry element", null);
            }
            if (B(str)) {
                cVar2.i(this.f20885d0, cVar2.f20937c);
                this.f20882c.put(cVar2.f20937c, cVar2);
            }
            this.f20904w = null;
            return;
        }
        if (i5 == 19899) {
            int i12 = this.f20906y;
            if (i12 != -1) {
                long j6 = this.f20907z;
                if (j6 != -1) {
                    if (i12 == 475249515) {
                        this.f20853B = j6;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i5 == 25152) {
            m(i5);
            c cVar3 = this.f20904w;
            if (cVar3.f20942h) {
                if (cVar3.f20944j == null) {
                    throw ParserException.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f20946l = new m(new m.b(C0400g.f1797a, "video/webm", this.f20904w.f20944j.f17012b));
                return;
            }
            return;
        }
        if (i5 == 28032) {
            m(i5);
            c cVar4 = this.f20904w;
            if (cVar4.f20942h && cVar4.f20943i != null) {
                throw ParserException.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i5 == 357149030) {
            if (this.f20901t == -9223372036854775807L) {
                this.f20901t = 1000000L;
            }
            long j7 = this.f20902u;
            if (j7 != -9223372036854775807L) {
                this.f20903v = G(j7);
                return;
            }
            return;
        }
        if (i5 == 374648427) {
            if (this.f20882c.size() == 0) {
                throw ParserException.a("No valid tracks were found", null);
            }
            this.f20885d0.n();
        } else {
            if (i5 != 475249515) {
                return;
            }
            if (!this.f20905x) {
                this.f20885d0.q(p(this.f20856E, this.f20857F));
                this.f20905x = true;
            }
            this.f20856E = null;
            this.f20857F = null;
        }
    }

    protected void u(int i5, double d5) throws ParserException {
        if (i5 == 181) {
            w(i5).f20926R = (int) d5;
            return;
        }
        if (i5 == 17545) {
            this.f20902u = (long) d5;
            return;
        }
        switch (i5) {
            case 21969:
                w(i5).f20913E = (float) d5;
                break;
            case 21970:
                w(i5).f20914F = (float) d5;
                break;
            case 21971:
                w(i5).f20915G = (float) d5;
                break;
            case 21972:
                w(i5).f20916H = (float) d5;
                break;
            case 21973:
                w(i5).f20917I = (float) d5;
                break;
            case 21974:
                w(i5).f20918J = (float) d5;
                break;
            case 21975:
                w(i5).f20919K = (float) d5;
                break;
            case 21976:
                w(i5).f20920L = (float) d5;
                break;
            case 21977:
                w(i5).f20921M = (float) d5;
                break;
            case 21978:
                w(i5).f20922N = (float) d5;
                break;
            default:
                switch (i5) {
                    case 30323:
                        w(i5).f20954t = (float) d5;
                        break;
                    case 30324:
                        w(i5).f20955u = (float) d5;
                        break;
                    case 30325:
                        w(i5).f20956v = (float) d5;
                        break;
                }
                break;
        }
    }

    protected c w(int i5) throws ParserException {
        m(i5);
        return this.f20904w;
    }

    protected int x(int i5) {
        switch (i5) {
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
            case 241:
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

    protected void y(c cVar, InterfaceC1162q interfaceC1162q, int i5) throws IOException {
        if (cVar.f20941g != 1685485123 && cVar.f20941g != 1685480259) {
            interfaceC1162q.m(i5);
            return;
        }
        byte[] bArr = new byte[i5];
        cVar.f20923O = bArr;
        interfaceC1162q.readFully(bArr, 0, i5);
    }

    protected void z(c cVar, int i5, InterfaceC1162q interfaceC1162q, int i6) throws IOException {
        if (i5 != 4 || !"V_VP9".equals(cVar.f20936b)) {
            interfaceC1162q.m(i6);
        } else {
            this.f20897p.Q(i6);
            interfaceC1162q.readFully(this.f20897p.e(), 0, i6);
        }
    }

    e(p109w1.c cVar, int i5, B1.r.a aVar) {
        this.f20900s = -1L;
        this.f20901t = -9223372036854775807L;
        this.f20902u = -9223372036854775807L;
        this.f20903v = -9223372036854775807L;
        this.f20853B = -1L;
        this.f20854C = -1L;
        this.f20855D = -9223372036854775807L;
        this.f20878a = cVar;
        cVar.b(new b());
        this.f20887f = aVar;
        this.f20884d = (i5 & 1) == 0;
        this.f20886e = (i5 & 2) == 0;
        this.f20880b = new g();
        this.f20882c = new SparseArray<>();
        this.f20890i = new v(4);
        this.f20891j = new v(ByteBuffer.allocate(4).putInt(-1).array());
        this.f20892k = new v(4);
        this.f20888g = new v(d.f3286a);
        this.f20889h = new v(4);
        this.f20893l = new v();
        this.f20894m = new v();
        this.f20895n = new v(8);
        this.f20896o = new v();
        this.f20897p = new v();
        this.f20865N = new int[1];
    }

    @Override // p023e1.InterfaceC1161p
    public final void a() {
    }
}
