package p276v1;

import A1.t;
import J0.C0888g;
import J0.C0889h;
import J0.m;
import J0.y;
import M0.C1466a;
import M0.G;
import M0.n;
import M0.v;
import N0.d;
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
import p042d1.C;
import p042d1.C3266a;
import p042d1.C3269d;
import p042d1.C3272g;
import p042d1.C3279n;
import p042d1.I;
import p042d1.InterfaceC3281p;
import p042d1.InterfaceC3282q;
import p042d1.J;
import p042d1.O;
import p042d1.P;
import p042d1.r;
import p042d1.u;
import p267u5.AbstractC5173t;

/* JADX INFO: compiled from: MatroskaExtractor.java */
/* JADX INFO: loaded from: C:\Users\elia\AppData\Local\Temp\claude\c2c8861c58e93b0e\9997e9ad-2dbb-4d69-81c9-8de7c7cbeba9\scratchpad\tdr-3.12.7\dex\classes.dex */
public class e implements InterfaceC3281p {

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    @Deprecated
    public static final u f57075e0 = new u() { // from class: v1.d
        @Override // p042d1.u
        public final InterfaceC3281p[] e() {
            return e.d();
        }
    };

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private static final byte[] f57076f0 = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private static final byte[] f57077g0 = G.q0("Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text");

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private static final byte[] f57078h0 = {68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private static final byte[] f57079i0 = {87, 69, 66, 86, 84, 84, 10, 10, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 46, 48, 48, 48, 10};

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private static final UUID f57080j0 = new UUID(72057594037932032L, -9223371306706625679L);

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private static final Map<String, Integer> f57081k0;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private boolean f57082A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private long f57083B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private long f57084C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private long f57085D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private n f57086E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private n f57087F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private boolean f57088G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private boolean f57089H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private int f57090I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private long f57091J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private long f57092K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f57093L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f57094M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private int[] f57095N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private int f57096O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private int f57097P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f57098Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private int f57099R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private boolean f57100S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private long f57101T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private int f57102U;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    private int f57103V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f57104W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private boolean f57105X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private boolean f57106Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private boolean f57107Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final p276v1.c f57108a;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private int f57109a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f57110b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private byte f57111b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SparseArray<c> f57112c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private boolean f57113c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f57114d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private r f57115d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f57116e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final A1.r.a f57117f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final v f57118g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final v f57119h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final v f57120i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final v f57121j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final v f57122k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final v f57123l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final v f57124m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final v f57125n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final v f57126o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final v f57127p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private ByteBuffer f57128q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f57129r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private long f57130s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long f57131t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f57132u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f57133v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private c f57134w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private boolean f57135x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private int f57136y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private long f57137z;

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    private final class b implements p276v1.b {
        private b() {
        }

        @Override // p276v1.b
        public void a(int i10) throws ParserException {
            e.this.r(i10);
        }

        @Override // p276v1.b
        public void b(int i10, double d10) throws ParserException {
            e.this.u(i10, d10);
        }

        @Override // p276v1.b
        public void c(int i10, long j10) throws ParserException {
            e.this.A(i10, j10);
        }

        @Override // p276v1.b
        public int d(int i10) {
            return e.this.x(i10);
        }

        @Override // p276v1.b
        public boolean e(int i10) {
            return e.this.C(i10);
        }

        @Override // p276v1.b
        public void f(int i10, String str) throws ParserException {
            e.this.J(i10, str);
        }

        @Override // p276v1.b
        public void g(int i10, int i11, InterfaceC3282q interfaceC3282q) throws IOException {
            e.this.o(i10, i11, interfaceC3282q);
        }

        @Override // p276v1.b
        public void h(int i10, long j10, long j11) throws ParserException {
            e.this.I(i10, j10, j11);
        }
    }

    /* JADX INFO: compiled from: MatroskaExtractor.java */
    protected static final class c {

        /* JADX INFO: renamed from: O, reason: collision with root package name */
        public byte[] f57153O;

        /* JADX INFO: renamed from: U, reason: collision with root package name */
        public P f57159U;

        /* JADX INFO: renamed from: V, reason: collision with root package name */
        public boolean f57160V;

        /* JADX INFO: renamed from: Y, reason: collision with root package name */
        public O f57163Y;

        /* JADX INFO: renamed from: Z, reason: collision with root package name */
        public int f57164Z;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f57165a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f57166b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f57167c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f57168d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public int f57169e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f57170f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f57171g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f57172h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public byte[] f57173i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public O.a f57174j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public byte[] f57175k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public m f57176l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public int f57177m = -1;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public int f57178n = -1;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f57179o = -1;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f57180p = -1;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f57181q = -1;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public int f57182r = 0;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public int f57183s = -1;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public float f57184t = 0.0f;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public float f57185u = 0.0f;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        public float f57186v = 0.0f;

        /* JADX INFO: renamed from: w, reason: collision with root package name */
        public byte[] f57187w = null;

        /* JADX INFO: renamed from: x, reason: collision with root package name */
        public int f57188x = -1;

        /* JADX INFO: renamed from: y, reason: collision with root package name */
        public boolean f57189y = false;

        /* JADX INFO: renamed from: z, reason: collision with root package name */
        public int f57190z = -1;

        /* JADX INFO: renamed from: A, reason: collision with root package name */
        public int f57139A = -1;

        /* JADX INFO: renamed from: B, reason: collision with root package name */
        public int f57140B = -1;

        /* JADX INFO: renamed from: C, reason: collision with root package name */
        public int f57141C = 1000;

        /* JADX INFO: renamed from: D, reason: collision with root package name */
        public int f57142D = 200;

        /* JADX INFO: renamed from: E, reason: collision with root package name */
        public float f57143E = -1.0f;

        /* JADX INFO: renamed from: F, reason: collision with root package name */
        public float f57144F = -1.0f;

        /* JADX INFO: renamed from: G, reason: collision with root package name */
        public float f57145G = -1.0f;

        /* JADX INFO: renamed from: H, reason: collision with root package name */
        public float f57146H = -1.0f;

        /* JADX INFO: renamed from: I, reason: collision with root package name */
        public float f57147I = -1.0f;

        /* JADX INFO: renamed from: J, reason: collision with root package name */
        public float f57148J = -1.0f;

        /* JADX INFO: renamed from: K, reason: collision with root package name */
        public float f57149K = -1.0f;

        /* JADX INFO: renamed from: L, reason: collision with root package name */
        public float f57150L = -1.0f;

        /* JADX INFO: renamed from: M, reason: collision with root package name */
        public float f57151M = -1.0f;

        /* JADX INFO: renamed from: N, reason: collision with root package name */
        public float f57152N = -1.0f;

        /* JADX INFO: renamed from: P, reason: collision with root package name */
        public int f57154P = 1;

        /* JADX INFO: renamed from: Q, reason: collision with root package name */
        public int f57155Q = -1;

        /* JADX INFO: renamed from: R, reason: collision with root package name */
        public int f57156R = 8000;

        /* JADX INFO: renamed from: S, reason: collision with root package name */
        public long f57157S = 0;

        /* JADX INFO: renamed from: T, reason: collision with root package name */
        public long f57158T = 0;

        /* JADX INFO: renamed from: W, reason: collision with root package name */
        public boolean f57161W = true;

        /* JADX INFO: renamed from: X, reason: collision with root package name */
        private String f57162X = "eng";

        protected c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        @EnsuresNonNull({"output"})
        public void f() {
            C1466a.e(this.f57163Y);
        }

        @EnsuresNonNull({"codecPrivate"})
        private byte[] g(String str) throws ParserException {
            byte[] bArr = this.f57175k;
            if (bArr != null) {
                return bArr;
            }
            throw ParserException.a("Missing CodecPrivate for codec " + str, null);
        }

        private byte[] h() {
            if (this.f57143E == -1.0f || this.f57144F == -1.0f || this.f57145G == -1.0f || this.f57146H == -1.0f || this.f57147I == -1.0f || this.f57148J == -1.0f || this.f57149K == -1.0f || this.f57150L == -1.0f || this.f57151M == -1.0f || this.f57152N == -1.0f) {
                return null;
            }
            byte[] bArr = new byte[25];
            ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
            byteBufferOrder.put((byte) 0);
            byteBufferOrder.putShort((short) ((this.f57143E * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f57144F * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f57145G * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f57146H * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f57147I * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f57148J * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f57149K * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) ((this.f57150L * 50000.0f) + 0.5f));
            byteBufferOrder.putShort((short) (this.f57151M + 0.5f));
            byteBufferOrder.putShort((short) (this.f57152N + 0.5f));
            byteBufferOrder.putShort((short) this.f57141C);
            byteBufferOrder.putShort((short) this.f57142D);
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
                    M0.m.h("MatroskaExtractor", "Unknown FourCC. Setting mimeType to video/x-unknown");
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
                    if (vVar.A() == e.f57080j0.getMostSignificantBits() && vVar.A() == e.f57080j0.getLeastSignificantBits()) {
                        return true;
                    }
                }
                return false;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing MS/ACM codec private", null);
            }
        }

        private static List<byte[]> m(byte[] bArr) throws ParserException {
            int i10;
            int i11;
            try {
                if (bArr[0] != 2) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                int i12 = 0;
                int i13 = 1;
                while (true) {
                    i10 = bArr[i13];
                    if ((i10 & 255) != 255) {
                        break;
                    }
                    i12 += 255;
                    i13++;
                }
                int i14 = i13 + 1;
                int i15 = i12 + (i10 & 255);
                int i16 = 0;
                while (true) {
                    i11 = bArr[i14];
                    if ((i11 & 255) != 255) {
                        break;
                    }
                    i16 += 255;
                    i14++;
                }
                int i17 = i14 + 1;
                int i18 = i16 + (i11 & 255);
                if (bArr[i17] != 1) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr2 = new byte[i15];
                System.arraycopy(bArr, i17, bArr2, 0, i15);
                int i19 = i17 + i15;
                if (bArr[i19] != 3) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                int i20 = i19 + i18;
                if (bArr[i20] != 5) {
                    throw ParserException.a("Error parsing vorbis codec private", null);
                }
                byte[] bArr3 = new byte[bArr.length - i20];
                System.arraycopy(bArr, i20, bArr3, 0, bArr.length - i20);
                ArrayList arrayList = new ArrayList(2);
                arrayList.add(bArr2);
                arrayList.add(bArr3);
                return arrayList;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw ParserException.a("Error parsing vorbis codec private", null);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean o(boolean z10) {
            if ("A_OPUS".equals(this.f57166b)) {
                return z10;
            }
            return this.f57170f > 0;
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
        public void i(r rVar, int i10) throws ParserException {
            int i11;
            List<byte[]> listSingletonList;
            String str;
            int i12;
            int i13;
            List<byte[]> list;
            String str2;
            String str3;
            int i14;
            J0.r.b bVar;
            int i15;
            int iIntValue;
            int i16;
            float f10;
            int i17;
            int i18;
            int i19;
            C3279n c3279nA;
            String str4 = this.f57166b;
            str4.getClass();
            String str5 = "audio/raw";
            switch (str4) {
                case "V_MPEG4/ISO/AP":
                case "V_MPEG4/ISO/SP":
                case "V_MPEG4/ISO/ASP":
                    i11 = 0;
                    byte[] bArr = this.f57175k;
                    listSingletonList = bArr == null ? null : Collections.singletonList(bArr);
                    str5 = "video/mp4v-es";
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null && (c3279nA = C3279n.a(new v(this.f57153O))) != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z10 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i20 = i14 | (z10 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    } else if (y.o(str3)) {
                        if (this.f57182r == 0) {
                            i18 = this.f57180p;
                            iIntValue = -1;
                            if (i18 == -1) {
                                i18 = this.f57177m;
                            }
                            this.f57180p = i18;
                            i19 = this.f57181q;
                            if (i19 == -1) {
                                i19 = this.f57178n;
                            }
                            this.f57181q = i19;
                        } else {
                            iIntValue = -1;
                        }
                        i16 = this.f57180p;
                        if (i16 != iIntValue || (i17 = this.f57181q) == iIntValue) {
                            f10 = -1.0f;
                        } else {
                            f10 = (this.f57178n * i16) / (this.f57177m * i17);
                        }
                        C0889h c0889hA = this.f57189y ? new C0889h.b().d(this.f57190z).c(this.f57140B).e(this.f57139A).f(h()).g(this.f57179o).b(this.f57179o).a() : null;
                        if (this.f57165a != null && e.f57081k0.containsKey(this.f57165a)) {
                            iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                        }
                        if (this.f57183s == 0 || Float.compare(this.f57184t, 0.0f) != 0 || Float.compare(this.f57185u, 0.0f) != 0) {
                            i11 = iIntValue;
                        } else if (Float.compare(this.f57186v, 0.0f) != 0) {
                            if (Float.compare(this.f57186v, 90.0f) == 0) {
                                i11 = 90;
                            } else if (Float.compare(this.f57186v, -180.0f) == 0 || Float.compare(this.f57186v, 180.0f) == 0) {
                                i11 = 180;
                            } else if (Float.compare(this.f57186v, -90.0f) == 0) {
                                i11 = 270;
                            } else {
                                i11 = iIntValue;
                            }
                        }
                        bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                        i15 = 2;
                    } else {
                        if ("application/x-subrip".equals(str3) && !"text/x-ssa".equals(str3) && !"text/vtt".equals(str3) && !"application/vobsub".equals(str3) && !"application/pgs".equals(str3) && !"application/dvbsubs".equals(str3)) {
                            throw ParserException.a("Unexpected MIME type.", null);
                        }
                        i15 = 3;
                    }
                    if (this.f57165a != null && !e.f57081k0.containsKey(this.f57165a)) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i20 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS;
                    oS.f(rVarK);
                    return;
                case "A_MS/ACM":
                    i11 = 0;
                    if (l(new v(g(this.f57166b)))) {
                        int iD0 = G.d0(this.f57155Q);
                        if (iD0 != 0) {
                            i12 = iD0;
                            listSingletonList = null;
                            str = null;
                            i13 = -1;
                            if (this.f57153O != null) {
                                str = c3279nA.f32654c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z11 = this.f57161W;
                            if (this.f57160V) {
                                i14 = 2;
                            } else {
                                i14 = i11;
                            }
                            int i21 = i14 | (z11 ? 1 : 0);
                            bVar = new J0.r.b();
                            if (y.l(str3)) {
                                if (y.o(str3)) {
                                    if (this.f57182r == 0) {
                                        i18 = this.f57180p;
                                        iIntValue = -1;
                                        if (i18 == -1) {
                                            i18 = this.f57177m;
                                        }
                                        this.f57180p = i18;
                                        i19 = this.f57181q;
                                        if (i19 == -1) {
                                            i19 = this.f57178n;
                                        }
                                        this.f57181q = i19;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i16 = this.f57180p;
                                    if (i16 != iIntValue) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (this.f57189y) {
                                    }
                                    if (this.f57165a != null) {
                                        iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                                    }
                                    if (this.f57183s == 0) {
                                        i11 = iIntValue;
                                    } else {
                                        i11 = iIntValue;
                                    }
                                    bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                                    i15 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i15 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                                i15 = 1;
                            }
                            if (this.f57165a != null) {
                                bVar.c0(this.f57165a);
                            }
                            J0.r rVarK2 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i21 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                            O oS2 = rVar.s(this.f57167c, i15);
                            this.f57163Y = oS2;
                            oS2.f(rVarK2);
                            return;
                        }
                        M0.m.h("MatroskaExtractor", "Unsupported PCM bit depth: " + this.f57155Q + ". Setting mimeType to audio/x-unknown");
                    } else {
                        M0.m.h("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                    }
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z12 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i22 = i14 | (z12 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK3 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i22 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS3 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS3;
                    oS3.f(rVarK3);
                    return;
                case "A_TRUEHD":
                    i11 = 0;
                    this.f57159U = new P();
                    str5 = "audio/true-hd";
                    listSingletonList = null;
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z13 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i23 = i14 | (z13 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK4 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i23 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS4 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS4;
                    oS4.f(rVarK4);
                    return;
                case "A_VORBIS":
                    i11 = 0;
                    listSingletonList = m(g(this.f57166b));
                    str5 = "audio/vorbis";
                    i13 = 8192;
                    str = null;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z14 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i24 = i14 | (z14 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK5 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i24 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS5 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS5;
                    oS5.f(rVarK5);
                    return;
                case "A_MPEG/L2":
                    i11 = 0;
                    str5 = "audio/mpeg-L2";
                    listSingletonList = null;
                    str = null;
                    i13 = 4096;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z15 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i25 = i14 | (z15 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK6 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i25 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS6 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS6;
                    oS6.f(rVarK6);
                    return;
                case "A_MPEG/L3":
                    i11 = 0;
                    str5 = "audio/mpeg";
                    listSingletonList = null;
                    str = null;
                    i13 = 4096;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z16 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i26 = i14 | (z16 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK7 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i26 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS7 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS7;
                    oS7.f(rVarK7);
                    return;
                case "V_MS/VFW/FOURCC":
                    i11 = 0;
                    Pair<String, List<byte[]>> pairK = k(new v(g(this.f57166b)));
                    str5 = (String) pairK.first;
                    listSingletonList = (List) pairK.second;
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z17 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i27 = i14 | (z17 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK8 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i27 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS8 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS8;
                    oS8.f(rVarK8);
                    return;
                case "S_DVBSUB":
                    byte[] bArr2 = new byte[4];
                    i11 = 0;
                    System.arraycopy(g(this.f57166b), 0, bArr2, 0, 4);
                    listSingletonList = AbstractC5173t.C(bArr2);
                    str5 = "application/dvbsubs";
                    str = null;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z18 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i28 = i14 | (z18 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK9 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i28 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS9 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS9;
                    oS9.f(rVarK9);
                    return;
                case "V_MPEG4/ISO/AVC":
                    C3269d c3269dB = C3269d.b(new v(g(this.f57166b)));
                    list = c3269dB.f32574a;
                    this.f57164Z = c3269dB.f32575b;
                    str2 = c3269dB.f32585l;
                    str5 = "video/avc";
                    List<byte[]> list2 = list;
                    str = str2;
                    listSingletonList = list2;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z19 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i29 = i14 | (z19 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK10 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i29 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS10 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS10;
                    oS10.f(rVarK10);
                    return;
                case "S_VOBSUB":
                    listSingletonList = AbstractC5173t.C(g(this.f57166b));
                    str5 = "application/vobsub";
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z110 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i210 = i14 | (z110 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK11 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i210 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS11 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS11;
                    oS11.f(rVarK11);
                    return;
                case "A_DTS/LOSSLESS":
                    str5 = "audio/vnd.dts.hd";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z111 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i211 = i14 | (z111 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK12 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i211 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS12 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS12;
                    oS12.f(rVarK12);
                    return;
                case "A_AAC":
                    listSingletonList = Collections.singletonList(g(this.f57166b));
                    C3266a.b bVarE = C3266a.e(this.f57175k);
                    this.f57156R = bVarE.f32552a;
                    this.f57154P = bVarE.f32553b;
                    str = bVarE.f32554c;
                    str5 = "audio/mp4a-latm";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z112 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i212 = i14 | (z112 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK13 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i212 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS13 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS13;
                    oS13.f(rVarK13);
                    return;
                case "A_AC3":
                    str5 = "audio/ac3";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z113 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i213 = i14 | (z113 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK14 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i213 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS14 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS14;
                    oS14.f(rVarK14);
                    return;
                case "A_DTS":
                case "A_DTS/EXPRESS":
                    str5 = "audio/vnd.dts";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z114 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i214 = i14 | (z114 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK15 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i214 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS15 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS15;
                    oS15.f(rVarK15);
                    return;
                case "V_AV1":
                    str5 = "video/av01";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z115 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i215 = i14 | (z115 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK16 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i215 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS16 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS16;
                    oS16.f(rVarK16);
                    return;
                case "V_VP8":
                    str5 = "video/x-vnd.on2.vp8";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z116 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i216 = i14 | (z116 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK17 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i216 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS17 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS17;
                    oS17.f(rVarK17);
                    return;
                case "V_VP9":
                    str5 = "video/x-vnd.on2.vp9";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z117 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i217 = i14 | (z117 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK18 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i217 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS18 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS18;
                    oS18.f(rVarK18);
                    return;
                case "S_HDMV/PGS":
                    str5 = "application/pgs";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z118 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i218 = i14 | (z118 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK19 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i218 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS19 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS19;
                    oS19.f(rVarK19);
                    return;
                case "V_THEORA":
                    str5 = "video/x-unknown";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z119 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i219 = i14 | (z119 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK110 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i219 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS110 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS110;
                    oS110.f(rVarK110);
                    return;
                case "A_PCM/FLOAT/IEEE":
                    if (this.f57155Q == 32) {
                        listSingletonList = null;
                        str = null;
                        i11 = 0;
                        i13 = -1;
                        i12 = 4;
                    } else {
                        M0.m.h("MatroskaExtractor", "Unsupported floating point PCM bit depth: " + this.f57155Q + ". Setting mimeType to audio/x-unknown");
                        listSingletonList = null;
                        str = null;
                        str5 = "audio/x-unknown";
                        i11 = 0;
                        i13 = -1;
                        i12 = -1;
                    }
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1110 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2110 = i14 | (z1110 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK111 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS111 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS111;
                    oS111.f(rVarK111);
                    return;
                case "A_PCM/INT/BIG":
                    int i30 = this.f57155Q;
                    if (i30 == 8) {
                        i12 = 3;
                    } else if (i30 == 16) {
                        i12 = 268435456;
                    } else if (i30 == 24) {
                        i12 = 1342177280;
                    } else {
                        if (i30 != 32) {
                            M0.m.h("MatroskaExtractor", "Unsupported big endian PCM bit depth: " + this.f57155Q + ". Setting mimeType to audio/x-unknown");
                            listSingletonList = null;
                            str = null;
                            str5 = "audio/x-unknown";
                            i11 = 0;
                            i13 = -1;
                            i12 = -1;
                            if (this.f57153O != null) {
                                str = c3279nA.f32654c;
                                str5 = "video/dolby-vision";
                            }
                            str3 = str5;
                            boolean z1111 = this.f57161W;
                            if (this.f57160V) {
                                i14 = 2;
                            } else {
                                i14 = i11;
                            }
                            int i2111 = i14 | (z1111 ? 1 : 0);
                            bVar = new J0.r.b();
                            if (y.l(str3)) {
                                if (y.o(str3)) {
                                    if (this.f57182r == 0) {
                                        i18 = this.f57180p;
                                        iIntValue = -1;
                                        if (i18 == -1) {
                                            i18 = this.f57177m;
                                        }
                                        this.f57180p = i18;
                                        i19 = this.f57181q;
                                        if (i19 == -1) {
                                            i19 = this.f57178n;
                                        }
                                        this.f57181q = i19;
                                    } else {
                                        iIntValue = -1;
                                    }
                                    i16 = this.f57180p;
                                    if (i16 != iIntValue) {
                                        f10 = -1.0f;
                                    } else {
                                        f10 = -1.0f;
                                    }
                                    if (this.f57189y) {
                                    }
                                    if (this.f57165a != null) {
                                        iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                                    }
                                    if (this.f57183s == 0) {
                                        i11 = iIntValue;
                                    } else {
                                        i11 = iIntValue;
                                    }
                                    bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                                    i15 = 2;
                                } else {
                                    if ("application/x-subrip".equals(str3)) {
                                    }
                                    i15 = 3;
                                }
                                break;
                            } else {
                                bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                                i15 = 1;
                            }
                            if (this.f57165a != null) {
                                bVar.c0(this.f57165a);
                            }
                            J0.r rVarK112 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                            O oS112 = rVar.s(this.f57167c, i15);
                            this.f57163Y = oS112;
                            oS112.f(rVarK112);
                            return;
                        }
                        i12 = 1610612736;
                    }
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1112 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2112 = i14 | (z1112 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK113 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS113 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS113;
                    oS113.f(rVarK113);
                    return;
                case "A_PCM/INT/LIT":
                    int iD1 = G.d0(this.f57155Q);
                    if (iD1 != 0) {
                        i12 = iD1;
                        listSingletonList = null;
                        str = null;
                        i11 = 0;
                        i13 = -1;
                        if (this.f57153O != null) {
                            str = c3279nA.f32654c;
                            str5 = "video/dolby-vision";
                        }
                        str3 = str5;
                        boolean z1113 = this.f57161W;
                        if (this.f57160V) {
                            i14 = 2;
                        } else {
                            i14 = i11;
                        }
                        int i2113 = i14 | (z1113 ? 1 : 0);
                        bVar = new J0.r.b();
                        if (y.l(str3)) {
                            if (y.o(str3)) {
                                if (this.f57182r == 0) {
                                    i18 = this.f57180p;
                                    iIntValue = -1;
                                    if (i18 == -1) {
                                        i18 = this.f57177m;
                                    }
                                    this.f57180p = i18;
                                    i19 = this.f57181q;
                                    if (i19 == -1) {
                                        i19 = this.f57178n;
                                    }
                                    this.f57181q = i19;
                                } else {
                                    iIntValue = -1;
                                }
                                i16 = this.f57180p;
                                if (i16 != iIntValue) {
                                    f10 = -1.0f;
                                } else {
                                    f10 = -1.0f;
                                }
                                if (this.f57189y) {
                                }
                                if (this.f57165a != null) {
                                    iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                                }
                                if (this.f57183s == 0) {
                                    i11 = iIntValue;
                                } else {
                                    i11 = iIntValue;
                                }
                                bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                                i15 = 2;
                            } else {
                                if ("application/x-subrip".equals(str3)) {
                                }
                                i15 = 3;
                            }
                            break;
                        } else {
                            bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                            i15 = 1;
                        }
                        if (this.f57165a != null) {
                            bVar.c0(this.f57165a);
                        }
                        J0.r rVarK114 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2113 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                        O oS114 = rVar.s(this.f57167c, i15);
                        this.f57163Y = oS114;
                        oS114.f(rVarK114);
                        return;
                    }
                    M0.m.h("MatroskaExtractor", "Unsupported little endian PCM bit depth: " + this.f57155Q + ". Setting mimeType to audio/x-unknown");
                    listSingletonList = null;
                    str = null;
                    str5 = "audio/x-unknown";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1114 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2114 = i14 | (z1114 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK115 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2114 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS115 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS115;
                    oS115.f(rVarK115);
                    return;
                case "S_TEXT/ASS":
                    listSingletonList = AbstractC5173t.D(e.f57077g0, g(this.f57166b));
                    str = null;
                    str5 = "text/x-ssa";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1115 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2115 = i14 | (z1115 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK116 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2115 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS116 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS116;
                    oS116.f(rVarK116);
                    return;
                case "V_MPEGH/ISO/HEVC":
                    C cA = C.a(new v(g(this.f57166b)));
                    list = cA.f32470a;
                    this.f57164Z = cA.f32471b;
                    str2 = cA.f32481l;
                    str5 = "video/hevc";
                    List<byte[]> list3 = list;
                    str = str2;
                    listSingletonList = list3;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1116 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2116 = i14 | (z1116 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK117 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2116 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS117 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS117;
                    oS117.f(rVarK117);
                    return;
                case "S_TEXT/WEBVTT":
                    listSingletonList = null;
                    str = null;
                    str5 = "text/vtt";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1117 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2117 = i14 | (z1117 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK118 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2117 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS118 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS118;
                    oS118.f(rVarK118);
                    return;
                case "S_TEXT/UTF8":
                    listSingletonList = null;
                    str = null;
                    str5 = "application/x-subrip";
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1118 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2118 = i14 | (z1118 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK119 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2118 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS119 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS119;
                    oS119.f(rVarK119);
                    return;
                case "V_MPEG2":
                    str5 = "video/mpeg2";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z1119 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i2119 = i14 | (z1119 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK1110 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i2119 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS1110 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS1110;
                    oS1110.f(rVarK1110);
                    return;
                case "A_EAC3":
                    str5 = "audio/eac3";
                    listSingletonList = null;
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11110 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21110 = i14 | (z11110 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK1111 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i21110 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS1111 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS1111;
                    oS1111.f(rVarK1111);
                    return;
                case "A_FLAC":
                    listSingletonList = Collections.singletonList(g(this.f57166b));
                    str5 = "audio/flac";
                    str = null;
                    i11 = 0;
                    i13 = -1;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11111 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21111 = i14 | (z11111 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK1112 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i21111 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS1112 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS1112;
                    oS1112.f(rVarK1112);
                    return;
                case "A_OPUS":
                    listSingletonList = new ArrayList<>(3);
                    listSingletonList.add(g(this.f57166b));
                    ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    listSingletonList.add(byteBufferAllocate.order(byteOrder).putLong(this.f57157S).array());
                    listSingletonList.add(ByteBuffer.allocate(8).order(byteOrder).putLong(this.f57158T).array());
                    str5 = "audio/opus";
                    i13 = 5760;
                    str = null;
                    i11 = 0;
                    i12 = -1;
                    if (this.f57153O != null) {
                        str = c3279nA.f32654c;
                        str5 = "video/dolby-vision";
                    }
                    str3 = str5;
                    boolean z11112 = this.f57161W;
                    if (this.f57160V) {
                        i14 = 2;
                    } else {
                        i14 = i11;
                    }
                    int i21112 = i14 | (z11112 ? 1 : 0);
                    bVar = new J0.r.b();
                    if (y.l(str3)) {
                        if (y.o(str3)) {
                            if (this.f57182r == 0) {
                                i18 = this.f57180p;
                                iIntValue = -1;
                                if (i18 == -1) {
                                    i18 = this.f57177m;
                                }
                                this.f57180p = i18;
                                i19 = this.f57181q;
                                if (i19 == -1) {
                                    i19 = this.f57178n;
                                }
                                this.f57181q = i19;
                            } else {
                                iIntValue = -1;
                            }
                            i16 = this.f57180p;
                            if (i16 != iIntValue) {
                                f10 = -1.0f;
                            } else {
                                f10 = -1.0f;
                            }
                            if (this.f57189y) {
                            }
                            if (this.f57165a != null) {
                                iIntValue = ((Integer) e.f57081k0.get(this.f57165a)).intValue();
                            }
                            if (this.f57183s == 0) {
                                i11 = iIntValue;
                            } else {
                                i11 = iIntValue;
                            }
                            bVar.t0(this.f57177m).Y(this.f57178n).k0(f10).n0(i11).l0(this.f57187w).r0(this.f57188x).P(c0889hA);
                            i15 = 2;
                        } else {
                            if ("application/x-subrip".equals(str3)) {
                            }
                            i15 = 3;
                        }
                        break;
                    } else {
                        bVar.N(this.f57154P).p0(this.f57156R).i0(i12);
                        i15 = 1;
                    }
                    if (this.f57165a != null) {
                        bVar.c0(this.f57165a);
                    }
                    J0.r rVarK1113 = bVar.Z(i10).o0(str3).f0(i13).e0(this.f57162X).q0(i21112 == true ? 1 : 0).b0(listSingletonList).O(str).U(this.f57176l).K();
                    O oS1113 = rVar.s(this.f57167c, i15);
                    this.f57163Y = oS1113;
                    oS1113.f(rVarK1113);
                    return;
                default:
                    throw ParserException.a("Unrecognized codec identifier.", null);
            }
        }

        @RequiresNonNull({"output"})
        public void j() {
            P p10 = this.f57159U;
            if (p10 != null) {
                p10.a(this.f57163Y, this.f57174j);
            }
        }

        public void n() {
            P p10 = this.f57159U;
            if (p10 != null) {
                p10.b();
            }
        }
    }

    static {
        HashMap map = new HashMap();
        map.put("htc_video_rotA-000", 0);
        map.put("htc_video_rotA-090", 90);
        map.put("htc_video_rotA-180", 180);
        map.put("htc_video_rotA-270", 270);
        f57081k0 = Collections.unmodifiableMap(map);
    }

    public e(A1.r.a aVar, int i10) {
        this(new p276v1.a(), i10, aVar);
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

    private boolean D(I i10, long j10) {
        if (this.f57082A) {
            this.f57084C = j10;
            i10.f32501a = this.f57083B;
            this.f57082A = false;
            return true;
        }
        if (this.f57135x) {
            long j11 = this.f57084C;
            if (j11 != -1) {
                i10.f32501a = j11;
                this.f57084C = -1L;
                return true;
            }
        }
        return false;
    }

    private void E(InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        if (this.f57120i.g() >= i10) {
            return;
        }
        if (this.f57120i.b() < i10) {
            v vVar = this.f57120i;
            vVar.c(Math.max(vVar.b() * 2, i10));
        }
        interfaceC3282q.readFully(this.f57120i.e(), this.f57120i.g(), i10 - this.f57120i.g());
        this.f57120i.T(i10);
    }

    private void F() {
        this.f57102U = 0;
        this.f57103V = 0;
        this.f57104W = 0;
        this.f57105X = false;
        this.f57106Y = false;
        this.f57107Z = false;
        this.f57109a0 = 0;
        this.f57111b0 = (byte) 0;
        this.f57113c0 = false;
        this.f57123l.Q(0);
    }

    private long G(long j10) throws ParserException {
        long j11 = this.f57131t;
        if (j11 != -9223372036854775807L) {
            return G.U0(j10, j11, 1000L);
        }
        throw ParserException.a("Can't scale timecode prior to timecodeScale being set.", null);
    }

    private static void H(String str, long j10, byte[] bArr) {
        byte[] bArrV;
        int i10;
        str.getClass();
        switch (str) {
            case "S_TEXT/ASS":
                bArrV = v(j10, "%01d:%02d:%02d:%02d", 10000L);
                i10 = 21;
                break;
            case "S_TEXT/WEBVTT":
                bArrV = v(j10, "%02d:%02d:%02d.%03d", 1000L);
                i10 = 25;
                break;
            case "S_TEXT/UTF8":
                bArrV = v(j10, "%02d:%02d:%02d,%03d", 1000L);
                i10 = 19;
                break;
            default:
                throw new IllegalArgumentException();
        }
        System.arraycopy(bArrV, 0, bArr, i10, bArrV.length);
    }

    @RequiresNonNull({"#2.output"})
    private int K(InterfaceC3282q interfaceC3282q, c cVar, int i10, boolean z10) throws IOException {
        int i11;
        if ("S_TEXT/UTF8".equals(cVar.f57166b)) {
            L(interfaceC3282q, f57076f0, i10);
            return t();
        }
        if ("S_TEXT/ASS".equals(cVar.f57166b)) {
            L(interfaceC3282q, f57078h0, i10);
            return t();
        }
        if ("S_TEXT/WEBVTT".equals(cVar.f57166b)) {
            L(interfaceC3282q, f57079i0, i10);
            return t();
        }
        O o10 = cVar.f57163Y;
        if (!this.f57105X) {
            if (cVar.f57172h) {
                this.f57098Q &= -1073741825;
                if (!this.f57106Y) {
                    interfaceC3282q.readFully(this.f57120i.e(), 0, 1);
                    this.f57102U++;
                    if ((this.f57120i.e()[0] & 128) == 128) {
                        throw ParserException.a("Extension bit is set in signal byte", null);
                    }
                    this.f57111b0 = this.f57120i.e()[0];
                    this.f57106Y = true;
                }
                byte b10 = this.f57111b0;
                if ((b10 & 1) == 1) {
                    boolean z11 = (b10 & 2) == 2;
                    this.f57098Q |= 1073741824;
                    if (!this.f57113c0) {
                        interfaceC3282q.readFully(this.f57125n.e(), 0, 8);
                        this.f57102U += 8;
                        this.f57113c0 = true;
                        this.f57120i.e()[0] = (byte) ((z11 ? 128 : 0) | 8);
                        this.f57120i.U(0);
                        o10.a(this.f57120i, 1, 1);
                        this.f57103V++;
                        this.f57125n.U(0);
                        o10.a(this.f57125n, 8, 1);
                        this.f57103V += 8;
                    }
                    if (z11) {
                        if (!this.f57107Z) {
                            interfaceC3282q.readFully(this.f57120i.e(), 0, 1);
                            this.f57102U++;
                            this.f57120i.U(0);
                            this.f57109a0 = this.f57120i.H();
                            this.f57107Z = true;
                        }
                        int i12 = this.f57109a0 * 4;
                        this.f57120i.Q(i12);
                        interfaceC3282q.readFully(this.f57120i.e(), 0, i12);
                        this.f57102U += i12;
                        short s10 = (short) ((this.f57109a0 / 2) + 1);
                        int i13 = (s10 * 6) + 2;
                        ByteBuffer byteBuffer = this.f57128q;
                        if (byteBuffer == null || byteBuffer.capacity() < i13) {
                            this.f57128q = ByteBuffer.allocate(i13);
                        }
                        this.f57128q.position(0);
                        this.f57128q.putShort(s10);
                        int i14 = 0;
                        int i15 = 0;
                        while (true) {
                            i11 = this.f57109a0;
                            if (i14 >= i11) {
                                break;
                            }
                            int iL = this.f57120i.L();
                            if (i14 % 2 == 0) {
                                this.f57128q.putShort((short) (iL - i15));
                            } else {
                                this.f57128q.putInt(iL - i15);
                            }
                            i14++;
                            i15 = iL;
                        }
                        int i16 = (i10 - this.f57102U) - i15;
                        if (i11 % 2 == 1) {
                            this.f57128q.putInt(i16);
                        } else {
                            this.f57128q.putShort((short) i16);
                            this.f57128q.putInt(0);
                        }
                        this.f57126o.S(this.f57128q.array(), i13);
                        o10.a(this.f57126o, i13, 1);
                        this.f57103V += i13;
                    }
                }
            } else {
                byte[] bArr = cVar.f57173i;
                if (bArr != null) {
                    this.f57123l.S(bArr, bArr.length);
                }
            }
            if (cVar.o(z10)) {
                this.f57098Q |= 268435456;
                this.f57127p.Q(0);
                int iG = (this.f57123l.g() + i10) - this.f57102U;
                this.f57120i.Q(4);
                this.f57120i.e()[0] = (byte) ((iG >> 24) & 255);
                this.f57120i.e()[1] = (byte) ((iG >> 16) & 255);
                this.f57120i.e()[2] = (byte) ((iG >> 8) & 255);
                this.f57120i.e()[3] = (byte) (iG & 255);
                o10.a(this.f57120i, 4, 2);
                this.f57103V += 4;
            }
            this.f57105X = true;
        }
        int iG2 = i10 + this.f57123l.g();
        if (!"V_MPEG4/ISO/AVC".equals(cVar.f57166b) && !"V_MPEGH/ISO/HEVC".equals(cVar.f57166b)) {
            if (cVar.f57159U != null) {
                C1466a.g(this.f57123l.g() == 0);
                cVar.f57159U.d(interfaceC3282q);
            }
            while (true) {
                int i17 = this.f57102U;
                if (i17 >= iG2) {
                    break;
                }
                int iM = M(interfaceC3282q, o10, iG2 - i17);
                this.f57102U += iM;
                this.f57103V += iM;
            }
        } else {
            byte[] bArrE = this.f57119h.e();
            bArrE[0] = 0;
            bArrE[1] = 0;
            bArrE[2] = 0;
            int i18 = cVar.f57164Z;
            int i19 = 4 - i18;
            while (this.f57102U < iG2) {
                int i20 = this.f57104W;
                if (i20 == 0) {
                    N(interfaceC3282q, bArrE, i19, i18);
                    this.f57102U += i18;
                    this.f57119h.U(0);
                    this.f57104W = this.f57119h.L();
                    this.f57118g.U(0);
                    o10.d(this.f57118g, 4);
                    this.f57103V += 4;
                } else {
                    int iM2 = M(interfaceC3282q, o10, i20);
                    this.f57102U += iM2;
                    this.f57103V += iM2;
                    this.f57104W -= iM2;
                }
            }
        }
        if ("A_VORBIS".equals(cVar.f57166b)) {
            this.f57121j.U(0);
            o10.d(this.f57121j, 4);
            this.f57103V += 4;
        }
        return t();
    }

    private void L(InterfaceC3282q interfaceC3282q, byte[] bArr, int i10) throws IOException {
        int length = bArr.length + i10;
        if (this.f57124m.b() < length) {
            this.f57124m.R(Arrays.copyOf(bArr, length + i10));
        } else {
            System.arraycopy(bArr, 0, this.f57124m.e(), 0, bArr.length);
        }
        interfaceC3282q.readFully(this.f57124m.e(), bArr.length, i10);
        this.f57124m.U(0);
        this.f57124m.T(length);
    }

    private int M(InterfaceC3282q interfaceC3282q, O o10, int i10) throws IOException {
        int iA = this.f57123l.a();
        if (iA <= 0) {
            return o10.e(interfaceC3282q, i10, false);
        }
        int iMin = Math.min(i10, iA);
        o10.d(this.f57123l, iMin);
        return iMin;
    }

    private void N(InterfaceC3282q interfaceC3282q, byte[] bArr, int i10, int i11) throws IOException {
        int iMin = Math.min(i11, this.f57123l.a());
        interfaceC3282q.readFully(bArr, i10 + iMin, i11 - iMin);
        if (iMin > 0) {
            this.f57123l.l(bArr, i10, iMin);
        }
    }

    public static /* synthetic */ InterfaceC3281p[] d() {
        return new InterfaceC3281p[]{new e(A1.r.a.f81a, 2)};
    }

    @EnsuresNonNull({"cueTimesUs", "cueClusterPositions"})
    private void l(int i10) throws ParserException {
        if (this.f57086E == null || this.f57087F == null) {
            throw ParserException.a("Element " + i10 + " must be in a Cues", null);
        }
    }

    @EnsuresNonNull({"currentTrack"})
    private void m(int i10) throws ParserException {
        if (this.f57134w != null) {
            return;
        }
        throw ParserException.a("Element " + i10 + " must be in a TrackEntry", null);
    }

    @EnsuresNonNull({"extractorOutput"})
    private void n() {
        C1466a.i(this.f57115d0);
    }

    private J p(n nVar, n nVar2) {
        int i10;
        if (this.f57130s == -1 || this.f57133v == -9223372036854775807L || nVar == null || nVar.c() == 0 || nVar2 == null || nVar2.c() != nVar.c()) {
            return new J.b(this.f57133v);
        }
        int iC = nVar.c();
        int[] iArrCopyOf = new int[iC];
        long[] jArrCopyOf = new long[iC];
        long[] jArrCopyOf2 = new long[iC];
        long[] jArrCopyOf3 = new long[iC];
        int i11 = 0;
        for (int i12 = 0; i12 < iC; i12++) {
            jArrCopyOf3[i12] = nVar.b(i12);
            jArrCopyOf[i12] = this.f57130s + nVar2.b(i12);
        }
        while (true) {
            i10 = iC - 1;
            if (i11 >= i10) {
                break;
            }
            int i13 = i11 + 1;
            iArrCopyOf[i11] = (int) (jArrCopyOf[i13] - jArrCopyOf[i11]);
            jArrCopyOf2[i11] = jArrCopyOf3[i13] - jArrCopyOf3[i11];
            i11 = i13;
        }
        iArrCopyOf[i10] = (int) ((this.f57130s + this.f57129r) - jArrCopyOf[i10]);
        long j10 = this.f57133v - jArrCopyOf3[i10];
        jArrCopyOf2[i10] = j10;
        if (j10 <= 0) {
            M0.m.h("MatroskaExtractor", "Discarding last cue point with unexpected duration: " + j10);
            iArrCopyOf = Arrays.copyOf(iArrCopyOf, i10);
            jArrCopyOf = Arrays.copyOf(jArrCopyOf, i10);
            jArrCopyOf2 = Arrays.copyOf(jArrCopyOf2, i10);
            jArrCopyOf3 = Arrays.copyOf(jArrCopyOf3, i10);
        }
        return new C3272g(iArrCopyOf, jArrCopyOf, jArrCopyOf2, jArrCopyOf3);
    }

    @RequiresNonNull({"#1.output"})
    private void q(c cVar, long j10, int i10, int i11, int i12) {
        int iG;
        P p10 = cVar.f57159U;
        if (p10 != null) {
            p10.c(cVar.f57163Y, j10, i10, i11, i12, cVar.f57174j);
        } else {
            if ("S_TEXT/UTF8".equals(cVar.f57166b) || "S_TEXT/ASS".equals(cVar.f57166b) || "S_TEXT/WEBVTT".equals(cVar.f57166b)) {
                if (this.f57094M > 1) {
                    M0.m.h("MatroskaExtractor", "Skipping subtitle sample in laced block.");
                } else {
                    long j11 = this.f57092K;
                    if (j11 == -9223372036854775807L) {
                        M0.m.h("MatroskaExtractor", "Skipping subtitle sample with no duration.");
                    } else {
                        H(cVar.f57166b, j11, this.f57124m.e());
                        for (int iF = this.f57124m.f(); iF < this.f57124m.g(); iF++) {
                            if (this.f57124m.e()[iF] == 0) {
                                this.f57124m.T(iF);
                                break;
                            }
                        }
                        O o10 = cVar.f57163Y;
                        v vVar = this.f57124m;
                        o10.d(vVar, vVar.g());
                        iG = i11 + this.f57124m.g();
                    }
                }
                iG = i11;
            } else {
                iG = i11;
            }
            if ((i10 & 268435456) != 0) {
                if (this.f57094M > 1) {
                    this.f57127p.Q(0);
                } else {
                    int iG2 = this.f57127p.g();
                    cVar.f57163Y.a(this.f57127p, iG2, 2);
                    iG += iG2;
                }
            }
            cVar.f57163Y.c(j10, i10, iG, i12, cVar.f57174j);
        }
        this.f57089H = true;
    }

    private static int[] s(int[] iArr, int i10) {
        if (iArr == null) {
            return new int[i10];
        }
        return iArr.length >= i10 ? iArr : new int[Math.max(iArr.length * 2, i10)];
    }

    private int t() {
        int i10 = this.f57103V;
        F();
        return i10;
    }

    private static byte[] v(long j10, String str, long j11) {
        C1466a.a(j10 != -9223372036854775807L);
        int i10 = (int) (j10 / 3600000000L);
        long j12 = j10 - (((long) i10) * 3600000000L);
        int i11 = (int) (j12 / 60000000);
        long j13 = j12 - (((long) i11) * 60000000);
        int i12 = (int) (j13 / 1000000);
        return G.q0(String.format(Locale.US, str, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(i12), Integer.valueOf((int) ((j13 - (((long) i12) * 1000000)) / j11))));
    }

    protected void A(int i10, long j10) throws ParserException {
        if (i10 == 20529) {
            if (j10 == 0) {
                return;
            }
            throw ParserException.a("ContentEncodingOrder " + j10 + " not supported", null);
        }
        if (i10 == 20530) {
            if (j10 == 1) {
                return;
            }
            throw ParserException.a("ContentEncodingScope " + j10 + " not supported", null);
        }
        switch (i10) {
            case 131:
                w(i10).f57168d = (int) j10;
                return;
            case 136:
                w(i10).f57161W = j10 == 1;
                return;
            case 155:
                this.f57092K = G(j10);
                return;
            case 159:
                w(i10).f57154P = (int) j10;
                return;
            case 176:
                w(i10).f57177m = (int) j10;
                return;
            case 179:
                l(i10);
                this.f57086E.a(G(j10));
                return;
            case 186:
                w(i10).f57178n = (int) j10;
                return;
            case 215:
                w(i10).f57167c = (int) j10;
                return;
            case 231:
                this.f57085D = G(j10);
                return;
            case 238:
                this.f57099R = (int) j10;
                return;
            case 241:
                if (this.f57088G) {
                    return;
                }
                l(i10);
                this.f57087F.a(j10);
                this.f57088G = true;
                return;
            case 251:
                this.f57100S = true;
                return;
            case 16871:
                w(i10).f57171g = (int) j10;
                return;
            case 16980:
                if (j10 == 3) {
                    return;
                }
                throw ParserException.a("ContentCompAlgo " + j10 + " not supported", null);
            case 17029:
                if (j10 < 1 || j10 > 2) {
                    throw ParserException.a("DocTypeReadVersion " + j10 + " not supported", null);
                }
                return;
            case 17143:
                if (j10 == 1) {
                    return;
                }
                throw ParserException.a("EBMLReadVersion " + j10 + " not supported", null);
            case 18401:
                if (j10 == 5) {
                    return;
                }
                throw ParserException.a("ContentEncAlgo " + j10 + " not supported", null);
            case 18408:
                if (j10 == 1) {
                    return;
                }
                throw ParserException.a("AESSettingsCipherMode " + j10 + " not supported", null);
            case 21420:
                this.f57137z = j10 + this.f57130s;
                return;
            case 21432:
                int i11 = (int) j10;
                m(i10);
                if (i11 == 0) {
                    this.f57134w.f57188x = 0;
                    return;
                }
                if (i11 == 1) {
                    this.f57134w.f57188x = 2;
                    return;
                } else if (i11 == 3) {
                    this.f57134w.f57188x = 1;
                    return;
                } else {
                    if (i11 != 15) {
                        return;
                    }
                    this.f57134w.f57188x = 3;
                    return;
                }
            case 21680:
                w(i10).f57180p = (int) j10;
                return;
            case 21682:
                w(i10).f57182r = (int) j10;
                return;
            case 21690:
                w(i10).f57181q = (int) j10;
                return;
            case 21930:
                w(i10).f57160V = j10 == 1;
                return;
            case 21938:
                m(i10);
                c cVar = this.f57134w;
                cVar.f57189y = true;
                cVar.f57179o = (int) j10;
                return;
            case 21998:
                w(i10).f57170f = (int) j10;
                return;
            case 22186:
                w(i10).f57157S = j10;
                return;
            case 22203:
                w(i10).f57158T = j10;
                return;
            case 25188:
                w(i10).f57155Q = (int) j10;
                return;
            case 30114:
                this.f57101T = j10;
                return;
            case 30321:
                m(i10);
                int i12 = (int) j10;
                if (i12 == 0) {
                    this.f57134w.f57183s = 0;
                    return;
                }
                if (i12 == 1) {
                    this.f57134w.f57183s = 1;
                    return;
                } else if (i12 == 2) {
                    this.f57134w.f57183s = 2;
                    return;
                } else {
                    if (i12 != 3) {
                        return;
                    }
                    this.f57134w.f57183s = 3;
                    return;
                }
            case 2352003:
                w(i10).f57169e = (int) j10;
                return;
            case 2807729:
                this.f57131t = j10;
                return;
            default:
                switch (i10) {
                    case 21945:
                        m(i10);
                        int i13 = (int) j10;
                        if (i13 == 1) {
                            this.f57134w.f57140B = 2;
                            return;
                        } else {
                            if (i13 != 2) {
                                return;
                            }
                            this.f57134w.f57140B = 1;
                            return;
                        }
                    case 21946:
                        m(i10);
                        int iK = C0889h.k((int) j10);
                        if (iK != -1) {
                            this.f57134w.f57139A = iK;
                            return;
                        }
                        return;
                    case 21947:
                        m(i10);
                        this.f57134w.f57189y = true;
                        int iJ = C0889h.j((int) j10);
                        if (iJ != -1) {
                            this.f57134w.f57190z = iJ;
                            return;
                        }
                        return;
                    case 21948:
                        w(i10).f57141C = (int) j10;
                        return;
                    case 21949:
                        w(i10).f57142D = (int) j10;
                        return;
                    default:
                        return;
                }
        }
    }

    protected boolean C(int i10) {
        return i10 == 357149030 || i10 == 524531317 || i10 == 475249515 || i10 == 374648427;
    }

    protected void I(int i10, long j10, long j11) throws ParserException {
        n();
        if (i10 == 160) {
            this.f57100S = false;
            this.f57101T = 0L;
            return;
        }
        if (i10 == 174) {
            this.f57134w = new c();
            return;
        }
        if (i10 == 187) {
            this.f57088G = false;
            return;
        }
        if (i10 == 19899) {
            this.f57136y = -1;
            this.f57137z = -1L;
            return;
        }
        if (i10 == 20533) {
            w(i10).f57172h = true;
            return;
        }
        if (i10 == 21968) {
            w(i10).f57189y = true;
            return;
        }
        if (i10 == 408125543) {
            long j12 = this.f57130s;
            if (j12 != -1 && j12 != j10) {
                throw ParserException.a("Multiple Segment elements not supported", null);
            }
            this.f57130s = j10;
            this.f57129r = j11;
            return;
        }
        if (i10 == 475249515) {
            this.f57086E = new n();
            this.f57087F = new n();
        } else if (i10 == 524531317 && !this.f57135x) {
            if (this.f57114d && this.f57083B != -1) {
                this.f57082A = true;
            } else {
                this.f57115d0.k(new J.b(this.f57133v));
                this.f57135x = true;
            }
        }
    }

    protected void J(int i10, String str) throws ParserException {
        if (i10 == 134) {
            w(i10).f57166b = str;
            return;
        }
        if (i10 != 17026) {
            if (i10 == 21358) {
                w(i10).f57165a = str;
                return;
            } else {
                if (i10 != 2274716) {
                    return;
                }
                w(i10).f57162X = str;
                return;
            }
        }
        if ("webm".equals(str) || "matroska".equals(str)) {
            return;
        }
        throw ParserException.a("DocType " + str + " not supported", null);
    }

    @Override // p042d1.InterfaceC3281p
    public void b(long j10, long j11) {
        this.f57085D = -9223372036854775807L;
        this.f57090I = 0;
        this.f57108a.b();
        this.f57110b.e();
        F();
        for (int i10 = 0; i10 < this.f57112c.size(); i10++) {
            this.f57112c.valueAt(i10).n();
        }
    }

    @Override // p042d1.InterfaceC3281p
    public final void c(r rVar) {
        this.f57115d0 = rVar;
        if (this.f57116e) {
            rVar = new t(rVar, this.f57117f);
        }
        this.f57115d0 = rVar;
    }

    @Override // p042d1.InterfaceC3281p
    public final int i(InterfaceC3282q interfaceC3282q, I i10) throws IOException {
        this.f57089H = false;
        boolean zA = true;
        while (zA && !this.f57089H) {
            zA = this.f57108a.a(interfaceC3282q);
            if (zA && D(i10, interfaceC3282q.getPosition())) {
                return 1;
            }
        }
        if (zA) {
            return 0;
        }
        for (int i11 = 0; i11 < this.f57112c.size(); i11++) {
            c cVarValueAt = this.f57112c.valueAt(i11);
            cVarValueAt.f();
            cVarValueAt.j();
        }
        return -1;
    }

    @Override // p042d1.InterfaceC3281p
    public final boolean k(InterfaceC3282q interfaceC3282q) throws IOException {
        return new f().b(interfaceC3282q);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0291  */
    /* JADX WARN: Multi-variable type inference failed */
    protected void o(int i10, int i11, InterfaceC3282q interfaceC3282q) throws IOException {
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        long j10;
        int i17;
        int i18;
        int i19;
        int i20;
        InterfaceC3282q interfaceC3282q2 = interfaceC3282q;
        int i21 = 0;
        int i22 = 1;
        if (i10 != 161 && i10 != 163) {
            if (i10 == 165) {
                if (this.f57090I != 2) {
                    return;
                }
                z(this.f57112c.get(this.f57096O), this.f57099R, interfaceC3282q2, i11);
                return;
            }
            if (i10 == 16877) {
                y(w(i10), interfaceC3282q2, i11);
                return;
            }
            if (i10 == 16981) {
                m(i10);
                byte[] bArr = new byte[i11];
                this.f57134w.f57173i = bArr;
                interfaceC3282q2.readFully(bArr, 0, i11);
                return;
            }
            if (i10 == 18402) {
                byte[] bArr2 = new byte[i11];
                interfaceC3282q2.readFully(bArr2, 0, i11);
                w(i10).f57174j = new O.a(1, bArr2, 0, 0);
                return;
            }
            if (i10 == 21419) {
                Arrays.fill(this.f57122k.e(), (byte) 0);
                interfaceC3282q2.readFully(this.f57122k.e(), 4 - i11, i11);
                this.f57122k.U(0);
                this.f57136y = (int) this.f57122k.J();
                return;
            }
            if (i10 == 25506) {
                m(i10);
                byte[] bArr3 = new byte[i11];
                this.f57134w.f57175k = bArr3;
                interfaceC3282q2.readFully(bArr3, 0, i11);
                return;
            }
            if (i10 != 30322) {
                throw ParserException.a("Unexpected id: " + i10, null);
            }
            m(i10);
            byte[] bArr4 = new byte[i11];
            this.f57134w.f57187w = bArr4;
            interfaceC3282q2.readFully(bArr4, 0, i11);
            return;
        }
        int i23 = 8;
        if (this.f57090I == 0) {
            this.f57096O = (int) this.f57110b.d(interfaceC3282q2, false, true, 8);
            this.f57097P = this.f57110b.b();
            this.f57092K = -9223372036854775807L;
            this.f57090I = 1;
            this.f57120i.Q(0);
        }
        c cVar = this.f57112c.get(this.f57096O);
        if (cVar == null) {
            interfaceC3282q2.m(i11 - this.f57097P);
            this.f57090I = 0;
            return;
        }
        cVar.f();
        if (this.f57090I == 1) {
            E(interfaceC3282q2, 3);
            int i24 = (this.f57120i.e()[2] & 6) >> 1;
            if (i24 == 0) {
                this.f57094M = 1;
                int[] iArrS = s(this.f57095N, 1);
                this.f57095N = iArrS;
                iArrS[0] = (i11 - this.f57097P) - 3;
            } else {
                E(interfaceC3282q2, 4);
                int i25 = (this.f57120i.e()[3] & 255) + 1;
                this.f57094M = i25;
                int[] iArrS2 = s(this.f57095N, i25);
                this.f57095N = iArrS2;
                if (i24 == 2) {
                    int i26 = (i11 - this.f57097P) - 4;
                    int i27 = this.f57094M;
                    Arrays.fill(iArrS2, 0, i27, i26 / i27);
                } else {
                    if (i24 == 1) {
                        int i28 = 0;
                        int i29 = 0;
                        int i30 = 4;
                        while (true) {
                            i17 = this.f57094M;
                            if (i28 >= i17 - 1) {
                                break;
                            }
                            this.f57095N[i28] = 0;
                            while (true) {
                                i18 = i30 + 1;
                                E(interfaceC3282q2, i18);
                                int i31 = this.f57120i.e()[i30] & 255;
                                int[] iArr = this.f57095N;
                                i19 = iArr[i28] + i31;
                                iArr[i28] = i19;
                                if (i31 != 255) {
                                    break;
                                } else {
                                    i30 = i18;
                                }
                            }
                            i29 += i19;
                            i28++;
                            i30 = i18;
                        }
                        this.f57095N[i17 - 1] = ((i11 - this.f57097P) - i30) - i29;
                    } else {
                        if (i24 != 3) {
                            throw ParserException.a("Unexpected lacing value: " + i24, null);
                        }
                        int i32 = 0;
                        int i33 = 0;
                        int i34 = 4;
                        while (true) {
                            int i35 = this.f57094M;
                            i12 = i22;
                            if (i32 >= i35 - 1) {
                                i13 = i21;
                                this.f57095N[i35 - 1] = ((i11 - this.f57097P) - i34) - i33;
                                break;
                            }
                            this.f57095N[i32] = i21;
                            int i36 = i34 + 1;
                            E(interfaceC3282q2, i36);
                            if (this.f57120i.e()[i34] == 0) {
                                throw ParserException.a("No valid varint length mask found", null);
                            }
                            int i37 = i21;
                            while (true) {
                                if (i37 >= i23) {
                                    i14 = i21;
                                    i15 = i23;
                                    i16 = i32;
                                    j10 = 0;
                                    break;
                                }
                                i15 = i23;
                                int i38 = i12 << (7 - i37);
                                i14 = i21;
                                if ((this.f57120i.e()[i34] & i38) != 0) {
                                    i36 += i37;
                                    E(interfaceC3282q2, i36);
                                    int i39 = i34 + 1;
                                    j10 = this.f57120i.e()[i34] & 255 & (~i38);
                                    while (true) {
                                        int i40 = i39;
                                        if (i40 >= i36) {
                                            break;
                                        }
                                        i39 = i40 + 1;
                                        j10 = (j10 << i15) | ((long) (this.f57120i.e()[i40] & 255));
                                        i32 = i32;
                                    }
                                    i16 = i32;
                                    if (i16 <= 0) {
                                        break;
                                    }
                                    j10 -= (1 << ((i37 * 7) + 6)) - 1;
                                    break;
                                }
                                i37++;
                                interfaceC3282q2 = interfaceC3282q;
                                i21 = i14;
                                i23 = i15;
                            }
                            i34 = i36;
                            if (j10 < -2147483648L || j10 > 2147483647L) {
                                throw ParserException.a("EBML lacing sample size out of range.", null);
                            }
                            int i41 = (int) j10;
                            int[] iArr2 = this.f57095N;
                            if (i16 != 0) {
                                i41 += iArr2[i16 - 1];
                            }
                            iArr2[i16] = i41;
                            i33 += i41;
                            i32 = i16 + 1;
                            interfaceC3282q2 = interfaceC3282q;
                            i22 = i12;
                            i21 = i14;
                            i23 = i15;
                        }
                    }
                    this.f57091J = this.f57085D + G((this.f57120i.e()[i13] << 8) | (this.f57120i.e()[i12] & 255));
                    if (cVar.f57168d != 2 || (i10 == 163 && (this.f57120i.e()[2] & 128) == 128)) {
                        i20 = i12;
                    } else {
                        i20 = i13;
                    }
                    this.f57098Q = i20;
                    this.f57090I = 2;
                    this.f57093L = i13;
                }
            }
            i13 = 0;
            i12 = 1;
            this.f57091J = this.f57085D + G((this.f57120i.e()[i13] << 8) | (this.f57120i.e()[i12] & 255));
            if (cVar.f57168d != 2) {
                i20 = i12;
            } else {
                i20 = i12;
            }
            this.f57098Q = i20;
            this.f57090I = 2;
            this.f57093L = i13;
        } else {
            i12 = 1;
        }
        if (i10 == 163) {
            while (true) {
                int i42 = this.f57093L;
                if (i42 >= this.f57094M) {
                    this.f57090I = 0;
                    return;
                }
                int iK = K(interfaceC3282q, cVar, this.f57095N[i42], false);
                c cVar2 = cVar;
                q(cVar2, this.f57091J + ((long) ((this.f57093L * cVar.f57169e) / 1000)), this.f57098Q, iK, 0);
                this.f57093L++;
                cVar = cVar2;
            }
        } else {
            while (true) {
                int i43 = this.f57093L;
                if (i43 >= this.f57094M) {
                    return;
                }
                int[] iArr3 = this.f57095N;
                boolean z10 = i12;
                iArr3[i43] = K(interfaceC3282q, cVar, iArr3[i43], z10);
                this.f57093L += z10 ? 1 : 0;
            }
        }
    }

    protected void r(int i10) throws ParserException {
        n();
        if (i10 == 160) {
            if (this.f57090I != 2) {
                return;
            }
            c cVar = this.f57112c.get(this.f57096O);
            cVar.f();
            if (this.f57101T > 0 && "A_OPUS".equals(cVar.f57166b)) {
                this.f57127p.R(ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN).putLong(this.f57101T).array());
            }
            int i11 = 0;
            for (int i12 = 0; i12 < this.f57094M; i12++) {
                i11 += this.f57095N[i12];
            }
            int i13 = 0;
            while (i13 < this.f57094M) {
                long j10 = this.f57091J + ((long) ((cVar.f57169e * i13) / 1000));
                int i14 = this.f57098Q;
                if (i13 == 0 && !this.f57100S) {
                    i14 |= 1;
                }
                int i15 = this.f57095N[i13];
                int i16 = i11 - i15;
                q(cVar, j10, i14, i15, i16);
                i13++;
                i11 = i16;
            }
            this.f57090I = 0;
            return;
        }
        if (i10 == 174) {
            c cVar2 = (c) C1466a.i(this.f57134w);
            String str = cVar2.f57166b;
            if (str == null) {
                throw ParserException.a("CodecId is missing in TrackEntry element", null);
            }
            if (B(str)) {
                cVar2.i(this.f57115d0, cVar2.f57167c);
                this.f57112c.put(cVar2.f57167c, cVar2);
            }
            this.f57134w = null;
            return;
        }
        if (i10 == 19899) {
            int i17 = this.f57136y;
            if (i17 != -1) {
                long j11 = this.f57137z;
                if (j11 != -1) {
                    if (i17 == 475249515) {
                        this.f57083B = j11;
                        return;
                    }
                    return;
                }
            }
            throw ParserException.a("Mandatory element SeekID or SeekPosition not found", null);
        }
        if (i10 == 25152) {
            m(i10);
            c cVar3 = this.f57134w;
            if (cVar3.f57172h) {
                if (cVar3.f57174j == null) {
                    throw ParserException.a("Encrypted Track found but ContentEncKeyID was not found", null);
                }
                cVar3.f57176l = new m(new m.b(C0888g.f3352a, "video/webm", this.f57134w.f57174j.f32519b));
                return;
            }
            return;
        }
        if (i10 == 28032) {
            m(i10);
            c cVar4 = this.f57134w;
            if (cVar4.f57172h && cVar4.f57173i != null) {
                throw ParserException.a("Combining encryption and compression is not supported", null);
            }
            return;
        }
        if (i10 == 357149030) {
            if (this.f57131t == -9223372036854775807L) {
                this.f57131t = 1000000L;
            }
            long j12 = this.f57132u;
            if (j12 != -9223372036854775807L) {
                this.f57133v = G(j12);
                return;
            }
            return;
        }
        if (i10 == 374648427) {
            if (this.f57112c.size() == 0) {
                throw ParserException.a("No valid tracks were found", null);
            }
            this.f57115d0.n();
        } else {
            if (i10 != 475249515) {
                return;
            }
            if (!this.f57135x) {
                this.f57115d0.k(p(this.f57086E, this.f57087F));
                this.f57135x = true;
            }
            this.f57086E = null;
            this.f57087F = null;
        }
    }

    protected void u(int i10, double d10) throws ParserException {
        if (i10 == 181) {
            w(i10).f57156R = (int) d10;
            return;
        }
        if (i10 == 17545) {
            this.f57132u = (long) d10;
            return;
        }
        switch (i10) {
            case 21969:
                w(i10).f57143E = (float) d10;
                break;
            case 21970:
                w(i10).f57144F = (float) d10;
                break;
            case 21971:
                w(i10).f57145G = (float) d10;
                break;
            case 21972:
                w(i10).f57146H = (float) d10;
                break;
            case 21973:
                w(i10).f57147I = (float) d10;
                break;
            case 21974:
                w(i10).f57148J = (float) d10;
                break;
            case 21975:
                w(i10).f57149K = (float) d10;
                break;
            case 21976:
                w(i10).f57150L = (float) d10;
                break;
            case 21977:
                w(i10).f57151M = (float) d10;
                break;
            case 21978:
                w(i10).f57152N = (float) d10;
                break;
            default:
                switch (i10) {
                    case 30323:
                        w(i10).f57184t = (float) d10;
                        break;
                    case 30324:
                        w(i10).f57185u = (float) d10;
                        break;
                    case 30325:
                        w(i10).f57186v = (float) d10;
                        break;
                }
                break;
        }
    }

    protected c w(int i10) throws ParserException {
        m(i10);
        return this.f57134w;
    }

    protected int x(int i10) {
        switch (i10) {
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

    protected void y(c cVar, InterfaceC3282q interfaceC3282q, int i10) throws IOException {
        if (cVar.f57171g != 1685485123 && cVar.f57171g != 1685480259) {
            interfaceC3282q.m(i10);
            return;
        }
        byte[] bArr = new byte[i10];
        cVar.f57153O = bArr;
        interfaceC3282q.readFully(bArr, 0, i10);
    }

    protected void z(c cVar, int i10, InterfaceC3282q interfaceC3282q, int i11) throws IOException {
        if (i10 != 4 || !"V_VP9".equals(cVar.f57166b)) {
            interfaceC3282q.m(i11);
        } else {
            this.f57127p.Q(i11);
            interfaceC3282q.readFully(this.f57127p.e(), 0, i11);
        }
    }

    e(p276v1.c cVar, int i10, A1.r.a aVar) {
        this.f57130s = -1L;
        this.f57131t = -9223372036854775807L;
        this.f57132u = -9223372036854775807L;
        this.f57133v = -9223372036854775807L;
        this.f57083B = -1L;
        this.f57084C = -1L;
        this.f57085D = -9223372036854775807L;
        this.f57108a = cVar;
        cVar.c(new b());
        this.f57117f = aVar;
        this.f57114d = (i10 & 1) == 0;
        this.f57116e = (i10 & 2) == 0;
        this.f57110b = new g();
        this.f57112c = new SparseArray<>();
        this.f57120i = new v(4);
        this.f57121j = new v(ByteBuffer.allocate(4).putInt(-1).array());
        this.f57122k = new v(4);
        this.f57118g = new v(d.f8924a);
        this.f57119h = new v(4);
        this.f57123l = new v();
        this.f57124m = new v();
        this.f57125n = new v(8);
        this.f57126o = new v();
        this.f57127p = new v();
        this.f57095N = new int[1];
    }

    @Override // p042d1.InterfaceC3281p
    public final void a() {
    }
}
